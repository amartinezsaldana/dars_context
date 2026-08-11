// Generated 12-feb-2018 10:00:51 by Hibernate Tools 3.4.0.CR1
package customDaos;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateDaos.AdHierarchyNodesDAO;

import org.apache.commons.beanutils.BeanUtils;

import exceptions.RdhiDAOException;

public class CustomAdHierarchyNodesDAO extends AdHierarchyNodesDAO {

	/**
	 * Método que forma la query para recuperar un ID a partir de la cadena del nodo del directorio activo.
	 * @param hNodeOUStr
	 * @return
	 * @throws Exception
	 */
	public String getSelectFromNodeStr(String hNodeOUStr)throws Exception{
		 select = "SELECT * FROM AD_HIERARCHY_NODES WHERE AD_H_NODE_STR = '"+hNodeOUStr+"'";
		 return select;
	}
	
	/**
	 * Método para montar la query del count para el combo de grupos de la aplicación
	 * @param userPkId
	 * @param filterValue
	 * @return
	 */
	public String getComboCountQuery(int userPkId, String filterValue, int hNodeId){
		select = " SELECT COUNT (*) FROM AD_HIERARCHY_NODES inner join AD_USER_HIERARCHY_RELS "+
					" ON AD_HIERARCHY_NODES.AD_H_NODE_PK_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID "+
					" WHERE USER_ID = "+ userPkId;
		//Añadimos filtro por código de grupo pasado como parametro
		if(hNodeId !=0){
			select += " AND AD_H_NODE_PK_ID = "+hNodeId;
		}
		/*Añadimos el filtro si es necesario*/
		if(null != filterValue && !filterValue.isEmpty()){
			select += " AND COD_H_NODE_STR like('%"+filterValue+"%') ";
		}	
		
		return select;
	}
	
	/**
	 * Método para montar la query para la carga del 
	 * @param userPkId
	 * @param filterValue
	 * @param start
	 * @param endLimit
	 * @return
	 */
	public String getComboLoadQuery(int userPkId, String filterValue, int start, int endLimit, int hNodeId){
		
		select = " SELECT * FROM ( SELECT ROWNUM AS R_NUM, ad_h_nodes.* FROM ( ";
				
		String query = " SELECT * FROM AD_HIERARCHY_NODES inner join AD_USER_HIERARCHY_RELS "+ 
		" ON AD_HIERARCHY_NODES.AD_H_NODE_PK_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID "+
		" WHERE USER_ID = "+ userPkId;
		
		//Añadimos filtro por código de grupo pasado como parametro
		if(hNodeId !=0){
			query += " AND AD_H_NODE_PK_ID = "+hNodeId;
		}
		/*Añadimos el filtro si es necesario*/
		if(null != filterValue && !filterValue.isEmpty()){
			query += " AND COD_H_NODE_STR like('%"+filterValue+"%') ";
		}		
		
		query += " ORDER BY COD_H_NODE_STR ASC ";
		query += " ) ad_h_nodes ";
		query += " WHERE ROWNUM <= "+endLimit;		
		
		select += query + " ) WHERE R_NUM > " +start;
		
		return select;
	}
	
	public AdHierarchyNodesBean toBean() throws RdhiDAOException {
		try {
			AdHierarchyNodesBean obj = new AdHierarchyNodesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}
	
	/**
	 * Método que forma la query para recuperar un ID a partir de la cadena del nodo del directorio activo.
	 * @param hNodeOUStr
	 * @return
	 * @throws Exception
	 */
	public String getSelectFromNodeId(int hNodeId)throws Exception{
		 String query = "SELECT * FROM AD_HIERARCHY_NODES WHERE AD_H_NODE_PK_ID = '"+hNodeId+"'";
		 return query;
	}

}
