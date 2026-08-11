package manager.CustomFileGenerationCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import managers.hi1.CourtDataMgr;
import managers.hi1.Hi1CspsMgr;
import managers.hi1.RequestLIMessageMgr;
import managers.hi1.WarrantDataObjectMgr;

import org.xml.sax.SAXException;

import utilities.ADUtiles;
import utilities.GAITAHi1JAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.constants.SemaphoreConstants;
import utilities.manager.AbstractMgr;
import utilities.semaphores.SemaphoreAdmin;
import GAITA_managers.Hi1GaitaMgr;
import GAITA_managers.Hi1JaxbMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import generatedAPIClasses.CourtData;
import generatedAPIClasses.IntegrationDataMessage;
import generatedAPIClasses.ObjectFactory;
import generatedAPIClasses.RequestLIMessage;
import generatedAPIClasses.WarrantData;
import generatedHi1_GAITA_Classes.Request;
import generatedHi1_GAITA_Classes.TargetKey;
import hibernateDaos.CspsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeaDepartmentMappingDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.WarrantsDAO;

public class Hi1CustomCasesXmlGenerationMgr extends AbstractMgr {

	/**
	 * Sobreescribiremos el csps de la petición por el csps recibido como parametro para los casos especiales.
	 * @param hi1RequestPkId
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String generateNewRequest(int hi1RequestPkId, int cspId) throws RdhiManagerException {

		String response =  Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
		FileOutputStream fos = null;
		try
		{
			// Clase para crear XML de REQUEST
			ObjectFactory factory = new ObjectFactory();
			//Definimos la clase Integration Data Message
			IntegrationDataMessage integrationDataMsg = factory.createIntegrationDataMessage();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestsDAO.select(null, 0);

			integrationDataMsg.setRequestID(hi1RequestsDAO.getREQUEST_ID());	

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantsDAO.select(null,0);

			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);

			String leaName = leasDao.getLEA_ALIAS();			
			integrationDataMsg.setLeaID(leaName);

			Hi1CspsMgr hi1CspsMgr = new Hi1CspsMgr();
			String cspAlias = hi1CspsMgr.getCspAliasfromCspId(cspId);
			integrationDataMsg.setCspID(cspAlias);

			/* TODO FIXME referencia del ticket 0003062
			 * Será necesario revisar que esto funcione correctamente*/
			String codGrupo = ADUtiles.getCodGrupo(hi1RequestsDAO.getCOD_GRUPO());

			integrationDataMsg.setRequestGroup(codGrupo);

			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(warrantsDAO.getDILIG_PREV_ID());
			diligenciasPreviasDAO.select(null,0);
			integrationDataMsg.setRequestCase(diligenciasPreviasDAO.getDILIG_PREV_NAME());

			BigInteger bigInt = BigInteger.valueOf(hi1RequestsDAO.getSOURCE_SYSTEM_ID());
			integrationDataMsg.setMessageSource(bigInt);

			GregorianCalendar c = new GregorianCalendar();
			c.setTime(new Date());
			XMLGregorianCalendar msgCreationDate = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);	
			integrationDataMsg.setMessageCreationDate(msgCreationDate);

			integrationDataMsg.setSystemUsers(Utiles.blobToString(hi1RequestsDAO.getSYSTEM_USERS()));

			WarrantDataObjectMgr warrantDataMgr = new WarrantDataObjectMgr();
			WarrantData warrantData = warrantDataMgr.getWarrantData(hi1RequestsDAO.getWARRANT_ID());			
			integrationDataMsg.setWarrantData(warrantData);

			CourtDataMgr courtDataMgr = new CourtDataMgr();
			CourtData courtData = courtDataMgr.getCourtData(hi1RequestsDAO.getWARRANT_ID());
			integrationDataMsg.setCourtData(courtData);

			RequestLIMessageMgr requestLIMsgMgr = new RequestLIMessageMgr();
			RequestLIMessage requestLIMsg = requestLIMsgMgr.getRequestLIMessage(hi1RequestsDAO.getHI1_FILE_TYPE_ID(), hi1RequestsDAO.getPRIORITY_ID(), hi1RequestsDAO.getCREATION_DATE(),
					hi1RequestsDAO.getSTART_DATE(), hi1RequestsDAO.getEND_DATE(), hi1RequestsDAO.getINTERCEPTION_MODE_ID(), hi1RequestsDAO.getINPUT_FIELD_ID(), hi1RequestsDAO.getNETWORK_ID(),
					hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(), hi1RequestsDAO.getFINAL_LIID(), hi1RequestsDAO.getCSP_MESSAGE());
			integrationDataMsg.setRequestLIMessage(requestLIMsg);

			response = getCustomXmlByIntegrationDataMsg(integrationDataMsg, hi1RequestsDAO.getFINAL_LIID(), hi1RequestsDAO.getLEA_ID(), hi1RequestPkId, cspId);

		}
		catch (Exception e) 
		{
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			if(fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					errorLog(e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}
		return response;

	}
	
	/***********************/
	/**
	 * Método con el que se genera el XML a partir del elemento IntegrationDataMsg
	 * @param intDataMsg
	 * @param liid
	 * @return
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private String getCustomXmlByIntegrationDataMsg(IntegrationDataMessage intDataMsg, String liid, int leaId, int hi1RequestPkId, int cspId) throws RdhiCopyFileException, RdhiManagerException{

		String response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
		Hi1CustomCasesSendFileMgr hi1SendFileMgr = new Hi1CustomCasesSendFileMgr();
		String fileName="";
		String filePath="";

		try {
			/*inicializamos el tipo de ruta a pendiente de envio ya que se generaran ahi al principio.*/
			int cPathType = PathConstants.PT_HI1_ENV_PTE_ENVIO;

			/*Inicializamos los campos que necesitaremos en la ruta*/
			/*Generamos el nombre del fichero*/
			fileName = getCustomFileNameByCspsAndLiid(liid, cspId);
			/*generamos la ruta donde guardaremos el fichero*/
			filePath = hi1SendFileMgr.getFilePathByReqIdPathType(intDataMsg.getRequestID() ,cPathType);
			
			/**COMPROBAMOS SI LA CONFIGURACION PARA LA GENERACION DEL XML ES DE LA API DE INTEGRACION O TIPO GAITA */
			//String config = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
			
			//if(Boolean.valueOf(config)){
				/*TODO FIXME pendiente de implementar a futuro cuando se decida si habra casos especiales fuera del modo GAITA*/
				/*Generamos el fichero a traves de jaxb*/
//				WmsJaxbMgr wmsJaxbMgr = new WmsJaxbMgr();
//				wmsJaxbMgr.doMarshal(intDataMsg, filePath, fileName);
//				/*firmamos el fichero*/
//				//signXml(filePath, fileName);
//				/*validamos el fichero*/
//				validateXml(filePath, fileName);
			//}else{

				Request request = getGaitaCustomRequestData(hi1RequestPkId, intDataMsg, cspId);
				Hi1JaxbMgr hi1JaxbMgr = new Hi1JaxbMgr();
				hi1JaxbMgr.doMarshal(request, filePath, fileName);
				/*firmamos el fichero*/
				//signXml(filePath, fileName);
				customValidateXmlGaita(filePath, fileName);
			//}
			/*utilizamos como respuesta la ruta del fichero creado*/
			response= fileName;
		}
		catch (SAXException e) {
			errorLog("Error en la validación del XML. "+e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		//		catch (RdhiDigitalSignException e) {
		//			errorLog("Error en la generación de la firma del XML. "+e.getMessage(), e);
		//			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
		//			throw new RdhiManagerException(e.getMessage());
		//		}
		catch (IOException e) {
			errorLog("Error en la validación del XML. "+e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		return response;
	}
	
	
//	/**
//	 * Funcion que validará un xml
//	 * 
//	 * @param filePath
//	 * @param fileName
//	 * @throws RdhiDigitalSignException
//	 * @throws SAXException
//	 * @throws IOException
//	 * @throws RdhiException
//	 * @throws RdhiManagerException 
//	 */
//	private void customValidateXml(String filePath, String fileName) throws SAXException, RdhiException, IOException, RdhiManagerException {
//
//		String fullPath = filePath.concat(fileName);
//		SemaphoreAdmin sa = null;
//		FileInputStream fis=null;
//
//		try {
//			infoLog("-- VALIDACIÓN. Validando el fichero XML: "+fullPath);
//
//			sa = SemaphoreAdmin.getInstance();
//			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);
//
//			infoLog("-- VALIDACIÓN. Tomando validador");
//
//			WmsJAXBContextSingleton.getSingletonValidatorInstance();
//
//			Validator jaxbValidator = WmsJAXBContextSingleton.jaxbValidator;
//
//			infoLog("-- VALIDACIÓN. Validador preparado");
//
//			//Usamos FileInputStream para los paths con caracteres con eNe
//
//			fis = new FileInputStream(fullPath);
//
//			StreamSource streamSource = new StreamSource(fis);
//			jaxbValidator.validate(streamSource);
//
//
//			infoLog("-- VALIDACIÓN. OK - El fichero XML "+fullPath+" es válido.");
//
//		} catch (SAXException e) {
//			throw e;
//		} catch (RdhiException e) {
//			throw e;
//		} catch (FileNotFoundException e) {
//			throw e;
//		} catch (IOException e) {
//			throw e;
//		}finally{
//			try {				
//				if (fis != null)
//					fis.close();
//			} catch (IOException ex) {
//				errorLog(ex.getMessage(), ex);
//				throw new RdhiManagerException(ex.getMessage());
//			}
//			if(sa != null){
//				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);
//			}		
//		}
//	}
	
	
	/**********************************************/
	/**Metodos para la generacion del XML de GAITA*/
	/**********************************************/
	
	/**
	 * Método para mapear los datos en el objeto Request, clase generada a partir del .xsd de GAITA
	 * @param hi1RequestPkId
	 * @param intDataMsg
	 * @return
	 * @throws RdhiManagerException
	 */
	public Request getGaitaCustomRequestData(int hi1RequestPkId, IntegrationDataMessage intDataMsg, int cspID) throws RdhiManagerException {

		// Clase para crear XML de REQUEST del proyecto de GAITA
		generatedHi1_GAITA_Classes.ObjectFactory factory = new generatedHi1_GAITA_Classes.ObjectFactory();

		Request request = factory.createRequest();
		try
		{
			Hi1GaitaMgr gaitaMgr = new Hi1GaitaMgr();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			hi1RequestsDAO.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1RequestsDAO.select(null, 0);

			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1RequestsDAO.getWARRANT_ID());
			warrantsDAO.select(null,0);		

			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1RequestsDAO.getLEA_ID());
			leasDao.select(null, 0);
			String leaName = leasDao.getLEA_ALIAS();

			Hi1CspsMgr	cspMgr = new Hi1CspsMgr();
			/*Recuperamos el CSP recibido como parametro, para modificar los datos para los casos especiales.*/
			String cspName = cspMgr.getCspNamefromCspId(cspID);
			//String warrantCspAlias = cspMgr.getCspAliasfromCspId(cspID);
			
			int diligPrevId = warrantsDAO.getDILIG_PREV_ID();
			DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
			diligenciasPreviasDAO.setDILIG_PREV_ID(diligPrevId);
			diligenciasPreviasDAO.select(null,0);
			String year = Integer.toString(diligenciasPreviasDAO.getYEAR());
			//Formaremos una cadena de diligencias previas diferente para el XML de GAITA
			//dsName que usaremos para recuperar los datos necesarios de las diferentes OUs
			//String dsName = hi1RequestsDAO.getCOD_GRUPO();
			String dsName = diligenciasPreviasDAO.getCOD_GRUPO();
			
			//Se modifica para que siempre sea 1 en XML de GAITA - Por los requerimientos del ticket: 0003084
//			if (!"".equals(warrantsDAO.getORIGINAL_WARRANT_DATE())){
//				request.setOriginalWarrantExist(1);
//			} else {
//				request.setOriginalWarrantExist(0);
//			}
			request.setOriginalWarrantExist(1);

			request.setRequestMode(hi1RequestsDAO.getHI1_FILE_TYPE_ID());
			request.setIsUrgent(hi1RequestsDAO.getPRIORITY_ID());

			String leaMcName = leaName+"_"+cspName;
			request.setLEAMcName(leaMcName);

			XMLGregorianCalendar hi1StartDate = Utiles.getXMLGregorianCalendarFormat(hi1RequestsDAO.getSTART_DATE());
			request.setStartTime(hi1StartDate);
			XMLGregorianCalendar hi1EndDate = Utiles.getXMLGregorianCalendarFormat(hi1RequestsDAO.getEND_DATE());
			request.setEndTime(hi1EndDate);
			/**TICKET 0003176*/
			//XMLGregorianCalendar warrantCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_CREATION_DATE());
			XMLGregorianCalendar warrantDocnDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			request.setWarrantCreationDate(warrantDocnDate);
			//Creation DATE
			XMLGregorianCalendar hi1CreationDate = Utiles.getXMLGregorianCalendarFormat(hi1RequestsDAO.getCREATION_DATE());

			BigInteger bigIntModeId = BigInteger.valueOf(hi1RequestsDAO.getINTERCEPTION_MODE_ID());

			request.setInterceptionMode(bigIntModeId);
			
			//Request Case = Unidad + Especialidad
			String especialidad = ADUtiles.getEspecialidad(dsName);
			String unidad = ADUtiles.getUnidad(dsName);
			//0003123: [GAITA] Cambio generacion XML
			String grupo = ADUtiles.getGrupo(dsName);
			String hi1Case = unidad+"_"+especialidad + "_" + grupo;
			String hi1DiligenciaPreviaStr = gaitaMgr.generarDiligenciaPreviaXMLGaita(warrantsDAO, hi1Case);
		
			request.setRequestCase(hi1Case);
			/**EN LUGAR DE USAR LAS DILIGENCIAS PREVIAS QUE GENERAMOS Y ALMACENAMOS EN BBDD, será necesario modificar la cadena
			 * para la generación de los XML de hi1 VERINT*/
			request.setRequestSubCase(hi1DiligenciaPreviaStr);

			request.setCreatedBy(hi1RequestsDAO.getUSER_NAME());
			String listaUsuarios = Utiles.blobToString(hi1RequestsDAO.getSYSTEM_USERS());
			request.setUsuariosSistema(listaUsuarios);

			//Editar caso ETI
			Request.CasoETI casoEti = new Request.CasoETI();
			//El caso ETI lvl 1 será Unidad + Especialidad
			casoEti.setCasoNivel1(hi1Case);
			//0003159: [GAITA] Modificar el valor de caso_nivel_2 y Procedure Year
			String procedureNumber = warrantsDAO.getPROCEDURE_NUMBER();
			String procedureNumberYear = procedureNumber.substring(procedureNumber.length()-4, procedureNumber.length());
			
			casoEti.setCasoNivel2(procedureNumberYear);
			//casoEti.setCasoNivel2(year);
			/**EN LUGAR DE USAR LAS DILIGENCIAS PREVIAS QUE GENERAMOS Y ALMACENAMOS EN BBDD, será necesario modificar la cadena
			 * para la generación de los XML de hi1 de BAE*/
			casoEti.setCasoNivel3(gaitaMgr.getCasoLvl3(warrantsDAO));
			request.setCasoETI(casoEti);

			//Añadimos el comentario de la operadora
			request.setCSPName(cspName);
			request.setCSPMessage(hi1RequestsDAO.getCSP_MESSAGE());

			//Se cargara el valor INFORMACION o ASUNTOS INTERNOS en funcion de la OU del usuario.
			LeaDepartmentMappingDAO leaDepartmentDao = new LeaDepartmentMappingDAO();
			leaDepartmentDao.setLEA_DEPARTMENT_ID(leasDao.getLEA_DEPARTMENT_ID());
			leaDepartmentDao.select(null, 0);
			request.setLEAGroupName(leaDepartmentDao.getGAITA_LEA_GROUP_NAME());

			/**Seteamos el adjunto del mandamiento a partir del integrationDataMessage*/
			Request.WarrantAttachments warrantAttachments = new Request.WarrantAttachments();
			Request.WarrantAttachments.WarrantAttachment warrantAttachmentData = new Request.WarrantAttachments.WarrantAttachment();			
			warrantAttachmentData.setWarrantAttachmentName(intDataMsg.getWarrantData().getWarrantAttachmentFileName());
			warrantAttachmentData.setFileContent(intDataMsg.getWarrantData().getWarrantAttachment());
			//IsWarrant Siempre será 1
			warrantAttachmentData.setIsWarrant(1);
			warrantAttachments.getWarrantAttachment().add(warrantAttachmentData);
			request.setWarrantAttachments(warrantAttachments);
			
			//Utilizamos el CSP_ID de la petición original
			String cspAlias = cspMgr.getCspAliasfromCspId(hi1RequestsDAO.getCSP_ID());
//			String GAITA_REQUEST_NUMBER = getSpecialCaseGaitaReqNumber(hi1RequestsDAO.getLIID(), hi1CreationDate.getYear(), cspAlias);
			
			//0003155: [Gaita][HI1] Se ha pedido modificar el campo <case_id>
			String GAITA_REQUEST_NUMBER = hi1RequestsDAO.getLIID();
			//Seteamos los campos especificos.
			request.setSpecificFields(gaitaMgr.mapSpecificFields(warrantsDAO, hi1RequestsDAO.getLIID(), dsName));

			// Llamamos al manager de RequestType
			Request.RequestType requestType = new Request.RequestType();
			//TargetKey targetKey = gaitaMgr.mapTargetKey(hi1RequestsDAO.getINPUT_FIELD_ID(), hi1RequestsDAO.getNETWORK_ID(), hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(), hi1RequestsDAO.getLIID());
			TargetKey targetKey = gaitaMgr.mapTargetKey(hi1RequestsDAO.getINPUT_FIELD_ID(), hi1RequestsDAO.getNETWORK_ID(), hi1RequestsDAO.getDELIVERY_AUDIO_TYPE_ID(), GAITA_REQUEST_NUMBER);
			requestType.setTargetKey(targetKey);
			request.setRequestType(requestType);

			/** FIXME ENTENDEMOS QUE DEBERIA SER ADJUNTOS EN LUGAR DE WARRANT ATTACHMENTS. ??*/
			boolean existAttach = (warrantAttachments != null);
			request.setHasAttachments(existAttach);

			return request;
		}
		catch (Exception e) 
		{
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Funcion que validará un xml contra el XSD de GAITA
	 * 
	 * @param filePath
	 * @param fileName
	 * @throws RdhiDigitalSignException
	 * @throws SAXException
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiManagerException 
	 */
	private void customValidateXmlGaita(String filePath, String fileName) throws SAXException, RdhiException, IOException, RdhiManagerException {

		String fullPath = filePath.concat(fileName);
		SemaphoreAdmin sa = null;
		FileInputStream fis=null;

		try {
			infoLog("-- VALIDACIÓN. Validando el fichero XML de GAITA: "+fullPath);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);

			infoLog("-- VALIDACIÓN XML GAITA. Tomando validador");

			GAITAHi1JAXBContextSingleton.getSingletonValidatorInstance();

			Validator jaxbValidator = GAITAHi1JAXBContextSingleton.jaxbValidator;

			infoLog("-- VALIDACIÓN XML GAITA. Validador preparado");

			//Usamos FileInputStream para los paths con caracteres con eNe
			fis = new FileInputStream(fullPath);

			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);

			infoLog("-- VALIDACIÓN. OK - El fichero XML de GAITA"+fullPath+" es válido.");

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
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_HI1_VALIDATOR);
			}		
		}
	}
	
	/**
	 * Método para formar el req_number que se debe incluir en el XML de GAITA
	 * @param hi1LiId
	 * @param year
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getSpecialCaseGaitaReqNumber(String hi1LiId, int year, String cspAlias)throws RdhiManagerException{

		 String[] parts = hi1LiId.split("_");
		 String GAITA_REQUEST_NUMBER = parts[0] +"_"+cspAlias+"_"+parts[2]+"_"+year;
		 return GAITA_REQUEST_NUMBER;
	}
	
	
	/**
	 * Método para obtener el nombre del fichero de ILC a generar para casos especiales
	 * @param liid
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getCustomFileNameByCspsAndLiid(String liid, int cspId) throws RdhiManagerException{
		
		String fileName = "";
		
		try {
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID(cspId);
			cspDao.select(null, 0);
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
			String date = sdf.format(new Date());
			
			 String[] parts = liid.split("_");
			 String newFileNameLIID = parts[0] +"_"+cspDao.getCSP_ALIAS()+"_"+parts[2]+"_"+parts[3];
			
			fileName = PathConstants.HI1+"_"+newFileNameLIID+"_"+date+"."+Constants.XML_EXTENSION;
//			fileName = newFileNameLIID+"_"+date+"."+Constants.XML_EXTENSION;
			
		} 
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return fileName;
		
	}
	
}
