package customDaos;

import hibernateDaos.HiStatesBckDAO;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;

public class CustomHiStatesBckDAO extends HiStatesBckDAO {

	private static final long serialVersionUID = 1L;

	/**
	 * Método para añadir un registro a la tabla de backup de estados
	 * 
	 * @param pkId
	 * @param stateId
	 * @param moduleId
	 * @return query
	 */
	public String addItemHiStateTmp(int pkId, int stateId, int moduleId){
		String query = "INSERT INTO HI_STATES_BCK VALUES ("+Constants.ZERO_STR+","+pkId+","+stateId+","+moduleId+")";
		
		return query;
	}
	/**
	 * Método para borrar un registro de la tabla de backup de estados
	 * 
	 * @param pkId
	 * @param moduleId
	 * @return query
	 */
	public String removeItemHiStateTmp(int pkId, int moduleId){
		String query = "delete from HI_STATES_BCK where PK_ID="+pkId+" and MODULE_ID=" +moduleId;
		
		return query;
	}
	/**
	 * Método para restaurar en hi1_requests los estados guardados en backup a partir del EDITING_USER_NAME
	 * 
	 * @param userName
	 * @return query
	 */
	public String updateHi1HiStateTmp(String userName){
		String query = "update HI1_REQUESTS HI1 " +
				"set HI_STATE_ID=" +
				"(select HI_STATE_ID " +
				"from HI_STATES_BCK HIS " +
				"where HI1.HI1_REQUEST_PK_ID = HIS.PK_ID and MODULE_ID="+AuditConstants.HI1_MODULE+" ) " +
				"where HI1.EDITING_USER_NAME='"+userName+"'";
		
		return query;
	}
	/**
	 * Método para borrar los registros de HI_STATES_BCK pertenecientes	a un usuario de sent_requests
	 * @param userName
	 * @return query
	 */
	public String deleteHi1HiStateTmp(String userName){
		String query = "delete HI_STATES_BCK where PK_ID IN(select HI1_REQUEST_PK_ID from HI1_REQUESTS where EDITING_USER_NAME='"+userName+"') and MODULE_ID="+AuditConstants.HI1_MODULE;
		
		return query;
	}
	/**
	 * Método para borrar los EDITING_USER_NAME de un usuario en la tabla de hi1_requests
	 * @param userName
	 * @return query
	 */
	public String updateHi1EditingUser(String userName){
		String query = "update HI1_REQUESTS set EDITING_USER_NAME='' where EDITING_USER_NAME='"+userName+"'";
		
		return query;
	}
	/**
	 * Método para restaurar en sent_requests los estados guardados en backup a partir del EDITING_USER_NAME
	 * 
	 * @param userName
	 * @return query
	 */
	public String updateHiaHiStateTmp(String userName){
		String query = "update SENT_REQUESTS CD " +
				"set RDHI_STATE=" +
				"(select HIS.HI_STATE_ID " +
				"from HI_STATES_BCK HIS " +
				"where CD.SENT_REQUEST_PK_ID = HIS.PK_ID and HIS.MODULE_ID="+ AuditConstants.HIA_MODULE+") " +
				"where CD.EDITING_USER_NAME='"+userName+"'";
		
		return query;
	}
	/**
	 * Método para borrar los registros de HI_STATES_BCK pertenecientes a un usuario de sent_requests
	 * @param userName
	 * @return query
	 */
	public String deleteHiaHiStateTmp(String userName){
		String query = "delete HI_STATES_BCK where PK_ID IN(select SENT_REQUEST_PK_ID from SENT_REQUESTS where EDITING_USER_NAME='"+userName+"') and MODULE_ID="+AuditConstants.HIA_MODULE;
		
		return query;
	}
	/**
	 * Método para borrar los EDITING_USER_NAME de un usuario en la tabla de sent_requests
	 * @param userName
	 * @return query
	 */
	public String updateHiaEditingUser(String userName){
		String query = "update SENT_REQUESTS set EDITING_USER_NAME='' where EDITING_USER_NAME='"+userName+"'";
		
		return query;
	}
	/**
	 * Método para restaurar un el estado y editing user hi1_requests
	 * 
	 * @param pkId
	 * @return query
	 */
	public String rollbackHi1ItemState(int pkId){
		String query = "update HI1_REQUESTS HI1 set HI1.EDITING_USER_NAME='', HI1.HI_STATE_ID=(select HIS.HI_STATE_ID from HI_STATES_BCK HIS where HIS.PK_ID = "+pkId+" and HIS.MODULE_ID="+AuditConstants.HI1_MODULE+") " +
				"where HI1_REQUEST_PK_ID= "+pkId;
		
		return query;
	}
	/**
	 * Método para restaurar un el estado y editing user sent_requests
	 * 
	 * @param pkId
	 * @return query
	 */
	public String rollbackHiAItemState(int pkId){
		String query = "update SENT_REQUESTS CD set CD.EDITING_USER_NAME='', CD.RDHI_STATE=(select HIS.HI_STATE_ID from HI_STATES_BCK HIS where HIS.PK_ID = "+pkId+" and HIS.MODULE_ID="+AuditConstants.HIA_MODULE+") " +
				"where CD.SENT_REQUEST_PK_ID= "+pkId;
		
		return query;
	}
	/**
	 * Query para conseguir un registro de HI_STATES_BCK a partir de pkId y moduleId
	 * @param pkId
	 * @param moduleId
	 * @return
	 */
	public String recoverHiStatesBck(int pkId, int moduleId){
		String query = "select HI_STATES_BCK_TMP_ID, PK_ID, HI_STATE_ID, MODULE_ID from HI_STATES_BCK  where PK_ID= "+pkId+" and MODULE_ID= "+moduleId;
		
		return query;
	}
	/**
	 * Metodo que devuelve el filtro para contar los registros de HI_STATES_BCK a partir del userName y ModuleId para hi1
	 * @param userName
	 * @return
	 */
	public String filterCountHI1StatesBckFromUser(String userName){
		String query = " where PK_ID IN(select HI1_REQUEST_PK_ID from HI1_REQUESTS where EDITING_USER_NAME='"+userName+"') and MODULE_ID="+AuditConstants.HI1_MODULE;
		
		return query;
	}
	/**
	 * Metodo que devuelve el filtro para contar los registros de HI_STATES_BCK a partir del userName y ModuleId para hiA
	 * @param userName
	 * @return
	 */
	public String filterCountHIAStatesBckFromUser(String userName){
		String query = " where PK_ID IN(select SENT_REQUEST_PK_ID from SENT_REQUESTS where EDITING_USER_NAME='"+userName+"') and MODULE_ID="+AuditConstants.HIA_MODULE;
		
		return query;
	}
	
	/**
	 * Metodo que devuelve el filtro para contar los registros de HI_STATES_BCK a partir del pkId y ModuleId 
	 * @param userName
	 * @param moduleId
	 * @return
	 */
	public String filterCountHIStatesBckFromPkIdModuleId(int pkId, int moduleId){
		String query = " where PK_ID="+pkId+" and MODULE_ID="+moduleId;
		
		return query;
	}
}
