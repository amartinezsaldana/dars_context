package utilities.constants;

public class WebServiceConstants {

	/* Constantes para las respuestas recibidas del WS en los metodos para tratar ficheros */
	public static final String WS_FILE_ADDED_RESPONSE = "added";
	public static final String WS_FILE_REMOVED_RESPONSE = "removed";
	public static final String WS_FILE_NO_EXIST_RESPONSE = "no exist";
	public static final String WS_FILE_COMPLETE_RESPONSE = "complete";
	public static final String WS_FILE_INCOMPLETE_RESPONSE = "incomplete";
	public static final String WS_FILE_ERROR_RESPONSE = "error";
	
	/* Constantes para las respuestas recibidas del WS */
	public static final String WS_RESPONSE_OK = "ok";
	public static final String WS_RESPONSE_ERROR = "error";
	
	/* Constantes para los estados del ResponseBean del WS */
	public static final String WS_RESPONSE_RECEIVED_COMPLETE = "Complete";
	public static final String WS_RESPONSE_RECEIVED_INCOMPLETE = "Incomplete";
	public static final String WS_RESPONSE_RECEIVED_UNAVAILABLE = "Unavailable";
	public static final String WS_RESPONSE_RECEIVED_FAILED = "Failed";
	
	/* Constantes para los estados del ResponseStatusBean del WS */
	public static final String WS_RESPONSE_STATUS_READY = "ready";
	public static final String WS_RESPONSE_STATUS_INCOMPLETE_RESULTS_READY = "incompleteResultsReady";
	public static final String WS_RESPONSE_STATUS_NOT_READY = "notReady";
	public static final String WS_RESPONSE_STATUS_ERROR = "error";
	public static final String WS_RESPONSE_STATUS_IN_DELIVERY = "inDelivery";
	public static final String WS_RESPONSE_STATUS_INVALID_REQUESTID = "invalidRequestID";
}
