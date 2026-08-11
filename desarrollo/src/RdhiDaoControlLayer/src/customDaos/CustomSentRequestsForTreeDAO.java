package customDaos;

import hibernateDaos.DataHeadersDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import utilities.FiltroRDHI;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;

public class CustomSentRequestsForTreeDAO extends SentRequestsDAO {
	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	/**
	 * 
	 * @param filtros
	 * @param connectedUserName
	 * @param warrantId
	 * @return
	 */
	public String getSelectSRForAvailablesTree(Vector<FiltroRDHI> filtros, String connectedUserName, int warrantId)
	{
		select = "select "+ALIAS+".* from "+TABLA+" "+ALIAS			
				+ " inner join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".data_header_id = "+ALIAS+".data_header_id and "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+warrantId
				+ " left join user_req_permissions "+UserReqPermissionsDAO.ALIAS+" on "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+SentRequestsDAO.ALIAS+".sent_request_pk_id = "+
					UserReqPermissionsDAO.ALIAS+".hi_request_id and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+AuditConstants.HIA_MODULE
				+ " where ((("+DataHeadersDAO.ALIAS+".WARRANT_ID = "+warrantId
				+ " and ("+UserReqPermissionsDAO.ALIAS+".user_name is null"
				+ " or "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"')" 
				+ " and ("+UserReqPermissionsDAO.ALIAS+".visibility is null" 
				+ " or "+UserReqPermissionsDAO.ALIAS+".visibility =1))" 
				+ " or ("+DataHeadersDAO.ALIAS+".WARRANT_ID = "+warrantId+" and "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+UserReqPermissionsDAO.ALIAS+".visibility =1))) and "+ALIAS+".IS_DELETED = 0";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		select += " order by "+SentRequestsDAO.ALIAS+".sent_request_pk_id";
		return select;
	}
	
	/**
	 * 
	 * @param filtros
	 * @param connectedUserName
	 * @param warrantId
	 * @return
	 */
	public String getSelectSRForAvailablesTreeWithPermissions(Vector<FiltroRDHI> filtros, String connectedUserName, int warrantId)
	{
		select = "select "+ALIAS+".* from "+TABLA+" "+ALIAS
				+ " inner join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".data_header_id = "+ALIAS+".data_header_id and "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+warrantId
				+ " inner join user_req_permissions "+UserReqPermissionsDAO.ALIAS+" on "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' " +
						"and "+SentRequestsDAO.ALIAS+".sent_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+AuditConstants.HIA_MODULE
				+ " where "+UserReqPermissionsDAO.ALIAS+".visibility ="+Constants.VISIBILITY_YES
				+ " and "+ALIAS+".IS_DELETED = 0"; 
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		select += " order by "+SentRequestsDAO.ALIAS+".sent_request_pk_id";
		return select;
	}

	/**
	 * 
	 * @param filtros
	 * @param connectedUserName
	 * @return
	 */
	public String getSelectGroupsWithPermissions(Vector<FiltroRDHI> filtros, String connectedUserName){
		
		select = "select "+ALIAS+".* from "+TABLA+" "+ALIAS
				+ " inner join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".data_header_id = "+ALIAS+".data_header_id "
				+ " left join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".warrant_pk_id = "+DataHeadersDAO.ALIAS+".warrant_id"
				+ " inner join "+UserReqPermissionsDAO.TABLA+" "+UserReqPermissionsDAO.ALIAS+" on "+ALIAS+".SENT_REQUEST_PK_ID = "+UserReqPermissionsDAO.ALIAS+".HI_REQUEST_ID "
				+ " WHERE "+UserReqPermissionsDAO.ALIAS+".USER_NAME = '"+connectedUserName+"' AND "+UserReqPermissionsDAO.ALIAS+".VISIBILITY = "+Constants.VISIBILITY_YES;
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		select += " order by "+SentRequestsDAO.ALIAS+".sent_request_pk_id";
		
		return select;
	}

}
