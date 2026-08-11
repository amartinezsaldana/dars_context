package managers;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.AdUsersBean;
import hibernateDaos.AdUsersDAO;
import customDaos.AdUserHierarchyRelsDAO;
import customDaos.CustomAdHierarchyNodesDAO;
import exceptions.ADException;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

/**
 * Manager que contendrá los métodos relacionados con la gestion de grupos (nodos del directorio activo) y usuarios para 
 * tratar la información con la BBDD proveniente del AD
 * @author DARS
 *
 */
public class ADDBMgr extends AbstractMgr {

	public AdHierarchyNodesBean getUserNodeInfoFromDB(String hNodeOUStr) throws ADException{
		AdHierarchyNodesBean adNodeBean = null;
		try{
			
			CustomAdHierarchyNodesDAO customAdNodesDao = new CustomAdHierarchyNodesDAO();
			String query = customAdNodesDao.getSelectFromNodeStr(hNodeOUStr);
			adNodeBean = (AdHierarchyNodesBean) customAdNodesDao.getBeanObject(query, 0);
			
			if(adNodeBean== null){
				throw new ADException("-- No se ha encontrado el grupo en BBDD con el valor: "+hNodeOUStr);
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del nodo de la BBDD en el ADMgr a partir de la cadena. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		return adNodeBean;
		
	}
	
	

	/**
	 * Método para insertar la relación de grupos que puede visualizar un usuario en la tabla de USER_GROUPS_RELS.
	 * @throws RdhiManagerException
	 */
	public void insertUserHierarchyRels(int userPkId, List<String> groupList) throws RdhiManagerException{
		try{
			Utiles.log.infoLog("Tiempo de inicio del procedimiento para insertar las relaciones entre grupos y usuario: "+userPkId );			
			AdUserHierarchyRelsDAO uhRelDao = new AdUserHierarchyRelsDAO();
			uhRelDao.executeProcedure(groupList, userPkId);
			Utiles.log.infoLog("Procedimiento finalizado para el usuario: "+userPkId );

		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al insertar los grupos del usuario en la tabla USER_GROUPS_RELS "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para recuperar el node_id a partir de la cadena del nodo de jerarquia
	 * @param nodeCode
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getHNodeIdByCode(String nodeCode) throws RdhiManagerException{
		int ADHNodeId = 0;
		try{

			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(nodeCode);
			ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();

		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al obtener el node_id a partir del grupo "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return ADHNodeId;
	}

	
	/**
	 * Método para obtener el node_id en funcion de la organización
	 * @param req
	 * @param codGrupo
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getHNodeIdByOrg(HttpServletRequest req, String nodeCode) throws RdhiManagerException{
		int ADHNodeId = 0;
		try{

			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
				
				ADHNodeId = getHNodeIdByCode(nodeCode);
			}
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al obtener el node_id a partir del grupo y la organizacion "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return ADHNodeId;
	}

	/********************/
	//	public void insertUserHierarchyRels(int userPkId, List<String> groupList /*String groupList*/) throws RdhiManagerException{
	//		try{
	//			String queryDeletePrueba = " DELETE FROM USER_GROUPS_RELS WHERE USER_ID = "+userPkId;
	//			
	//			AdUserHierarchyRelsDAO ugRelDao = new AdUserHierarchyRelsDAO();
	//			ugRelDao.executeDeleteDDBB(queryDeletePrueba);			
	//			String queryPrueba = " INSERT INTO USER_GROUPS_RELS (USER_ID, COD_GRUPO_ID ) "+
	//								" SELECT "+userPkId+" , AD_GROUP_PK_ID  FROM AD_GROUPS  " +
	//					" WHERE ( " + CustomUserGroupDAO.userGroupsQueryBuilderFromTest(groupList) + " ) ";
	//			ugRelDao.executeUpdateDDBB(queryPrueba);
	//			
	//		}catch(Exception e){
	//			Utiles.logError.errorLog(this.getClass(), "Error al insertar los grupos del usuario en la tabla USER_GROUPS_RELS "+e.getMessage(), e);
	//			throw new RdhiManagerException(e.getMessage());
	//		}
	//	}
	/********************/

	/***FUNCIONES PARA DATOS DEL USUARIO****/
	/**
	 * Metodo para recuperar los datos de un usuario de la BBDD a partir del código de usuario.
	 * @param userName
	 * @return
	 * @throws RdhiManagerException
	 */
	public AdUsersBean getUser(String userName) throws RdhiManagerException {		
		try{
			AdUsersDAO userDao = new AdUsersDAO();
			AdUsersBean dbUBean = new AdUsersBean();
			String queryUser = "SELECT * FROM AD_USERS WHERE UPPER(USER_CODE) = UPPER ('"+userName+"') ";
			dbUBean = (AdUsersBean) userDao.getBeanObject(queryUser, 0);

			return dbUBean;
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del usuario: "+userName+" de la base de datos. "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para insertar los datos del usuario en la tabla AD_USERS para relacionarlo posteriormente con sus grupos 
	 * en la tabla USER_GROUPS_RELS
	 * @return
	 */
	public int insertUser(String userName) throws RdhiManagerException {
		int userPkId = 0;
		try{
			AdUsersDAO userDao = new AdUsersDAO();
			userDao.setUSER_CODE(userName);
			userPkId = userDao.insert(null, 0);

		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al insertar usuario: "+userName+" en la tabla AD_USERS. "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return userPkId;
	}


	/**
	 * Método para comprobar si un usuario existe, y en caso de que no, insertarlo en BBDD
	 * @param userName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int checkUserThenInsert(String userName) throws RdhiManagerException {
		int userPkId = 0;
		Utiles.log.infoLog("-- Procedemos a comprobar si el usuario "+userName+ " ya existe en BBDD");
		try{
			AdUsersBean adUBean= this.getUser(userName);
			if(adUBean != null){
				userPkId = adUBean.getAD_USER_PK_ID();				
			}else{
				userPkId = this.insertUser(userName);
			}

		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al comprobar si el usuario: "+userName+" existe en la tabla AD_USERS. "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return userPkId;
	}
	
	public AdHierarchyNodesBean getAdHNodeBeanFromADHnodeId(int hNodeId) throws ADException{
		AdHierarchyNodesBean adNodeBean = null;
		try{
			
			CustomAdHierarchyNodesDAO customAdNodesDao = new CustomAdHierarchyNodesDAO();
			String query = customAdNodesDao.getSelectFromNodeId(hNodeId);
			adNodeBean = (AdHierarchyNodesBean) customAdNodesDao.getBeanObject(query, 0);
			
			if(adNodeBean== null){
				throw new ADException("-- No se ha encontrado el grupo en BBDD con el valor: "+hNodeId);
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos del nodo de la BBDD en el ADMgr a partir de la cadena. "+e.getMessage(), e);
			throw new ADException(e.getMessage());
		}
		return adNodeBean;
		
	}
}
