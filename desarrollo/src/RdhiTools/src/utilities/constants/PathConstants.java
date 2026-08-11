package utilities.constants;

public class PathConstants {

	/*********Constantes para los items de las rutas*********/
	/**
	 * PI = path item
	 */
	public static final String PI_CSP = "CSP"; /* Alias de la operadora*/
	public static final String PI_ID = "ID";/*ID de la tabla*/
	public static final String PI_ID_WARRANT = "ID_WARRANT"; /* identificador de los mandamientos formato LEA_YY_XXXXXXX*/
	public static final String PI_REQ_NUMBER = "REQUEST_NUMBER";/*Request number de la peticion*/
	public static final String PI_DATE = "DATE";
	public static final String PI_YEAR = "YEAR";
	public static final String PI_MONTH = "MONTH";
	public static final String PI_DAY = "DAY";
	public static final String PI_LEA_ROOT = "LEA_ROOT";
	public static final String PI_MC = "MC";
	public static final String PI_TIMESTAMP = "#TIMESTAMP#";
	public static final String PI_ORGANIZATION = "#ORGANIZATION#";
	
	/**
	 * Constantes para los items de las rutas de LE
	 */
	public static final String PI_COG_GRUPO = "COD_GRUPO";
	public static final String PI_LE = "LE";
	public static final String PI_DVD = "DVD";
	public static final String PI_DILIGENCIAPREVIA = "DP";
	public static final String PI_MANDAMIENTO = "WARRANT";
	public static final String PI_SOLICITUD = "SOLICITUD";
	public static final String PI_RESPUESTA = "RESPUESTA";

	/**
	 * Constantes para los items del SGI
	 */
	public static final String PI_INC_REF_NUMBER = "INC_REF_NUMBER";
	public static final String PI_INC_ATTACH_TYPE = "ATTACH_TYPE"; 
	
	/**
	 * Constante para generar la carpeta de adjuntos en el zip de envio a las OMV
	 */
	public static final String ATTACH_ZIP_FOLDER_NAME = "Adjuntos";

	/***********Constantes para los tipos de rutas***********/
	/**
	 * PT = path type
	 * rec = recepcion
	 * env = envio
	 */
	/********HIA********/
	/*Recepcion*/
	public static final int PT_HIA_REC_ENTRADA = 1;
	public static final int PT_HIA_REC_PROCESADOS = 2;
	public static final int PT_HIA_REC_PTE_RESULTADO = 3;
	public static final int PT_HIA_REC_ERROR = 4;
	public static final int PT_HIA_REC_ENTRADA_DMZ = 14;
	public static final int PT_HIA_REC_DESCARGA_DMZ = 15;
	public static final int PT_HIA_REC_RECHAZADOS_OMV = 48;
	public static final int PT_HIA_REC_FIRMAS_OMV = 49;
	//0003246: SIGMA-CNP: Bucle de generación de errores en rdhiReceptionControlModule
	public static final int PT_HIA_REC_PROCESADOS_DUPLICADOS = 51;
	/*ReceptionSemforos*/
	public static final int PT_HIA_REC_SMF_ENTRADA = 21;
	public static final int PT_HIA_REC_SMF_PTE_RESULTADO = 22;
	public static final int PT_HIA_REC_SMF_ENTRADA_DMZ = 23;
	
	/*Envio*/
	public static final int PT_HIA_ENV_ENVIADOS_DMZ = 5;
	public static final int PT_HIA_ENV_ENVIADOS = 6;
	public static final int PT_HIA_ENV_PTE_ENVIO = 7;
	public static final int PT_HIA_ENV_ADJUNTOS_DEFECTO = 8;
	public static final int PT_HIA_ENV_MANDAMIENTOS_DEFECTO = 9;
	/*Historico*/
	public static final int PT_HIA_HISTORICOS = 16;
	
	/********HI1********/
	/*Envio*/
	public static final int PT_HI1_ENV_ENVIADOS = 13;
	public static final int PT_HI1_ENV_PTE_ENVIO = 12;
	/*Historico*/
	public static final int PT_HI1_HISTORICOS = 17;
	
	/********LE********/
	public static final int PT_LE_GENERADOS = 18;
	public static final int PT_LE_RECURSOS = 19;
	public static final int PT_LE_RUTA_LEGAL_EVIDENCE = 20;
	
	/*******OMV********/
	public static final int PT_OMV_JASPER = 24;
	public static final int PT_OMV_JASPER_IMAGES = 25;
	public static final int PT_HIA_OMV_PTE_ENVIAR = 26;
	
	/******API*******/
	public static final String HIA = "HIA";
	public static final String HI1 = "HI1";
	public static final int PT_API_REC_ENTRADA = 27;
	public static final int PT_API_REC_DESCARGA_DMZ = 36;
	public static final int PT_API_REC_PROCESADOS = 28;
	public static final int PT_API_REC_ERROR = 29;
	public static final int PT_API_REC_PROCESADOS_ERROR = 40;
	
	/******SGI******/
	//En la tabla SGI_PATH_TYPES
	public static final int PT_SGI_ADJUNTOS_DEFECTO = 1;
	public static final int PT_SGI_ADJUNTOS_INCIDENCIA = 2;
	
	/********LECRIM*********/
	public static final int PT_LEC_REC_ENTRADA = 53;
	public static final int PT_LEC_REC_PROCESADOS = 54;
	public static final int PT_LEC_REC_PTE_RESULTADO = 55;
	public static final int PT_LEC_REC_ERROR = 56;
	public static final int PT_LEC_REC_ENTRADA_DMZ = 57;
	public static final int PT_LEC_REC_DESCARGA_DMZ = 58;
	public static final int PT_LEC_REC_PROCESADOS_DUPLICADOS = 59;
	//Semaforos LECRIM
	public static final int PT_LEC_REC_SMF_ENTRADA = 60;
	public static final int PT_LEC_REC_SMF_PTE_RESULTADO = 61;
	public static final int PT_LEC_REC_SMF_ENTRADA_DMZ = 62;
	
	public static final int PT_LEC_REC_RECHAZADOS_OMV = 63;
	public static final int PT_LEC_REC_FIRMAS_OMV = 64;
	
	public static final int PT_LEC_REC_OFICIOS_DEFECTO = 71;
	
	/**
	 * Constantes para los items de las rutas de LECRIM
	 */
	public static final String PI_LEC_NUMBER = "#LEC_NUMBER#";
	public static final String PI_ID_OFICIO = "#ID_OFICIO#";
	
	
}
