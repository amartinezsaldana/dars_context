package customDaos;

import hibernateDaos.WmsStatusDAO;

public class CustomWmsStatusDAO extends WmsStatusDAO {
	public static final String TABLA = "WMS_STATUS";
	public static final String ALIAS = "wms_status";
	
	public String getSelectFromValue(int statusValue)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".WMS_STATUS_VALUE=" + statusValue;
		return select;
	}
}
