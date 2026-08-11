package managers;

import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.HashMap;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ADUtiles;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import adBeans.ADOrgUnitBean;
import customBeans.CustomRequestsTreeBean;
import customDaos.CustomRequestsTreeDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class RequestsTreeMgr extends AbstractMgr {
	public String loadGroupsFromRequestWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException{
		Vector beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			infoLog("Cargando grupos para las peticiones con permisos especiales del usuario "+userName);
	
			CustomRequestsTreeDAO customRequestsTreeDAO = new CustomRequestsTreeDAO();
			//Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, CustomRequestsTreeDAO.getTabla());
			Vector<FiltroRDHI> filtros = new Vector<FiltroRDHI>();
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//id del usuario seleccionado
//			String selectedUserName = Utiles.getParameter(req, "selectedUserName", "");
//			UsersHiMgr usersHi1Mgr = new UsersHiMgr();
//			ADUsersBean selectedUserBean = usersHi1Mgr.loadUser(selectedUserName);
			String query = customRequestsTreeDAO.getTreeSelect(filtros, userName);
			
			Utiles.log.infoLog("getTreeSelect(): "+query);
			
			beans = customRequestsTreeDAO.getVectorBeans(query, 0);
			
			//Crear vector OU con los grupos de las peticiones
			Vector<ADOrgUnitBean> groupList = new Vector<ADOrgUnitBean>();
			HashMap<String, ADOrgUnitBean> requestList = new HashMap<String, ADOrgUnitBean>();
			CustomRequestsTreeBean reqTreeBean = null;
			ADOrgUnitBean ouGroup = null;
			
			for (int i = 0; i < beans.size(); ++i){
				ouGroup = new ADOrgUnitBean();
				reqTreeBean = (CustomRequestsTreeBean)beans.get(i);
				//Siempre tendra hijos, pq hay peticiones con permisos especiales en estos grupos
				ouGroup.setOU_HAS_CHILDS(true);
				ouGroup.setDN_NAME(reqTreeBean.getCOD_GRUPO());
				ouGroup.setOU_NAME(ADUtiles.getDnPath(reqTreeBean.getCOD_GRUPO()));
				ouGroup.setOU_LEVEL(Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig")));
				//groupList.add(ouGroup);
				requestList.put(reqTreeBean.getCOD_GRUPO(), ouGroup);
			}
		
			groupList = new Vector<ADOrgUnitBean>(requestList.values());
			responseMgr = ObjectSerializer.getJsonStore("registros", groupList, groupList.size());
			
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
	}
}
