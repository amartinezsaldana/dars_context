package customDaos;

import hibernateDaos.LeasDAO;

import java.util.Vector;

import utilities.FiltroRDHI;

public class CustomLeasDAO extends LeasDAO {
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del CSP_ALIAS
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectFromAlias(String alias)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LEA_ALIAS='" + alias + "'";
		return select;
	}
	
	/**
	 * Nos devuelve la LEA segun el Supergrupo
	 * @param filtros
	 * @param groupList
	 * @return
	 */
	public String getSelectByUserSuperGrupo(Vector<FiltroRDHI> filtros, int userPkId){
		
		//Excluimos de la carga del combo de LEAS el valor 'Sin Asignación'.
		select = " SELECT * FROM LEAS "+
				" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = " +userPkId  +
				" WHERE LEAS.LEA_ID NOT IN ('99') ";				
				
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		return	select;	
		
	}
	
	/**
	 * Nos devuelve el objeto LEAS
	 * @param leaAlias
	 * @return
	 */
	public String getSelectByLeaAlias(String leaAlias){
		
		//Excluimos de la carga del combo de LEAS el valor 'Sin Asignación'.
		select = " SELECT * FROM LEAS "+
				" WHERE LEAS.LEA_ALIAS = '" + leaAlias + "' AND LEAS.LEA_ID NOT IN ('99') ";
		
		return	select;	
		
	}
	
	/**
	 * Nos devuelve el objeto LEAS a partir del ID
	 * @param leaId
	 * @return
	 */
	public String getSelectByLeaId(int leaId){
		
		//Recogemos el lea perteneciente al id pasado como parametro
		select = " SELECT * FROM LEAS "+
				" WHERE LEAS.LEA_ID = '" + leaId + "' " ;
						//"AND LEAS.LEA_ID NOT IN ('99') ";
		
		return	select;	
		
	}
	
	/**
	 * Nos selecciona el objeto LEAS pasandole el ALIAS y el MODULE_ID
	 * @param alias
	 * @param moduleId
	 * @return
	 */
	public String getLeaIdFromLeaAliasGC(String alias, int moduleId)
	{
		//TODO PENDIENTE DE CAMBIAR CUANDO EXISTAN PREALTAS DE ILC.
		if(moduleId != 3 && moduleId != 4) {
			moduleId = 3;
		}
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LEA_ALIAS='" + alias + "' and MODULE_ID = '" + moduleId + "' ";
		return select;
	}
	
	
}
