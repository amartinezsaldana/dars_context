package managers;

import hibernateBeans.AdUsersBean;
import hibernateDaos.AdHierarchyNodesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomAdHierarchyNodesDAO;
import exceptions.RdhiManagerException;

public class UserGroupsMgr extends AbstractMgr{
	
	public String loadAllUserGroups(HttpServletRequest req) throws RdhiManagerException {
		
		try {
			String userName = Utiles.getParameter(req, "userName");			
			int limit = Utiles.getParameterInt(req, "limit");
			int start = Utiles.getParameterInt(req, "start");
			//TODO, añadir siempre el código del grupo ¿?
			String codGrupo = Utiles.getParameter(req, "codGrupo");
			
			//Valor de Filtrado del combo
			String filterValue = Utiles.getParameter(req, "query");
			
			//Obtenemos el usuario
			Vector<?> beans = new Vector<Object>();
			ADDBMgr adBdMgr = new ADDBMgr();
			AdUsersBean user = adBdMgr.getUser(userName);
			
			//Obtenemos los datos del grupo
			int hNodeId = 0;
			if(null != codGrupo && !codGrupo.isEmpty()){
				hNodeId = adBdMgr.getHNodeIdByCode(codGrupo);
			}
			
			int endLimit = start + limit;
			CustomAdHierarchyNodesDAO customAdHNodeDao = new CustomAdHierarchyNodesDAO();
			/*****************************/
			/*Montamos la query para la carga de los grupos del combo*/
			String loadQuery = customAdHNodeDao.getComboLoadQuery(user.getAD_USER_PK_ID(), filterValue, start, endLimit, hNodeId);
			
			AdHierarchyNodesDAO adHNodeDao = new AdHierarchyNodesDAO();
			beans = adHNodeDao.getVectorBeans(loadQuery, 0);
			/**************************/
			 
			/*Montamos la query del count para la paginación del combo de grupos*/
			customAdHNodeDao.select = customAdHNodeDao.getComboCountQuery(user.getAD_USER_PK_ID(), filterValue, hNodeId);
			int totalReg = customAdHNodeDao.getNumRegistros(0);
			
			return ObjectSerializer.getJsonStore("registros", beans, totalReg);
		
		}catch(RdhiManagerException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**********CARGA DEL COMBO DE GRUPOS OBSOLETA USANDO LA TABLA_CACHE_USER_GROUPS**********/
//public String loadAllUserGroups(HttpServletRequest req) throws RdhiManagerException {
//		
//		try {
//			
//			String userName = Utiles.getParameter(req, "userName");
//			//int page = Utiles.getParameterInt(req, "page");
//			int limit = Utiles.getParameterInt(req, "limit");
//			int start = Utiles.getParameterInt(req, "start");
//			String codGrupo = Utiles.getParameter(req, "codGrupo");
//
//			//Posible filtrado.
//			String query = Utiles.getParameter(req, "query");
//			boolean filtered = false;
//			if(!"".equals(query)){
//				filtered = true;
//			}
//			
//			CacheUserGroupsMgr cugMgr = new CacheUserGroupsMgr();
//			String groupList = cugMgr.getUserGroupList(userName);
//			String[] tokens = groupList.split("','");
//			
//			CustomUserGroupDAO customUserGroupDAO;
//			
//			Vector<CustomUserGroupDAO> beans = new Vector<CustomUserGroupDAO>();
//			String userGroupShort;
//			
//			for(int i = 0; i < tokens.length; i++) {
//				//Obtenemos los nombres de cada grupo ( que se visualizaran en el combo)
//				userGroupShort = ADUtiles.getCodGrupo(tokens[i]);
//				customUserGroupDAO = new CustomUserGroupDAO(i,userGroupShort,tokens[i].replace("'", ""));
//				
//				//Filtrado offline si ha sido habilitado.
//				if(filtered && !userGroupShort.toLowerCase().contains(query.toLowerCase())) {
//					continue;
//				}
//				//Insertamos en el mapa la posicion que va a ocupar el nuevo elemento. Si es el del codigo de grupo ocupara la primera posicion siempre.
//				if(codGrupo.equals(customUserGroupDAO.getUserGroupLong())) {
//					beans.add(0, customUserGroupDAO);
//				}else {
//					beans.add(customUserGroupDAO);
//				}
//			}
//			//Devolvemos siempre el numero total de codigos de grupo
//			int beansTotal = beans.size();
//			
//			//Devolvemos los elementos correspondientes a la pagina que se visualiza(pagina 1: 10 primeros...).
//			beans = new Vector<CustomUserGroupDAO>(beans.subList(start, start + limit > beans.size() ? beans.size() : start + limit));
//			
//			return ObjectSerializer.getJsonStore("registros", beans , beansTotal);
//		
//		}catch(RdhiManagerException e) {
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		} catch (Exception e) {
//			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//	}
}