package utilities.constants;

/**
 * Constantes del módulo de auditoria.
 * @author DARS
 *
 */
public class AuditConstants {	
	
	/*CONSTANTE para definir el número de ceros a la izquierda a rellenar para generar el id de las tablas de auditoria.*/
	public static final int LEFT_INDENT = 16;
	
	/*CONSTANTES PARA LOS MODULOS DE LOS QUE SE COMPONE EL SISTEMA Y SOBRE LOS QUE SE REALIZARÁ LA AUDITORIA*/
	public static final int SYSTEM_MODULE = 1;
	public static final int PREALTA_MODULE = 2;
	public static final int HIA_MODULE = 3;
	public static final int HI1_MODULE = 4;
	public static final int WARRANT_MODULE = 5;
	public static final int LE_MODULE = 6;
	public static final int USERS_PERM_MODULE = 7;
	public static final int TICKET_SYSTEM = 8;
	public static final int USERS_MGMT_MODULE = 9;
	public static final int RECEPTION_MODULE = 99;
	
	/*Constantes que usaremos para identificar las cadenas a sustituir para formar los mensajes de visualización de la auditoria
	 * una vez sean recuperados de BBDD de la columna AU_ACTION_STRING de la tabla AUDIT_ACTIONS*/
	public static final String USER_AUDIT_MSG = "USER_AUDIT_MSG";
	public static final String RELATED_USER_AUDIT_MSG = "RELATED_USER_AUDIT_MSG";
	public static final String ITEM_AUDIT_MSG = "ITEM_AUDIT_MSG";
	public static final String RELATED_ITEM_AUDIT_MSG = "RELATED_ITEM_AUDIT_MSG";
	public static final String DATE_AUDIT_MGS = "DATE_AUDIT_MGS";
	
	/*Constantes para las acciones*/
	public static final int ADD_REQ_PERMISSIONS_WARRANT = 36;
	public static final int ADD_REQ_PERMISSIONS_CD = 38;
	public static final int ADD_REQ_PERMISSIONS_ILC = 39;
	
	public static final int DELETE_REQ_PERMISSIONS_WARRANT = 40;
	public static final int DELETE_REQ_PERMISSIONS_CD = 42;
	public static final int DELETE_REQ_PERMISSIONS_ILC = 43;
}
