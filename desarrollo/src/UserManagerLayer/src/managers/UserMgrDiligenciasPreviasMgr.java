package managers;

import hibernateBeans.AdUsersBean;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomDiligenciasPreviasDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class UserMgrDiligenciasPreviasMgr extends AbstractMgr {
	/**
	 * Método para cargar las diligencias previas del árbol de solicitudes asignadas.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadDiligenciasPrevias(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//
//			//id del usuario seleccionado
//			int selectedUserId = Utiles.getParameterInt(req, "selectedUserId", 0);
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			UsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserId);			
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupo(filtros, selectedUserBean.getCOD_GRUPO(), selectedUserBean.getUSER_ID(), codGrupo);
//			
//			Utiles.log.infoLog("getSelectFromCodGrupo(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
	
	/**
	 * Metodo para cargar las diligencias previas en los arboles
	 */
	public String loadDiligenciasPreviasForTree(HttpServletRequest req, String userName) throws RdhiManagerException {
		String responseMgr = null;
		Vector beans = new Vector();
		//Set beansList = new HashSet();
		
		try {
			infoLog("Cargando diligencias previas del grupo seleccionado");
			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customDiligenciasPreviasDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			/*if (null != filtro && !filtro.isEmpty()){
				FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
				
				//String userName = UserSessionMgr.getUserName(req);
				CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
				String groupList = cacheUserGroupsMgr.getUserGroupList(userName);
				
				f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", groupList, FiltroRDHI.STRING, FiltroRDHI.IN, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
			}
			else{*/
			if (null != filtro && !filtro.isEmpty()){
				FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);				
			}
			else{
				//Obtenemos el codigo del grupo a expandir
				String codGrupo = Utiles.getParameter(req, "nodeId");
				
				FiltroRDHI f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
			}
			//}
			
			//Se pasa el grupo que se va a expandir
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userName);
			int userDbId = 0;
			if(dbUserBean!= null){
				userDbId = dbUserBean.getAD_USER_PK_ID();
			}
			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForAvailablesTree(filtros, userName, userDbId);
			
			Utiles.log.infoLog("getSelectFromCodGrupoForAvailablesTree(): "+query);
			
			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
			
			//Obtenemos las diligencias previas para ilc
			/*query = customDiligenciasPreviasDAO.getIlcSelectFromCodGrupoForAvailablesTree(filtros, connectedUser.getUSER_NAME());
			Utiles.log.infoLog("getIlcSelectFromCodGrupoForAvailablesTree(): "+query);
			beansList.addAll(customDiligenciasPreviasDAO.getSetBeans(query, 0));*/		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			
			infoLog("Diligencias previas cargadas correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		/*try {
			infoLog("Cargando diligencias previas del grupo seleccionado");
			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			//Obtenemos el codigo del grupo a expandir
			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
			filtros.add(f);
			
			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
			filtros.add(f);

			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
			//Se pasa el grupo que se va a expandir
			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForAvailablesTree(filtros, connectedUser.getUSER_ID());
			
			Utiles.log.infoLog("getSelectFromCodGrupoForAvailablesTree(): "+query);
			
			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Diligencias previas cargadas correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}*/
		
		return responseMgr;
	}
	
	/*public String loadDiligenciasPreviasAssigned(HttpServletRequest req) throws RdhiManagerException {
		String responseMgr = null;
		Vector beans = new Vector();
		
		try {
			infoLog("Cargando diligencias previas del grupo seleccionado");
			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customDiligenciasPreviasDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			//id del usuario seleccionado
			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
			if (null != filtro && !filtro.isEmpty()){
				FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
				
				CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
				String groupList = cacheUserGroupsMgr.getUserGroupList(selectedUserName);
				f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", groupList, FiltroRDHI.STRING, FiltroRDHI.IN, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
			}
			else{
				//Obtenemos el codigo del grupo a expandir
				String codGrupo = Utiles.getParameter(req, "nodeId");
				
				FiltroRDHI f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
			}

			//Se pasa el grupo que se va a expandir
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			ADUsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserName);
			
			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForAvailablesTree(filtros, selectedUserName);
			
			Utiles.log.infoLog("getSelectFromCodGrupoForAvailablesTree(): "+query);
			
			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Diligencias previas cargadas correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}*/
		
		/*try {
			infoLog("Cargando diligencias previas del grupo seleccionado");
			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			//Obtenemos el codigo del grupo a expandir
			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
			filtros.add(f);
			
			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
			filtros.add(f);

			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
			//Se pasa el grupo que se va a expandir
			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForAvailablesTree(filtros, connectedUser.getUSER_ID());
			
			Utiles.log.infoLog("getSelectFromCodGrupoForAvailablesTree(): "+query);
			
			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Diligencias previas cargadas correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}*/
		
		/*return responseMgr;
	}*/
	
	/**
	 * Metodo para cargar las diligencias previas en los arboles de permisos especiales
	 */
	public String loadDiligenciasPreviasWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException {
		String responseMgr = null;
		Vector beans = new Vector();
		
		try {
			infoLog("Cargando diligencias previas del grupo seleccionado");
			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customDiligenciasPreviasDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
//			if (null != filtro && !filtro.isEmpty()){
				FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
				
//				CacheUserGroupsMgr cacheUserGroupsMgr = new CacheUserGroupsMgr();
//				String groupList = cacheUserGroupsMgr.getUserGroupList(userName);
//				f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", groupList, FiltroRDHI.STRING, FiltroRDHI.IN, DiligenciasPreviasDAO.TABLA);
//				filtros.add(f);
//			}
//			else{
				//Obtenemos el codigo del grupo a expandir
				String codGrupo = Utiles.getParameter(req, "nodeId");
				
				f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, DiligenciasPreviasDAO.TABLA);
				filtros.add(f);
//			}
			

			//Se pasa el grupo que se va a expandir
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userName);
			int userDbId =0;
			if(dbUserBean!= null){
				userDbId = dbUserBean.getAD_USER_PK_ID();
			}
			String query = customDiligenciasPreviasDAO.getSelectWithPermissionsForAvailablesTree(filtros, userName, userDbId);
			
			Utiles.log.infoLog("getSelectWithPermissionsForAvailablesTree(): "+query);
			
			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Diligencias previas cargadas correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
		
	/**
	 * Método para cargar las diligencias previas del arbol de peticiones disponibles para el usuario administrador.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadAdminDiligenciasPreviasAvailables(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
//			filtros.add(f);
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForAdminAvailablesTree(filtros, connectedUser);
//			
//			Utiles.log.infoLog("getSelectFromCodGrupoForAdminAvailablesTree(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
	
	/**
	 * Método para cargar las diligencias previas del arbol de peticiones disponibles para el usuario supervisor.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadSuperUserDiligenciasPreviasAvailables(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, DiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
//			filtros.add(f);
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			
//			String query = customDiligenciasPreviasDAO.getSelectFromCodGrupoForSuperUserAvailablesTree(filtros, connectedUser);			
//			Utiles.log.infoLog("getSelectFromCodGrupoForSuperUserAvailablesTree(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
	
	/**
	 * Método para cargar las diligencias previas del arbol de peticiones disponibles con raiz organizacion
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadOrgTreeDiligenciasPreviasAvailables(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomDiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
//			filtros.add(f);
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			String query = customDiligenciasPreviasDAO.getOrgTreeSelectFromCodGrupoForAvailablesTree(filtros, connectedUser.getUSER_ID());
//			
//			Utiles.log.infoLog("getOrgTreeSelectFromCodGrupoForAvailablesTree(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
		
//	public String loadOrgTreeAdminDiligenciasPreviasAvailables(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomDiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//			
//			f = new FiltroRDHI(GruposDAO.ALIAS+".COD_GRUPO", codGrupo, FiltroRDHI.STRING, FiltroRDHI.IGUAL, GruposDAO.TABLA);
//			filtros.add(f);
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
//			String query = customDiligenciasPreviasDAO.getOrgTreeSelectFromCodGrupoForAdminAvailablesTree(filtros, connectedUser);
//			
//			Utiles.log.infoLog("getOrgTreeSelectFromCodGrupoForAdminAvailablesTree(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
	
	
	/**
	 * Método apra cargar las diligencias previas del arbol de peticiones asignadas con raiz organizacion
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadOrgTreeAssignedDiligenciasPrevias(HttpServletRequest req) throws RdhiManagerException {
//		String responseMgr = null;
//		Vector beans = new Vector();
//		
//		try {
//			infoLog("Cargando diligencias previas del grupo seleccionado");
//			CustomGruposDAO customGruposDAO = new CustomGruposDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customGruposDAO.getTabla());
//			
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			//Obtenemos el codigo del grupo a expandir
//			String codGrupo = Utiles.getParameter(req, "nodeId", "0");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomDiligenciasPreviasDAO.TABLA);
//			filtros.add(f);
//
//			//id del usuario seleccionado
//			int selectedUserId = Utiles.getParameterInt(req, "selectedUserId", 0);
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			UsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserId);			
//
//			CustomDiligenciasPreviasDAO customDiligenciasPreviasDAO = new CustomDiligenciasPreviasDAO();
//			//Se pasa el grupo que se va a expandir
//			String query = customDiligenciasPreviasDAO.getOrgSelectDiligPrevFromCodGrupo(filtros,codGrupo , selectedUserBean);
//			
//			Utiles.log.infoLog("getOrgSelectDiligPrevFromCodGrupo(): "+query);
//			
//			beans = customDiligenciasPreviasDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			infoLog("Diligencias previas cargadas correctamente.");
//		} catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		
//		return responseMgr;
//	}
	
	
}
