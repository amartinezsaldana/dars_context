package managers;

import hibernateBeans.HistoricalFlowStateBean;
import hibernateDaos.FlowStatesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.HiStatesDAO;
import hibernateDaos.HistoricalFlowStateDAO;
import hibernateDaos.SentRequestsDAO;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.HashMap;

import org.apache.commons.io.IOUtils;
import org.json.simple.JSONObject;

import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.HistoricalFlowStateConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomHistoricalFlowStateDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomUserActionsDAO;
import exceptions.RdhiDAOException;
import files.FileUtilities;
import files.PathItem;

/**
 * Manager que se encarga del manejo del histórico de una petición.
 * 
 */
public class HistoricalFlowStateMgr extends AbstractMgr {
	/**
	 * Metodo que crea un fichero de histórico.
	 * @param idPetition HI_REQUEST_ID
	 * @param status Indica en qué FLOW_STATE inicializamos el JSON ( Borrador - HIA , Enviado - HI1).
	 * @param moduleId MODULE_ID
	 * @param fileName FILE_NAME
	 * @param requestNumber requestNumber ( no se guarda en BBDD)
	 * @param user usuario( No se guarda en BBDD)
	 * @throws Exception
	 */
	private void createHistoricalFS(int idPetition, int moduleId, String fileName, String requestNumber, String user,String status) throws Exception {
		try {
			infoLog("Creando fichero de histórico");
			
			//Creamos la primera linea con el contenido que se ha recibido como argumento.
			JSONObject json = fillJSONObject(requestNumber,status,Utiles.formatDatetoGeneralizedTimeRDHI(new Date()),fileName,user);

			String path = "";

			PathItem pathItems = new PathItem();
			
			HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
			hMapFile.put(idPetition + "-" + moduleId + Constants.JSON_EXTENSION , json.toString().getBytes());
			
			FileUtilities fileUtilities = new FileUtilities();
			
			if(moduleId == AuditConstants.HIA_MODULE) {
				pathItems.loadHiAPathItembyReqNum(requestNumber);
				path = fileUtilities.writeFilesToPathByPathType(PathConstants.PT_HIA_HISTORICOS, hMapFile, pathItems);
			}else if(moduleId == AuditConstants.HI1_MODULE) {
				pathItems.loadHi1PathItembyPkId(idPetition);
				path = fileUtilities.writeFilesToPathByPathType(PathConstants.PT_HI1_HISTORICOS, hMapFile, pathItems);
			}
			debugLog("Insercion de histórico.FileName: "+fileName+".FilePath: " + path + ".ModuleId: "+ moduleId + ". HiRequestId: " + idPetition);
			// Insercion en BBDD del histórico de la nueva peticion generada.
			HistoricalFlowStateDAO hFlowStateDAO = new HistoricalFlowStateDAO();
			hFlowStateDAO.setFILE_NAME(idPetition + "-" + moduleId + Constants.JSON_EXTENSION);
			hFlowStateDAO.setFILE_PATH(path);
			hFlowStateDAO.setMODULE_ID(moduleId);
			hFlowStateDAO.setHI_REQUEST_ID(idPetition);

			hFlowStateDAO.insert(null, 0);
			
			infoLog("Histórico creado correctamente");
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que genera un nuevo fichero de histórico. Su estado sera obtenido de la tabla FLOW STATES
	 * @param idPetition HI_REQUEST_ID
	 * @param flowStateId Indica en qué FLOW_STATE inicializamos el JSON ( Borrador - HIA , Enviado - HI1).
	 * @param moduleId MODULE_ID
	 * @param fileName FILE_NAME
	 * @param requestNumber requestNumber ( no se guarda en BBDD)
	 * @param user usuario( No se guarda en BBDD)
	 * @throws Exception
	 */
	public void createHistoricalFSByFlowState(int idPetition,int flowStateId, int moduleId,String fileName, String requestNumber, String user) throws Exception {
		debugLog("Creando histórico por su FLOW_STATE: " + flowStateId);
		
		// Accedemos a BBDD para obtener la descripcion del flow state indicado
		FlowStatesDAO flowStates = new FlowStatesDAO();
		flowStates.setFLOW_STATE_ID(flowStateId);
		flowStates.select(null, 0);
		
		createHistoricalFS(idPetition, moduleId, fileName, requestNumber, user, flowStates.getFLOW_STATE_SHOW() + " - " + flowStates.getFLOW_STATE_DESC());
	}
	/**
	 * Metodo que genera un nuevo fichero de histórico. Su estado sera obtenido de la tabla USER_ACTIONS
	 * @param idPetition HI_REQUEST_ID
	 * @param moduleId MODULE_ID
	 * @param fileName FILE_NAME
	 * @param requestNumber requestNumber ( no se guarda en BBDD)
	 * @param user usuario( No se guarda en BBDD)
	 * @throws Exception
	 */
	public void createHistoricalFSByUserAction(int idPetition,String userActionAttr, int moduleId,String fileName, String requestNumber, String user) throws Exception {
		debugLog("Creando histórico por su USER_ACTIONS: " + userActionAttr);
		
		// Accedemos a BBDD para obtener la descripcion del user action indicado
		CustomUserActionsDAO userAction = new CustomUserActionsDAO();
		userAction.setUSER_ACTION_ATTR_NAME(userActionAttr);
		userAction.getSelectByUserActionAttrName();
		userAction.select(null,0);
		
		createHistoricalFS(idPetition, moduleId, fileName, requestNumber, user, userAction.getUSER_ACTION_DESC());
	}
	/**
	 * Metodo que genera un nuevo fichero de histórico. Su estado sera obtenido de la tabla HI_STATE 
	 * @param idPetition       Identificados de la peticion que ha actualizado su valor.
	 * @param hiStateId    Flow state, del que extraeremos de BBDD su descripcion
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @param moduleId Indica qué proyecto es HIA: AuditConstants.HIA_MODULE HI1: AuditConstants.HI1_MODULE
	 * @throws Exception
	 */
	public void createHistoricalFSByHiState(int idPetition,int hiStateId, int moduleId,String fileName, String requestNumber, String user) throws Exception {
		try {
			debugLog("Creando histórico por su HI_STATE: " + hiStateId);
			// Accedemos a BBDD para obtener la descripcion del hi state indicado
			HiStatesDAO hiStatesDao = new HiStatesDAO();
			hiStatesDao.setHI_STATE_ID(hiStateId);
			hiStatesDao.select(null, 0);
			
			createHistoricalFS(idPetition, moduleId, fileName, requestNumber, user, hiStatesDao.getHI_STATE_DESC());
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que actualiza el estado de una peticion
	 * @param id Identificador del histórico original.
	 * @param fileName FILE_NAME
	 * @param status Indica en qué FLOW_STATE inicializamos el JSON ( Borrador - HIA , Enviado - HI1).
	 * @param user usuario( No se guarda en BBDD)
	 * @param moduleId Modulo(HIA,HI1)
	 * @throws Exception
	 */
	public void updateHistoricalStatus(int id, String fileName, String status, String user, int moduleId) throws Exception {
		try {	
			infoLog("Actualizando fichero de histórico");
			//Creamos el JSON a insertar en el fichero de histórico ya existente
			JSONObject json = fillJSONObject(getRequestNumberByHistoricalFlowState(id, moduleId), status, Utiles.formatDatetoGeneralizedTimeRDHI(new Date()), fileName, user);
			//Localizamos el fichero de histórico
			File historicalFile = new File(getHistoricalFlowStatePath(id, moduleId));
			if (!historicalFile.exists()) {
				throw new NullPointerException("No se encuentra el fichero de histórico en la ruta que se encuentra en BBDD.");
			}
			//Escribimos el JSON al final del fichero.
			PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(historicalFile, true)));
			out.print(",\n" + json.toString());
			out.flush();
			out.close();
			infoLog("Actualización de fichero de histórico finalizada correctamente");
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Actualizamos el fichero de histórico ante un cambio de estado con la
	 * descripcion del hi state.
	 * 
	 * @param id       Identificados de la peticion que ha actualizado su valor.
	 * @param state    Flow state, del que extraeremos de BBDD su descripcion
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @param moduleId Indica qué proyecto es HIA: AuditConstants.HIA_MODULE HI1: AuditConstants.HI1_MODULE
	 * @throws Exception
	 */
	public void updateHistoricalStatusByHiState(int id, int state, String userName, String fileName, int moduleId) throws Exception {
		try {
				debugLog("Actualizando histórico por su HI_STATE: " + state);

				// Accedemos a BBDD para obtener la descripcion del hi state indicado
				HiStatesDAO hiStatesDao = new HiStatesDAO();
				hiStatesDao.setHI_STATE_ID(state);
				hiStatesDao.select(null, 0);
				
				updateHistoricalStatus(id, fileName, hiStatesDao.getHI_STATE_DESC(),userName,moduleId);
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Actualizamos el fichero de histórico ante un cambio de estado con la
	 * descripcion del hi state para el Modulo de HI1
	 * 
	 * @param id       Identificados de la peticion que ha actualizado su valor.
	 * @param state    Flow state, del que extraeremos de BBDD su descripcion
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @param moduleId Indica qué proyecto es HIA: AuditConstants.HIA_MODULE HI1: AuditConstants.HI1_MODULE
	 * @throws Exception
	 */
	public void updateHistoricalStatusByHiStateForHi1(int id, int state, String userName, String fileName, int moduleId, int hi1FileTypeId) throws Exception {
		
		String desc = null;
		
		try {
				debugLog("Actualizando histórico por su HI_STATE: " + state);

				// Accedemos a BBDD para obtener la descripcion del hi state indicado
				HiStatesDAO hiStatesDao = new HiStatesDAO();
				hiStatesDao.setHI_STATE_ID(state);
				hiStatesDao.select(null, 0);
				//Solo se usa en este estado
				if (state == Constants.SENT_TO_CSP){
					switch(hi1FileTypeId){
					 case 1:
						desc = "Petición de Alta enviada";
						break;
					 case 2: 
						 desc = "Petición de Prórroga enviada";
						 break;
					 case 3:
						 desc = "Petición de Cese enviada";
						 break;
					}
					
				} else {
					desc = hiStatesDao.getHI1_STATE_SHOW();
				}
				
				updateHistoricalStatus(id, fileName, desc, userName, moduleId);
				 
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Actualizamos el fichero de histórico ante un cambio de estado con la
	 * descripcion del flow state.
	 * 
	 * @param id       Identificados de la peticion que ha actualizado su valor.
	 * @param state    Flow state, del que extraeremos de BBDD su descripcion
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @param moduleId Indica qué proyecto es HIA: AuditConstants.HIA_MODULE HI1: AuditConstants.HI1_MODULE
	 * @throws Exception
	 */
	public void updateHistoricalStatusByFlowState(int id, int state,String userName , String fileName, int moduleId) throws Exception {
		try {
				debugLog("Creando histórico por su FLOW_STATE: " + state);

				// Accedemos a BBDD para obtener la descripcion del flow state indicado
				FlowStatesDAO flowStates = new FlowStatesDAO();
				flowStates.setFLOW_STATE_ID(state);
				flowStates.select(null, 0);
				
				updateHistoricalStatus(id, fileName, flowStates.getFLOW_STATE_DESC(),userName,moduleId);
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Actualizamos el fichero de histórico ante un cambio de estado con la
	 * descripcion del user_action
	 * 
	 * @param id       Identificados de la peticion que ha actualizado su valor.
	 * @param state    User action, del que extraeremos de BBDD su nombre
	 * @param fileName Nombre del fichero que hemos generado (gstmsg , cclmsg)
	 * @throws Exception
	 */
	public void updateHistoricalStatusForHi1ByUserAction(int id, String state, String fileName, String user, int moduleId, int hi1FileTypeId) throws Exception {
		
		try {
			
			String desc = null;
			
			debugLog("Creando histórico por su USER_ACTIONS: " + state);
			
			if (state == ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC){
				
				switch(hi1FileTypeId){
				case 1:
					desc = "Petición de Alta confirmada";
					break;
				case 2:
					desc = "Petición de Prórroga confirmada";
					break;
				case 3: 
					desc = "Petición de Cese confirmada";
					break;
				}
				
			} else if (state == ADConstants.ACC_ROL_ILC_EDITAR_PET){
				
				switch(hi1FileTypeId){
				case 1:
					desc = "Petición de Alta editada";
					break;
				case 2:
					desc = "Petición de Prórroga editada";
					break;
				case 3: 
					desc = "Petición de Cese editada";
					break;
				}
				
			} else if (state == ADConstants.ACC_ROL_ILC_BORRAR_PET){
				
				switch(hi1FileTypeId){
				case 1:
					desc = "Petición de Alta eliminada";
					break;
				case 2:
					desc = "Petición de Prórroga eliminada";
					break;
				case 3: 
					desc = "Petición de Cese eliminada";
					break;
				}
				
			} else if (state == ADConstants.ACC_ROL_MJ_RECHAZAR_PET_ILC){
				
				switch(hi1FileTypeId){
				case 1:
					desc = "Petición de Alta rechazada";
					break;
				case 2:
					desc = "Petición de Prórroga rechazada";
					break;
				case 3: 
					desc = "Petición de Cese rechazada";
					break;
				}
				
			} else {
				// Recogemos el objeto de User Actions para extraer la descripcion
				CustomUserActionsDAO userAction = new CustomUserActionsDAO();
				userAction.setUSER_ACTION_ATTR_NAME(state);
				userAction.getSelectByUserActionAttrName();
				userAction.select(null,0);
				desc = userAction.getUSER_ACTION_DESC();
			}

			updateHistoricalStatus(id, fileName, desc, user, moduleId);
				
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Metodo que nos devuelve el contenido del fichero de histórico.
	 * @param sentRequestPkId Identificador unico del Sent Request
	 * @param moduleId Modulo(HIA, HI1)
	 * @throws RdhiDAOException
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @return Devuelve el contenido del Historico
	 */
	public String readHistoricalFlowState(int sentRequestPkId,int moduleId) throws RdhiDAOException, IOException {

		try {
			infoLog("Leyendo fichero de histórico");
			File historicalFile = new File(getHistoricalFlowStatePath(sentRequestPkId,moduleId));

			return IOUtils.toString(new FileInputStream(historicalFile));
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que nos devuelve la ruta del fichero de histórico.
	 * @param pkId Identificador unico de la peticion
	 * @param moduleId Modulo ( HIA, HI1)
	 * @return Ruta del fichero de historico.
	 * @throws RdhiDAOException
	 */
	public String getHistoricalFlowStatePath(int pkId,int moduleId) throws RdhiDAOException {
		try {
			infoLog("Obteniendo ruta del fichero de histórico");
			debugLog("PkId: " + pkId + "- Modulo: "+ moduleId);
			CustomHistoricalFlowStateDAO hFlowStateDAO = new CustomHistoricalFlowStateDAO();
			hFlowStateDAO.setHI_REQUEST_ID(pkId);
			hFlowStateDAO.setMODULE_ID(moduleId);
			HistoricalFlowStateBean historicalBean = (HistoricalFlowStateBean) hFlowStateDAO.getBeanObject(hFlowStateDAO.getSelectByHiRequestId(), 0);
			debugLog("Ruta: " + historicalBean.getFILE_PATH() + historicalBean.getFILE_NAME());
			return historicalBean.getFILE_PATH() + historicalBean.getFILE_NAME();
		}catch(RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que nos devuelve el REQUEST_NUMBER a partir de los campos HI_REQUEST_PK_ID y el MODULEID histórico.
	 * @param pkId Identificador de la peticion a la que hace referencia el histórico
	 * @param moduleId Modulo ( HIA,HI1)
	 * @return Devuelve el request_number del nombre de un fichero de historico
	 * @throws Exception 
	 */
	private String getRequestNumberByHistoricalFlowState(int pkId,int moduleId) throws Exception {
		try {
			String query;
			infoLog("Obteniendo request number a partir del histórico");
			debugLog("PkId: " + pkId + "- Modulo: "+ moduleId);
			if(moduleId == AuditConstants.HI1_MODULE) {
				CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
				Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
				
				query = customHi1RequestsDAO.getSelectFromRequestPkId(pkId);
				hi1RequestsDAO.getBean(null, query, 0);
				
				return hi1RequestsDAO.getLIID();
			}else if(moduleId == AuditConstants.HIA_MODULE) {
				CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
				SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
				
				query = customSentRequestsDAO.getSelectFromSentRequestPkId(pkId);
				sentRequestsDAO.getBean(null, query, 0);

				return sentRequestsDAO.getREQUEST_NUMBER();
			}else {
				throw new Exception("Se ha recibido una peticion con un moduleId no soportado");
			}
		}catch(RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Metodo que actualiza la localizacion del histórico.
	 * @param pkId Identificador de la peticion a la que hace referencia el histórico
	 * @param moduleId Modulo de la peticion
	 * @param destPath Localizacion de destino
	 * @param destName Nombre en el destino
	 * @throws RdhiDAOException
	 */
	public void setHistoricalFlowStatePath(int pkId,int moduleId, String destPath, String destName) throws RdhiDAOException {
		try {
			CustomHistoricalFlowStateDAO hFlowStateDAO = new CustomHistoricalFlowStateDAO();
			String updateQuery = hFlowStateDAO.getUpdatePathByHiRequestId(pkId,moduleId ,destPath, destName);
			debugLog("Query actualización Path del histórico para el fichero:" + pkId + "- Modulo"+ moduleId+ "." + updateQuery);
			hFlowStateDAO.getBeanObject(updateQuery, 0);
		}catch(RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	@SuppressWarnings("unchecked")
	/**
	 * Metodo que rellena el JSON que se inserta en el histórico.
	 * @param requestNumber
	 * @param estado
	 * @param fechaModEstado
	 * @param nombreFichero
	 * @param usuario
	 * @return
	 */
	private JSONObject fillJSONObject(String requestNumber,String estado, String fechaModEstado, String nombreFichero, String usuario) {
		debugLog("JSON. Request Number: " + requestNumber + "-Estado: " + estado + "-FechaModEstado: " + fechaModEstado + "-NombreFichero: " + nombreFichero + "-Usuario: " + usuario );
		JSONObject json = new JSONObject();
		json.put(HistoricalFlowStateConstants.REQUEST_NUMBER, requestNumber);
		json.put(HistoricalFlowStateConstants.ESTADO , estado);
		json.put(HistoricalFlowStateConstants.FECHA_MOD_ESTADO,fechaModEstado);
		json.put(HistoricalFlowStateConstants.NOMBRE_FICHERO, nombreFichero);
		json.put(HistoricalFlowStateConstants.USUARIO, usuario);
		return json;
	}
	
}