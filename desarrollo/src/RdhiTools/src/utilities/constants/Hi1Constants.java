package utilities.constants;

public class Hi1Constants {
		
	public static final int HI1_FILE_TYPE_REQUEST_CODE = 1;
	public static final int HI1_FILE_TYPE_EXTENSION_CODE = 2;
	public static final int HI1_FILE_TYPE_CESSATION_CODE = 3;
	
	/* CONSTANTES PARA LOS ALIAS DADOS A LOS INPUT FIELDS EN LA QUERY PAR EL GRID */
	public static final String HI1_ALIAS_FIELD_EMAIL = "EMAIL";
	public static final String HI1_ALIAS_FIELD_INTERNET = "INPUT_FIELD_VALUE";
	public static final String HI1_ALIAS_FIELD_TI = "TI_VALUE";
	
	//Organizaciones
	public static String ORG_DGP = "DGP";
	public static String ORG_PFN = "PFN";
	public static String ORG_GC = "GC";
	
	/*Constantes para SOURCE_SYSTEM*/
	public static final int SS_GAITA = 1;
	public static final int SS_DARS = 2;
	public static final int SS_VERINT = 3;
	public static final int SS_BAE = 4;
	
	/*Constantes para DESTINATION SYSTEM*/
	public static final int DS_BAE = 1;
	public static final int DS_VERINT = 2;
	public static final int DS_DARS = 3;
	
	/* CONSTANTES PARA LAS RESPUESTAS DE LAS PETICIONES */
	public static final String HI1_REQUEST_RESPONSE_OK = "OK";
	public static final String HI1_REQUEST_RESPONSE_FAIL = "KO";
	public static final String HI1_SPECIAL_REQUEST_RESPONSE_FAIL = "KO_CUSTOM";
	public static final String HI1_COPY_REQUEST_RESPONSE_FAIL = "KO_COPY";
	
	/*CONSTANTES DE INTERCEPTION CRITERIA*/
	public static final int INT_CRITERIA_FIJO = 1;
	public static final int INT_CRITERIA_IMSI = 2;
	public static final int INT_CRITERIA_IMEI= 4;
	public static final int INT_CRITERIA_MOVIL = 8;
	public static final int INT_CRITERIA_EMAIL = 524288;
	public static final int INT_CRITERIA_INTERNET = 1048576;
	
	/*Constantes para el mapeo de columnas al seleccionar los diferentes INPUT_FIELDs que se pueden tener en HI1*/
	public static final String IN_FIELD_VALUE = "IN_FIELD_VALUE";
	public static final String IN_FIELD_TELEPHONY_VALUE = "IN_FIELD_TELEPHONY_VALUE";
	public static final String INT_CRIT_ID = "INT_CRIT_ID";
	public static final String INT_CRIT_TELEPHONY_ID = "INT_CRIT_TELEPHONY_ID";

	
}
