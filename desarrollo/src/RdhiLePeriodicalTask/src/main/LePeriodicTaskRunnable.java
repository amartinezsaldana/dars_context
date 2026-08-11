package main;

import hibernateBeans.CspsBean;
import hibernateBeans.DataHeadersBean;
import hibernateBeans.DwmsLePetitionsBean;
import hibernateDaos.DwmsLePetitionsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;
import hibernateRspWithControlBeans.AdditionalAttachmentsBean;
import hibernateRspWithControlBeans.GeneratedExcelsBean;
import hibernateRspWithControlBeans.ResponsesBean;
import hibernateRspWithControlDaos.ResponsesDAO;
import hibernateRspWithControlDaos.SignaturesDAO;
import iso.ISOgenerator;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import managers.DwmsLegalEvidencesMgr;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import utilities.ADUtiles;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.LEConstants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utils.LePathElementCounter;
import customDaos.CustomCspsDAO;
import customDaos.CustomDataHeadersDAO;
import customDaos.CustomDiligenciasPreviasDAO;
import customDaos.WithControl.CustomAdditionalAttachmentDAO;
import customDaos.WithControl.CustomDwmsLePetitionsDAO;
import customDaos.WithControl.CustomDwmsLegalEvidencesDAO;
import customDaos.WithControl.CustomGeneratedExcelsDAO;
import customDaos.WithControl.CustomResponsesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

public class LePeriodicTaskRunnable extends AbstractRunnableMgr {
	//Numero de dvd
	private static int dvdCounter = 0;
	//Tamaño del DVD que se esté manejando. Si supera el tamaño de un DVD cambiaremos de DVD ( dvdCounter).
	private static long dvdSize = 0;
	//Nombre de la diligencia
	private static String nombreDiligencia = null, nombreLE = null;
	//Tamaño de los recursos fijos
	private static int resourcesSize = 0;
	private static PathItem pathItem = null;
	private static File directorioRecursos;
	private static HashMap<String,Map<String,JSONArray>> hashMapDiligencias;

	//Contadores para las rutas
	private LePathElementCounter dpCounter = new LePathElementCounter();
	private LePathElementCounter mjCounter = new LePathElementCounter();
	private LePathElementCounter solCounter = new LePathElementCounter();
	private LePathElementCounter rspCounter = new LePathElementCounter();
	
	public LePeriodicTaskRunnable(String keyMapExecutor) {
		super(keyMapExecutor);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void startTask() {
		CustomDwmsLegalEvidencesDAO leDao = null;
		try{
			pathItem = new PathItem();
			leDao = new CustomDwmsLegalEvidencesDAO();
			int le_pk_id = leDao.executeProcedureLatestPendingLe();

			if(le_pk_id > 0) {
				
				Utiles.log.infoLog("Inicio del procesamiento de la LE");
				Utiles.log.debugLog("Identificador de la peticion dwms: " + le_pk_id);
				
				CustomDwmsLePetitionsDAO customDwmsLePetitionsDAO;
				DwmsLePetitionsDAO dwmsLePetitionsDao;
				JSONObject jsonConNombreLE;
				Vector<DwmsLePetitionsBean> vectorDwmsLePetition;
				
				Utiles.log.debugLog("Cargamos el DAO del CustomDwmsLegalEvidencesDAO");
				
				//Carga del DAO de CustomDwmsLegalEvidencesDAO.
				leDao.setLE_PK_ID(le_pk_id);
				leDao.select(null,0);
				//Nombre de la DWMS LE.
				nombreLE = leDao.getLE_REFERENCE_NUMBER();
				Utiles.log.infoLog("Calculo del tamaño de los recursos");
				
				//Calculo del tamaño de los recursos utilizados
				FileUtilities fileUtilities = new FileUtilities();
				pathItem = new PathItem();
				  
				fileUtilities.loadPathByPathType(PathConstants.PT_LE_RECURSOS, pathItem);
				directorioRecursos = new File(fileUtilities.getPathAfterLoad());
				//directorioRecursos = new File("\\\\DARS-JAVIER-MON\\resources");
				Utiles.log.debugLog("Ruta de los recursos: " + directorioRecursos);
				
				//Se inicializa el tamaño del DVD con los recursos comunes.
				Utiles.log.infoLog("Obteniendo longitud de los recursos comunes del DVD");
				resourcesSize = getLeResourcesSize(directorioRecursos);
				
				Utiles.log.debugLog("Longitud de los recursos comunes: "+ resourcesSize);
				dvdSize = resourcesSize;
				
				//Inicio del procesamiento de UNA evidencia
				jsonConNombreLE = new JSONObject();

				//Seleccionamos el vector de peticion de una evidencia
				customDwmsLePetitionsDAO = new CustomDwmsLePetitionsDAO();
				dwmsLePetitionsDao = new DwmsLePetitionsDAO();
				
				Utiles.log.debugLog("Obtenemos el Vector con los Beans de las peticiones LE ");
				vectorDwmsLePetition = dwmsLePetitionsDao.getVectorBeans(customDwmsLePetitionsDAO.getSelectByLePkId(le_pk_id), 0);
				Utiles.log.debugLog("Longitud del vector: " + vectorDwmsLePetition.size());

				//Creacion del JSON.
				Utiles.log.infoLog("Inicio del procesamiento de la LE");
				JSONArray jsonDiligencia = procesarDiligencia(vectorDwmsLePetition, leDao, fileUtilities);
				Utiles.log.infoLog("Final del procesamiento de los datos que componen la diligencia");
				
				//Nodo base para que extjs sepa desde que nodo raiz leer.
				jsonConNombreLE.put(LEConstants.TEXT, nombreLE);
				jsonConNombreLE.put(LEConstants.NODE, jsonDiligencia);
				
				JSONObject jsonFinal = new JSONObject();
				jsonFinal.put(LEConstants.NODE, jsonConNombreLE);
				
				String jsonString = jsonFinal.toJSONString().replace("\\/", "/");
				Utiles.log.debugLog("JSON del ultimo DVD:" + jsonString);
				
				//Copiamos los recursos comunes: extjs , html, js , json generado.
				cerrarDVD(jsonString);
				
				Utiles.log.infoLog("Finalización del procesamiento correcto de la peticion LE");
				
				Utiles.log.infoLog("Actualizamos el estado de la peticion LE a finalizada");
				DwmsLegalEvidencesMgr dwmsLegalEvidencesMgr = new DwmsLegalEvidencesMgr();
				
				dwmsLegalEvidencesMgr.changeLegalEvidenceState(leDao,LEConstants.FINALIZADA);
				Utiles.log.infoLog("Actualizamos el FILE_PATH de la peticion LE para que contenga la ruta de la LE.");
				//Recogemos la ruta de la LE y actualizamos la tabla de DWMS_LEGAL_EVIDENCES.
				fileUtilities.loadPathByPathType(PathConstants.PT_LE_RUTA_LEGAL_EVIDENCE, pathItem);
				
				Utiles.log.debugLog("Localizacion de la peticion: " + fileUtilities.getPathAfterLoad());
				
				dwmsLegalEvidencesMgr.updateLE_FILE_PATH(leDao, fileUtilities.getPathAfterLoad());
				
				Utiles.log.infoLog("Final del procesamiento de la LE");
			}
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			try {
				new DwmsLegalEvidencesMgr().changeLegalEvidenceState(leDao,LEConstants.ERROR);
			} catch (RdhiManagerException e1) {
				Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error la actualizacion del cambio de estado de la LE", e);
			}
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			try {
				new DwmsLegalEvidencesMgr().changeLegalEvidenceState(leDao,LEConstants.ERROR);
			} catch (RdhiManagerException e1) {
				Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error la actualizacion del cambio de estado de la LE", e);
			}
		}catch (Throwable t) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica ", (Exception)t);
		}
	}
	/**
	 * Procesamiento de todas las peticiones de una diligencia previa.
	 * @param vectorDwmsLePetition
	 * @param directorioRecursos
	 * @param leDao
	 * @param vfFiles
	 * @param fileUtilities
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private JSONArray procesarDiligencia(Vector<DwmsLePetitionsBean> vectorDwmsLePetition,CustomDwmsLegalEvidencesDAO leDao , FileUtilities fileUtilities) throws Exception {
		try {
			JSONObject jsonDiligencia,jsonSolicitud;
			SentRequestsDAO sentRequestsDAO;
			CustomResponsesDAO customResponsesDao;
			ResponsesDAO responsesDao;
			String warrantIdXml;
			CustomDiligenciasPreviasDAO customDiligenciaPreviaDAO;
			
			JSONArray jsonLE = new JSONArray();
			//Procesamiento de las diligencias previas
			hashMapDiligencias = new HashMap<String,Map<String,JSONArray>>();
			for(DwmsLePetitionsBean lePetition : vectorDwmsLePetition) { 
				jsonSolicitud = new JSONObject();
				jsonDiligencia = new JSONObject();
				Utiles.log.infoLog("Procesando peticion: " + lePetition.getLEP_ID());

				//Inicializacion del sentRequestDao.
				sentRequestsDAO = new SentRequestsDAO();
				sentRequestsDAO.setSENT_REQUEST_PK_ID(lePetition.getLEP_SENT_REQUEST_PK_ID());
				sentRequestsDAO.select(null,0);
				
				Utiles.log.debugLog("SENT_REQUEST_PK_ID:" + sentRequestsDAO.getSENT_REQUEST_PK_ID());
				
				//Nombre de la Diligencia previa.
				customDiligenciaPreviaDAO = new CustomDiligenciasPreviasDAO();
				nombreDiligencia = customDiligenciaPreviaDAO.getDiligPreviaNameById(sentRequestsDAO.getDILIG_PREV_ID());
				Utiles.log.debugLog("Nombre de la diligencia" + nombreDiligencia);
				
				Utiles.log.infoLog("Obteniendo Warrant ID a partir del LEP SENT REQUEST PK ID");
				
				warrantIdXml = getWarrantIdXmlByRequestNumber(sentRequestsDAO.getREQUEST_NUMBER());
				Utiles.log.debugLog("Warrant ID : " + warrantIdXml);
				
				customResponsesDao = new CustomResponsesDAO();
				customResponsesDao.setSENT_REQUEST_PK_ID(sentRequestsDAO.getSENT_REQUEST_PK_ID());
				responsesDao = new ResponsesDAO();
				
				Utiles.log.debugLog("Query para obtener el vector de respuestas: "+ customResponsesDao.getResponseMsgFromRequestPKId());
				
				Vector<ResponsesBean> responsesBeanVector = responsesDao.getVectorBeans(customResponsesDao.getResponseMsgFromRequestPKId(),0);
				Utiles.log.debugLog("Numero de respuestas para la query anterior" + responsesBeanVector.size());
				
				jsonSolicitud = processRespuestas(responsesBeanVector, fileUtilities, leDao, sentRequestsDAO, warrantIdXml);
				
				jsonDiligencia.put(LEConstants.TEXT, warrantIdXml);
				jsonDiligencia.put(LEConstants.NODE, jsonSolicitud);	
				
				//Almacenamos en un Hashmap las peticiones que hay bajo las diligencias para poder diferenciarlas y mantener la jerarquia determinada.
				if(hashMapDiligencias.get(nombreDiligencia) != null) {
					if(hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml) != null) {
						hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml).add(jsonDiligencia);
					}else {
						hashMapDiligencias.get(nombreDiligencia).put(warrantIdXml, new JSONArray());
						hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml).add(jsonDiligencia);
					}
				}else {
					JSONArray diligenciaNueva = new JSONArray();
					diligenciaNueva.add(new JSONObject(jsonDiligencia));
					hashMapDiligencias.put(new String(nombreDiligencia), new HashMap<String, JSONArray>());
					hashMapDiligencias.get(nombreDiligencia).put(warrantIdXml, diligenciaNueva);
				}
			}
			
			//Escribimos el JSONArray que tendra N elementos , 1 para cada DILIGENCIA_PREVIA.
			JSONObject jsonDiligenciaPrevia = new JSONObject();
			JSONArray jsonWarrants = new JSONArray();
			
			//Para cada diligencia previa será insertada con sus warrants.
			for(Map.Entry<String,Map<String, JSONArray>> entrada : hashMapDiligencias.entrySet()) {
				jsonWarrants = new JSONArray();
				
				for(Map.Entry<String, JSONArray> mapWarrant : entrada.getValue().entrySet()) {
					JSONArray jsonArray = new JSONArray();
					for(int i = 0 ; i < mapWarrant.getValue().size(); i++) {
							//Cogemos todas las peticiones de un mandamiento de esta forma para impedir que se nos visualicen dos Warrants iguales.
							JSONObject obn = (JSONObject) mapWarrant.getValue().get(i);
							JSONObject obj =  (JSONObject) obn.get(LEConstants.NODE);
							jsonArray.add(obj);
					}
					JSONObject jsonWarrant = new JSONObject();
					jsonWarrant.put(LEConstants.TEXT, mapWarrant.getKey());
					jsonWarrant.put(LEConstants.NODE, jsonArray);
					jsonWarrants.add(jsonWarrant);
				}
				
				jsonDiligenciaPrevia.put(LEConstants.TEXT, entrada.getKey());
				jsonDiligenciaPrevia.put(LEConstants.NODE, jsonWarrants);
				
				jsonLE.add(new JSONObject(jsonDiligenciaPrevia));
			}
			return jsonLE;
		
		}catch(RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Metodo que nos calcula el tamaño de los ficheros necesarios para la ejecucion de una LE.
	 * @param directorio
	 * @return
	 * @throws Exception
	 */
	private int getLeResourcesSize(File directorio) throws Exception {
		try {
			int length = 0;
			
			if(directorio == null || !directorio.exists()) {
				throw new Exception("No existe la carpeta de recursos");
			}
			for (File file : directorio.listFiles()) {
		        if (file.isFile())
		            length += file.length();
		        else
		            length += getLeResourcesSize(file);
		    }
		    return length;
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Metodo que nos da el WARRANT_ID_XML por medio del Request number
	 * @param requestNumber
	 * @return
	 * @throws Exception
	 */
	private String getWarrantIdXmlByRequestNumber(String requestNumber) throws Exception {
		try {
			CustomDataHeadersDAO customDataHeader = new CustomDataHeadersDAO();
			DataHeadersBean dataHeaderBean =  (DataHeadersBean) customDataHeader.getBeanObject(customDataHeader.getSelectFromReqNumber(requestNumber), 0);
			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao.setWARRANT_PK_ID(dataHeaderBean.getWARRANT_ID());
			warrantDao.select(null, 0);
			return warrantDao.getWARRANT_ID_XML();
		}catch(RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que nos da los ficheros de una respuesta en un Vector.
	 * @param response
	 * @return
	 * @throws Exception 
	 */
	private Vector<File> getResponseVectorFiles(ResponsesBean response) throws Exception {
		Utiles.log.debugLog("Recogiendo los ficheros de la respuesta: " + response.getRESPONSE_FILENAME());
		Vector<File> ficherosRespuesta = new Vector<File>();
		try {
			/** Código para comprobar si la respuesta proviene de una OMV o no **/
			String [] fileName = response.getRESPONSE_FILENAME().split("_");			
			CustomCspsDAO customCspsDao = new CustomCspsDAO();
			String query = customCspsDao.getSelectFromAlias(fileName[1]);
			CspsBean bean = (CspsBean) customCspsDao.getBeanObject(query, 0);
			
			if (bean.getCSP_STANDARD() == 1 || bean.getCSP_HOST_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)){		//Esta funcion verifica si el CSP de la peticion es OMV o no.
				//Fichero de rpmsg
				File rpMsgFile = new File(response.getFILEPATH() + response.getRESPONSE_FILENAME());
				Utiles.log.debugLog("Fichero de Respuesta: "+rpMsgFile.getAbsolutePath());
				if(rpMsgFile.exists()) {
					ficherosRespuesta.add(rpMsgFile);
				}
				//Fichero de excel
				CustomGeneratedExcelsDAO customGeneratedExcelsDAO = new CustomGeneratedExcelsDAO();
				customGeneratedExcelsDAO.setRESPONSE_ID(response.getRESPONSE_ID());
				GeneratedExcelsBean excelBean = (GeneratedExcelsBean) customGeneratedExcelsDAO.getBeanObject(customGeneratedExcelsDAO.getExcelIdsFromResponseId(),0);
				if(excelBean != null) {
					File excelFile = new File(excelBean.getGENERATED_EXCEL_PATH() + excelBean.getGENERATED_EXCEL_NAME());
					Utiles.log.debugLog("Fichero de excel generado: "+excelFile.getAbsolutePath());
					if(excelFile.exists()) {
						ficherosRespuesta.add(excelFile);
					}
				}
			}
			//Fichero de adjunto
			CustomAdditionalAttachmentDAO customAdditionalAttachmentDAO = new CustomAdditionalAttachmentDAO();
			customAdditionalAttachmentDAO.setRESPONSE_ID(response.getRESPONSE_ID());
			
			@SuppressWarnings("unchecked")
			Vector<AdditionalAttachmentsBean> additionalAttachmentsVector = customAdditionalAttachmentDAO.getVectorBeans(customAdditionalAttachmentDAO.getAttachmentIdFromResponseId(),0);
			File additionFile, signFile;
			SignaturesDAO signaturesDAO;
			if(additionalAttachmentsVector != null) {
				for(AdditionalAttachmentsBean additionalAttachment : additionalAttachmentsVector) {
					additionFile = new File(additionalAttachment.getADDITIONAL_ATTACHMENT_PATH() + additionalAttachment.getADDITIONAL_ATTACHMENT_FILENAME());
					Utiles.log.debugLog("Fichero de AdditionalAttachment: "+additionFile.getAbsolutePath());
					if(additionFile.exists()) {
						ficherosRespuesta.add(additionFile);
					}
					if(additionalAttachment.getSIGNATURE_ID() != 0) {
						signaturesDAO = new SignaturesDAO();
						signaturesDAO.setSIGNATURE_ID(additionalAttachment.getSIGNATURE_ID());
						signaturesDAO.select(null, 0);
						
						signFile = new File(signaturesDAO.getSIGNATURE_PATH() + signaturesDAO.getSIGNATURE_FILENAME());
						Utiles.log.debugLog("Fichero de firma del AdditionalAttachment: "+signFile.getAbsolutePath());
						if(signFile.exists()) {
							ficherosRespuesta.add(signFile);
						}
					}
				}
			}
		}catch(RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}catch(Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
		
		return ficherosRespuesta;
	}
	/**
	 * Metodo que procesa una respuesta y nos devuelve los ficheros existentes dentro de un fichero JSON.
	 * @param response
	 * @param path
	 * @return
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	private JSONArray getJSONByReponse(ResponsesBean response, String path, JSONArray jsonRespuesta) throws Exception {
		try {
			path =  "data"+path.split("data")[1];
			GeneratedExcelsBean  excelBean = new GeneratedExcelsBean();
			
			/** Código para comprobar si la respuesta proviene de una OMV o no **/
			String [] fileName = response.getRESPONSE_FILENAME().split("_");			
			CustomCspsDAO customCspsDao = new CustomCspsDAO();
			String query = customCspsDao.getSelectFromAlias(fileName[1]);
			CspsBean bean = (CspsBean) customCspsDao.getBeanObject(query, 0);
			
			if (bean.getCSP_STANDARD() == 1 || bean.getCSP_HOST_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)){		//Esta funcion verifica si el CSP de la peticion es OMV o no.
			
				//Fichero de rpmsg
				File rpMsgFile = new File(response.getFILEPATH() + response.getRESPONSE_FILENAME());
				if(rpMsgFile.exists()) {
					JSONObject jsonPetition = new JSONObject();
					jsonPetition.put(LEConstants.PATH,  path + response.getRESPONSE_FILENAME());
					jsonPetition.put(LEConstants.TEXT, response.getRESPONSE_FILENAME());
					jsonPetition.put(LEConstants.FILETYPE, "FileIcons/response.png");
	
					jsonRespuesta.add(jsonPetition);
				}
				//Fichero de excel
				CustomGeneratedExcelsDAO customGeneratedExcelsDAO = new CustomGeneratedExcelsDAO();
				customGeneratedExcelsDAO.setRESPONSE_ID(response.getRESPONSE_ID());
				excelBean = (GeneratedExcelsBean) customGeneratedExcelsDAO.getBeanObject(customGeneratedExcelsDAO.getExcelIdsFromResponseId(),0);
				if(excelBean != null) {
					File excelFile = new File(excelBean.getGENERATED_EXCEL_PATH() + excelBean.getGENERATED_EXCEL_NAME());
					if(excelFile.exists()) {
						JSONObject jsonExcel = new JSONObject();
						jsonExcel.put(LEConstants.PATH, path + excelBean.getGENERATED_EXCEL_NAME());
						jsonExcel.put(LEConstants.TEXT, excelBean.getGENERATED_EXCEL_NAME());
						jsonExcel.put(LEConstants.FILETYPE, "FileIcons/excel.png");
						jsonRespuesta.add(jsonExcel);
					}
				}
			}
			
			//Fichero de adjunto
			CustomAdditionalAttachmentDAO customAdditionalAttachmentDAO = new CustomAdditionalAttachmentDAO();
			customAdditionalAttachmentDAO.setRESPONSE_ID(response.getRESPONSE_ID());
			//Fichero de firma
			SignaturesDAO signaturesDAO;
			File signFile;
			Vector<AdditionalAttachmentsBean> additionalAttachmentVector= customAdditionalAttachmentDAO.getVectorBeans(customAdditionalAttachmentDAO.getAttachmentIdFromResponseId(),0);
			for(AdditionalAttachmentsBean additionalAttachment : additionalAttachmentVector) {
				File additionFile = new File(additionalAttachment.getADDITIONAL_ATTACHMENT_PATH() + additionalAttachment.getADDITIONAL_ATTACHMENT_FILENAME());
				if(additionFile.exists()) {
					JSONObject jsonAdditional = new JSONObject();
					jsonAdditional.put(LEConstants.PATH, path + additionalAttachment.getADDITIONAL_ATTACHMENT_FILENAME());
					jsonAdditional.put(LEConstants.TEXT, additionalAttachment.getADDITIONAL_ATTACHMENT_FILENAME());
					jsonAdditional.put(LEConstants.FILETYPE, "FileIcons/attachment.png");
					jsonRespuesta.add(jsonAdditional);
				}
				if(additionalAttachment.getSIGNATURE_ID() != 0) {
					signaturesDAO = new SignaturesDAO();
					signaturesDAO.setSIGNATURE_ID(additionalAttachment.getSIGNATURE_ID());
					signaturesDAO.select(null, 0);
					
					signFile = new File(signaturesDAO.getSIGNATURE_PATH() + signaturesDAO.getSIGNATURE_FILENAME());
					Utiles.log.debugLog("Fichero de firma del AdditionalAttachment: "+signFile.getAbsolutePath());
					if(signFile.exists()) {
						JSONObject signature = new JSONObject();
						signature.put(LEConstants.PATH, path + signaturesDAO.getSIGNATURE_FILENAME());
						signature.put(LEConstants.TEXT, signaturesDAO.getSIGNATURE_FILENAME());
						signature.put(LEConstants.FILETYPE, "FileIcons/digitalCertificate.png");
						jsonRespuesta.add(signature);
					}
				}
			}
			
			return jsonRespuesta;
		
		}catch(RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que nos devuelve la longitud agregada de todos los ficheros de un vector
	 * @param vectorFiles
	 * @return
	 */
	private long calculateFilesSize(Vector<File> vectorFiles) {
		long length = 0;
		for(File f : vectorFiles) {
			length += f.length();
		}
		return length;
	}
	/**
	 * Metodo que procesa las Respuestas para una peticion y nos devuelve el JSON de la solicitud.
	 * @param responsesBeanVector
	 * @return
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	private JSONObject processRespuestas(Vector<ResponsesBean> responsesBeanVector,FileUtilities fileUtilities, CustomDwmsLegalEvidencesDAO leDao,SentRequestsDAO sentRequestsDAO,String warrantIdXml) throws Exception {
		try {
			Utiles.log.infoLog("Procesando respuestas de la peticion");
			JSONObject jsonSolicitud = new JSONObject();
			JSONArray jsonRespuestas = new JSONArray();
			Vector<File> ficherosRespuesta = new Vector<File>();

			for(ResponsesBean response : responsesBeanVector) {
				
				
				//AS se cambia la manera de generar las rutas para que sean mas cortas y no tengamos warning
//				String [] responseName = response.getRESPONSE_FILENAME().split("\\.");
//				pathItem = pathItem.createPathItemForLe(ADUtiles.getCodGrupo(leDao.getCOD_GRUPO()),leDao.getLE_REFERENCE_NUMBER(), LEConstants.DVD + dvdCounter,
//				nombreDiligencia, warrantIdXml, sentRequestsDAO.getREQUEST_NUMBER(),responseName[0]);
				pathItem = pathItem.createPathItemForLe(ADUtiles.getCodGrupo(leDao.getCOD_GRUPO()),leDao.getLE_REFERENCE_NUMBER(), LEConstants.DVD + dvdCounter,
						dpCounter.getEl(nombreDiligencia), mjCounter.getEl(warrantIdXml), solCounter.getEl(sentRequestsDAO.getREQUEST_NUMBER()),rspCounter.getEl(response.getRESPONSE_FILENAME()));

				ficherosRespuesta = new Vector<File>();
				
				Utiles.log.infoLog("Procesando respuesta" + response.getRESPONSE_FILENAME());
				Utiles.log.debugLog("ID de Respuesta : " + response.getRESPONSE_ID());

				//Recogemos los ficheros que introduciremos en el DVD de esta respuesta.
				ficherosRespuesta.addAll(getResponseVectorFiles(response));
				Utiles.log.infoLog("Calculando la longitud total del vector de ficheros");
				dvdSize = dvdSize + calculateFilesSize(ficherosRespuesta);
				Utiles.log.debugLog("Tamano dvd" + dvdSize + ". Tamano ficheros" + calculateFilesSize(ficherosRespuesta));
				fileUtilities.loadPathByPathType(PathConstants.PT_LE_GENERADOS, pathItem);

				//Si el acumulado de tamano es superior al de un DVD escribiremos las respuestas que tenemos en un DVD hasta ahora.
				if(dvdSize > LEConstants.DVD_SIZE) {
					Utiles.log.infoLog("Generamos DVD tras haberse alcanzado el tamaño maximo de un DVD");
					
					//Reiniciamos el tamaño del contador.
					dvdSize = resourcesSize;
					
					//Finalizamos prematuramente el JSON al tener que escribirlo
					String jsonString = closeJSON(jsonSolicitud,warrantIdXml,jsonRespuestas,response.getRESPONSE_FILENAME());
					
					//Cerramos el DVD: Escribiremos un fichero Javascript con la estructura de ficheros y los recursos.
					cerrarDVD(jsonString);
					
					//Aumentamos el contador de DVD una vez hayamos cerrado el anterior DVD.
					dvdCounter++;
					//Modificamos el DVD del PathItem para tomar el DVD que hay que cerrar.
					pathItem.setDvd("dvd"+dvdCounter);
					
					/**Reinicializamos las variables.*/
					
					//Reiniciamos el JSON de la solicitud
					jsonSolicitud = new JSONObject();
					
					//Reiniciamos el JSON con las respuestas, si no se referenciarian los ficheros de otros DVD en este.
					jsonRespuestas = new JSONArray();
					
					hashMapDiligencias = new HashMap<String, Map<String,JSONArray>>();
					
					//Reiniciamos los vectores de ficheros que ahora ya no recogeran los ficheros que han sido almacenados en un DVD anterior
					ficherosRespuesta = new Vector<File>();
					ficherosRespuesta.addAll(getResponseVectorFiles(response));
					
					fileUtilities.loadPathByPathType(PathConstants.PT_LE_GENERADOS, pathItem);
					
					Utiles.log.infoLog("DVD Generado. Se continua con el procesamiento");
				}
				Utiles.log.infoLog("Creamos la estructura de carpeta para los ficheros de respuesta y los copiamos");
				//Ruta actualizada.
				String path = fileUtilities.getPathAfterLoad();
				Utiles.log.debugLog("Ruta: " + path);
			
				Utiles.log.infoLog("Introducimos la informacion al JSON de la respuesta recibida");
				
				jsonSolicitud.put(LEConstants.TEXT,Utiles.getNombrePetitionFromResponseFileName(response.getRESPONSE_FILENAME()));
				Utiles.log.infoLog("Anadiendo a la estructura JSON de la solicitud las respuestas que tiene este ResponseBean.");
				jsonRespuestas = getJSONByReponse(response,path,jsonRespuestas);
				
				//Creacion de estructura de carpetas y almacenado.
				if(Utiles.log.isDebugLevel()) {
					Utiles.log.debugLog("Texto de la respuesta" + jsonRespuestas.toJSONString());
				}
				jsonSolicitud.put(LEConstants.LEAF, true);
				fileUtilities.copyFilesAfterLoad(ficherosRespuesta);
			}
			jsonSolicitud.put(LEConstants.FICHEROS_SOLICITUD,jsonRespuestas);
			
			return jsonSolicitud;
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que llamaremos cuando se haya llenado el almacenamiento de un DVD o cuando finalice el procesamiento de una peticion DWMS LE. 
	 * @param jsonSolicitud
	 * @param warrantIdXml
	 * @throws Exception
	 */
	private void cerrarDVD(String jsonSolicitud) throws Exception {
		try {
			Utiles.log.infoLog("Cerrando DVD");
			
			FileUtilities fileUtilities = new FileUtilities();
			
			//Creacion y copia de un fichero Js que contiene en una variable el contenido del Json.
			writeJsFile(jsonSolicitud);
			writeHTML();
			
			//Copiamos recursos
			Utiles.log.infoLog("Copiando los recursos compartidos");
			String path = fileUtilities.copyDirectoryToPathByInfoPathType(PathConstants.PT_LE_RUTA_LEGAL_EVIDENCE, directorioRecursos, pathItem);

			Utiles.log.infoLog("Cierre de DVD completado");

			new ISOgenerator(nombreLE + dvdCounter, new File(path).getParent(), path);
			//Reinicio del JSON se realizará en el getJSONSolicitud.
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Cerraremos el JSON de forma prematura en una solicitud cuando generemos un nuevo DVD ( hayamos alcanzado el limite de almacenamiento de un DVD).
	 * @param jsonSolicitud
	 * @param warrantIdXml
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private String closeJSON(JSONObject jsonSolicitud, String warrantIdXml, JSONArray jsonRespuestas, String responseFilename) {
		JSONObject jsonDiligencia = new JSONObject(), jsonConNombreLE = new JSONObject();

		//Escribimos el JSONArray que tendra N elementos , 1 para cada DILIGENCIA_PREVIA.
		JSONObject jsonDiligenciaPrevia = new JSONObject();
		JSONArray jsonWarrants = new JSONArray(), jsonLE = new JSONArray();
		
		if(jsonRespuestas.size() > 0 ) {
			jsonSolicitud.put(LEConstants.TEXT,Utiles.getNombrePetitionFromResponseFileName(responseFilename));
			jsonSolicitud.put(LEConstants.FICHEROS_SOLICITUD,jsonRespuestas);
			jsonDiligencia.put(LEConstants.TEXT, warrantIdXml);
			jsonDiligencia.put(LEConstants.NODE, jsonSolicitud);	
			
			//Almacenamos en un Hashmap las peticiones que hay bajo las diligencias para poder diferenciarlas y mantener la jerarquia determinada.
			if(hashMapDiligencias.get(nombreDiligencia) != null) {
				if(hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml) != null) {
					hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml).add(jsonDiligencia);
				}else {
					hashMapDiligencias.get(nombreDiligencia).put(warrantIdXml, new JSONArray());
					hashMapDiligencias.get(nombreDiligencia).get(warrantIdXml).add(jsonDiligencia);
				}
			}else {
				JSONArray diligenciaNueva = new JSONArray();
				diligenciaNueva.add(new JSONObject(jsonDiligencia));
				hashMapDiligencias.put(new String(nombreDiligencia), new HashMap<String, JSONArray>());
				hashMapDiligencias.get(nombreDiligencia).put(warrantIdXml, diligenciaNueva);
			}
		}
		
		//Para cada diligencia previa será insertada con sus warrants.
		for(Map.Entry<String,Map<String, JSONArray>> entrada : hashMapDiligencias.entrySet()) {
			jsonWarrants = new JSONArray();
			
			for(Map.Entry<String, JSONArray> mapWarrant : entrada.getValue().entrySet()) {
				JSONArray jsonArray = new JSONArray();
				for(int i = 0 ; i < mapWarrant.getValue().size(); i++) {
						//Cogemos todas las peticiones de un mandamiento de esta forma para impedir que se nos visualicen dos Warrants iguales.
						JSONObject obn = (JSONObject) mapWarrant.getValue().get(i);
						JSONObject obj =  (JSONObject) obn.get(LEConstants.NODE);
						jsonArray.add(obj);
				}
				JSONObject jsonWarrant = new JSONObject();
				jsonWarrant.put(LEConstants.TEXT, mapWarrant.getKey());
				jsonWarrant.put(LEConstants.NODE, jsonArray);
				jsonWarrants.add(jsonWarrant);
			}
			
			jsonDiligenciaPrevia.put(LEConstants.TEXT, entrada.getKey());
			jsonDiligenciaPrevia.put(LEConstants.NODE, jsonWarrants);
			
			jsonLE.add(new JSONObject(jsonDiligenciaPrevia));
		}
		
		//Nodo base para que extjs sepa desde que nodo raiz leer.
		jsonConNombreLE.put(LEConstants.TEXT, nombreLE);
		jsonConNombreLE.put(LEConstants.NODE, jsonLE);
		
		JSONObject jsonFinal = new JSONObject();
		jsonFinal.put(LEConstants.NODE, jsonConNombreLE);
		
		Utiles.log.infoLog("Inicio de la escritura prematura del JSON tras haber ocupado un DVD");
		Utiles.log.debugLog("WARRANT_ID_XML : " + warrantIdXml + " - Nombre diligencia: " + nombreDiligencia);
		Utiles.log.debugLog("Contenido del Nodo de Warrant: " + jsonSolicitud);
		Utiles.log.debugLog("Contenido del Nodo de Solicitud: " + jsonRespuestas);
		
		Utiles.log.infoLog("Fin de la escritura prematura del JSON tras haber ocupado un DVD");
		
		return jsonFinal.toJSONString().replace("\\/", "/");
	}
	/**
	 * Metodo que escribe el Js en la ruta destino determinada.
	 * @param jsonString Json final que escribiremos en el fichero jsonJS.js
	 * @param fileUtilities
	 * @throws IOException
	 * @throws RdhiException
	 * @throws RdhiDAOException 
	 */
	private void writeJsFile(String jsonString) throws IOException, RdhiException, RdhiDAOException {
		Utiles.log.infoLog("Escribimos el fichero Javascript con el JSON");
		Utiles.log.debugLog("Json: " + jsonString);
		FileUtilities fileUtilities = new FileUtilities();
		try {
			fileUtilities.loadPathByPathType(PathConstants.PT_LE_RUTA_LEGAL_EVIDENCE, pathItem);
			HashMap<String, byte[]> ficheroJs = new HashMap<String, byte[]>();
			ficheroJs.put(LEConstants.JS_FILENAME, ("var json = " + jsonString + ";").getBytes());
			fileUtilities.writeFilesAfterLoad(ficheroJs);
			Utiles.log.debugLog("writeJsFile: Json a almacenar: " + jsonString);
		}catch(IOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (RdhiException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que escribe el Js en la ruta destino determinada.
	 * @param jsonString Json final que escribiremos en el fichero jsonJS.js
	 * @param fileUtilities
	 * @throws Exception 
	 */
	private void writeHTML() throws Exception {
		try {
			Utiles.log.infoLog("Escribimos el fichero HTML");
			
			String styleSheet = "<link rel='stylesheet' type='text/css' href='"+Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"Ext/ext-theme-neptune/resources/") + "'/>";
			
			String htmlContent = LEConstants.HTML_PRE + styleSheet + LEConstants.HTML_POST;
			
			FileUtilities fileUtilities = new FileUtilities();
		
			fileUtilities.loadPathByPathType(PathConstants.PT_LE_RUTA_LEGAL_EVIDENCE, pathItem);
			HashMap<String, byte[]> ficheroJs = new HashMap<String, byte[]>();
			ficheroJs.put(LEConstants.HTML_FILENAME, htmlContent.getBytes());
			fileUtilities.writeFilesAfterLoad(ficheroJs);
			
			Utiles.log.debugLog("writeHTML: HTML a almacenar: " + htmlContent);
			
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(LePeriodicTaskRunnable.class, "Error en la tarea periodica: "+e.getMessage(), e);
			throw e;
		}
	}

}