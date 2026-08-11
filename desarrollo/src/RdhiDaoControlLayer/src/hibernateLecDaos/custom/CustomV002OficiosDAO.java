package hibernateLecDaos.custom;

import hibernateLecDaos.V001LecrimRequestsDAO;
import hibernateLecDaos.V002OficiosDAO;
import utilities.constants.DBConstants;

public class CustomV002OficiosDAO extends V002OficiosDAO{
	
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * IMPORTANTE
	 * En caso de tener que añadir un atributo adicional a un custom que extienda de la clase padre
	 * es necesario que se añada la anotacion @override a los atributos repetidos para evitar errores 
	 * al serializar el bean en json
	 */
	
	public CustomV002OficiosDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}
	

	/**
	 * 
	 * @return
	 */
	public String queryLoadGridViewData(){
		
		//TODO FIXME completar con la tabla de permisos especiales y los permisos por grupo de usuario
		String query = "SELECT "+TABLA+".* FROM "+TABLA;
//		String query = "SELECT /*+MONITOR*/ "+TABLA+".* FROM " + TABLA;
//				
//		//Hacemos el join con la tabla de relacion entre usuario y nodos
		query+=" LEFT JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".LC002_AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
//
		query += "WHERE AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL ";
		query += "AND "+TABLA+".LC002_IS_DELETED = :P_DELETED";
		return query;
	}
	
	/**
	 * 
	 * @return
	 */
	public String queryCountGridViewData(){
		
		//TODO FIXME completar con la tabla de permisos especiales y los permisos por grupo de usuario 
		
//		String query = "SELECT COUNT(*) FROM " + TABLA;
//
//		//Hacemos el join con la tabla de relaciones entre usuarios y nodos
//		query+=" LEFT JOIN AD_USER_HIERARCHY_RELS ON " +
//					TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
//					" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
//		//Añadimos el JOIN con los permisos de usuarios
//		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
//		+" AND "+TABLA+".sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
//		+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";
//		
//		//Añadimos el filtrado de codigos de grupo
//		//query += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
//		//Añadimos el filtrado de permisos
//		//query += " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
//		query += " WHERE ( " +
//				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL "
//				//" (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
//				//query += " WHERE ( (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
//		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY )"
//		        +" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
//		//Añadimos el filtrado de peticiones borradas
//		query += " AND "+TABLA+".IS_DELETED = :P_DELETED";
//		
//		return query;
		
		String query = "SELECT COUNT(*) FROM "+TABLA+" WHERE "+TABLA+".LC002_IS_DELETED = :P_DELETED";
		return query;
	}
}
