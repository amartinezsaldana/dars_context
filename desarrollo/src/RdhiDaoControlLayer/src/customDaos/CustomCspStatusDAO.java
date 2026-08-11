package customDaos;

import hibernateDaos.CspStatusDAO;

public class CustomCspStatusDAO extends CspStatusDAO {
	public static final String TABLA = "CSP_STATUS";
	public static final String ALIAS = "csp_status";
	
	public String getSelectFromValue(int statusValue)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_STATUS_VALUE=" + statusValue;
		return select;
	}
}
