package customDaos;

import hibernateDaos.McStatusDAO;

public class CustomMcStatusDAO extends McStatusDAO {
	public static final String TABLA = "MC_STATUS";
	public static final String ALIAS = "mc_status";
	
	public String getSelectFromValue(int statusValue)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".MC_STATUS_VALUE=" + statusValue;
		return select;
	}
}
