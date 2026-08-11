package utilities.constants;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Clase que recoge los nombres que las columnas de los XLS deben de tener.
 * @author DARS
 *
 */
public class ExcelConstants {
	//Party Roles de Origen.
	public static final String ORIGINATING_PARTY= "originating-Party";
	public static final String SMS_ORIGINATOR= "smsOriginator";
	public static final String MMS_ORIGINATOR= "mmsOriginator";
	public static final String REDIRECTING= "redirecting";
	
	public static final String ROAMING= "roaming";
	//Party Roles de Destino.
	public static final String TERMINATING_PARTY= "terminating-Party";
	public static final String SMSRECIPIENT = "smsRecipient";
	public static final String MMSRECIPIENT = "mmsRecipient";
	public static final String FORWARDED_TO_PARTY= "forwarded-to-Party";
	
	//Diferentes tipos de PartyRoles.
	public static final String[] PARTYROLE_ORIGIN = {ORIGINATING_PARTY,SMS_ORIGINATOR,MMS_ORIGINATOR,REDIRECTING};
	public static final String[] PARTYROLE_ROAMING = {ROAMING};
	public static final String[] PARTYROLE_DESTINATION = {TERMINATING_PARTY,SMSRECIPIENT,MMSRECIPIENT,FORWARDED_TO_PARTY};
	
	//CSP's
	public static final String CSP_VOD = "VOD";
	
	//Constantes necesarias.
	public static final String GLOBAL_INFORMATION_RECORD_NUMBER = "INFO ADIC. GLOBAL";
	public static final String EXCEL_CONSTANT_EMPTY_WORKBOOK = "Respuesta sin Datos por parte del CSP";
	
	//Constantes para los Excels.
	public static final String EXCEL_CONFIGURATION_SEPARADOR_FICHEROS_CONFIGURACION = "\\|";
	//Separador entre los bloques que definen el nombre de una columna, su nombre modificado y su visibilidad.
	public static final String EXCEL_CONFIGURATION_SEPARADOR_COLUMNA = ",";
	
	//Constantes de los campos de salida de los Resultados ETSI.
	public static final String ADDITIONAL_CONTACT_INFO = "Información Adicional - Contacto";
	public static final String ADDITIONAL_OTHER_INFO = "Información Adicional - Otra información";
	public static final String APELLIDO_CLIENTE = "Apellido Cliente";
	public static final String APELLIDO_CLIENTE_DESTINO = "Apellido Cliente Destino";
	public static final String APELLIDO_CLIENTE_ORIGEN = "Apellido Cliente Origen";
	public static final String CGI = "CGI";
	public static final String CGI_DESTINO = "CGI Destino";
	public static final String CGI_ORIGEN  = "CGI Origen";
	public static final String DIRECCION_CELDA = "Dirección Celda";
	public static final String DIRECCION_CELDA_DESTINO = "Dirección Celda Destino";
	public static final String DIRECCION_CELDA_ORIGEN = "Dirección Celda Origen";
	public static final String DIRECCION_CLIENTE = "Dirección Cliente";
	public static final String DIRECCION_CLIENTE_DESTINO = "Dirección Cliente Destino";
	public static final String DIRECCION_CLIENTE_ORIGEN = "Dirección Cliente Origen";
	public static final String DIRECCION_CORREO_DESTINO = "Dirección correo Destino";
	public static final String DIRECCION_CORREO_ORIGEN = "Dirección correo Origen";
	public static final String DOCUMENTO = "Documento";
	public static final String DOCUMENTO_DESTINO = "Documento Destino";
	public static final String DOCUMENTO_ORIGEN = "Documento Origen";
	public static final String DOMICILIO = "Domicilio";
	public static final String DURACION = "duracion";
	public static final String DURACION_ASIGNACION_IP = "Duración asignación IP";
	public static final String EMAIL = "email";
	public static final String FECHA_ACTIVACION = "Fecha Activación";
	public static final String FECHA_ALTA = "Fecha Alta";
	public static final String FECHA_BAJA = "Fecha Baja";
	public static final String FECHA_HORA_ENVIO = "Fecha/Hora Envío";
	public static final String FECHA_HORA_EVENTO= "Fecha/Hora evento";
	public static final String FECHA_HORA_FIN = "Fecha/Hora Fin";
	public static final String FECHA_HORA_FIN_ASIGNACION_IP = "Fecha/Hora Fin asignación IP";
	public static final String FECHA_HORA_FIN_ASIGNACION_PUERTO = "Fecha/Hora Fin asignación puerto";
	public static final String FECHA_HORA_INICIO = "Fecha/Hora Inicio";
	public static final String FECHA_HORA_INICIO_ASIGNACION_IP = "Fecha/Hora Inicio asignación IP";
	public static final String FECHA_HORA_INICIO_ASIGNACION_PUERTO = "Fecha/Hora Inicio asignación puerto";
	public static final String ICC = "ICC";
	public static final String IMEI_DESTINO = "IMEI Destino";
	public static final String IMEI_IMEI_DESTINO = "IMEI IMEI Destino";
	public static final String IMEI_ORIGEN = "IMEI Origen";
	public static final String IMSI_DESTINO = "IMSI Destino";
	public static final String IMSI_IMSI_DESTINO  = "IMSI IMSI Destino";
	public static final String IMSI_ORIGEN = "IMSI Origen";
	public static final String IPV4 = "iPv4";
	public static final String IPV6 = "iPv6";
	public static final String IPV6_CON_RANGO = "iPv6 (con rango)";
	public static final String LATITUD_CELDA = "Latitud Celda";
	public static final String LATITUD_CELDA_DESTINO = "Latitud Celda Destino";
	public static final String LATITUD_CELDA_ORIGEN = "Latitud Celda Origen";
	public static final String LINEA = "Línea";
	public static final String LINEA_DESTINO = "Línea Destino";
	public static final String LINEA_ORIGEN = "Línea Origen";
	public static final String LOCALIDAD_CELDA = "Localidad Celda";
	public static final String LOCALIDAD_CELDA_DESTINO = "Localidad Celda Destino";
	public static final String LOCALIDAD_CELDA_ORIGEN = "Localidad Celda Origen";
	public static final String LONGITUD_CELDA = "Longitud Celda";
	public static final String LONGITUD_CELDA_DESTINO = "Longitud Celda Destino";
	public static final String LONGITUD_CELDA_ORIGEN = "Longitud Celda Origen";
	public static final String MEDIOS_DE_PAGO_CONTRATO= "Medios de pago (contrato)";
	public static final String MEDIOS_DE_PAGO_PREPAGO = "Medios de pago (prepago)";
	public static final String MSISDN= "MSISDN";
	public static final String NOMBRE_CLIENTE = "Nombre Cliente";
	public static final String NOMBRE_CLIENTE_DESTINO = "Nombre Cliente Destino";
	public static final String NOMBRE_CLIENTE_ORIGEN = "Nombre Cliente Origen";
	public static final String NUMERO_DESTINO = "Número Destino";
	public static final String NUMERO_LINEA_ADSL = "Número línea (adsl)";
	public static final String NUMERO_LINEA_GPRS = "Número línea (gprs)";
	public static final String NUMERO_ORIGEN = "Número Origen";
	public static final String PROVINCIA_CELDA = "Provincia Celda";
	public static final String PROVINCIA_CELDA_DESTINO = "Provincia Celda Destino";
	public static final String PROVINCIA_CELDA_ORIGEN = "Provincia Celda Origen";
	public static final String PUERTO_ASIGNADO = "puerto asignado";
	public static final String PUK1= "Puk1";
	public static final String PUK2= "Puk2";
	public static final String RANGO_IPV6 = "rango iPv6";
	public static final String RECORD_NUMBER = "Num. Registro";
	public static final String SENTIDO_DESTINO = "Sentido Destino";
	public static final String SENTIDO_ORIGEN = "Sentido Origen";
	public static final String TIPO_CONTRATO= "Tipo Contrato";
	public static final String TIPO_DE_CONTRATO= "Tipo de Contrato";
	public static final String TIPO_DOCUMENTO = "Tipo Documento";
	public static final String TIPO_DOCUMENTO_DESTINO = "Tipo Documento Destino";
	public static final String TIPO_DOCUMENTO_ORIGEN = "Tipo Documento Origen";
	
	//Contiene el CommunicationType
	public static final String TIPO_EVENTO_1 = "Tipo evento 1";
	//Contiene BearerService.
	public static final String TIPO_EVENTO_2 = "Tipo evento 2";
	
	//Header para cada tipo ETSI.
	public static final String[] TYPE_01_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,APELLIDO_CLIENTE,NOMBRE_CLIENTE,DOMICILIO,TIPO_DOCUMENTO,DOCUMENTO,LINEA,FECHA_ALTA,FECHA_BAJA,TIPO_CONTRATO};
	public static final String[] TYPE_02_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_INICIO,FECHA_HORA_FIN,LINEA, APELLIDO_CLIENTE, NOMBRE_CLIENTE, DOMICILIO, TIPO_DOCUMENTO, DOCUMENTO};
	public static final String[] TYPE_03_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,LINEA,FECHA_ALTA,FECHA_BAJA};
	public static final String[] TYPE_04_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,ICC, PUK1, PUK2};
	public static final String[] TYPE_05_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_EVENTO,MSISDN};
	public static final String[] TYPE_06_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_ALTA, FECHA_BAJA};
	public static final String[] TYPE_07_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,LINEA, FECHA_ALTA, FECHA_BAJA, TIPO_DE_CONTRATO, MEDIOS_DE_PAGO_PREPAGO, MEDIOS_DE_PAGO_CONTRATO};
	public static final String[] TYPE_08_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,LINEA, FECHA_ALTA, FECHA_BAJA, TIPO_CONTRATO};
	public static final String[] TYPE_09_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN, NUMERO_ORIGEN, IMSI_ORIGEN, IMEI_ORIGEN, SENTIDO_DESTINO, NUMERO_DESTINO, IMSI_DESTINO, IMEI_DESTINO, FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION,TIPO_EVENTO_1,TIPO_EVENTO_2};
	public static final String[] TYPE_10_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN, NUMERO_ORIGEN,CGI_ORIGEN,LATITUD_CELDA_ORIGEN, LONGITUD_CELDA_ORIGEN,DIRECCION_CELDA_ORIGEN,PROVINCIA_CELDA_ORIGEN,LOCALIDAD_CELDA_ORIGEN, IMSI_ORIGEN,IMEI_ORIGEN,SENTIDO_DESTINO,NUMERO_DESTINO,CGI_DESTINO,LATITUD_CELDA_DESTINO,LONGITUD_CELDA_DESTINO,DIRECCION_CELDA_DESTINO,PROVINCIA_CELDA_DESTINO,LOCALIDAD_CELDA_DESTINO,IMSI_DESTINO,IMEI_DESTINO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION,TIPO_EVENTO_1,TIPO_EVENTO_2};
	public static final String[] TYPE_11_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN, LINEA_ORIGEN,IMSI_ORIGEN,IMEI_ORIGEN,SENTIDO_DESTINO,LINEA_DESTINO,IMSI_DESTINO,IMEI_DESTINO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION};
	public static final String[] TYPE_12_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN,LINEA_ORIGEN,CGI_ORIGEN,LATITUD_CELDA_ORIGEN,LONGITUD_CELDA_ORIGEN,DIRECCION_CELDA_ORIGEN,PROVINCIA_CELDA_ORIGEN,LOCALIDAD_CELDA_ORIGEN,IMSI_ORIGEN,IMEI_ORIGEN,SENTIDO_DESTINO,LINEA_DESTINO,CGI_DESTINO,LATITUD_CELDA_DESTINO,LONGITUD_CELDA_DESTINO,DIRECCION_CELDA_DESTINO,PROVINCIA_CELDA_DESTINO,LOCALIDAD_CELDA_DESTINO,IMSI_DESTINO,IMEI_DESTINO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION};
	
	// Diferentes partes de la cabecera del tipo 13.
	public static final String[] TYPE_13_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN,NUMERO_ORIGEN,CGI_ORIGEN,LATITUD_CELDA_ORIGEN,LONGITUD_CELDA_ORIGEN,DIRECCION_CELDA_ORIGEN,PROVINCIA_CELDA_ORIGEN,LOCALIDAD_CELDA_ORIGEN,IMSI_ORIGEN,IMEI_ORIGEN,NOMBRE_CLIENTE_ORIGEN,APELLIDO_CLIENTE_ORIGEN,DIRECCION_CLIENTE_ORIGEN,TIPO_DOCUMENTO_ORIGEN,DOCUMENTO_ORIGEN,SENTIDO_DESTINO,NUMERO_DESTINO,CGI_DESTINO,LATITUD_CELDA_DESTINO,LONGITUD_CELDA_DESTINO,DIRECCION_CELDA_DESTINO,PROVINCIA_CELDA_DESTINO,LOCALIDAD_CELDA_DESTINO,IMSI_DESTINO,	IMEI_DESTINO,	NOMBRE_CLIENTE_DESTINO,	APELLIDO_CLIENTE_DESTINO,	DIRECCION_CLIENTE_DESTINO,TIPO_DOCUMENTO_DESTINO,DOCUMENTO_DESTINO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION,TIPO_EVENTO_1,TIPO_EVENTO_2};
	public static final String[] TYPE_14_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,SENTIDO_ORIGEN,NUMERO_ORIGEN,IMSI_ORIGEN,IMEI_ORIGEN,NOMBRE_CLIENTE_ORIGEN,APELLIDO_CLIENTE_ORIGEN,DIRECCION_CLIENTE_ORIGEN,TIPO_DOCUMENTO_ORIGEN,DOCUMENTO_ORIGEN,SENTIDO_DESTINO,NUMERO_DESTINO,
		IMSI_IMSI_DESTINO,IMEI_IMEI_DESTINO,NOMBRE_CLIENTE_DESTINO,APELLIDO_CLIENTE_DESTINO,DIRECCION_CLIENTE_DESTINO,TIPO_DOCUMENTO_DESTINO,DOCUMENTO_DESTINO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION,TIPO_EVENTO_1,TIPO_EVENTO_2};
	
	public static final String[] TYPE_15_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION,CGI,LATITUD_CELDA,LONGITUD_CELDA,DIRECCION_CELDA,PROVINCIA_CELDA,LOCALIDAD_CELDA};
	
	public static final String[] TYPE_16_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,APELLIDO_CLIENTE,NOMBRE_CLIENTE,DIRECCION_CLIENTE,TIPO_DOCUMENTO,DOCUMENTO,FECHA_HORA_INICIO,FECHA_HORA_FIN,DURACION};
	public static final String[] TYPE_17_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_INICIO_ASIGNACION_IP,FECHA_HORA_FIN_ASIGNACION_IP,DURACION_ASIGNACION_IP,IPV4,IPV6,IPV6_CON_RANGO,RANGO_IPV6,PUERTO_ASIGNADO,FECHA_HORA_INICIO_ASIGNACION_PUERTO,FECHA_HORA_FIN_ASIGNACION_PUERTO,NUMERO_LINEA_GPRS,NUMERO_LINEA_ADSL};
	public static final String[] TYPE_18_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_ALTA,FECHA_BAJA,EMAIL};
	public static final String[] TYPE_19_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_ENVIO,DIRECCION_CORREO_ORIGEN,DIRECCION_CORREO_DESTINO};
	public static final String[] TYPE_20_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_ENVIO,DIRECCION_CORREO_ORIGEN};
	public static final String[] TYPE_21_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_HORA_ENVIO,DIRECCION_CORREO_DESTINO};
	public static final String[] TYPE_22_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_ALTA,FECHA_BAJA,APELLIDO_CLIENTE,NOMBRE_CLIENTE,DIRECCION_CLIENTE,TIPO_DOCUMENTO,DOCUMENTO};
	public static final String[] TYPE_23_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_ALTA,FECHA_BAJA};
	public static final String[] TYPE_24_HEADERS = {RECORD_NUMBER,ADDITIONAL_CONTACT_INFO,ADDITIONAL_OTHER_INFO,FECHA_ACTIVACION};
	
	//Conjuntos de elementos que representan a las cabeceras con multiplicidad.
	public static final Set<String> TYPE_01_MULTIPLICITY = new HashSet<String>(Arrays.asList(LINEA,FECHA_ALTA,FECHA_BAJA,TIPO_CONTRATO));
	public static final Set<String> TYPE_02_MULTIPLICITY = new HashSet<String>(Arrays.asList(LINEA,APELLIDO_CLIENTE,NOMBRE_CLIENTE,DOMICILIO,TIPO_DOCUMENTO,DOCUMENTO));
	public static final Set<String> TYPE_03_MULTIPLICITY = new HashSet<String>(Arrays.asList(LINEA,FECHA_ALTA,FECHA_BAJA));
	public static final Set<String> TYPE_04_MULTIPLICITY = new HashSet<String>(Arrays.asList(ICC,PUK1,PUK2));
	public static final Set<String> TYPE_06_MULTIPLICITY = new HashSet<String>(Arrays.asList(FECHA_ALTA,FECHA_BAJA));
	public static final Set<String> TYPE_07_MULTIPLICITY = new HashSet<String>(Arrays.asList(LINEA,FECHA_ALTA,FECHA_BAJA,TIPO_DE_CONTRATO,MEDIOS_DE_PAGO_PREPAGO,MEDIOS_DE_PAGO_CONTRATO));
	public static final Set<String> TYPE_08_MULTIPLICITY = new HashSet<String>(Arrays.asList(LINEA,FECHA_ALTA,FECHA_BAJA,TIPO_CONTRATO));
	public static final Set<String> TYPE_15_MULTIPLICITY = new HashSet<String>(Arrays.asList(CGI,LATITUD_CELDA,LONGITUD_CELDA,DIRECCION_CELDA,PROVINCIA_CELDA,LOCALIDAD_CELDA));
	
	//Constantes para las lineas del ExcelConfiguration.properties
	public static final String TIPO_01 = "TIPO_01";
	public static final String TIPO_02 = "TIPO_02";
	public static final String TIPO_03 = "TIPO_03";
	public static final String TIPO_04 = "TIPO_04";
	public static final String TIPO_05 = "TIPO_05";
	public static final String TIPO_06 = "TIPO_06";
	public static final String TIPO_07 = "TIPO_07";
	public static final String TIPO_08 = "TIPO_08";
	public static final String TIPO_09 = "TIPO_09";
	public static final String TIPO_10 = "TIPO_10";
	public static final String TIPO_11 = "TIPO_11";
	public static final String TIPO_12 = "TIPO_12";
	public static final String TIPO_13 = "TIPO_13";
	public static final String TIPO_14 = "TIPO_14";
	public static final String TIPO_15 = "TIPO_15";
	public static final String TIPO_16 = "TIPO_16";
	public static final String TIPO_17 = "TIPO_17";
	public static final String TIPO_18 = "TIPO_18";
	public static final String TIPO_19 = "TIPO_19";
	public static final String TIPO_20 = "TIPO_20";
	public static final String TIPO_21 = "TIPO_21";
	public static final String TIPO_22 = "TIPO_22";
	public static final String TIPO_23 = "TIPO_23";
	public static final String TIPO_24 = "TIPO_24";
	
	//Constantes
	public static final String DATO_APORTADO = "Dato aportado: ";
	
	public static final String GENERAR_EXCEL_VACIO = "GENERAR_EXCEL_VACIO";
	
	
	/**CONSTANTES PARA DEFINIR LOS ESTADOS DEL EXCEL DE PREALTAS*/
	public static final long EXCEL_STATE_PENDING = 1;
	public static final long EXCEL_STATE_IN_PROCESS = 2;
	public static final long EXCEL_STATE_ENDED = 3;
	public static final long EXCEL_STATE_ERROR = 4;
}
