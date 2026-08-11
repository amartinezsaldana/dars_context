package utilities.constants;
/**
 * Clase que recoge los posibles estados en la tabla de Respuestas de Control RESPONSE_PROCESS_STATE.
 * @author DARS
 *
 */
public class ResponseProcessStateConstants {
	public static int XML_RECIBIDO = 1;
	public static int XML_VALIDADO = 2;
	/**
	 * Actualizamos el estado de la petición a Complete/Incomplete
	 */
	public static int STATE_UPDATED_1 = 3;
	public static int ACK_GENERADO = 4;
	/**
	 * Actualizamos el estado de la petición a Cerrado
	 */
	public static int STATE_UPDATED_2 = 5;
	/**
	 * Adjuntos generados
	 */
	public static int ATT_GENERATED = 6;
	public static int EXCEL_GENERATED = 7;
	public static int XML_PROCESSED = 8;
	/**
	 * Error durante el proceso
	 */
	public static int ERROR = 9;

	/**
	 * Error tecnico generado
	 */
	public static int TECH_ERROR = 10;
	
	
	/** Estados API **/
	public static int XML_API_RECIBIDO = 1;
	public static int XML_API_VALIDADO = 2;
	public static int STATE_UPDATED_API = 3;
	public static int XML_API_PROCESSED = 4;
	public static int API_ERROR = 5;
	public static int TECH_API_ERROR = 6;
}
