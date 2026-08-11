package managers;

import generatedClasses.AdditionalAttachment;
import generatedClasses.CourtInformation;
import generatedClasses.FurtherInformation;
import generatedClasses.NULL;
import generatedClasses.NationalRequestParameters;
import generatedClasses.RDDataCategory;
import generatedClasses.RDHWarrant;
import generatedClasses.RDQueryType;
import generatedClasses.RDRequestField;
import generatedClasses.RDServices;
import generatedClasses.RequestID;
import generatedClasses.ResponseAcknowledgement;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import hibernateBeans.LeasBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.AdditionalAttachmentsDAO;
import hibernateDaos.CancelRequestsDAO;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.DataCategoriesDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.GetStatusRequestsDAO;
import hibernateDaos.PrioritiesDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.QueryTypesDAO;
import hibernateDaos.RequestFieldTypesDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.ServicesDAO;
import hibernateDaos.TownsDAO;
import hibernateDaos.WarrantAttachmentsDAO;
import hibernateDaos.WarrantsDAO;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.util.Date;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import managers.send.SendRequestFileMgr;
import managers.warrantModule.WarrantsModuleMgr;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.xml.sax.SAXException;

import customDaos.CustomSentRequestsDAO;

import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.CatalogueRequestsConstants;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.constants.SemaphoreConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;
import ws.SignatureWebServiceGenericImpl;
import ws.SignatureWebServiceGenericImplProxy;
import ws.SignatureResponse;
import exceptions.ParamRequestException;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import exceptions.RdhiSignatureWebServiceException;
import files.FileUtilities;
import files.PathItem;

public class XmlGenerationMgr extends AbstractMgr {
	
	
	/**
	 * Metodo que recibe una peticion con el sentRequestId y genera el XML de dicha peticion
	 * @param req
	 * @return nombre del fichero generado si todo va bien o 'KO' si hay algun fallo
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException 
	 */
	public String generateXml(int sentRequestId,HttpServletRequest req) throws RdhiManagerException, RdhiCopyFileException{

		String response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		FileUtilities fileUtil = new FileUtilities();
		try 
		{
			//Obtenemos toda la informacion necesaria sobre la peticion de Base de Datos 
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);
			sentRequestsDAO.select(null, 0);
			
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(sentRequestsDAO.getDATA_HEADER_ID());
			dataHeadersDAO.select(null,0);
			
			CspsMgr cspsMgr = new CspsMgr();
			String cspId = cspsMgr.getCspAliasfromCspId(dataHeadersDAO.getCSP_ID()); 
		
			CountriesMgr countriesMgr = new CountriesMgr();
			String countryCode = countriesMgr.getCountryCode(dataHeadersDAO.getCOUNTRY_ID());
			
			//Formacion del elemento RDHWarrant
			RDHWarrant rdhWarrant = new RDHWarrant();
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(dataHeadersDAO.getWARRANT_ID());
			warrantsDAO.select(null, 0);
			
			//Se ha cambiado el ID del Warrant Attachment para cogerlo de la tabla de WARRANTS
			WarrantAttachmentsDAO warrantAttachmentsDAO = new WarrantAttachmentsDAO();
			warrantAttachmentsDAO.setWARRANT_ATTACHMENT_ID(warrantsDAO.getWARRANT_ATTACHMENT_ID());
			warrantAttachmentsDAO.select(null, 0);
			
			byte[] warrantAttachmentFileContent = null;
			
			if(warrantAttachmentsDAO.getWARRANT_ATTACHMENT_PATH()!= null && warrantAttachmentsDAO.getWARRANT_ATTACHMENT_PATH().length() != 0)
			{	
				warrantAttachmentFileContent =  fileUtil.getFileContentByPath(warrantAttachmentsDAO.getWARRANT_ATTACHMENT_PATH(), warrantAttachmentsDAO.getWARRANT_FILENAME());
				rdhWarrant.setRdhAttachment(warrantAttachmentFileContent);
			}
						
			if(warrantAttachmentsDAO.getWARRANT_FILENAME() != null && !warrantAttachmentsDAO.getWARRANT_FILENAME().isEmpty()){
				rdhWarrant.setRdhFileName(warrantAttachmentsDAO.getWARRANT_FILENAME());
			}
			
			//La fecha del mandamiento es el WARRANT_DOCUMENT_DATE, la WARRANT_CREATION_DATE almacena el instante en el que se genera el mandamiento y las peticiones, no es el dato que debemos almacenar.
			if(warrantsDAO.getWARRANT_DOCUMENT_DATE() != null && !warrantsDAO.getWARRANT_DOCUMENT_DATE().isEmpty()){
				rdhWarrant.setRdhCreationDate(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			}
			//Generamos rdhWarrantId LEAXX_AA_1234567
			String tokensWarrantId[] = warrantsDAO.getWARRANT_ID_XML().split("_");
			rdhWarrant.setRdhWarrantID(tokensWarrantId[0]+"_"+tokensWarrantId[1]+"_"+StringUtils.leftPad(tokensWarrantId[2],7,"0"));
			//El valor de organizacion lo obtenemos del seleccionado al crear el warrant
			String organizacion = tokensWarrantId[0];

			
			//Formacion del elemento CourtInformation
			CourtInformation courtInformation = new CourtInformation();
			
			/**Hemos modificado la tabla warrants para que sea la que tenga la informaciï¿½n del juzgado en lugar del dataheader*/
			//if(dataHeadersDAO.getCOURT_ID() != 0)
			if(warrantsDAO.getCOURT_ID() != 0)
			{
				CourtsDAO courtsDAO = new CourtsDAO();
				//courtsDAO.setCOURT_ID(dataHeadersDAO.getCOURT_ID());
				courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
				courtsDAO.select(null,0);
				
				CourtTypesDAO courtTypesDAO = new CourtTypesDAO();
				courtTypesDAO.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
				courtTypesDAO.select(null,0);
				
				ProvincesDAO provincesDAO = new ProvincesDAO();
				provincesDAO.setPROVINCE_ID(courtsDAO.getPROVINCE_ID());
				provincesDAO.select(null,0);
				
				TownsDAO townsDAO = new TownsDAO();
				townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
				townsDAO.select(null,0);
				
				courtInformation.setRdhProvince(provincesDAO.getPROVINCE_CODE());
				courtInformation.setRdhCity(townsDAO.getTOWN_CODE_XML());
				courtInformation.setRdhType(courtTypesDAO.getCOURT_TYPE_NAME());
				courtInformation.setRdhNumber(courtsDAO.getCOURT_NUMBER());
				courtInformation.setRdhIdentificador(courtsDAO.getCOURT_CODE());
			}
			
			if(warrantsDAO.getPROCEDURE_TYPE_ID() != 0)
			{
				ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
				procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
				procedureTypesDAO.select(null,0);
				courtInformation.setRdhProcedureType(procedureTypesDAO.getPROCEDURE_TYPE_DESC());
			}
			
			if(warrantsDAO.getPROCEDURE_NUMBER() != null && !warrantsDAO.getPROCEDURE_NUMBER().isEmpty()){
				courtInformation.setRdhProcedureNumber(warrantsDAO.getPROCEDURE_NUMBER());
			}
			
			RequestID requestID = new RequestID();
		
			String other = null;
			
			//Formacion del elemento rdHeaderId
			String rdHeaderId = sentRequestsDAO.getRD_HEADER_ID();
			
			//Formacion del elemento requestID
			requestID.setCountryCode(countryCode);
			requestID.setAuthorisedOrganisationID(organizacion);
			
			if (dataHeadersDAO.getREQUEST_NUMBER() != null && !dataHeadersDAO.getREQUEST_NUMBER().isEmpty())
				requestID.setRequestNumber(dataHeadersDAO.getREQUEST_NUMBER());

			int inputFieldId = sentRequestsDAO.getINPUT_FIELD_ID();
			
			int priorityId = sentRequestsDAO.getPRIORITY_ID();
			PrioritiesDAO prioritiesDAO = new PrioritiesDAO();
			prioritiesDAO.setPRIORITY_ID(priorityId);
			prioritiesDAO.select(null,0);
			
			String deliveryPointHIB = null;
			
			if(sentRequestsDAO.getDELIVERY_POINT_HIB() != null && !sentRequestsDAO.getDELIVERY_POINT_HIB().isEmpty())
				deliveryPointHIB = sentRequestsDAO.getDELIVERY_POINT_HIB();
					
			CatalogueRequestsDAO catalogueRequestsDAO = new CatalogueRequestsDAO();
			catalogueRequestsDAO.setCR_ID(sentRequestsDAO.getCR_ID());
			catalogueRequestsDAO.select(null,0);
			
			//Formacion del elemento nationalRequestParameters
			NationalRequestParameters nationalRequestParameters = new NationalRequestParameters();
			
			//El campo rdServices no va relleno para las peticiones NO ESTRUCTURADAS (9Z01)
			if(catalogueRequestsDAO.getSERVICE_ID() != 0 && catalogueRequestsDAO.getSERVICE_ID() != CatalogueRequestsConstants.SERVICE_ID_NO_ESTRUCTURADAS)
			{
				ServicesDAO servicesDAO = new ServicesDAO();
				servicesDAO.setSERVICE_ID(catalogueRequestsDAO.getSERVICE_ID());
				servicesDAO.select(null,0);	
				
				RDServices rdServices = RDServices.fromValue(servicesDAO.getSERVICE_VALUE());
				
				nationalRequestParameters.setRDServices(rdServices);
			}
						
			if(catalogueRequestsDAO.getDATA_CATEGORY_ID() != 0)
			{
				DataCategoriesDAO dataCategoriesDAO = new DataCategoriesDAO();
				dataCategoriesDAO.setDATA_CATEGORY_ID(catalogueRequestsDAO.getDATA_CATEGORY_ID());
				dataCategoriesDAO.select(null,0);
				
				RDDataCategory rdDataCategory = RDDataCategory.fromValue(dataCategoriesDAO.getDATA_CATEGORY_VALUE());
				
				nationalRequestParameters.setRDDataCategory(rdDataCategory);
			}

			
			if(catalogueRequestsDAO.getREQ_FIELD_TYPE_ID() != 0)
			{
				RequestFieldTypesDAO requestFieldTypesDAO = new RequestFieldTypesDAO();
				requestFieldTypesDAO.setREQ_FIELD_TYPE_ID(catalogueRequestsDAO.getREQ_FIELD_TYPE_ID());
				requestFieldTypesDAO.select(null,0);
				
				RDRequestField rdRequestField = RDRequestField.fromValue(requestFieldTypesDAO.getREQ_FIELD_TYPE_VALUE());
				
				nationalRequestParameters.setRDRequestField(rdRequestField);				
			}
			
			if(catalogueRequestsDAO.getQUERY_TYPE_ID() != 0)
			{
				QueryTypesDAO queryTypesDAO = new QueryTypesDAO();
				queryTypesDAO.setQUERY_TYPE_ID(catalogueRequestsDAO.getQUERY_TYPE_ID());
				queryTypesDAO.select(null,0);
				
				RDQueryType rdQueryType = RDQueryType.fromValue(queryTypesDAO.getQUERY_TYPE_VALUE());
				
				nationalRequestParameters.setRDQueryType(rdQueryType);
			}
			

			if(!sentRequestsDAO.getDELIVERY_POINT_HIA().isEmpty())
			{
				String deliveryPointHIA = sentRequestsDAO.getDELIVERY_POINT_HIA();
				nationalRequestParameters.setDeliveryPointHIA(deliveryPointHIA);
			}
			
			AdditionalAttachment additionalAttachment = new AdditionalAttachment();
			
			//aNadimos el comentario adicional
			if(sentRequestsDAO.getCOMMENTS() != null && !sentRequestsDAO.getCOMMENTS().isEmpty())
			{
				additionalAttachment.setComments(sentRequestsDAO.getCOMMENTS());
				nationalRequestParameters.setAdditionalAttachment(additionalAttachment);
			}
			
			if(sentRequestsDAO.getADDITIONAL_ATTACHMENT_ID() != 0)
			{
				AdditionalAttachmentsDAO additionalAttachmentsDAO = new AdditionalAttachmentsDAO();
				additionalAttachmentsDAO.setADDITIONAL_ATTACHMENT_ID(sentRequestsDAO.getADDITIONAL_ATTACHMENT_ID());
				additionalAttachmentsDAO.select(null, 0);
				
				byte[] additionalAttachmentFileContent = fileUtil.getFileContentByPath(additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_PATH(), additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_FILENAME());
				
				additionalAttachment.setAttachment(additionalAttachmentFileContent);	
				additionalAttachment.setFileName(additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_FILENAME());
				nationalRequestParameters.setAdditionalAttachment(additionalAttachment);
				
			}

			RequestID beforeRequestId = new RequestID();
			if(!sentRequestsDAO.getBEFORE_REQUEST_ID().isEmpty())
			{
				beforeRequestId.setCountryCode(countryCode);
				beforeRequestId.setAuthorisedOrganisationID(organizacion);
				beforeRequestId.setRequestNumber(sentRequestsDAO.getBEFORE_REQUEST_ID());
				nationalRequestParameters.setBeforeRequestID(beforeRequestId);
			}
			
			nationalRequestParameters.setCountryCode(countryCode);
			
			String startDate = sentRequestsDAO.getSTART_DATE();
			String endDate = sentRequestsDAO.getEND_DATE();
		
			//Obtenemos el codigo de la peticion (P.ej, 1A1)
			String catalogueRequestCode = Integer.toString(catalogueRequestsDAO.getSERVICE_ID()) + catalogueRequestsDAO.getSERVICE_BLOCK_ID() + StringUtils.leftPad(Integer.toString(catalogueRequestsDAO.getCATALOGUE_REQUEST_ID()), 2, '0');

			//Creamos el bloque RetainedDataHeader
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			
			String timeStamp = dataHeadersDAO.getTIMESTAMP(); //Nos quedamos con el timeStamp que se guarda en la base de datos
			RetainedDataHeaderMgr retainedDataHeaderMgr = new RetainedDataHeaderMgr();
			retainedDataHeader = retainedDataHeaderMgr.generateRetainedDataHeader(requestID, cspId, timeStamp, rdhWarrant, courtInformation, other);
			
			//Creamos el bloque RetainedDataPayload
			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
			
			RetainedDataPayloadMgr retainedDataPayloadMgr = new RetainedDataPayloadMgr();
			retainedDataPayload = retainedDataPayloadMgr.generateRetainedDataPayloadFromDataBase(catalogueRequestCode, startDate, endDate, inputFieldId, prioritiesDAO.getPRIORITY_CODE_XML(), deliveryPointHIB, nationalRequestParameters);
			
			//Generamos el XML con todos los bloques anteriores
			RetainedDataMessageMgr retainedDataMessageMgr = new RetainedDataMessageMgr();
			RetainedDataMessage rdm = retainedDataMessageMgr.generateRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
			
			response = generateXmlByRetainedDataMessage(rdm);
		} 
		catch (RdhiCopyFileException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (ParamRequestException e) 
		{
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		} 
		catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiNoPropertyFoundException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
			
		return response;
	}
	
	/**
	 * Metodo para generar un XML de un peticiï¿½n de cancel que estï¿½ almacenada en base de datos
	 * @param cancelRequestId
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException 
	 */
	public String generateCancelXml(int cancelRequestId) throws RdhiManagerException, RdhiCopyFileException{
		try
		{
			String response = null;
			
			//Obtenemos toda la informacion necesaria sobre la peticion de Base de Datos 
			CancelRequestsDAO cancelRequestsDAO = new CancelRequestsDAO();
			cancelRequestsDAO.setCANCEL_REQUEST_ID(cancelRequestId);
			cancelRequestsDAO.select(null, 0);
			
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(cancelRequestsDAO.getDATA_HEADER_ID());
			dataHeadersDAO.select(null,0);
			
			CspsMgr cspsMgr = new CspsMgr();
			String cspId = cspsMgr.getCspAliasfromCspId(dataHeadersDAO.getCSP_ID()); 
						
			CountriesMgr countriesMgr = new CountriesMgr();
			String countryCode = countriesMgr.getCountryCode(dataHeadersDAO.getCOUNTRY_ID());
			
			RequestID requestID = new RequestID();
			
			//Formacion del elemento requestID
			String organizacion = "";
			requestID.setCountryCode(countryCode);			
			
			if (dataHeadersDAO.getREQUEST_NUMBER() != null && !dataHeadersDAO.getREQUEST_NUMBER().isEmpty())
			{
				requestID.setRequestNumber(dataHeadersDAO.getREQUEST_NUMBER());
				//Nos quedamos con el LEA del requestNumber
				organizacion = dataHeadersDAO.getREQUEST_NUMBER().split("_")[0];
				requestID.setAuthorisedOrganisationID(organizacion);
			}
			
			//Formacion del elemento rdHeaderId
			String rdHeaderId = cancelRequestsDAO.getRD_HEADER_ID();
				
			//Creamos el bloque RetainedDataHeader
			String timeStamp = dataHeadersDAO.getTIMESTAMP(); //Nos quedamos con el timeStamp que se guarda en la base de datos
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			RetainedDataHeaderMgr retainedDataHeaderMgr = new RetainedDataHeaderMgr();
			retainedDataHeader = retainedDataHeaderMgr.generateRetainedDataHeader(requestID, cspId, timeStamp, null, null, null);
			
			//Creamos el bloque RetainedDataPayload
			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
			RetainedDataPayloadMgr retainedDataPayloadMgr = new RetainedDataPayloadMgr();
			//generar el bloque retainedDataPayload				
			retainedDataPayload = retainedDataPayloadMgr.generateRetainedDataPayloadCancel();
						
			//Generamos el XML con todos los bloques anteriores
			RetainedDataMessageMgr retainedDataMessageMgr = new RetainedDataMessageMgr();
			RetainedDataMessage rdm = retainedDataMessageMgr.generateRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
			response = generateXmlByRetainedDataMessage(rdm);
			return response;
		}
		catch (RdhiCopyFileException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (RdhiNoPropertyFoundException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public String generateGetStatusXml(String getStatusRequestId) throws RdhiManagerException, RdhiCopyFileException {
		try
		{
			String response = null;
			int dataHeaderId = 0;
			
			GetStatusRequestsDAO getStatusRequestsDAO = new GetStatusRequestsDAO();
			getStatusRequestsDAO.setGET_STATUS_REQUEST_ID(Integer.parseInt(getStatusRequestId));
			getStatusRequestsDAO.select(null,0);
			
			dataHeaderId = getStatusRequestsDAO.getDATA_HEADER_ID();
			
			//Obtenemos la cabecera propia de la peticion de GetStatus	
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(dataHeaderId);
			dataHeadersDAO.select(null,0);
			
			String requestNumber = dataHeadersDAO.getREQUEST_NUMBER();
			
			CspsMgr cspsMgr = new CspsMgr();
			String cspId = cspsMgr.getCspAliasfromCspId(dataHeadersDAO.getCSP_ID()); 
								
			CountriesMgr countriesMgr = new CountriesMgr();
			String countryCode = countriesMgr.getCountryCode(dataHeadersDAO.getCOUNTRY_ID());
			
			RequestID requestID = new RequestID();
			
			//Formacion del elemento requestID
			String organizacion = "";
			requestID.setCountryCode(countryCode);
			requestID.setAuthorisedOrganisationID(organizacion);
			
			if (dataHeadersDAO.getREQUEST_NUMBER() != null && !dataHeadersDAO.getREQUEST_NUMBER().isEmpty())
			{
				requestID.setRequestNumber(dataHeadersDAO.getREQUEST_NUMBER());
				//Nos quedamos con el LEA del requestNumber
				organizacion = dataHeadersDAO.getREQUEST_NUMBER().split("_")[0];
				requestID.setAuthorisedOrganisationID(organizacion);
			}
			
			//Formacion del elemento rdHeaderId
			String rdHeaderId = "0.1";
			
			//Creamos el bloque RetainedDataHeader
			String timeStamp = dataHeadersDAO.getTIMESTAMP(); //Nos quedamos con el timeStamp que se guarda en la base de datos
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			RetainedDataHeaderMgr retainedDataHeaderMgr = new RetainedDataHeaderMgr();
			retainedDataHeader = retainedDataHeaderMgr.generateRetainedDataHeader(requestID, cspId, timeStamp, null, null, null);
			
			//Creamos el bloque RetainedDataPayload
			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
			RetainedDataPayloadMgr retainedDataPayloadMgr = new RetainedDataPayloadMgr();
			
			//generar el bloque retainedDataPayload				
			retainedDataPayload = retainedDataPayloadMgr.generateRetainedDataPayloadGetStatus(requestNumber);
						
			//Generamos el XML con todos los bloques anteriores
			RetainedDataMessageMgr retainedDataMessageMgr = new RetainedDataMessageMgr();
			RetainedDataMessage rdm = retainedDataMessageMgr.generateRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
			response = generateXmlByRetainedDataMessage(rdm);
			
			return response;
		}
		catch (RdhiCopyFileException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (RdhiNoPropertyFoundException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que generar un XML de tipo ErrorMessage
	 * @param dh
	 * @param errorMessage
	 * @return
	 * @throws RdhiManagerException
	 */
	public String generateErrorMessageXml(RetainedDataHeader retainedDataHeader, FurtherInformation errorMessage) throws RdhiManagerException {
		try
		{
			String response = null;
			String rdHeaderId = "0.1"; //Queda por definir como se rellena este campo
			
			//Creamos el bloque RetainedDataPayload
			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
			
			//generar el campo ErrorMessage		
			retainedDataPayload.setErrorMessage(errorMessage);
						
			//Generamos el XML con todos los bloques anteriores
			RetainedDataMessageMgr retainedDataMessageMgr = new RetainedDataMessageMgr();
			RetainedDataMessage rdm = retainedDataMessageMgr.generateRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
			response = generateXmlByRetainedDataMessage(rdm);
			
			return response;
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para generar un ResponseAck
	 * @param retainedDataHeader
	 * @param completeResults (ack de resultados completos o no)
	 * @return
	 * @throws RdhiManagerException
	 */
	public String generateResponseAcknowledgementXml(RetainedDataHeader retainedDataHeader, boolean completeResults) throws RdhiCopyFileException, RdhiManagerException {
		try
		{
			String response = null;
			String rdHeaderId = "0.1"; //Queda por definir como se rellena este campo
			
			//Creamos el bloque RetainedDataPayload
			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
			
			//generar el campo ResponseAcknowledgement
			ResponseAcknowledgement responseAck = new ResponseAcknowledgement();
			
			//clase NULL generada por JAXB, debido al type="NULL" DEL Xsd
			NULL nullXml = new NULL();
			
			//En funcion de si los resultados recibidos estan completos o no, seteamos el campo correspondiente del XML
			if(completeResults)
				responseAck.setAcknowledgeCompleteResults(nullXml);
			else
				responseAck.setAcknowledgePartialResults(nullXml);
			
			retainedDataPayload.setResponseAcknowledgement(responseAck);
			
			//La cabecera del responseAck es la misma que la recibida salvo por el Timestamp y la desaparicion de nationalHeaderParameters
			retainedDataHeader.setTimeStamp(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			retainedDataHeader.setNationalHeaderParameters(null);
						
			//Generamos el XML con todos los bloques anteriores
			RetainedDataMessageMgr retainedDataMessageMgr = new RetainedDataMessageMgr();
			RetainedDataMessage rdm = retainedDataMessageMgr.generateRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
			response = generateXmlByRetainedDataMessage(rdm);
			
			return response;
		}
		catch (RdhiCopyFileException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Funcion que nos generarï¿½ el archivo xml a partir del retained data message
	 * 
	 * @param rdm
	 * @return string de la url donde se ha creado el fichero
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private String generateXmlByRetainedDataMessage(RetainedDataMessage rdm) throws RdhiCopyFileException, RdhiManagerException{
		String response = null;
		FileUtilities fUtilities = new FileUtilities();
		SendRequestFileMgr sentReqFileMgr = new SendRequestFileMgr();
//		OmvsMgr omvMgr = new OmvsMgr();
		PathItem pi;
		String fileName="";
		String filePath="";
		String reqNumber = "";
		try{
			/*inicializamos el tipo de ruta a pendiente de envio ya que se generaran ahi al principio.*/
			int cPathType = PathConstants.PT_HIA_ENV_PTE_ENVIO; 
			reqNumber = RetainedDataMessageMgr.getRequestNumberByRetainedDataMessage(rdm);
			/*Inicializamos los campos que necesitaremos en la ruta*/
			pi = new PathItem();
			pi.loadHiAPathItembyReqNum(reqNumber);			

			//Comprobamos si la operadora es el caso especial de ORANGE
			/*if(omvMgr.useFteOmvConf(reqNumber)){
				pi.setCsp(omvMgr.replaceOmvAlias(pi.getCsp()));
			}*/

			/*Si el ReqNum es NULL (no lo encontramos en la BBDD), generamos los datos del PathItem mediante los datos recibidos en 
			 * el archivo XML recibido*/
			if(pi.getReqNum() == null){
				pi.setReqNum(reqNumber);
				pi.setCsp(RetainedDataMessageMgr.getCSPByRetainedDataMessage(rdm));
			}
			
			/*Generamos el nombre del fichero*/
			fileName = RetainedDataMessageMgr.getFileNameByRetainedDataMessage(rdm);
			
			/*generamos la ruta donde guardaremos el fichero*/
			filePath = fUtilities.getPathByPathType(cPathType, pi);
			
			/*Generamos el fichero a traves de jaxb*/
			JaxbMgr jaxbMgr = new JaxbMgr();		
			jaxbMgr.doMarshal(rdm, filePath, fileName);
			
			/*Validamos el fichero generado*/
			validateXml(filePath, fileName);
			
			/*actualizamos los datos en la BD*/
			savePathGeneratedFile(rdm, filePath, fileName);

			/*utilizamos como respuesta la ruta del fichero creado*/
			response = fileName;
			
			/*Movemos el/los ficheros dependiendo de el tipo y las peticiones confirmadas*/
			moveRelatedXmls(rdm, filePath, fileName, pi);
		}	
		catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			//NO CAMBIAR EL TIPO DE EXCEPCION QUE LANZAMOS, SE CAPTURA ESTE TIPO DE EXCEPCION PARA CONTROLAR UN CASO CONCRETO
			//Se controla el error al copiar las peticiones
			//En este caso se muestra un mensaje distinto al usuario y se limpia el formulario
			response = Constants.RDHI_COPY_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		finally{
			if (Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(response))
			{
				sentReqFileMgr.onFailRollBack(reqNumber, filePath, fileName, rdm);		
			}
		}
		return response;
		
	}
	
	/**
	 * Funcion que firmarï¿½ un xml
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws RdhiManagerException 
	 * @throws RdhiSignatureWebServiceException 
	 */
	public void signXml(String filePath, String fileName) throws RdhiDigitalSignException, RdhiManagerException, RdhiSignatureWebServiceException{
        
		//Leemos los bytes del fichero, sera enviado este byte array a travï¿½s del WebService.
		
        byte[] inputFileBytes;
		try {
			infoLog("-- FIRMA. Generando Firma XAdES XL...");
			debugLog("Enviando a firmar el fichero " + fileName);
			
			inputFileBytes = Files.readAllBytes(new File(filePath + fileName).toPath());
		} catch (IOException e) {
			errorLog("Error al leer el fichero a firmar, " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		try {
			//Llamada al WebService de firma que se haya especificado con la property URL_WEB_SERVICE_SIGN en el Configuration.properties del proyecto DwmsConfig
			SignatureWebServiceGenericImpl trusted = new SignatureWebServiceGenericImplProxy(Utiles.readConfigWithException(Constants.URL_WEB_SERVICE_SIGN, "DwmsConfig"));
			SignatureResponse res = trusted.sign(inputFileBytes, Utiles.readConfigWithException(Constants.SIGNATURE_TYPE_ON_GENERATION, "DwmsConfig"));
			
			if(res != null && !res.isResult()) {
				throw new RdhiSignatureWebServiceException("Error en el proceso de firma: " + res.getErrorMessage());
			}
			else if(res == null || (res.getErrorMessage() != null && Constants.NOT_SUPPORTED_SIGNATURE_TYPE.equals(res.getErrorMessage()))) {
				throw new RdhiSignatureWebServiceException(Constants.NOT_SUPPORTED_SIGNATURE_TYPE);
			} 
			//Sobreescribimos el fichero para guardar la respuesta del WebService ( ese mismo fichero pero firmado)
			File signedFile = new File(filePath + fileName);
			FileUtils.writeByteArrayToFile(signedFile, res.getBase64Signature());
		}catch(Exception e) {
			errorLog("Error en el proceso de firma para el fichero " + fileName + "." + e.getMessage(), e);
			throw new RdhiSignatureWebServiceException(e.getMessage());
		}
		
        //digitalSignature.generateXAdESXLsignature(xmlToSignPath);
		debugLog("Firma completada para el fichero fichero " + fileName);
        infoLog("-- FIRMA. OK - Firma XAdES XL generada correctamente.");
	}
	
	/**
	 * Funcion que validarï¿½ un xml
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws SAXException
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiManagerException 
	 */
	public void validateXml(String filePath, String fileName) throws SAXException, RdhiException, IOException, RdhiManagerException {
		String fullPath = filePath.concat(fileName);
		SemaphoreAdmin sa = null;
		FileInputStream fis=null;
		try {
			infoLog("-- VALIDACIÓN. Validando el fichero XML: "+fullPath);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
			
			infoLog("-- VALIDACIÓN. Tomando validador");

			RdhiJAXBContextSingleton.getSingletonValidatorInstance();

			Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;
			
			infoLog("-- VALIDACIÓN. Validador preparado");

			//Usamos FileInputStream para los paths con caracteres con eNe
			
			fis = new FileInputStream(fullPath);
			
			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);

			
			infoLog("-- VALIDACIÓN. OK - El fichero XML "+fullPath+" es válido.");
		} catch (SAXException e) {
			throw e;
		} catch (RdhiException e) {
			throw e;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}finally{
			try {				
				if (fis != null)
					fis.close();
			} catch (IOException ex) {
				errorLog(ex.getMessage(), ex);
				throw new RdhiManagerException(ex.getMessage());
			}
			if(sa != null){
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
			}		
		}
	}
	
	/**
	 * Funcion que nos guardara las rutas donde los ficheros se generaron temporalemente
	 * 
	 * @param rdm
	 * @param filePath
	 * @param fileName
	 * @throws RdhiManagerException
	 */
	private void savePathGeneratedFile(RetainedDataMessage rdm, String filePath, String fileName) throws RdhiManagerException{
		if(RetainedDataMessageMgr.isRequestMsg(rdm)){ 
			SentRequestsMgr.updateSendRequesPathByRequestNumber(RetainedDataMessageMgr.getRequestNumberByRetainedDataMessage(rdm), filePath, fileName);
		}
	}
	
	
	/**
	 * Funcion que realizarï¿½ los movimientos de ficheros a las carpetas correspondientes
	 * 1- Para los requestMsg se enviaran si se han completado las peticiones del mandamiento
	 * 2- Para las demas peticiones se copiara unicamente el archivo directamente
	 * @param rdm
	 * @param filePath
	 * @param fileName
	 * @param pi
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private void moveRelatedXmls(RetainedDataMessage rdm, String filePath, String fileName,PathItem pi) throws RdhiCopyFileException, RdhiManagerException, Exception{
		
		SendRequestFileMgr sentReFileMgr = new SendRequestFileMgr();
		
		if(RetainedDataMessageMgr.isRequestMsg(rdm)){ 
			
				//Obtenemos el warrantId y el requestNumber
				String warrantId = RetainedDataMessageMgr.getWarrantIdByRetainedDataMessage(rdm);	
				String requestNumber = RetainedDataMessageMgr.getRequestNumberByRetainedDataMessage(rdm);	
				
				//Obtenemos los datos del mandamiento a partir de su WARRANT_ID_XML
				WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
				WarrantsBean warrantBean = warrantsModuleMgr.getWarrantDataFromWarrantIdXml(warrantId);
				
				//Procedemos a publicar el mandamiento en la cola de firma si todas las peticiones están en Confirmado	

				sentReFileMgr.publishRelatedRequests(warrantId, warrantBean.getWARRANT_PK_ID(), requestNumber);
		
		}else if(RetainedDataMessageMgr.isCancelMsg(rdm)
				|| RetainedDataMessageMgr.isStatusMsg(rdm)
				|| RetainedDataMessageMgr.isRspAckMsg(rdm)
				|| RetainedDataMessageMgr.isErrMsg(rdm)){
					
				// Firmamos el fichero
				signXml(filePath, fileName);
				
				//Validamos el fichero firmado
				validateXml(filePath, fileName);
				
				//Enviamos el fichero
				moveRelatedXmlsDefaultMsg(rdm, filePath, fileName, pi);
		}
	}
	

	/* METODO SIN MODIFICAR COMENTADO */
	
//	/**
//	 * Funcion que realizarï¿½ los movimientos de ficheros a las carpetas correspondientes
//	 * 1- Para los requestMsg se enviaran si se han completado las peticiones del mandamiento
//	 * 2- Para las demas peticiones se copiara unicamente el archivo directamente
//	 * @param rdm
//	 * @param filePath
//	 * @param fileName
//	 * @param pi
//	 * @throws RdhiCopyFileException
//	 * @throws RdhiManagerException
//	 */
//	private void moveRelatedXmls(RetainedDataMessage rdm, String filePath, String fileName,PathItem pi) throws RdhiCopyFileException, RdhiManagerException{
//		
//		SendRequestFileMgr sentReFileMgr = new SendRequestFileMgr();
//		if(RetainedDataMessageMgr.isRequestMsg(rdm)){ 
//			String warrantId = RetainedDataMessageMgr.getWarrantIdByRetainedDataMessage(rdm);	
//		//sentReFileMgr.moveRelatedRequestMsg(warrantId, RetainedDataMessageMgr.getRequestNumberByRetainedDataMessage(rdm));
//			sentReFileMgr.moveRequestFiles(warrantId);
//			
//		}else if(RetainedDataMessageMgr.isCancelMsg(rdm)
//				|| RetainedDataMessageMgr.isStatusMsg(rdm)
//				|| RetainedDataMessageMgr.isRspAckMsg(rdm)
//				|| RetainedDataMessageMgr.isErrMsg(rdm)){
//			
//			moveRelatedXmlsDefaultMsg(rdm, filePath, fileName, pi);
//		}
//	}
	
	/**
	 * Funcion que movera los ficheros existentes en un path a la operadora 
	 * y creara una copia de seguridad en la carpeta enviados
	 * @param rdm
	 * @param filePath
	 * @param pi
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	public void moveRelatedXmlsRequestMsg(String warrantIdXml) throws RdhiCopyFileException, RdhiManagerException{
		
		Vector<File> vfFiles;
		SendRequestFileMgr sentReFileMgr = new SendRequestFileMgr();
		SentRequestsMgr requestsMgr = new SentRequestsMgr();			
		WarrantsMgr warrantMgr = new WarrantsMgr();
		//Copiar solo si es la ultima peticion del mandamiento 
		infoLog("-- Comprobando si es la ultima peticion del mandamiento");		
		if(warrantMgr.isLastWarrantPetition(warrantIdXml)){
			try {				
				
				/*Cogemos todos los ficheros que contenga la carpeta*/
				vfFiles = requestsMgr.getSentRequestFilesNamesByWarrantIdXml(warrantIdXml);
				
				/*Para cada fichero*/
				for (File fFile : vfFiles)
				{
					sentReFileMgr.moveRequestMsgFile(fFile);
				}
				
			} catch (RdhiDAOException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (RdhiException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (IOException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (RdhiManagerException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			}catch (Exception e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			}
		}else{
			infoLog("-- No es la ultima peticion del mandamiento");	
		}
	}
	

	
	/**
	 * Funcion para mover el error mesage 
	 * @param rdm
	 * @param filePath
	 * @param fileName
	 * @param pi
	 * @throws RdhiCopyFileException 
	 */
	private void moveRelatedXmlsDefaultMsg(RetainedDataMessage rdm, String filePath, String fileName, PathItem pi) throws RdhiCopyFileException{
		infoLog("-- Copiando XML desde pte de resultado");
		FileUtilities fu = new FileUtilities();
		Vector<File> vfFiles = new Vector<File>();
		
		int cPathType_default;
		int cPathType;
		/*String lea = RetainedDataMessageMgr.getLEAByRetainedDataMessage(rdm);
		CustomLeasDAO leasDAO = new CustomLeasDAO();*/
		LeasMgr leaMgr = new LeasMgr();
		OmvsMgr omvMgr = new OmvsMgr();
		
		try {
			/*Se cambia la forma de obtener los datos del lea, tal como se explica en el ticket -->	0002838*/
			/*Obtenemos los path del lea correspondiente*/
			/*String queryLeas = leasDAO.getSelectFromAlias(lea);
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);*/
			LeasBean leasBean = leaMgr.getLeaByRequestInfo(pi.getReqNum());
			
			if (leasBean != null){
				cPathType_default = leasBean.getLEA_HIA_ID_PATH_DEFAULT();
			}
			else{
				cPathType_default = Integer.valueOf(Utiles.readConfig("hia_env_default"));
			}
			
			//Comprobamos
			/*En caso de que la peticiï¿½n no sea de trafico y ademï¿½s no sea pdf, sustituiremos el csp de pathItems para modificar la ruta en la que serï¿½ dejado el fichero.*/
			if(omvMgr.checkCatalogReqIsTraficoByReqNumber(RetainedDataMessageMgr.getRequestNumberByRetainedDataMessage(rdm)) 
					&& !FilenameUtils.getExtension(fileName).equalsIgnoreCase(OmvConstants.PDF_NO_DOT)){
				pi.setCsp(omvMgr.replaceOmvAlias(pi.getCsp()));
			}
			
			/*Enviamos a las operadoras los archivos*/
			vfFiles.add(new File(filePath.concat(fileName)));
			fu.copyFilesToPathByPathType(cPathType_default, vfFiles, pi);
			
			infoLog("-- Enviada a la operadora");
			
			/*Dejamos un Backup que contenga tambien los adjuntos*/
			cPathType = PathConstants.PT_HIA_ENV_ENVIADOS;
			fu.moveFilesToPathByPathType(cPathType, vfFiles, pi);
			infoLog("-- Backup realizado");
			
			infoLog("La copia de la peticion ha terminado correctamente");
		} catch (RdhiDAOException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (RdhiException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (IOException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (RdhiManagerException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (NumberFormatException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (URISyntaxException e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		} catch (Exception e) {
			errorLog("-- Error al copiar la peticion "+fileName,new RdhiManagerException("Error al copiar la peticion "+fileName));
			throw new RdhiCopyFileException("Error al copiar la peticion "+fileName);
		}
		
	}
	
}