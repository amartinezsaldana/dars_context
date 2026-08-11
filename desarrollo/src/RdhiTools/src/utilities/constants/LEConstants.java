package utilities.constants;

public class LEConstants {
	
	//Estados de una LE.
	public static final int PENDIENTE = 1;
	public static final int EN_CURSO = 2;
	public static final int FINALIZADA = 3;
	public static final int ERROR = 4;
	public static final int BORRADOR = 5;
	
	/*********************Tarea Periodica*************************/
	//Tamano de un DVD, se deja espacio para los recursos comunes.
	public static final long DVD_SIZE = 4657319808L;

	//Parte del HTML que ira escrito antes del aspecto (stylesheet) de la pagina ( que el usuario puede configurar).
	public static final String HTML_PRE = "<!DOCTYPE html>" + 
			"<html>" + 
			"<head>" +
			"<title>DWMS LE</title>" + 
			"<meta http-equiv='Content-Type' content='text/html; charset=utf-8'>" +
			"<meta http-equiv='X-UA-Compatible' content='IE=Edge'>"+
			"<link rel='shortcut icon' src='dars.ico' type='image/x-icon'/> " +
			"<script type='text/javascript' src='Ext/ext-all.js'></script>" + 
			"<script type='text/javascript' src='Ext/ext-theme-neptune/ext-theme-neptune.js'></script>" + 
			"<script type='text/javascript' src='Ext/ext-locale/ext-locale-es.js?ver=1.0'></script>";
	
	//Parte del HTML que ira escrito despues del aspecto (stylesheet) de la pagina ( que el usuario puede configurar).
	public static final String HTML_POST = 
			"<script type='text/javascript' src='dwms_le.js'></script>" + 
			"<script type='text/javascript' src='jsonJS.js'></script>" + 
			"</head>" +
			"<body></body>" + 
			"</html>";
	
	//Nombre del fichero HTML que sera el que visualice la LE.
	public static final String HTML_FILENAME = "dwms_le.html";
	//Nombre del fichero JS que contiene el JSON de la estructura de la LE.
	public static final String JS_FILENAME = "jsonJS.js";
	
	//Nodos del JSON a rellenar.
	public static final String TEXT = "text";
	public static final String PATH = "path";
	public static final String FILETYPE = "fileType";
	public static final String NODE = "node";
	public static final String FICHEROS_SOLICITUD = "ficherosSolicitud";
	public static final String DVD = "dvd";
	public static final String LEAF = "leaf";
	

	/************************Formulario***************************/
	public static final String SERVLET_RESPONSE_KEY = "dlePkId";
	public static final String SERVLET_RESPONSE_REFERENCE = "dleRef";
	public static final String REFERENCE_NUM_KEY = "LE_";
	
}
