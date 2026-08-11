package customDaos;

import hibernateDaos.PrealtaRequestsDAO;

public class CustomPrealtaRequestsDAO extends PrealtaRequestsDAO {
	
	public static final String TABLA = "PREALTA_REQUESTS";
	public static final String ALIAS = "prealta_requests";
	
	public String getSelectAdditionalInfo(String idList){
		
		select = "Select * from " + TABLA + " where PREALTA_REQUEST_ID in (" + idList + ")";
		
		return select;
	}

}
