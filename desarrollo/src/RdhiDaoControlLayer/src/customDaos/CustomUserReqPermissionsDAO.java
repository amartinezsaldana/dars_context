package customDaos;

import hibernateDaos.UserReqPermissionsDAO;

public class CustomUserReqPermissionsDAO extends UserReqPermissionsDAO {
	public static final String TABLA = "USER_REQ_PERMISSIONS";
	public static final String ALIAS = "user_req_permissions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	public String getSelectFromRidUid (int requestId, String userName){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".USER_NAME='"
				+ userName + "'"
				+ " and " + ALIAS + ".HI_REQUEST_ID='"+ requestId+"'";
		return select;
	}
}
