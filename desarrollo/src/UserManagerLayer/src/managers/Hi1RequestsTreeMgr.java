package managers;

import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomHi1RequestsForTreeDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class Hi1RequestsTreeMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	public boolean existIlcRequests(HttpServletRequest req, String userName) throws RdhiManagerException{
		Vector beans = new Vector();
		boolean exists = false;
		
		try 
		{
			infoLog("Comprobando si existen peticiones de ILC para el mandamiento");
	
			CustomHi1RequestsForTreeDAO customHi1RequestsDAO = new CustomHi1RequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customHi1RequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, Hi1RequestsDAO.TABLA);
			filtros.add(f);
			
			//ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			String query = customHi1RequestsDAO.getSelectIlcForAvailablesTree(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectIlcForAvailablesTree(): "+query);
			
			beans = customHi1RequestsDAO.getVectorBeans(query, 0);
			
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
	public String loadIlcRequestsForTree(HttpServletRequest req, String userName) throws RdhiManagerException{
		
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomHi1RequestsForTreeDAO customHi1RequestsDAO = new CustomHi1RequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customHi1RequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, Hi1RequestsDAO.TABLA);
			filtros.add(f);
			
			//ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			String query = customHi1RequestsDAO.getSelectIlcForAvailablesTree(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectIlcForAvailablesTree(): "+query);
			
			beans = customHi1RequestsDAO.getVectorBeans(query, 0);
		
			//Usamos un metodo para excluir la columna SYSTEM_USERS al convertirlo a Json
			responseMgr = ObjectSerializer.getJsonStoreExceptSystemUser("registros", beans,beans.size());
			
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
	 * Metodo que carga las peticiones de ILC con permisos especiales
	 */
	public String loadIlcRequestsWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException{
		
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomHi1RequestsForTreeDAO customHi1RequestsDAO = new CustomHi1RequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customHi1RequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");

			FiltroRDHI f = new FiltroRDHI(Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, Hi1RequestsDAO.TABLA);
			filtros.add(f);
						
			//ADUsersBean connectedUserBean = UserSessionMgr.getUserBean(req);
			String query = customHi1RequestsDAO.getSelectIlcWithPermissionsTree(filtros, userName, warrantId);
			
			Utiles.log.infoLog("getSelectIlcWithPermissionsTree(): "+query);
			
			beans = customHi1RequestsDAO.getVectorBeans(query, 0);
		
			//Usamos un metodo para excluir la columna SYSTEM_USERS al convertirlo a Json
			responseMgr = ObjectSerializer.getJsonStoreExceptSystemUser("registros", beans,beans.size());
			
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
	
	/*public String loadIlcRequestsAssigned(HttpServletRequest req) throws RdhiManagerException{
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando solicitudes de la BBDD que pertenecen al mandamiento seleccionado");
	
			CustomHi1RequestsForTreeDAO customHi1RequestsDAO = new CustomHi1RequestsForTreeDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customHi1RequestsDAO.getTabla());
			
			int warrantId = Utiles.getParameterInt(req, "nodeId", 0);
			String filtro = Utiles.getParameter(req, "filterParam", "");
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//id del usuario seleccionado
			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
			String query = customHi1RequestsDAO.getSelectIlcForAvailablesTree(filtros, selectedUserName, warrantId);
			
			Utiles.log.infoLog("getSelectIlcForAvailablesTree(): "+query);
			
			beans = customHi1RequestsDAO.getVectorBeans(query, 0);
		
			responseMgr = ObjectSerializer.getJsonStoreExceptSystemUser("registros", beans,beans.size());
			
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
	
	public void addExtraPermissions(String selectedUser, int isExtraPerm, int elementId, String connectedUserName, String connectedUserGroup) throws RdhiDAOException, RdhiManagerException{
		//obtenemos las peticiones para este mandamiento
		//hay q tener en cuenta si es de permisos especiales, para solo cargar los q podemos ver
		debugLog("Añadiendo permisos (ILC) para el usuario "+selectedUser);
		CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
		UserReqPermissionsMgr userReqPermissionsMgr = new UserReqPermissionsMgr();
		
		String query = "";
		if (isExtraPerm == 0){
			query = customHi1RequestsDAO.getSelectFromWarrantPkId(elementId);
		}
		else {
			query = customHi1RequestsDAO.getSelectFromWarrantWithPermPkId(elementId);
		}
		debugLog("Obtener peticiones pertenecientes al mandamiento: "+query);
		
		Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
		Vector<Hi1RequestsBean> beansIlc = hi1RequestsDAO.getVectorBeans(query, 0);
		for (int i = 0; i < beansIlc.size(); ++i){
			infoLog("-- Procedemos a cambiar los permisos para la petición "+beansIlc.get(i).getHI1_REQUEST_PK_ID()+" para el usuario "+selectedUser);
			userReqPermissionsMgr.addHi1RequestsPermissions(beansIlc.get(i).getHI1_REQUEST_PK_ID(), selectedUser, connectedUserName, connectedUserGroup);
		}
	}
	
	public void deleteExtraPermissions(String selectedUser, int isExtraPerm, int elementId, String connectedUserName, String connectedUserGroup) throws RdhiDAOException, RdhiManagerException{
		debugLog("Eliminando permisos (ILC) para el usuario "+selectedUser);
		UserReqPermissionsMgr userReqPermissionsMgr = new UserReqPermissionsMgr();
		CustomHi1RequestsDAO customHi1RequestsDAO = new CustomHi1RequestsDAO();
		String query = "";
		
		if (isExtraPerm == 0){
			query = customHi1RequestsDAO.getSelectFromWarrantPkId(elementId);
		}
		else {
			query = customHi1RequestsDAO.getSelectFromWarrantWithPermPkId(elementId);
		}
		debugLog("Obtener peticiones pertenecientes al mandamiento: "+query);
		
		Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
		Vector<Hi1RequestsBean> beansIlc = hi1RequestsDAO.getVectorBeans(query, 0);
		for (int i = 0; i < beansIlc.size(); ++i){
			infoLog("-- Procedemos a cambiar los permisos para la petición "+beansIlc.get(i).getHI1_REQUEST_PK_ID()+" para el usuario "+selectedUser);
			userReqPermissionsMgr.deleteHi1RequestsPermissions(beansIlc.get(i).getHI1_REQUEST_PK_ID(), selectedUser, connectedUserName, connectedUserGroup);
		}
	}
}
