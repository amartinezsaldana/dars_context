package managers.xml;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Date;

import org.apache.commons.io.FileUtils;

import es.dars.lecrim.managers.LecHistoricalMgr;
import es.dars.lecrim.managers.LecRequestMgr;
import es.dars.sigma.lecrim.managers.LecrimValidationMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import exceptions.RdhiSignatureWebServiceException;
import files.PathItem;
import generatedClasses.AdditionalAttachment;
import generatedClasses.CourtInformation;
import generatedClasses.FurtherInformation;
import generatedClasses.NULL;
import generatedClasses.NationalRequestParameters;
import generatedClasses.RDHWarrant;
import generatedClasses.RequestConstraints;
import generatedClasses.RequestID;
import generatedClasses.ResponseAcknowledgement;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import hibernateDaos.CountriesDAO;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.DataCategoriesDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.PrioritiesDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.QueryTypesDAO;
import hibernateDaos.RequestFieldTypesDAO;
import hibernateDaos.ServicesDAO;
import hibernateDaos.TownsDAO;
import hibernateLecBeans.Lc022OficioAttachmentBean;
import hibernateLecDaos.Lc002OficiosDAO;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.Lc009CatalogueDAO;
import hibernateLecDaos.Lc022OficioAttachmentDAO;
import hibernateLecDaos.custom.CustomLc022OficioAttachmentDAO;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;
import ws.SignatureResponse;
import ws.SignatureWebServiceGenericImpl;
import ws.SignatureWebServiceGenericImplProxy;

public class LecXmlGenerationMgr extends AbstractMgr {
	
	private static LecHistoricalMgr lecHistMgr = new LecHistoricalMgr();
	
	/**
	 * Método para generar un XML de LECRIM a partir de los datos de la petición existentes en la BBDD
	 * @param lecId
	 * @return
	 * @throws Exception 
	 */
	public String generateXmlFromDB(long lecId) throws Exception{
		String fileName;
		try{
			infoLog("Generamos el XML de LECRIM a partir de los datos de la petición existentes en BBDD");
			RetainedDataMessage retainedDataMsg = new RetainedDataMessage();		
			
			retainedDataMsg = mapJaxBDataFromDB(lecId);
			//String fileName = requestNumber+"_"+dateToMiliSec+"_"+"rqmsg"+".xml";
			//TODO modificar para crear una funcion que te devuelva el nombre del fichero
			String dateToSec = Utiles.formatDateToSecLec(new Date());
			fileName = retainedDataMsg.getRetainedDataHeader().getRequestID().getRequestNumber()+"_"+dateToSec+"_"+"rqmsg"+".xml";
			//String filePath = "D:/pruebasLec/lecGeneration/";
			String filePath = Utiles.readConfig("xml_generate_file_path");
			
			filePath = generateXmlOnPath(retainedDataMsg, fileName, filePath);
			//lecHistMgr.insertLecReqHistorical(lecId, actionDate, additionalInfo, user, actionId);
			infoLog("Generación realizada con éxito");
			return fileName;
			
			
		}catch(Exception e){
			infoErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			//throw new RdhiManagerException(e.getMessage());
			throw e;
		}
	}
	
	
	/*************************************************************/
	
	
	/**
	 * Funcion que se encargará de mapear los datos en los objetos correspondientes para la generación del XML de LECRIM
	 * @return
	 * @throws Exception 
	 */
	public RetainedDataMessage mapJaxBDataFromDB(long lecId) throws Exception{
		
		XmlClassMappingMgr xmlMapMgr = new XmlClassMappingMgr();
		RetainedDataMessage retainedDataMsg = new RetainedDataMessage();
		
		try{		
			
			/****************************/
			/** Obtenemos los datos de la BBDD **/
			infoLog("Obtenemos los datos de la BBDD");
			
			
			/*--Datos de la petición--*/
			infoLog("-- Obtenemos los datos de la petición");
			Lc003RequestsDAO lecReqDao = new Lc003RequestsDAO();
			lecReqDao.setLC003_ID(lecId);
			lecReqDao = (Lc003RequestsDAO) lecReqDao.SelectData(lecReqDao);
			
			PrioritiesDAO priorityDao = new PrioritiesDAO();
			priorityDao.setPRIORITY_ID((int) lecReqDao.getLC003_PRIORITY_ID());
			priorityDao.select(null, 0);
			
			Lc009CatalogueDAO lecCatalogDao = new Lc009CatalogueDAO();
			lecCatalogDao.setLC009_ID(lecReqDao.getLC003_LC009_ID());
			lecCatalogDao = (Lc009CatalogueDAO) lecCatalogDao.SelectData(lecCatalogDao);
			
			/*Datos del catalogo*/
			infoLog("-- Obtenemos los datos del catálogo");
			ServicesDAO serviceDao = new ServicesDAO();
			int serviceId = (int) lecCatalogDao.getLC009_SERVICE_ID();
			serviceDao.setSERVICE_ID(serviceId);
			serviceDao.select(null, 0);
			
			DataCategoriesDAO dataCatDao = new DataCategoriesDAO();
			int dataCatId = (int) lecCatalogDao.getLC009_DATA_CATEGORY_ID();
			dataCatDao.setDATA_CATEGORY_ID(dataCatId);
			dataCatDao.select(null, 0);
			
			QueryTypesDAO qTypeDao = new QueryTypesDAO();
			int qTypeId = (int) lecCatalogDao.getLC009_QUERY_TYPE_ID();
			qTypeDao.setQUERY_TYPE_ID(qTypeId);
			qTypeDao.select(null, 0);
			
			RequestFieldTypesDAO reqTypeDao = new RequestFieldTypesDAO();
			int reqFTypeId = (int) lecCatalogDao.getLC009_REQ_FIELD_TYPE_ID();
			reqTypeDao.setREQ_FIELD_TYPE_ID(reqFTypeId);
			reqTypeDao.select(null, 0);
			
			/*--DATOS DEL OFICIO --*/
			infoLog("-- Obtenemos los datos del oficio");
			Lc002OficiosDAO lecOficio = new Lc002OficiosDAO();
			lecOficio.setLC002_ID(lecReqDao.getLC003_LC002_ID());
			lecOficio = (Lc002OficiosDAO) lecOficio.SelectData(lecOficio);
			
			
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID((int) lecOficio.getLC002_CSP_ID());
			cspDao.select(null, 0);
			
			CustomLc022OficioAttachmentDAO customOfiAttDao = new CustomLc022OficioAttachmentDAO();
			String query = customOfiAttDao.getSelectOficioAttachmentByOficioId();
			customOfiAttDao.setHashMapValue("P_OFICIO_ID", lecOficio.getLC002_ID());		
			Lc022OficioAttachmentBean ofiAttBean  = (Lc022OficioAttachmentBean)customOfiAttDao.selectObjectWithHash(query, new Lc022OficioAttachmentBean());
			
			String oficioFileName = ofiAttBean.getLC022_ATT_FILENAME();
			String oficioFilePath = ofiAttBean.getLC022_ATT_FILEPATH();
			
			ProcedureTypesDAO procTypeDao = new ProcedureTypesDAO();
			int procTypeId = (int) lecOficio.getLC002_PROC_TYPE_PK_ID();
			procTypeDao.setPROCEDURE_TYPE_ID(procTypeId);
			procTypeDao.select(null, 0);
			
			LeasDAO leaDao = new LeasDAO();
			int leaId = (int) lecOficio.getLC002_LEA_ID();
			leaDao.setLEA_ID(leaId);
			leaDao.select(null, 0);
			
			/*DATOS DEL JUZGADO*/
			infoLog("-- Obtenemos los datos del juzgado");
			infoLog("Id del juzgado obtenido del mandamiento "+ lecOficio.getLC002_COURT_ID());
			CourtsDAO courtDao = new CourtsDAO();
			int courtId = (int) lecOficio.getLC002_COURT_ID();
			courtDao.setCOURT_ID(courtId);
			courtDao.select(null, 0);
			
			CourtTypesDAO courtTypeDao = new CourtTypesDAO();
			courtTypeDao.setCOURT_TYPE_ID(courtDao.getCOURT_TYPE_ID());
			courtTypeDao.select(null, 0);
			
			ProvincesDAO provinceDao = new ProvincesDAO();
			provinceDao.setPROVINCE_ID(courtDao.getPROVINCE_ID());
			provinceDao.select(null, 0);
			
			CountriesDAO countryDao = new CountriesDAO();
			countryDao.setCOUNTRY_ID(provinceDao.getCOUNTRY_ID());
			countryDao.select(null, 0);
			
			TownsDAO townDao = new TownsDAO();
			townDao.setTOWN_ID(courtDao.getTOWN_ID());
			townDao.select(null, 0);
			
			/****************************/
			//generateXmlByRetainedDataMessage(retainedDataMsg);
			//String requestNumber = leaOrg+"_"+cspAlias+"_"+"L"+catalogReqCode+"_"+reqNumberSeq+"_"+year;
			//String beforeNumber = leaOrg+"_"+cspAlias+"_"+catalogReqCode+"_"+beforeNumberSeq+"_"+year;
			//Ejemplo  <rdhWarrantID> -> GCAI1_18_0000181
			//String warrantIdXml = leaOrg+"_"+year+"_"+"0000001";
			/**Formateo de las fechas necesarias al formato del XML**/
			String oficioDocDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecOficio.getLC002_DOCUMENT_DATE());
			String lecStartDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecReqDao.getLC003_START_DATE()); 
			String lecEndDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecReqDao.getLC003_END_DATE());
			String xmlDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());
			/**********/
			
			/******OTROS*****/
			String deliveryPointHIA = null;
			String deliveryPointHIB = null;
			String otherInfo = null;
			/***********/
			/*TODO cambiar para mapear los datos correspondientes*/
			//xmlMapMgr.mapAdditionalAttParams(comments, fileName, additionalAttFileContent);
			AdditionalAttachment additionalattach = new AdditionalAttachment();
			/*---*/
			byte[] warrantAttFileContent = readFileByInputStream(new FileInputStream(oficioFilePath+oficioFileName));
			RequestID request = xmlMapMgr.mapRequestIDParams(countryDao.getCOUNTRY_CODE(), leaDao.getLEA_ALIAS(), lecReqDao.getLC003_LEC_NUMBER());
			RDHWarrant rdhWarr = xmlMapMgr.mapRDHWarrantParams(warrantAttFileContent, oficioFileName, oficioDocDate, lecOficio.getLC002_OFICIO_XML_ID());
			//rdhWarr = xmlMapMgr.mapRDHWarrantParams(null, null, todayDate, warrantIdXml);
			//CourtInformation courtInf = xmlMapMgr.mapCourtInformationParams(courtDao.getCOURT_CODE(), courtDao.getCOURT_NUMBER(), courtTypeDao.getCOURT_TYPE_CODE()/*courtTypeDao.getCOURT_TYPE_NAME()*/, provinceDao.getPROVINCE_CODE(), townDao.getTOWN_CODE_XML(), procTypeDao.getPROCEDURE_TYPE_DESC(), lecOficio.getLC002_PROC_NUMBER());
			CourtInformation courtInf = xmlMapMgr.mapCourtInformationParams(courtDao.getCOURT_CODE(), courtDao.getCOURT_NUMBER(), courtTypeDao.getCOURT_TYPE_NAME(), provinceDao.getPROVINCE_CODE(), townDao.getTOWN_CODE_XML(), procTypeDao.getPROCEDURE_TYPE_DESC(), lecOficio.getLC002_PROC_NUMBER());
			//Mapeamos los daots correspondientes del before RequestId		
			//RequestID beforeRequestId = xmlMapMgr.mapRequestIDParams(countryCode, leaOrg, beforeNumber);
			RequestID beforeRequestId = new RequestID();
			
			NationalRequestParameters nationalReqParams = xmlMapMgr.mapNationalRequestParams(serviceDao.getSERVICE_VALUE(), dataCatDao.getDATA_CATEGORY_VALUE(), reqTypeDao.getREQ_FIELD_TYPE_VALUE(), qTypeDao.getQUERY_TYPE_VALUE(), deliveryPointHIA, countryDao.getCOUNTRY_CODE(), additionalattach, beforeRequestId);

			//FIXME cambiar el ejemplo por un caso real			
			//TODO cambiar el metodo que se utiliza
			//String catalogueRequestCode = "L"+ Integer.toString(lecCatalogDao.getSERVICE_ID()) + lecCatalogDao.getSERVICE_BLOCK_ID() + StringUtils.leftPad(Integer.toString(lecCatalogDao.getCATALOGUE_REQUEST_ID()), 2, '0');
			//RequestConstraints reqConstraint =  xmlMapMgr.getRequestConstraint(lecStartDate, lecEndDate, lecCatalogDao.getLC009_CATALOGUE_CODE(), (int) lecReqDao.getLC003_ID());			
			RequestConstraints reqConstraint =  xmlMapMgr.getRequestConstraint(lecStartDate, lecEndDate, (int) lecCatalogDao.getLC009_ID(), (int) lecReqDao.getLC003_ID());
			
			/*RequestID , String, String , RDHWarrant , CourtInformation , String */
			RetainedDataHeader retDataHead = xmlMapMgr.mapRetainedDataHeader(request, cspDao.getCSP_ALIAS(), xmlDate, rdhWarr, courtInf, otherInfo);
			/**********************************************/			
			RetainedDataPayload retPayload = xmlMapMgr.mapRetainedDataPayLoad(priorityDao.getPRIORITY_CODE_XML(), deliveryPointHIB, nationalReqParams, reqConstraint);
			/**********************************************/
			retainedDataMsg = xmlMapMgr.mapRetainedDataMessage("0.1", retDataHead, retPayload);	

			return retainedDataMsg;
			
		}catch(Exception e){
			infoErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+" : "+e.getMessage());
			//throw new RdhiManagerException(e.getMessage());
			throw e;
		}		
	}
	
	

/**
 * Método para generar el XML a partir del retainedDataMsg en la ruta correspondiente
 * @param retainedDataMsg
 * @param fileName
 * @param filePath
 * @throws Exception
 */
public String generateXmlOnPath(RetainedDataMessage retainedDataMsg, String fileName, String filePath)throws Exception{
	
	String fullPath="";
	try{
		LecJaxbMgr jaxbMgr = new LecJaxbMgr();
		LecrimValidationMgr lecValidatorMgr = new LecrimValidationMgr();
		jaxbMgr.doMarshal(retainedDataMsg, filePath, fileName);
		
		/*validamos el fichero*/
		infoLog("Validamos el fichero");
		lecValidatorMgr.validateXml(filePath, fileName);
		
		fullPath = filePath+fileName;
		infoLog("Fichero generado con éxito en la ruta " + fullPath);
	}
	catch(Exception e){
		infoErrorLog("Error en la generación del fichero XML " + fileName + " : " + e.getMessage());
		throw e;
	}
	return fullPath;
}
	


/*GENERACION DE CANCEL MSG*/
public String generateCancelXml(RetainedDataHeader retainedDataHeader, RetainedDataPayload retainedDataPayload, String fileName, String filePath) throws Exception{
	
	XmlClassMappingMgr xmlMappingMgr = new XmlClassMappingMgr();
	String response = null;
	String rdHeaderId = "0.1";
	
	try
	{
		//Generamos el XML con todos los bloques anteriores
		RetainedDataMessage retainedData = xmlMappingMgr.mapRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
		response = generateXmlOnPath(retainedData, fileName, filePath);
		return response;
	}
	catch (RdhiCopyFileException e)
	{
		infoErrorLog(e.getMessage());
		throw new RdhiCopyFileException(e.getMessage());
	}
	catch (RdhiNoPropertyFoundException e) 
	{
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiManagerException(e.getMessage());
		throw e;
	} 
	catch (Exception e) 
	{
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiManagerException(e.getMessage());
		throw e;
	}
}



/*Generacion de ACKS*/
/**
 * Metodo para generar un ResponseAck
 * @param retainedDataHeader
 * @param completeResults (ack de resultados completos o no)
 * @return
 * @throws Exception 
 */
public String generateResponseAcknowledgementXml(RetainedDataHeader retainedDataHeader, boolean completeResults, String filePath, String fileName) throws Exception {
	
	String response = null;
	String rdHeaderId = "0.1"; //Queda por definir como se rellena este campo
	XmlClassMappingMgr xmlMappingMgr = new XmlClassMappingMgr();
	try
	{	
		//Creamos el bloque RetainedDataPayload
		//RetainedDataPayload retainedDataPayload =  xmlMappingMgr.mapRetainedDataPayLoad(requestPriority, deliveryPointHIB, nationalRequestParameters, requestParameters)
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		
		//generar el campo ResponseAcknowledgement
		ResponseAcknowledgement responseAck = new ResponseAcknowledgement();
		
		//clase NULL generada por JAXB, debido al type="NULL" DEL Xsd
		NULL nullXml = new NULL();
		
		//En funcion de si los resultados recibidos estan completos o no, seteamos el campo correspondiente del XML
		if(completeResults){
			responseAck.setAcknowledgeCompleteResults(nullXml);
		}else{
			responseAck.setAcknowledgePartialResults(nullXml);
		}
		retainedDataPayload.setResponseAcknowledgement(responseAck);
		
		//La cabecera del responseAck es la misma que la recibida salvo por el Timestamp y la desaparicion de nationalHeaderParameters
		retainedDataHeader.setTimeStamp(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
		retainedDataHeader.setNationalHeaderParameters(null);
					
		//Generamos el XML con todos los bloques anteriores
		
		RetainedDataMessage retainedData = xmlMappingMgr.mapRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
		response = generateXmlOnPath(retainedData, fileName, filePath);
		
		return response;
	}
	catch (RdhiCopyFileException e){
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiCopyFileException(e.getMessage());
		throw(e);
	}
	catch (Exception e) 
	{
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiManagerException(e.getMessage());
		throw(e);
	}
}





/**
 * Método para generar un ack
 * @param retainedDataHeader
 * @param completeResults
 * @return
 * @throws Exception
 */
public String generateResponseAcknowledgementXml(RetainedDataHeader retainedDataHeader, boolean completeResults) throws Exception {
	LecRequestMgr lecRqMgr = new LecRequestMgr();
	String response = null;
	
	try
	{	
		
//		PathItem pi = new PathItem();
//		pi.loadHiAPathItembyReqNum(retainedDataHeader.getRequestID().getRequestNumber());	
		//TODO cargar la ruta de la BBDD
		//String filePath = FileUtilities.getPathByPathType(PathConstants.PT_LEC_ENV_PTE_ENVIO, pi);
		
		//String filePath = Utiles.readConfig("xml_generate_ack_path");;
		
		String filePath = lecRqMgr.getFilePathByLecNumber(retainedDataHeader.getRequestID().getRequestNumber());
		String fileName = retainedDataHeader.getRequestID().getRequestNumber()+"_"+retainedDataHeader.getTimeStamp().substring(0,14)+XmlFileConstants.RDHI_SUFFIX_RESPONSE_ACKNOWLEDGEMENT_FILE;
		//String fileName = LecIntegrationMgr.getFileNameByRetainedDataMessage(retainedDataHeader);
		response = generateResponseAcknowledgementXml(retainedDataHeader, completeResults, filePath, fileName);
		
		return response;
	}
	catch (RdhiCopyFileException e){
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiCopyFileException(e.getMessage());
		throw e;
	}
	catch (Exception e) 
	{
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiManagerException(e.getMessage());
		throw e;
	}
}









/**Generacion de un errorMsg*/
/**
 * Metodo que generar un XML de tipo ErrorMessage
 * @param dh
 * @param errorMessage
 * @return
 * @throws Exception 
 */
public String generateErrorMessageXml(RetainedDataHeader retainedDataHeader, FurtherInformation errorMessage, String fileName, String filePath) throws Exception {
	
	String response = null;
	String rdHeaderId = "0.1"; //Valor por defecto, pendiente de definición
	XmlClassMappingMgr xmlMappingMgr = new XmlClassMappingMgr();
	
	try
	{
		//Creamos el bloque RetainedDataPayload
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
		
		//generar el campo ErrorMessage		
		retainedDataPayload.setErrorMessage(errorMessage);
					
		//Generamos el XML con todos los bloques anteriores
		RetainedDataMessage retainedData = xmlMappingMgr.mapRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
		fileName = LecIntegrationMgr.getFileNameByRetainedDataMsg(retainedData);
		response = generateXmlOnPath(retainedData, fileName, filePath);
		
		return response;
	}
	catch (Exception e) 
	{
		infoErrorLog("Excepción "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
		//throw new RdhiManagerException(e.getMessage());
		throw(e);
	}
}





/***********************************************************************/

//public String generateErrorMessageXml(RetainedDataHeader retainedDataHeader, FurtherInformation errorMessage, String fileName, String filePath) throws RdhiManagerException {
//	
//	String response = null;
//	String rdHeaderId = "0.1"; //Queda por definir como se rellena este campo
//	XmlClassMappingMgr xmlMappingMgr = new XmlClassMappingMgr();
//	
//	try
//	{
//		//Creamos el bloque RetainedDataPayload
//		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();			
//		
//		//generar el campo ErrorMessage		
//		retainedDataPayload.setErrorMessage(errorMessage);
//					
//		//Generamos el XML con todos los bloques anteriores
//		RetainedDataMessage retainedData = xmlMappingMgr.mapRetainedDataMessage(rdHeaderId, retainedDataHeader, retainedDataPayload);
//		response = generateXmlOnPath(retainedData, fileName, filePath);
//		
//		return response;
//	}
//	catch (Exception e) 
//	{
//		errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//		throw new RdhiManagerException(e.getMessage());
//	}
//}
/*********************************/






/*FIRMA SIMULADA DE DARS*/
/**
 * Funcion que firmará un xml
 * 
 * @param filePath
 * @param fileName
 * @throws RdhiDigitalSignException
 * @throws RdhiManagerException 
 * @throws RdhiSignatureWebServiceException 
 */
public void signXml(String filePath, String fileName) throws RdhiDigitalSignException, RdhiManagerException, RdhiSignatureWebServiceException{
	
	infoLog("FIRMA. Generando Firma XAdES XL");
    
	//Leemos los bytes del fichero, sera enviado este byte array a través del WebService.
    byte[] inputFileBytes;
	try {
		inputFileBytes = Files.readAllBytes(new File(filePath + fileName).toPath());
	} catch (IOException e) {
		infoErrorLog("Error al leer el fichero a firmar, " + e.getMessage());
		throw new RdhiManagerException(e.getMessage());
	}
	
	try {
		//Llamada al WebService de firma que se haya especificado con la property URL_WEB_SERVICE_SIGN en el Configuration.properties del proyecto DwmsConfig
		//SignatureWebServiceGenericImpl trusted = new SignatureWebServiceGenericImplProxy(Utiles.readConfigWithException(Constants.URL_WEB_SERVICE_SIGN, "DwmsConfig"));
		//SignatureResponse res = trusted.sign(inputFileBytes, Utiles.readConfigWithException(Constants.SIGNATURE_TYPE_ON_GENERATION, "DwmsConfig"));		
		SignatureWebServiceGenericImpl trusted = new SignatureWebServiceGenericImplProxy("http://localhost:8080/SignatureWebServiceDars/services/SignatureWebServiceDarsImpl");
		SignatureResponse res = trusted.sign(inputFileBytes, "XAdES-XL");
		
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
		infoErrorLog("Error en el proceso de firma para el fichero " + fileName + " . " + e.getMessage());
		throw new RdhiSignatureWebServiceException(e.getMessage());
	}
	
    //digitalSignature.generateXAdESXLsignature(xmlToSignPath);
    infoLog("FIRMA. OK - Firma XAdES XL generada correctamente.");
}
	
	
	/********************************************************************/


/**
 * Método para recuperar el RetainedDataMessage a partir del fichero XML recibido mediante unmarshall
 * @param fileName
 * @param filePath
 * @return
 * @throws Exception
 */
public RetainedDataMessage getRetainedDataMessageFromFile(String filePath, String fileName)throws Exception{

	LecJaxbMgr jaxbMgr = new LecJaxbMgr();
	try{
		String fullPath = filePath.concat(fileName);
		RetainedDataMessage responseMsg = jaxbMgr.doUnmarshal(fullPath);
		return responseMsg;
		
	}catch(Exception e){
		infoErrorLog("Error recuperado el RetaiedDataMessage del fichero recibido "+ filePath + " : "+e.getMessage());
		infoLog("Error recuperado el RetaiedDataMessage del fichero recibido: " + filePath);
		throw e;
	}
}



/**
 * 
 * @param stream
 * @return
 */
public static byte[] readFileByInputStream(InputStream stream) 
{
	byte[] buffer = new byte[8192];
	ByteArrayOutputStream baos = new ByteArrayOutputStream();

	int bytesRead;
	try {
		while ((bytesRead = stream.read(buffer)) != -1)
		{
			baos.write(buffer, 0, bytesRead);
		}
	} catch (IOException e) {
		Utiles.log.infoErrorLog("Error en Utiles lecRequestGen al usar la función readFile: "+ e.getMessage());
	}
	return baos.toByteArray();
}
//////////////////////////////////////////

}