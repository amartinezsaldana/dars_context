package managers;

import hibernateBeans.SentRequestsBean;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomSentRequestsForTreeDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.SENT_REQUESTS
 *
 */
public class SentRequestsTreeMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	/**
	 * Metodo que carga las solicitudes pertenecientes a una diligencia previa
	 *  
	 * @param req
	 * @param diligPrevId
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadSentRequests(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI(DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
//			filtros.add(f);
//			
//			//id del usuario seleccionado
//			int selectedUserId = Utiles.getParameterInt(req, "selectedUserId", 0);
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			UsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserId);
//
//			UsersBean connectedUserBean  = UserSessionMgr.getUserBean(req);
//			String query = customSentRequestsDAO.getSelectSRForAssignedTree(filtros, selectedUserBean.getCOD_GRUPO(), selectedUserBean.getUSER_ID(), diligPrevId, selectedUserBean.getROLE_ID());
//			
//			Utiles.log.infoLog("getSelectSRForAssignedTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}
	public boolean existDrRequests(HttpServletRequest req, String userName) throws RdhiManagerException{
		Vector beans = new Vector();
		boolean exists = false;
		
		try 
		{
			infoLog("Comprobando si existen peticiones de DR para el mandamiento");
	
			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);
			
			//ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			String query = customSentRequestsDAO.getSelectSRForAvailablesTree(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectSRForAvailablesTree(): "+query);
			beans = customSentRequestsDAO.getVectorBeans(query, 0);
			
			if (beans.size() > 0){
				exists = true;
			}
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return exists;
	}
	
	/**
	 * Carga del arbol de peticiones disponibles para el usuario superadmin
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadSentRequestsForTree(HttpServletRequest req, String userName) throws RdhiManagerException{
		
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);
			
			//ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			String query = customSentRequestsDAO.getSelectSRForAvailablesTree(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectSRForAvailablesTree(): "+query);
			
			beans = customSentRequestsDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			
			infoLog("Solicitudes cargadas correctamente");
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}
	
	/**
	 * Carga del arbol de peticiones disponibles para el usuario superadmin
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	/*public String loadSentRequestsAssigned(HttpServletRequest req) throws RdhiManagerException{
		
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//id del usuario seleccionado
			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
			String query = customSentRequestsDAO.getSelectSRForAvailablesTree(filtros, selectedUserName, warrantId);
			
			Utiles.log.infoLog("getSelectSRForAvailablesTree(): "+query);
			
			beans = customSentRequestsDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			
			infoLog("Solicitudes cargadas correctamente");
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}*/
	
	public String loadSentRequestsWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException{
		
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);
			
			//id del usuario seleccionado
//			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			ADUsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserName);
			String query = customSentRequestsDAO.getSelectSRForAvailablesTreeWithPermissions(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectSRForAvailablesTreeWithPermissions(): "+query);
			
			beans = customSentRequestsDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			
			infoLog("Solicitudes cargadas correctamente");
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}
	
	/*public String loadGroupsFromSentRequestWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException{
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando grupos para las peticiones con permisos especiales del usuario "+userName);
	
			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//id del usuario seleccionado
//			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			ADUsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserName);
			String query = customSentRequestsDAO.getSelectGroupsWithPermissions(filtros, userName);
			
			Utiles.log.infoLog("getSelectGroupsWithPermissions(): "+query);
			
			beans = customSentRequestsDAO.getVectorBeans(query, 0);
			
			//Crear vector OU con los grupos de las peticiones
			Vector<ADOrgUnitBean> groupList = new Vector<ADOrgUnitBean>();
			HashMap<String, ADOrgUnitBean> requestList = new HashMap<String, ADOrgUnitBean>();
			SentRequestsBean srBean = null;
			ADOrgUnitBean ouGroup = null;
			
			for (int i = 0; i < beans.size(); ++i){
				ouGroup = new ADOrgUnitBean();
				srBean = (SentRequestsBean)beans.get(i);
				//Siempre tendra hijos, pq hay peticiones con permisos especiales en estos grupos
				ouGroup.setOU_HAS_CHILDS(true);
				ouGroup.setDN_NAME(srBean.getCOD_GRUPO());
				ouGroup.setOU_NAME(ADUtiles.getDnPath(srBean.getCOD_GRUPO()));
				ouGroup.setOU_LEVEL(Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")));
				//groupList.add(ouGroup);
				requestList.put(srBean.getCOD_GRUPO(), ouGroup);
			}
		
			groupList = new Vector<ADOrgUnitBean>(requestList.values());
			responseMgr = ObjectSerializer.getJsonStore("registros", groupList,groupList.size());
			
			infoLog("Grupos obtenidos correctamente");
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}*/
	
	public void addExtraPermissions(String selectedUser, int isExtraPerm, int elementId, String connectedUserName, String connectedUserGroup) throws RdhiDAOException, RdhiManagerException{
		//obtenemos las peticiones para este mandamiento
		//hay q tener en cuenta si es de permisos especiales, para solo cargar los q podemos ver
		debugLog("Añadiendo permisos (CD) para el usuario "+selectedUser);
		UserReqPermissionsMgr userReqPermissionsMgr = new UserReqPermissionsMgr();
		CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
		String query = "";
		
		if (isExtraPerm == 0){
			query = customSentRequestsDAO.getSelectFromWarrantPkId(elementId);
		}
		else {
			query = customSentRequestsDAO.getSelectFromWarrantWithPermPkId(elementId);
		}
		debugLog("Obtener peticiones pertenecientes al mandamiento: "+query);
		SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
		Vector<SentRequestsBean> beans = sentRequestsDAO.getVectorBeans(query, 0);
		for (int i = 0; i < beans.size(); ++i){
			infoLog("-- Procedemos a cambiar los permisos para la petición "+beans.get(i).getSENT_REQUEST_PK_ID()+" para el usuario "+selectedUser);
			userReqPermissionsMgr.addSentRequestsPermissions(beans.get(i).getSENT_REQUEST_PK_ID(), selectedUser, connectedUserName, connectedUserGroup);
		}
	}
	
	public void deleteExtraPermissions(String selectedUser, int isExtraPerm, int elementId, String connectedUserName, String connectedUserGroup) throws RdhiDAOException, RdhiManagerException{
		debugLog("Eliminando permisos (CD) para el usuario "+selectedUser);
		UserReqPermissionsMgr userReqPermissionsMgr = new UserReqPermissionsMgr();
		CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
		String query = "";
		
		if (isExtraPerm == 0){
			query = customSentRequestsDAO.getSelectFromWarrantPkId(elementId);
		}
		else {
			query = customSentRequestsDAO.getSelectFromWarrantWithPermPkId(elementId);
		}
		
		debugLog("Obtener peticiones pertenecientes al mandamiento: "+query);
		SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
		Vector<SentRequestsBean> beans = sentRequestsDAO.getVectorBeans(query, 0);
		for (int i = 0; i < beans.size(); ++i){
			infoLog("-- Procedemos a cambiar los permisos para la petición "+beans.get(i).getSENT_REQUEST_PK_ID()+" para el usuario "+selectedUser);
			userReqPermissionsMgr.deleteSentRequestsPermissions(beans.get(i).getSENT_REQUEST_PK_ID(), selectedUser, connectedUserName, connectedUserGroup);
		}
	}
	

	/**
	 * Carga del arbol de peticiones disponibles para el usuario Admin
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadAdminSentRequestsForAvailables(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes del administrador de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
//			filtros.add(f);
//			
//			UsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
//			String query = customSentRequestsDAO.getSelectSRForAdminAvailablesTree(filtros, connectedUserBean, diligPrevId);
//			
//			Utiles.log.infoLog("getSelectSRForAdminAvailablesTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}

	/**
	 * Carga del arbol de peticiones disponibles para el usuario supervisor
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadSuperUserSentRequestsForAvailables(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes del supervisor de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI(CustomSupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+GruposDAO.ALIAS+".COD_GRUPO,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
//			filtros.add(f);
//			
//			UsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
//			
//			String query = customSentRequestsDAO.getSelectSRForSuperUserAvailablesTree(filtros, connectedUserBean, diligPrevId);			
//			Utiles.log.infoLog("getSelectSRForSuperUserAvailablesTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}

	/**
	 * Carga del arbol de peticiones disponibles para el arbol con raiz organizacion para el usuario superAdmin
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadOrgTreeSentRequestsForAvailables(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomSentRequestsForTreeDAO.TABLA);
//			filtros.add(f);
//			
//			UsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
//			String query = customSentRequestsDAO.getOrgTreeSelectSRForAvailablesTree(filtros, connectedUserBean.getUSER_ID(), diligPrevId);
//			
//			Utiles.log.infoLog("getOrgTreeSelectSRForAvailablesTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}

	/**
	 *  Carga del arbol de peticiones disponibles para el arbol con raiz organizacion para el usuario Admin
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
//	public String loadOrgTreeAdminSentRequestsForAvailables(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes del administrador de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomSentRequestsForTreeDAO.TABLA);
//			filtros.add(f);
//			
//			UsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
//			String query = customSentRequestsDAO.getOrgTreeSelectSRForAdminAvailablesTree(filtros, connectedUserBean, diligPrevId);
//			
//			Utiles.log.infoLog("getOrgTreeSelectSRForAdminAvailablesTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}
	

//	public String loadOrgTreeAssignedSentRequests(HttpServletRequest req) throws RdhiManagerException{
//		
//		Vector beans = new Vector();
//		String responseMgr = null;
//		
//		try 
//		{
//			infoLog("Cargando solicitudes de la BBDD que pertenecen a la diligencia previa seleccionada");
//	
//			CustomSentRequestsForTreeDAO customSentRequestsDAO = new CustomSentRequestsForTreeDAO();
//			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customSentRequestsDAO.getTabla());
//			
//			int diligPrevId = Utiles.getParameterInt(req, "nodeId", 0);
//			String filtro = Utiles.getParameter(req, "filterParam", "");
//			FiltroRDHI f = new FiltroRDHI("ORGANIZACION.ORGANIZACION_NOMBRE,UNIDAD.UNIDAD_NOMBRE,ESPECIALIDAD.ESPECIALIDAD_NOMBRE," +
//					"SUPERGRUPOS.SUPERGRUPO_NOMBRE,GRUPOS.COD_GRUPO,"+CustomSentRequestsForTreeDAO.ALIAS+".REQUEST_NUMBER,"+CustomDiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME", 
//					filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, CustomSentRequestsForTreeDAO.TABLA);
//			filtros.add(f);
//			
//			//id del usuario seleccionado
//			int selectedUserId = Utiles.getParameterInt(req, "selectedUserId", 0);
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			UsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserId);
//			
//			String query = customSentRequestsDAO.getOrgSelectSRAssignedTree(filtros, selectedUserBean.getCOD_GRUPO(), selectedUserBean.getUSER_ID(), diligPrevId, selectedUserBean.getROLE_ID());
//			
//			Utiles.log.infoLog("getOrgSelectSRAssignedTree(): "+query);
//			
//			beans = customSentRequestsDAO.getVectorBeans(query, 0);
//		
//			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
//			
//			infoLog("Solicitudes cargadas correctamente");
//				
//		} 
//		catch (ParamRequestException e)
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (RdhiDAOException e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		} 
//		
//		return responseMgr;
//	}
	
	
}