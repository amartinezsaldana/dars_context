package utilities.constants;

public class Constants {

	//Constantes con el nombre de los proyectos.
	public static final String RDHI_RECEPTION_MODULE = "RdhiReceptionModule";
	public static final String RDHI_INTEGRATION_MODULE = "RdhiIntegrationModule";
	
	
	public static final String FIREFOX = "FIREFOX";
	public static final String IP_IVS_SERVER = "IP_IVS_server";
	public static final String IP_MITO_SERVER = "IP_MITO_server";
	public static final String LOGIN_IVS = "login_IVS";
	
	//Constantes a utilizar por la aplicacion
	public static final String IDIOMA = "language";
	public static final String USERSESION = "usuario";
	
	/* CONSTANTES PARA LOS MODULOS DE USUARIO */
	public static final int SILC_MODULE = 1;
	public static final int HIA_MODULE = 2;
	public static final int INTEL_MODULE = 3;
	public static final int CD_MODULE = 3;
	public static final int ILC_MODULE = 4;
	
	/* CONSTANTES PARA LAS RESPUESTAS DE LAS PETICIONES */
	public static final String RDHI_REQUEST_RESPONSE_OK = "OK";
	public static final String RDHI_REQUEST_RESPONSE_FAIL = "KO";
	public static final String RDHI_COPY_REQUEST_RESPONSE_FAIL = "KO_COPY";
	
	/* CONSTANTES PARA LA PRIORIDAD DE LAS SOLICITUDES */
	public static final String RDHI_REQUEST_PRIORITY_NORMAL = "00";
	public static final String RDHI_REQUEST_PRIORITY_URGENTE = "01";
	public static final String RDHI_REQUEST_PRIORITY_EMERGENCIA = "02";
	
	/* CONSTANTES PARA LOS ESTADOS DE LAS SOLICITUDES */
	//FLOW_STATES
	public static final int DRAFT_STATE = 0;
	public static final int SENT_STATE = 1;
	public static final int ACTIVE_STATE = 2;
	public static final int INCOMPLETE_RESPONSE_STATE = 3;
	public static final int COMPLETE_RESPONSE_STATE = 4;
	public static final int CLOSED_STATE = 5;
	public static final int CANCEL_SENT_STATE = 6;
	public static final int CLOSED_CANCELED_STATE = 7;
	public static final int CLOSED_ERROR_STATE = 8;
	public static final int GET_STATUS_SENT_STATE = 9;
	public static final int ERROR = 10;
	public static final int CLOSED_REJECTED = 11;
	
	/* CONSTANTES PARA LOS ESTADOS DE LAS PETICIONES RESPECTO A RELACIONES ENTRE USUARIOS */
	//HI_STATES
	public static final int DRAFT = 1; //Estado conceptual, actualmente no lo usaremos.
	public static final int EDITING = 2;
	public static final int SENT_TO_ADMIN = 3;
	public static final int SEEN_BY_ADMIN = 4;
	public static final int CONFIRMED = 5;
	public static final int REJECTED = 6;
	public static final int SENT_TO_CSP = 7;
	public static final int CLOSED = 8;
	public static final int CLOSED_EXPIRATION = 9;
	public static final int MODIFY_SENT_TO_ADMIN = 10;
	public static final int MODIFY_CONFIRMED = 11;
	public static final int MODIFY_REJECTED = 12;
	public static final int HI_CLOSED_REJECTED = 13;
		
	/* Constantes de los estados que se pueden tener en el RDHI Status de las SENT_REQUESTS	*/
	public static final int RESPONSE_STATUS_ID_READY = 1;
	public static final int RESPONSE_STATUS_ID_NOT_READY = 3;
	public static final int RESPONSE_STATUS_ID_ERROR = 4;
	public static final int RESPONSE_STATUS_ID_IN_DELIVERY = 5;
	public static final int RESPONSE_STATUS_ID_INVALID_REQUEST_ID = 6;

	/* CONSTANTE PARA EL CODIGO DE PAIS ESPAÑA */
	public static final String RDHI_COUNTRY_CODE_SPAIN = "ES";
	public static final String RDHI_COUNTRY_CODE = "[A-Z]{2}";
	
	/* CONSTANTES PARA LAS RUTAS DE LOS MANAGERS DE REQUEST_MESSAGE Y REQUEST_CONSTRAINTS */
	public static final String PACKAGE_REQUEST_MESSAGE = "managers.RequestMessage.";
	public static final String PACKAGE_REQUEST_CONSTRAINTS = "managers.RequestConstraints.";
	
	/*CONSTANTES PARA LOS LOGS*/
	public static final String RDHI_LOG_USERNAME = System.getProperty("user.name");
	
	public static final String SOCIEDADSESION = "sociedad";
	public static final String PARAMETROSSESION = "parametros";
	
	public static String PATH="";
	public static int ACCESS_ID=0;
	
	public static final String SI = "1";
	public static final String NO = "0";
	
	public static final int PENDIENTE = 0;
	public static final int ACTIVA = 1;
	
	//Definimos una constante como valor por defecto del contador de reintentos al insertar un DATA_HEADER.
	public static final int NUM_REINTENTOS = 3;
	
	// Constantes de tipo de peticion para HI1
	public static final int EMAIL = 1;
	public static final int INTERNET = 2;
	public static final int INTERCEPTACION_TELEFONICA = 3;
	
	//Definimos las posibles acciones de los action
	public static final String VOLVER = "volver";
	public static final String BUSCAR = "buscar";
	public static final String FOLDER_DOC="documentos";
	public static final String FOLDER_ESCANER="escaner";
	public static final String FOLDER_LOGOS="logos";
	
	public static final String ZERO_STR = "0";
	
	public static final int PREFIJO_LENGTH = 4;
	public static final int PHONE_LENGTH = 9;
	public static final int USER_PHONE_NUMBER_LENGTH = PREFIJO_LENGTH + PHONE_LENGTH;
	public static final String DEFAULT_PHONE_PREFIX = "0034";
	public static final int MITO_MAX_LENGTH = 20;
	public static final String[] STRINGS_TRUNCAR = {"[)|(]","Las ","las ","Los ","los ","La ","la ","El ","de ","del ","º"};
	
	/* CONSTANTES PARA LA GENERACIÓN DE EXPORTADOS DE ITEMS */
	public static final String LINEA_SEPARACION = "" +
			"<br/><br/><br/><HR color= \"000000 \" align= \"left \" size= \"4 \" width= \"100% \">";
	
	public static final String CABECERA_TRANSCRIPCION = "" +
	"<div style= \"font-family:Arial;font-size:12pt \" width= \"100% \"><b>TRANSCRIPCI&Oacute;N</b></div>" +
		"<HR color= \"000000 \" align= \"left \" size= \"3 \" width= \"100% \">";
	
	public static final String CABECERA_RESUMEN = "" +
	"<div style= \"font-family:Arial;font-size:12pt \" width= \"100% \"><b>RESUMEN</b></div>" +
		"<HR color= \"000000 \" align= \"left \" size= \"3 \" width= \"100% \">";
	
	public static final String DEF_SALTO_DE_PAGINA = "<STYLE>H1.SaltoDePagina{PAGE-BREAK-AFTER: always }</STYLE>";
	
	public static final String SALTO_DE_PAGINA = "<H1 class=SaltoDePagina> </H1>";
	
	public static final String APERTURA_TABLA = ""+
	"<table border=\"6\" width=\"100%\" height=\"100%\">"+
		"<tr><td>";
	
	public static final String CIERRE_TABLA = ""+
	"</td></tr>"+
	"</table>";
	
	public static final String isoEnc = "iso-8859-1";
	public static final String utfEnc = "UTF-8";
	public static String encoding = utfEnc; //Por defecto este sera el encoding usado
	
	/* Constantes para los LEAs de los clientes */
	public static final String LEA_PFN = "PFN01";
	public static final String LEA_CNI = "CNI01";
	
	/* Constante para el path del esquema xsd para las validaciones (Relativa al ./WEB-INF/classes) */
	public static final String RDHI_JAXB_FILE_PATH = "/DataRetention_SP_v4.0_noSignature.xsd";
	public static final String RDHI_JAXB_FILE_PATH_WITH_SIGNATURE = "/DataRetention_SP_v4.0.xsd";

	/* Constante para la extension de los ficheros */
	public static final String EXCEL_EXTENSION = "xls";
	public static final String JSON_EXTENSION = ".json";
	public static final String XML_EXTENSION = "xml";
	public static final String TXT_EXTENSION = "txt";
	//EXTENSIONES DE FICHEROS
	public static final String PDF_EXTENSION = "pdf";
	public static final String RTS_EXTENSION = "rts";
	public static final String EXTENSION_LIST_PROPERTY = "attach_file_ext";

	/* Constantes para saber los posibles ficheros que debemos aceptar en los pollers */ 
	public static final String VALIDATION_SUFFIX = "_tovalidate";
	public static final String SIGN_SUFFIX = "_tosign";
	
	/*CONSTANTES PARA LOS MIME TYPES DE DESCARGA */
	public static final String MIMETYPES_PDF = "pdf";
	public static final String MIMETYPES_DOC = "doc";
	public static final String MIMETYPES_TXT = "txt";
	public static final String MIMETYPES_DOCX = "docx";
	public static final String MIMETYPES_JPG = "jpg";
	public static final String MIMETYPES_JPEG = "jpeg";
	public static final String MIMETYPES_PNG = "png";
	public static final String MIMETYPES_XLS = "xls";
	public static final String MIMETYPES_XLSX = "xlsx";
	public static final String MIMETYPES_ZIP = "zip";
	public static final String MIMETYPES_ISO = "iso";
	public static final String MIMETYPES_NO_EXTENSION = "";
	public static final String DOT = ".";

	/* Constante con la longitud de un GeneralizeTime */
	public static final int GENERALIZED_TIME_LENGTH = 19;
	
	/* Nombre para la provincia que representa un valor no identificado */
	public static final String PROVINCE_CODE_NO_IDENTIF = "99"; 
	public static final String COUNTRY_CODE_NO_IDENTIF = "999"; 
	
	/*Constante para el path del esquema xsd para las validaciones de HI1*/
	public static final String HI1_JAXB_FILE_PATH = "/WMS_Integration_v1.0_UTE.xsd";
	/*Constante para el path del esquema xsd para las validaciones de HI1 version GAITA*/
	public static final String GAITA_HI1_JAXB_FILE_PATH = "/hi1_schema.xsd";
	
	/*Constante indicada en el fichero de configuracion que indica la informacion de contacto que se anade en los xml de error*/
	public static final String ERROR_CONTACT_INFO = "error_contact_info";
	
	/*Constantes para comunciacion con @firma.*/
	public static final String SIGNED_FILE_PATH = "signed_file_path";
	public static final String VALIDATED_FILE_PATH = "validated_file_path";
	
	/*Constants para la el campo StatusSignBean.status de para el método del WebService signedDoc.*/
	public static final String STATUSSIGNBEAN_MESSAGE_OK = "ok";
	public static final String STATUSSIGNBEAN_MESSAGE_ERROR = "error";
	
	/*Constantes para validar la firma que viene en un fichero devuelto por una operadora*/
	public static final String KEYSTORE_LOCATION = "keystore_location";
	public static final String KEYSTORE_PASSWORD =  "keystore_password";
	public static final String VALIDATE_SIGNATURE_ACTIVATED = "validate_signature_activated";
	public static final String CHECK_CERTIFICATE_PETITION_RECEIVED = "check_certificate_petition_received";
	
	//Nodo con firma recibida por parte de la operadora
	public static final String X509CERTIFICATE = "ds:X509Certificate";
	public static final String X509 = "X.509";
	
	//Constante que indica si se va a utilizar el modelo federado ( firma)
	public static final String SIGN_PETITION_ACTIVATED = "sign_petition_activated";
	public static final String ENCODING = "ENCODING";
	
	//Constante que indica a que procedimiento de base de datos se va a llamar para tratar los dataHeader.
	public static final String PROC_INSERT_DATA_HEADER = "{call INSERT_DATA_HEADER(?,?,?,?,?,?)}";
	public static final String PROC_UPDATE_DATA_HEADER = "{call UPDATE_DATA_HEADER(?,?,?,?,?,?,?)}";
	
	//Constante que indica a que procedimiento de BBDD se va a llamar para recoger la PkId de hia que se va a firmar
	public static final String PROC_RETURN_HIA_PK_ID_TO_SIGNATURE = "{call RETURN_HIA_PK_ID_TO_SIGNATURE(?,?)}";
	//Constante que indica a que procedimiento de BBDD se va a llamar para recoger la PkId de hia que se va a enviar
	public static final String PROC_RETURN_HIA_PK_ID_TO_SEND = "{call RETURN_HIA_PK_ID_TO_SEND(?,?)}";
		
	//Constantes que indica a que procedimiento de BBDD se va a llamar para tratar el HI1_REQUESTS	
	public static final String PROC_INSERT_HI1_REQUESTS = "{call INSERT_HI1_REQUESTS(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
	//Constantes que indica a que procedimiento de BBDD se va a llamar para tratar el HI1_REQUESTS	
	public static final String PROC_INSERT_HI1_REQUESTS_CHILD = "{call INSERT_HI1_REQUESTS_CHILD(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
	//Mismo procedimiento que el anterior pero para peticiones de Cese y Prorroga
	public static final String PROC_INSERT_HI1_REQUESTS_CYP = "{call INSERT_HI1_REQUESTS_CYP(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}"; 
	//Mismo procedimiento que el anterior pero para peticiones de Cese y Prorroga
	public static final String PROC_UPDATE_HI1_REQUESTS = "{call UPDATE_HI1_REQUESTS(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
	
	public static final String PROC_RETURN_HI1_PK_ID_TO_SEND = "{call RETURN_HI1_PK_ID_TO_SEND(?,?)}";
	
	//Constante que indica el procedimiento de base de datos que se va a llamar para seleccionar la peticion de LE a procesar.
	public static final String PROC_GET_LATEST_PENDING_LE = "{call GET_LATEST_PENDING_LE(?)}";
	
	public static final String PROC_INSERT_RSP_WARRANT = "{call INSERT_RSP_WARRANT(?,?,?,?,?,?)}";
	
	//Constante que indica el procedimiento de base de datos que se va a llamar para insertar la backup en HI1_REQUESTS_ORIGINAL_BCK
	public static final String INSERT_HI1_REQUESTS_ORIGINAL_BCK = "{call INSERT_HI1_REQ_ORI_BCK(?)}";
	
	//Constante que indica el procedimiento de base de datos que se va a llamar para insertar la backup en HI1_REQUESTS_ORIGINAL_BCK
	public static final String ROLLBACK_MODIFY_BY_REFUSED = "{call ROLLBACK_MODIFY_BY_REFUSED(?)}";
	
	//Constante que define el valor VISIBILITY por defecto para el filtrado con la tabla USER_REQ_PERMISSIONS
	public static final int VISIBILITY_YES= 1;
	public static final int VISIBILITY_NO= 0;
	
	//Constante que indica que la peticion de Pre-Alta no es HIA todavia
	public static final int NO_HIA_REQUESTS = 0;
	
	//Constantes para el estado de las PREALTAS
	public static final int PREALTA_PENDIENTE = 1;
	public static final int PREALTA_COMPLETA = 2;
	public static final int PREALTA_RECHAZADA = 3;
	public static final int PREALTA_GENERANDO_PETICIONES = 4;
	
	//Constantes para los estados de las peticiones HIA correspondientes a la PREALTA
	public static final int PREALTA_REQUEST_PENDIENTE = 1;
	public static final int PREALTA_REQUEST_GENERADA = 2;
	public static final int PREALTA_REQUEST_RECHAZADA = 3;
	
	//Constante que representa la variable que el nombre de usuario de sesion asume
	public static final String USERNAME = "userName";
	
	//Errores para cuando se procesa incorrectamente un fichero de entrada.
	public static final String ERR_000 = "ERR_000";
	public static final String ERR_001 = "ERR_001";
	public static final String ERR_000_DESC = "ERR_000";
	public static final String ERR_001_DESC = "Error en el procesamiento en el Modelo Federado";
	
	//Organizaciones
	public static String ORG_DGP = "DGP";
	public static String ORG_PFN = "PFN";
	public static String ORG_GC = "GC";
	
	//Añadimos variables para WARRANT_STATE_ID 
	public static int WARRANT_STATE_PENDIENTE = 1;
	public static int WARRANT_STATE_PTE_POR_RECHAZO = 2;
	public static int WARRANT_STATE_TRAMITADO = 3;
	
	//WARRANT_REQUEST_TYPE_ID
	public static int WARRANT_REQUEST_TYPE_CD = 1;
	public static int WARRANT_REQUEST_TYPE_ILC = 2;
	public static int WARRANT_REQUEST_TYPE_CD_ILC = 3;
	public static int WARRANT_REQUEST_TYPE_NO_TIENE = 99;
	
	//Constante que indica si la peticion ha sido borrada o no
	public static int REQUEST_DELETE_YES = 1;
	public static int REQUEST_DELETE_NO = 0;
	
	//Constantes que definen los tipos de ficheros que se pueden añadir al generar al zip para las OMV
	public static final String ZIP_FILE_WARRANT_STR= "WARRANT";
	public static final String ZIP_FILE_REQUEST_STR= "REQUEST";
	public static final String ZIP_FILE_ATTACH_STR= "ATTACH";
	
	/*CONSTANTES que contienen el nombre de las propiedades a leer del fichero 'Configuration.properties' de DWMSConfig
	 * para leer el numero de días a calcular.*/
	public static final String CLOSE_REQ_DAYS_TO_CHECK = "closed_req_check_days";
	public static final String ACTIVE_REQ_DAYS_TO_CHECK = "active_req_check_days";
	
	/*CONSTANTES que contienen el nombre de las propiedades a leer del fichero 'Configuration.properties' de DWMSConfig
	 * para leer el numero de días a calcular para las duplicidades de hi1.*/
	public static final String CLOSE_REQ_DAYS_TO_CHECK_HI1 = "closed_req_check_days_hi1";
	public static final String ACTIVE_REQ_DAYS_TO_CHECK_HI1 = "active_req_check_days_hi1";
	
	//Constante con el nombre de la propiedad de configuracion para usar la API o la funcionalidad hi1 con el XML de GAITA
	public static final String API_CONFIGURATION_HI1 = "API_CONFIGURATION_HI1";
	
	public static final String VALIDATE_SIGNATURE = "VALIDATE_SIGNATURE";
	public static final String URL_WEB_SERVICE_SIGN = "URL_WEB_SERVICE_SIGN";
	public static final String SIGNATURE_TYPE_ON_GENERATION = "SIGNATURE_TYPE_ON_GENERATION";
	public static final String URL_WEB_SERVICE_VALIDATE = "URL_WEB_SERVICE_VALIDATE";
	public static final String SIGNATURE_TYPE_ON_VALIDATION = "SIGNATURE_TYPE_ON_VALIDATION";
	public static final String NOT_SUPPORTED_SIGNATURE_TYPE = "Tipo de firma no soportado";
	
	//constante con el nombre de la propiedad de configuracion de descarga de evidencia legal
	public static final String DOWNLOAD_LE_CONFIGURATION = "download_le_configuration";
	
	//
	public static final String NOT_AVALIBLE_TEXT = "N/A";
	
	/*Constantes de los parametros para la cadena del nodo almacenada en la tabal HIERARCHY_NODES*/
	public static final String USER_H_NODE_CODE = "user_HNode_code";
	public static final String USER_H_NODE_PK_ID = "user_HNode_PkId";
	
	/* Constantes de los estados de procesamiento de una peticion */
	public static final int CO001_INITIAL_STATE = 0;
	public static final int CO001_PROCESSING = 1;
	public static final int CO001_PENDING_SIGNATURE = 2;
	public static final int CO001_SIGNATURE_ERROR = 3;
	public static final int CO001_PENDING_SEND = 4;
	public static final int CO001_SENT = 5;
	public static final int CO001_SENT_ERROR = 6;
	
}
	