package utilities.constants;

public class ApiConstants {
	//Constantes para el inicio de los nombres de los ficheros del API dependiendo del tipo
	public static final String ILC = "HI1";
	public static final String ILC_RSP = "HI1R";
	public static final String CD = "HIA";
	public static final String CD_RSP = "HIAR";
	
	//Constantes para los estados recibidos en el API 
	public static final int WMS_STATUS_OK = 2;
	public static final int WMS_STATUS_KO = 1;
	
	public static final int MC_STATUS_OK = 2;
	public static final int MC_STATUS_KO = 1;
	
	public static final int CSP_STATUS_SENT = 1;
	public static final int CSP_STATUS_OK = 2;
	public static final int CSP_STATUS_REJECTED = 3;
	public static final int CSP_STATUS_CLOSED = 4;
	public static final int CSP_STATUS_FAILED = 5;
	public static final int CSP_STATUS_RECEIVED = 6;
	
	public static final int API_REQUESTS_STATUS_GREEN = 1;
	public static final int API_REQUESTS_STATUS_ORANGE = 2;
	public static final int API_REQUESTS_STATUS_RED = 3;
	
	//Constante para el nombre de la columna en el dataModel del grid de Hi1
	public static final String API_STATUS_COL_NAME = "API_STATUS_ID";
	
	public static final String CSP_STATUS_COL = "CSP_STATUS_ID";
	public static final String WMS_STATUS_COL = "WMS_STATUS_ID";
	public static final String MC_STATUS_COL = "MC_STATUS_ID";
}
