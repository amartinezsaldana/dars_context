

import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import org.apache.commons.io.FilenameUtils;
import org.xml.sax.SAXException;

import customDaos.WithControl.CustomGeneratedExcelsDAO;
import exceptions.RdhiDAOException;
import files.FileUtilities;
import files.PathItem;
import files.local.LocalFileUtilities;
import generatedClasses.RequestID;
import generatedClasses.ResponseStatus;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import hibernateRspWithControlBeans.GeneratedExcelsBean;
import hibernateRspWithControlDaos.GeneratedExcelsDAO;
import hibernateRspWithControlDaos.ResponsesDAO;
import managers.JaxbMgr;
import managers.Reception.WithControl.IntegrationWithControlMgr;
import utilities.ObjectSerializer;
import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.PathConstants;
import utilities.constants.SemaphoreConstants;
import utilities.semaphores.SemaphoreAdmin;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RepairExcelServlet
 */
@WebServlet(name = "RepairExcel", urlPatterns = { "/RepairExcel" })
public class RepairExcelServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {


		Respuesta ret = new Respuesta();

		try {

			IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();

			System.out.println("INICIO de la ejecucion del modulo DWMSUtilidades - RepairExcelServlet");
			//1. Recuperamos la lista de ids de peticiones de recepcion que tenemos que reprocesar.
			String[] arrayIds =  Utiles.readConfig("responsesIdList", "DWMSUtilidades").split(",");
			List<String> responsesId = Arrays.asList(arrayIds);

			/**Iteramos la lista de respuestas que debemos procesar.*/
			for(String responseIdStr : responsesId) {

				int responseId = Integer.valueOf(responseIdStr);

				infoLog("--Procedemos a procesar la respuesta con ID: "+ responseId);

				/***********************/
				//2. Recuperamos el xml de la peticion cuyo id recibimos como parámetro en la lista de configuracion
				infoLog("--Recuperamos los datos de la respuesta de la base de datos con ID: "+ responseId);
				ResponsesDAO responseDao = new ResponsesDAO();				
				responseDao.setRESPONSE_ID(Integer.valueOf(responseId) );
				responseDao.select(null, 0);

				String responseFileName = responseDao.getRESPONSE_FILENAME();
				String responsePath = responseDao.getFILEPATH();
				//3. Si el fichero recibido es un XML y el estado de la respuesta es 8, tendremos que regenerar el excel
				infoLog("--Realizamos la comprobación preRegeneracion para la respuesta con ID: "+ responseId);

				String[] splitter = responseFileName.split("_");
				String responseType = "no aplica";
				if(splitter.length>6) {
					responseType = splitter[6];
				}

				if( (responseType.equalsIgnoreCase("rpmsg.xml")) && 
						(FilenameUtils.getExtension(responseFileName).equalsIgnoreCase("xml")) 
						&& ( responseDao.getRESPONSE_PROCESS_STATE_ID() == 8) ) {

					String xmlPathComplete = responsePath + responseFileName;
					//4. Realizamos el unmarshal del fichero de respuesta
					//xmlFileResponse -> unmarshal
					infoLog("--Realizamos el unmarshal para obtener los datos del XML de la respuesta con ID: "+ responseId);
					RetainedDataMessage retainedDataMessage = unmarshalXMl(xmlPathComplete);

					///////// OBTENCION DE DATOS NECESARIOS tras el unmarshal /////////
					retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
					//DATOS DE LA CABECERA
					RequestID requestID = retainedDataHeader.getRequestID();
					String requestNumber = requestID.getRequestNumber();

					String[] requestNumberElements = requestNumber.split("_");
					String crID = requestNumberElements[2].substring(1); //Quitamos la R

					//Obtenemos el tipo de peticion ETSI que vamos a realizar.
					int etsiPetition = Utiles.obtainOutputTypefromCrID(crID);

					//Siempre tiene que venir, si no falla el unmarshall. No es necesario validar
					RetainedDataPayload retainedDataPayload = retainedDataMessage.getRetainedDataPayload();
					ResponseStatus responseStatus = new ResponseStatus();
					responseStatus = retainedDataPayload.getResponseMessage().getResponseStatus();
					
					//comprobamos si debemos modificar el tipo ETSI para las respuestas
					int auxEtsi = getEtsiResult(responseStatus, retainedDataMessage);
					if(auxEtsi > 0) {
						//Asignamos el nuevo tipo ETSI antes de generar el fichero excel.
						etsiPetition = auxEtsi;
					}
					
					//Nos quedaremos unicamente con el nombre del fichero XML sin la extension
					//5. El xls tendra el mismo nombre que el xml, sin extension
					String excelName = FilenameUtils.getBaseName(responseFileName);
					String excelNameDelete = excelName+".xls";
					//5.1 Comprobamos si el excel existe en la ruta, de ser asi borraremos el excel erroneo.
					FileUtilities fileUtil = new FileUtilities();					
					//Si existe el excel lo borramos antes de generar el nuevo.
					if(LocalFileUtilities.existLocalFilebyName(responsePath,excelNameDelete)) {
						infoLog("--Procedemos a borrar el excel incorrecto existente en el sistema."+ excelNameDelete);
						fileUtil.deleteLocalFile(responsePath, excelNameDelete);
						infoLog("--Excel incorrecto borrado correctamente.");						
					}
					//6 generamos el nuevo excel, para que su contenido no este corrupto debido al error de encoding.
					infoLog("Regenerando fichero xls "+excelName+"...");
					byte[] excelByteArray = integrationWithControlMgr.generateExcel(excelName, responseFileName, retainedDataHeader.getCSPID(), etsiPetition, retainedDataMessage);
					infoLog("Fichero xls regenerado en la ruta "+responsePath +" "+excelName);

					//7 Actualizamos la tabla de excel con
					if(excelByteArray.length > 0) {
						infoLog("--Actualizamos el registro del excel en la tabla de GENERATED_EXCELS  para la respuesta con ID: "+ responseId);
						updateGeneratedExcel(excelName, requestNumber, excelByteArray, responseFileName, responseId);
					}

				}else {
					infoLog("La respuesta con ID: "+responseId+" no es una respuesta válida para la generacion del XML.");
				}

			}

			infoLog("--Fin de la ejecución del requestLoader --Todo el proceso se ha realizado correctamente");

			Parametro paramMsg = new Parametro("INFO", "Se han regenerado correctamente los excel de las respuestas configuradas");
			ret.addParametro(paramMsg);

		}catch(Exception e) {
			ret.setSuccess(false);
			Parametro paramMsg = new Parametro("ERROR", e.getMessage());
			ret.addParametro(paramMsg);
			//Se ha producido un error al regenerar los excels de SIGMA configurados
			errorLog("Se ha producido un error en el DWNSUtilidades", e);
			errorLog(e.getMessage(), e);
		}catch(Throwable thw) {
			ret.setSuccess(false);
			Parametro paramMsg = new Parametro("ERROR", "Error throwable");
			ret.addParametro(paramMsg);
			//Error en el throwable
			errorLog("Se ha producido un error en el DWNSUtilidades", (Exception) thw);
			errorLog(thw.getMessage(), (Exception) thw);
		}
		finally
		{
			System.out.println("Fin de la ejecucion del modulo DWMSUtilidades - RepairExcel");
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}


	/**
	 * Modificamos el tipo ETSI para respuestas erroneas
	 * @param responseStatus
	 * @param retainedDataMessage
	 * @return
	 * @throws Exception
	 */
	public int getEtsiResult(ResponseStatus responseStatus, RetainedDataMessage retainedDataMessage)throws Exception{
		try {
			//Si el responseStatus es incomplete, pasamos el parametro a false al generar el ResponseAck
			int etsiPetition = 0;
			if(responseStatus.getResponseFailed() != null){			
				//Se cambia el tipo de peticion "artificial" para las peticiones que contengan un ResponseFailed.
				etsiPetition = 98;
			}
			else if (responseStatus.getResponseUnavailable() != null){
				//Se cambia el tipo de peticion "artificial" para las peticiones que contengan un ResponseUnavailable.
				etsiPetition = 97;
			}
			if(etsiPetition != 98 && etsiPetition != 97 && retainedDataMessage.getRetainedDataPayload().getResponseMessage().getResponsePayload() == null) {
				//Para el caso en el caso de uso 7b Reclamación de petición finalizada.
				etsiPetition = 99;
			}
			
			return etsiPetition;
			
		}catch(Exception e) {
			throw new Exception(e);
		}
	}
	
	
	
	/**
	 * 
	 * @param xmlPathComplete
	 * @return
	 * @throws Exception
	 */
	public RetainedDataMessage unmarshalXMl(String xmlPathComplete) throws Exception {

		RetainedDataMessage responseMsg = null;
		try {

			SemaphoreAdmin sa = null;
			FileInputStream fis = null;

			Utiles.log.infoLog("-- VALIDACIÓN previa a Unmarshal. Validando el fichero XML: "+xmlPathComplete);

			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
			try{
				RdhiJAXBContextSingleton.getSingletonValidatorInstance();
				Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;
				//Creamos un streamSource con el fichero a firmar
				//Usamos FileInputStream para los paths con caracteres con eNe
				fis = new FileInputStream(xmlPathComplete);
				StreamSource streamSource = new StreamSource(fis);
				jaxbValidator.validate(streamSource);
			}catch(SAXException e){
				throw e;
			}catch(Exception e){
				throw e;
			}finally{
				sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR_OBJT);
			}
			Utiles.log.infoLog("-- VALIDACIÓN previa a Unmarshal: OK");

			// cerramos el FileInputStream para no bloquear el archivo
			if (fis != null) {
				fis.close();
			}	

			//Todas las comprobaciones previas son correctas, hacemos unmarshal del fichero
			JaxbMgr jaxbMgr = new JaxbMgr();
			responseMsg = jaxbMgr.doUnmarshal(xmlPathComplete);

		}catch (Exception e){
			//Se ha producido un error al hacer unmarshal del fichero recibido.
			throw new Exception(e.getMessage());
		}
		return responseMsg;
	}


	public void updateGeneratedExcel(String excelName, String requestNumber, byte[] excelByteArray, String xmlFileName, int responseId) throws Exception{

		FileUtilities fileUtil = new FileUtilities();
		HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
		String excelPath;

		try{
			//Formamos el nombre del fichero excel						
			String outputExcelName = excelName+"."+Constants.EXCEL_EXTENSION;
			hMapFile.put(outputExcelName, excelByteArray);
			PathItem pathItems = new PathItem();
			pathItems.loadHiAPathItembyReqNum(requestNumber);

			//Recuperamos el string DATE del nombre del fichero
			String pathDate = excelName.split("_")[5];
			pathItems.setDate(pathDate);

			excelPath = fileUtil.writeFilesToPathByPathType(PathConstants.PT_HIA_REC_PROCESADOS, hMapFile, pathItems);

			//Recuperamos los datos del excel que existia con anterioridad en la BBDD
			GeneratedExcelsDAO genExcelDao = new GeneratedExcelsDAO();
			CustomGeneratedExcelsDAO customGenExcelDao = new CustomGeneratedExcelsDAO();
			customGenExcelDao.setRESPONSE_ID(responseId);
			/*Recuperamos el excel de la BBDD a partir del id de la respuesta*/
			GeneratedExcelsBean excelBean = (GeneratedExcelsBean) customGenExcelDao.getBeanObject(customGenExcelDao.getExcelIdsFromResponseId(),0);

			genExcelDao.beanToODB(excelBean);

			genExcelDao.setGENERATED_EXCEL_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));

			genExcelDao.setGENERATED_EXCEL_NAME(outputExcelName);
			genExcelDao.setGENERATED_EXCEL_PATH(excelPath);			

			genExcelDao.update(null, 0);

		}catch (RdhiDAOException e) 
		{
			throw new Exception(e.getMessage());
		}
		catch (Exception e) 
		{
			throw new Exception(e.getMessage());
		}		
	}

}
