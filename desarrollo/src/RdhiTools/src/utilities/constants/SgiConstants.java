package utilities.constants;

public class SgiConstants {

	/**Constantes que se corresponden con los campos recibidos en la request al realizar 
	 * submit del formulario de creacion de incidencias, se corresponden con el NAME de los 
	 * campos del formulario*/
	public static final String PARAM_INC_COD_GRUPO = "CREATION_COD_GRUPO";
	public static final String PARAM_INC_COD_USER = "CREATION_USER_CODE";
	public static final String PARAM_INC_CONTACT_PHONE = "PHONE_NUMBER";
	public static final String PARAM_INC_CONTACT_MAIL = "EMAIL";
	public static final String PARAM_INC_TYPE = "INC_TYPE_ID";
	public static final String PARAM_INC_COMMENTS = "INC_COMMENTS";
	public static final String PARAM_INC_STATE = "INC_STATES";
	public static final String PARAM_INC_COURT_ID = "INC_COURT_ID" ;
	public static final String PARAM_INC_ILC_ID = "INC_ILC_ID";
	public static final String PARAM_INC_ILC_NUMBER = "INC_ILC_NUMBER";
	public static final String PARAM_INC_REQ_ID = "INC_REQ_ID";
	public static final String PARAM_INC_REQ_NUMBER = "INC_REQ_NUMBER";
	public static final String PARAM_INC_PROCEDURE_NUMBER = "INC_PROCEDURE_NUMBER";
	public static final String PARAM_INC_PROCEDURE_TYPE = "INC_PROCEDURE_TYPE";
	public static final String PARAM_INC_CSP_ID = "INC_CSP_ID";
	public static final String PARAM_INC_LEA_ID = "INC_LEA_ID";
	public static final String PARAM_INC_USER_GROUP = "CREATION_USER_GROUP";
	public static final String PARAM_INC_H_NODE_STR = "h_node_str";
	public static final String PARAM_INC_H_NODE_ID = "h_node_id";
	//Campo resumen
	public static final String PARAM_INC_SHORT_DESC = "SHORT_DESC";
	
	public static final String PARAM_INC_REJECT_COMMENT = "INC_REJECT_COMMENTS";
	public static final String PARAM_INC_CLOSE_COMMENT = "INC_CLOSE_COMMENTS";
	
	public static final String PARAM_INC_REJECT_ATTACH_ID ="INC_REJECT_ATTACH_ID";
	public static final String PARAM_INC_CLOSE_ATTACH_ID ="INC_CLOSE_ATTACH_ID";
	
	/**Constantes para los tipos de incidencias del sistema.*/
	public static final int INC_TYPE_ILC = 1;
	public static final int INC_TYPE_CD = 2;
	public static final int INC_TYPE_HW = 3;
	public static final int INC_TYPE_SW = 4;
	public static final int INC_TYPE_DARS = 5;
	public static final int INC_TYPE_RET_ILC = 6;
	public static final int INC_TYPE_RET_CD = 7;
	public static final int INC_TYPE_BBR = 8;
	public static final int INC_TYPE_OTHER = 9;
	
	public static final int INC_STATUS_EDIT = 1;
	public static final int INC_STATUS_OPEN = 2;
	public static final int INC_STATUS_SEEN = 3;
	public static final int INC_STATUS_PROGRESS = 4;
	public static final int INC_STATUS_REJECT = 5;
	public static final int INC_STATUS_CLOSE = 6;
	
	/**Constantes de los tipos de comentarios que pueden generarse de una incidencia*/
	public static final int INC_COMMENT_TYPE_GENERIC = 1;
	public static final int INC_COMMENT_TYPE_REJECT = 2;
	public static final int INC_COMMENT_TYPE_CLOSE = 3;
	
	/**Constantes de los tipos de adjuntos de una incidencia*/
	public static final int INC_ATTACH_TYPE_COMMON = 1;
	public static final int INC_ATTACH_TYPE_REJECT = 2;
	public static final int INC_ATTACH_TYPE_CLOSE = 3;
	
	/**Constantes de los procedimientos del modulo de SGI */
	public static final String PROCEDURE_INSERT_INC = "SGI_INSERT_INC_PROC";
	public static final String PROCEDURE_CHECK_EDIT_USER = "CHECK_INC_EDITING_USER";
}
