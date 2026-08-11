package managers.xml;

import es.dars.sigma.lecrim.factories.LecInputFieldFactory;
import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.RdhiManagerException;
import generatedClasses.AdditionalAttachment;
import generatedClasses.CancelMessage;
import generatedClasses.CourtInformation;
import generatedClasses.GetStatusMessage;
import generatedClasses.NationalHeaderParameters;
import generatedClasses.NationalRequestParameters;
import generatedClasses.ObjectFactory;
import generatedClasses.RDDataCategory;
import generatedClasses.RDHWarrant;
import generatedClasses.RDQueryType;
import generatedClasses.RDRequestField;
import generatedClasses.RDServices;
import generatedClasses.RequestConstraints;
import generatedClasses.RequestID;
import generatedClasses.RequestMessage;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class XmlClassMappingMgr extends AbstractMgr {

	
	/**
	 * Método para mapear los datos correspondientes en el objeto RDHWarrant para la generacion del XML
	 * @param warrantAttFileContent
	 * @param fileName
	 * @param warrantDate
	 * @param warrantIdXml
	 * @return
	 * @throws Exception
	 */
	public RDHWarrant mapRDHWarrantParams(byte[] warrantAttFileContent, String fileName, String warrantDate, String warrantIdXml) throws Exception{
		try{
			RDHWarrant xmlWarrant = new RDHWarrant();

			/*Si existe nombre del fichero, lo añadimos junto con su contenido a la clase para generar el XML*/
			if(fileName != null && !fileName.isEmpty()){
				xmlWarrant.setRdhAttachment(warrantAttFileContent);
				xmlWarrant.setRdhFileName(fileName);
			}

			if(warrantDate != null && !warrantDate.isEmpty()){
				xmlWarrant.setRdhCreationDate(warrantDate);
			}
			xmlWarrant.setRdhWarrantID(warrantIdXml);

			return xmlWarrant;
		}catch(Exception e){
			//TODO añadir el correcto control de excepciones.
			throw e;
		}		
	}



	/**
	 * Método para mapear los datos correspondientes en el objeto CourtInformation para la generacion del XML
	 * @param courtCode
	 * @param CourtNumber
	 * @param courtType -> court_type_name
	 * @param provinceCode
	 * @param townCode -> town_code_xml
	 * @param procedureType -> proc_type_desc
	 * @param procedureNumber
	 * @return
	 * @throws Exception
	 */
	public CourtInformation mapCourtInformationParams(String courtCode,String courtNumber, String courtType, String provinceCode, String townCode, String procedureType, String procedureNumber ) throws Exception{
		
		CourtInformation courtInformation = new CourtInformation();
		try{
			/*Si tenemos los datos del juzgado, los mapeamos en la clase para la generación del XML*/
			if(courtCode != null && !courtCode.isEmpty()){
				courtInformation.setRdhIdentificador(courtCode);
				courtInformation.setRdhNumber(courtNumber);
				courtInformation.setRdhProvince(provinceCode);
				courtInformation.setRdhCity(townCode);
				courtInformation.setRdhType(courtType);
			}

			if(procedureType != null && !procedureType.isEmpty()){
				courtInformation.setRdhProcedureType(procedureType);
			}
			if(procedureNumber != null && !procedureNumber.isEmpty()){
				courtInformation.setRdhProcedureNumber(procedureNumber);
			}
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto CourtInformation para la generación del XML" + e.getMessage());
			//TODO añadir el correcto control de excepciones.			
			throw e;
		}
		return courtInformation;
	}

	
	/**
	 * Método para mapear los datos correspondientes en el objeto RequestID para la generacion del XML
	 * @param countryCode
	 * @param LeaOrg -> LEA_ALIAS (LEAXX)
	 * @param requestNumber
	 * @return
	 * @throws Exception
	 */
	public RequestID mapRequestIDParams(String countryCode, String leaOrg, String requestNumber) throws Exception {
		
		RequestID requestID = new RequestID();
		try{			
			if(countryCode != null && !countryCode.isEmpty()){
			requestID.setCountryCode(countryCode);
			}
			requestID.setAuthorisedOrganisationID(leaOrg);
			requestID.setRequestNumber(requestNumber);
			
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RequestID para la generación del XML" + e.getMessage());
			//TODO añadir el correcto control de excepciones.			
			throw e;
		}
		return requestID;
	}
	
	
	/**
	 *  Método para mapear los datos correspondientes en el objeto AdditionalAttachment para la generacion del XML
	 * @param comments
	 * @param fileName
	 * @param additionalAttFileContent
	 * @return
	 * @throws Exception
	 */
	public AdditionalAttachment mapAdditionalAttParams(String comments, String fileName, byte[] additionalAttFileContent) throws Exception{
		
		AdditionalAttachment additionalAttachment = new AdditionalAttachment();
		try {		
			if(comments != null && !comments.isEmpty()){
				additionalAttachment.setComments(comments);
			}			
			
			if(fileName != null && !fileName.isEmpty()){
				additionalAttachment.setAttachment(additionalAttFileContent);
				additionalAttachment.setFileName(fileName);
			}		
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto AdditionalAttachment para la generación del XML" +e.getMessage());
			//TODO añadir el correcto control de excepciones.			
			throw new Exception();
		}
		
		return additionalAttachment;
	}
	
	
	/**
	 * Método para mapear los datos correspondientes en el objeto NationalRequestParameters para la generacion del XML
	 * @param serviceValue
	 * @param dataCategoryValue
	 * @param reqFieldType
	 * @param queryTypeValue
	 * @param deliveryPointHIA
	 * @param countryCode
	 * @param additionalAttachment
	 * @param beforeRequestId
	 * @return
	 * @throws Exception
	 */
	public NationalRequestParameters mapNationalRequestParams(String serviceValue, String dataCategoryValue, String reqFieldType, String queryTypeValue, String deliveryPointHIA, String countryCode, AdditionalAttachment additionalAttachment, RequestID beforeRequestId)throws Exception{
		
		try{			
			NationalRequestParameters nationalRequestParameters = new NationalRequestParameters();		

			RDServices rdServices = RDServices.fromValue(serviceValue);
			nationalRequestParameters.setRDServices(rdServices);

			if(dataCategoryValue != null && !dataCategoryValue.isEmpty()){
				RDDataCategory rdDataCategory = RDDataCategory.fromValue(dataCategoryValue);
				nationalRequestParameters.setRDDataCategory(rdDataCategory);
			}

			if(reqFieldType != null && !reqFieldType.isEmpty()){
				RDRequestField rdRequestField = RDRequestField.fromValue(reqFieldType);
				nationalRequestParameters.setRDRequestField(rdRequestField);
			}

			if(queryTypeValue != null && !queryTypeValue.isEmpty()){
				RDQueryType rdQueryType = RDQueryType.fromValue(queryTypeValue);
				nationalRequestParameters.setRDQueryType(rdQueryType);
			}

			if(deliveryPointHIA != null && !deliveryPointHIA.isEmpty()){
				nationalRequestParameters.setDeliveryPointHIA(deliveryPointHIA);
			}

			nationalRequestParameters.setCountryCode(countryCode);
			
			/*Se comprueba si el adjunto tiene al comentarios o fichero, será necesario añadirlo al objeto nationalRequestParameters*/
			if(additionalAttachment.getComments()!= null && !additionalAttachment.getComments().isEmpty()
					|| (additionalAttachment.getFileName()!= null && !additionalAttachment.getFileName().isEmpty())){
				nationalRequestParameters.setAdditionalAttachment(additionalAttachment);
			}
			
			if(beforeRequestId.getRequestNumber()!=null && !beforeRequestId.getRequestNumber().isEmpty()){
				nationalRequestParameters.setBeforeRequestID(beforeRequestId);
			}
			
			return nationalRequestParameters;
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto NationalRequestParameters para la generacion del XML: " + e.getMessage());
			//TODO añadir el correcto control de excepciones.			
			throw e;
		}
	}
	
	/**
	 * Método para mapear los datos correspondientes en el objeto RetainedDataHeader para la generacion del XML 
	 * @param requestId
	 * @param cspId
	 * @param timeStamp
	 * @param rdhWarrant
	 * @param courtInformation
	 * @param otherInfo
	 * @return
	 * @throws Exception
	 */
	public RetainedDataHeader mapRetainedDataHeader(RequestID requestId, String cspAlias, String timeStamp, RDHWarrant rdhWarrant, CourtInformation courtInformation, String otherInfo) throws Exception{
		
		RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
		
		try 
		{
			retainedDataHeader.setRequestID(requestId);
			retainedDataHeader.setCSPID(cspAlias);
			
			/*Fecha con el formato requerido en el XSD*/
			retainedDataHeader.setTimeStamp(timeStamp);
			
			NationalHeaderParameters nationalHeaderParameters = new NationalHeaderParameters();			
			if(rdhWarrant != null){
				nationalHeaderParameters.setRDHWarrant(rdhWarrant);
			}			
			if(courtInformation != null){
				nationalHeaderParameters.setCourtInformation(courtInformation);
			}			
			if(nationalHeaderParameters.getCourtInformation() != null || nationalHeaderParameters.getRDHWarrant() != null){
				retainedDataHeader.setNationalHeaderParameters(nationalHeaderParameters);
			}				
			if(otherInfo != null && !otherInfo.isEmpty()){
				retainedDataHeader.setAny(otherInfo);
			}
		
		}
		catch (Exception e)
		{
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RetainedDataHeader para la generación del fichero XML: "+e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		
		return retainedDataHeader;
	}
	
	
	/**
	 * Método para generar el requestConstraint correspondiente en función de la petición del catalogo.
	 * @param startDate
	 * @param endDate
	 * @param lecCatalogCode
	 * @param inFieldId
	 * @return
	 * @throws Throwable 
	 */
	//public RequestConstraints getRequestConstraint(String startDate, String endDate, String lecCatalogCode, int inFieldId) throws Exception{
	public RequestConstraints getRequestConstraint(String startDate, String endDate, int lecCatalogId, int inFieldId) throws Exception{
		
		RequestConstraints requestParameters = new RequestConstraints();
		try{
			LecInputFieldFactory lecInputFieldFactory = new LecInputFieldFactory();
			RequestConstraintsInterface reqIface = lecInputFieldFactory.getImpl(lecCatalogId);
			
			requestParameters = reqIface.mapRequestConstraint(startDate, endDate, inFieldId);
			
		}catch(Exception e){
			infoErrorLog("Error para generar el requestConstraint correspondiente en función de la petición del catálogo: " + e.getMessage());
			throw e;
		}
		return requestParameters;
	}
	
	
	/*********************************************/
	/**
	 *  Método para mapear los datos correspondientes en el objeto RetainedDataPayload para la generacion del XML 
	 * @param requestPriority
	 * @param deliveryPointHIB
	 * @param nationalRequestParameters
	 * @param requestParameters
	 * @return
	 * @throws Exception
	 */
	public RetainedDataPayload mapRetainedDataPayLoad(String requestPriority, String deliveryPointHIB,NationalRequestParameters nationalRequestParameters,RequestConstraints requestParameters) throws Exception{
		
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		RequestMessage requestMessage = new RequestMessage();
		try{			
			//BLOQUE REQUEST_MESSAGE
			byte[] requestPriorityXML = Utiles.mapStringtoHexBinary(requestPriority);
			requestMessage.setRequestPriority(requestPriorityXML);
			
			if(deliveryPointHIB != null && !deliveryPointHIB.isEmpty()){
				requestMessage.setDeliveryPointHIB(deliveryPointHIB);
			}	
			
			requestMessage.setNationalRequestParameters(nationalRequestParameters);			
			
			requestMessage.setRequestParameters(requestParameters);
			
			retainedDataPayload.setRequestMessage(requestMessage);

		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RetainedDataPayload para la generación del XML: "+e.getMessage());
			throw e;
		}
		
		return retainedDataPayload;
	}
	
	
	/**
	 * 
	 * @param cancelRequest
	 * @return
	 * @throws Exception
	 */
	public RetainedDataPayload mapRetainedDataPayLoadCancel() throws Exception{
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		CancelMessage cancelMessage = new CancelMessage();
		try{			
			retainedDataPayload.setCancelMessage(cancelMessage);
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RetainedDataPayload para la generación del XML de cancel: "+e.getMessage());
			throw e;
		}
		
		return retainedDataPayload;
	}
	
	
	/**
	 * 
	 * @return
	 * @throws Exception
	 */
	public RetainedDataPayload mapRetainedDataPayLoadGetStatus() throws Exception{
		RetainedDataPayload retainedDataPayload = new RetainedDataPayload();
		GetStatusMessage getStatusMessage = new GetStatusMessage();
		try{
			retainedDataPayload.setGetStatusMessage(getStatusMessage);
		}catch(Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RetainedDataPayload para la generación del estado del XML: "+e.getMessage());
			throw e;
		}
		
		return retainedDataPayload;
	}
	
	/*********************************************/
	
	
	/**
	 * Método para mapear los datos correspondientes en el objeto RetainedDataMessage para la generacion del XML
	 * @param rdHeaderId
	 * @param retainedDataHeader
	 * @param retainedDataPayload
	 * @return
	 * @throws Exception
	 */
	public RetainedDataMessage mapRetainedDataMessage(String rdHeaderId, RetainedDataHeader retainedDataHeader, RetainedDataPayload retainedDataPayload) throws Exception{		

		ObjectFactory factory = new ObjectFactory();
		RetainedDataMessage retainedDataMessage = factory.createRetainedDataMessage();
		
		try 
		{
			//BLOQUE 1: RD_HEADER_ID
			retainedDataMessage.setRdHeaderId(rdHeaderId);
			
			//BLOQUE 2: RETAINED_DATA_HEADER
			//Añadimos el contenido del bloque retainedDataHeader
			retainedDataMessage.setRetainedDataHeader(retainedDataHeader);
			
			//BLOQUE 3: RETAINED_DATA_PAYLOAD
			//Añadimos el contenido del bloque retainedDataPayload
			retainedDataMessage.setRetainedDataPayload(retainedDataPayload);		
				
		}catch (Exception e){
			infoErrorLog("Error al mapear los datos correspondientes en el objeto RetainedDataMessage para la generación del XML: "+e.getMessage());
			throw e;
		}
		
		return retainedDataMessage;	
	}
	
	

	
	
	/***************************************** TODO ************************************************/
	/**
	 * Metodo que genera el bloque requestMessage del XML a partir de una peticion insertada en base de datos
	 * @param catalogueRequestCode
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @param requestPriority
	 * @param deliveryPointHIB
	 * @param nationalRequestParameters
	 * @return
	 * @throws RdhiManagerException
	 */
//	public RequestMessage generateRequestMessageFromDataBase(String catalogueRequestCode, String startDate, String endDate, int inputFieldId, String requestPriority, 
//			String deliveryPointHIB, NationalRequestParameters nationalRequestParameters) throws RdhiManagerException {
//		
//		
//		RequestMessage requestMessage = new RequestMessage();
//		RequestConstraints requestParameters = new RequestConstraints();
//		Class<?> c;
//		
//		try
//		{
//			
//			//BLOQUE REQUEST_MESSAGE
//			byte[] requestPriorityXML = Utiles.mapStringtoHexBinary(requestPriority);
//			requestMessage.setRequestPriority(requestPriorityXML);
//			
//			if(deliveryPointHIB != null && !deliveryPointHIB.isEmpty())
//				requestMessage.setDeliveryPointHIB(deliveryPointHIB);
//			
//			requestMessage.setNationalRequestParameters(nationalRequestParameters);
//			
//			//BLOQUE REQUEST CONSTRAINTS
//			//Para cada peticion llamamos al manager correspondiente que genere las RequestConstraints que correspondan
//			
//			//String managerToUse = Constants.PACKAGE_REQUEST_CONSTRAINTS+"RequestConstraints"+catalogueRequestCode+"Mgr";
//			String managerToUse = Constants.PACKAGE_REQUEST_CONSTRAINTS+"LecConstraints"+catalogueRequestCode+"Mgr";
//			//String methodToUse = "generateRequestConstraints"+catalogueRequestCode;
//			//TODO definir los metodos a utilizar
//			String methodToUse = "generateRequestConstraints"+catalogueRequestCode;
//			
//			c = Class.forName(managerToUse);
//			Constructor<?> cons = c.getConstructor();
//			Object object = cons.newInstance();
//			Method method = object.getClass().getMethod(methodToUse, String.class, String.class, int.class);
//			
//			 Object value = method.invoke(object, startDate, endDate, inputFieldId);
//			 
//			requestParameters = (RequestConstraints) value;
//			
//			requestMessage.setRequestParameters(requestParameters);
//		
//		}
//		catch (ClassNotFoundException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException("La petici&oacute;n "+catalogueRequestCode+" no est&aacute; implementada en el m&oacute;dulo de env&iacute;o" , e);
//		} 
//		catch (IllegalArgumentException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (IllegalAccessException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (InvocationTargetException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (SecurityException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (NoSuchMethodException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (InstantiationException e) 
//		{
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return requestMessage;
//	}
//	
	
}
