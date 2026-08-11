package customDaos;

import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import utilities.FiltroRDHI;
import utilities.constants.AuditConstants;

public class CustomHi1RequestsForTreeDAO extends Hi1RequestsDAO {
	
	/**
	 * 
	 * @param filtros
	 * @param connectedUserName
	 * @param warrantId
	 * @return
	 */
	public String getSelectIlcForAvailablesTree(Vector<FiltroRDHI> filtros, String connectedUserName, int warrantId)
	{
		select = "select "+ALIAS+".* from "+TABLA+" "+ALIAS
				+ " inner join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".WARRANT_PK_ID = "+warrantId
				//+ " inner join "+DiligenciasPreviasDAO.TABLA+" "+DiligenciasPreviasDAO.ALIAS+" on "+DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join user_req_permissions "+UserReqPermissionsDAO.ALIAS+" on "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+AuditConstants.HI1_MODULE
				+ " where (((("+UserReqPermissionsDAO.ALIAS+".user_name is null"
				+ " or "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"')" 
				+ " and ("+UserReqPermissionsDAO.ALIAS+".visibility is null" 
				+ " or "+UserReqPermissionsDAO.ALIAS+".visibility =1))" 
				+ " or ("+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+UserReqPermissionsDAO.ALIAS+".visibility =1))) and "+ALIAS+".IS_DELETED = 0"
				+ " and "+ALIAS+".warrant_id = "+warrantId;

		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		select += " order by "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id";
		return select;
	}
	
	/**
	 * Query para obtener las peticiones para el arbol de permisos especiales
	 */
	public String getSelectIlcWithPermissionsTree(Vector<FiltroRDHI> filtros, String connectedUserName, int warrantId)
	{

		select = "select "+ALIAS+".* from "+TABLA+" "+ALIAS
				+ " inner join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".WARRANT_PK_ID = "+warrantId
				//+ " inner join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				//+ " inner join "+DiligenciasPreviasDAO.TABLA+" "+DiligenciasPreviasDAO.ALIAS+" on "+DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join user_req_permissions "+UserReqPermissionsDAO.ALIAS+" on "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id and "+UserReqPermissionsDAO.ALIAS+".module_req_id = "+AuditConstants.HI1_MODULE
				+ " where "+UserReqPermissionsDAO.ALIAS+".visibility =1 and "+ALIAS+".IS_DELETED = 0"
				+ " and "+ALIAS+".warrant_id = "+warrantId;
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}

		select += " order by "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id";
		return select;
	}
}
