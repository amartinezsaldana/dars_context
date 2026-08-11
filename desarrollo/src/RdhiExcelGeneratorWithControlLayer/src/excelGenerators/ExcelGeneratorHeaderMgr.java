package excelGenerators;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

import utilities.Utiles;
import utilities.constants.ExcelConstants;
import exceptions.RdhiManagerException;
/**
 * Clase que recoge métodos que se encargan de generar un conjunto de Maps que a su vez contienen los elementos que el usuario ha deseado dejar como visibles y 
 * haber modificado el Nombre.
 * @author DARS
 *
 */
public class ExcelGeneratorHeaderMgr {
	
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo09() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_09_HEADERS_APR1_C1,TYPE_09_HEADERS_APR1_O,TYPE_09_HEADERS_APR1_D,TYPE_09_HEADERS_APR1_C2,elements;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_09),ExcelConstants.TYPE_09_HEADERS);
			
			TYPE_09_HEADERS_APR1_C1 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_09_HEADERS_APR1_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_09_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_09_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}
			
			TYPE_09_HEADERS_APR1_O = new LinkedHashMap<String,String>();

			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_09_HEADERS_APR1_O.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_09_HEADERS_APR1_O.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_09_HEADERS_APR1_O.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_09_HEADERS_APR1_O.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			
			TYPE_09_HEADERS_APR1_D = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_09_HEADERS_APR1_D.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_09_HEADERS_APR1_D.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_DESTINO) != null){
				TYPE_09_HEADERS_APR1_D.put(ExcelConstants.IMSI_DESTINO, elements.get(ExcelConstants.IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_DESTINO) != null){
				TYPE_09_HEADERS_APR1_D.put(ExcelConstants.IMEI_DESTINO, elements.get(ExcelConstants.IMEI_DESTINO));
			}
			
			TYPE_09_HEADERS_APR1_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_09_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_09_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_09_HEADERS_APR1_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_1) != null){
				TYPE_09_HEADERS_APR1_C2.put(ExcelConstants.TIPO_EVENTO_1, elements.get(ExcelConstants.TIPO_EVENTO_1));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_2) != null){
				TYPE_09_HEADERS_APR1_C2.put(ExcelConstants.TIPO_EVENTO_2, elements.get(ExcelConstants.TIPO_EVENTO_2));
			}
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 09 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_09_HEADERS_APR1_C1,TYPE_09_HEADERS_APR1_O,TYPE_09_HEADERS_APR1_D,TYPE_09_HEADERS_APR1_C2);
	}
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo10() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_10_HEADERS_APR2_C1,TYPE_10_HEADERS_APR2_A,elements,TYPE_10_HEADERS_APR2_B,TYPE_10_HEADERS_APR2_C2,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_10),ExcelConstants.TYPE_10_HEADERS);
			// *********************************************************************************************************************************
			// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
			// Constituidos por: <Entero que representa la posicion dentro de la linea de configuracion TIPO_10,Nombre modificado de esa columna
			// *********************************************************************************************************************************
					
			//Construccion de la cabecera inicial
			TYPE_10_HEADERS_APR2_C1 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_10_HEADERS_APR2_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_10_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_10_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}
			
			//Construccion de la cabecera de origen sin repeticion
			TYPE_10_HEADERS_APR2_A = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_10_HEADERS_APR2_A.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_10_HEADERS_APR2_A.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_10_HEADERS_APR2_A.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_10_HEADERS_APR2_A.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			
			//Construccion de la cabecera de destino sin repeticion
			TYPE_10_HEADERS_APR2_B = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_10_HEADERS_APR2_B.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_10_HEADERS_APR2_B.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_DESTINO) != null){
				TYPE_10_HEADERS_APR2_B.put(ExcelConstants.IMSI_DESTINO, elements.get(ExcelConstants.IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_DESTINO) != null){
				TYPE_10_HEADERS_APR2_B.put(ExcelConstants.IMEI_DESTINO, elements.get(ExcelConstants.IMEI_DESTINO));
			}

			//Construccion de la parte final.
			TYPE_10_HEADERS_APR2_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_10_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_10_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_10_HEADERS_APR2_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_1) != null){
				TYPE_10_HEADERS_APR2_C2.put(ExcelConstants.TIPO_EVENTO_1, elements.get(ExcelConstants.TIPO_EVENTO_1));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_2) != null){
				TYPE_10_HEADERS_APR2_C2.put(ExcelConstants.TIPO_EVENTO_2, elements.get(ExcelConstants.TIPO_EVENTO_2));
			}
			//Construccion de la parte con localizaciones de origen
			TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.CGI_ORIGEN, elements.get(ExcelConstants.CGI_ORIGEN));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LATITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LONGITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.DIRECCION_CELDA_ORIGEN, elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.PROVINCIA_CELDA_ORIGEN, elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LOCALIDAD_CELDA_ORIGEN, elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN));
			}
			
			//Construccion de la parte con localizaciones de destino
			TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.CGI_DESTINO, elements.get(ExcelConstants.CGI_DESTINO));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LATITUD_CELDA_DESTINO, elements.get(ExcelConstants.LATITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LONGITUD_CELDA_DESTINO, elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.DIRECCION_CELDA_DESTINO, elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.PROVINCIA_CELDA_DESTINO, elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO) != null){
				TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LOCALIDAD_CELDA_DESTINO, elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO));
			}
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 10 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_10_HEADERS_APR2_C1,TYPE_10_HEADERS_APR2_A,TYPE_10_HEADERS_APR2_B,TYPE_10_HEADERS_APR2_C2,TYPE_10_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_10_MULTIPLICITY_APPROACH2_DESTINATION);
	}
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo11() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_11_HEADERS_APR1_C1,TYPE_11_HEADERS_APR1_O,TYPE_11_HEADERS_APR1_D,TYPE_11_HEADERS_APR1_C2,elements;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_11),ExcelConstants.TYPE_11_HEADERS);
			
			TYPE_11_HEADERS_APR1_C1 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_11_HEADERS_APR1_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_11_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_11_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}
			
			//Construccion de la cabecera de origen sin repeticion
			TYPE_11_HEADERS_APR1_O = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_11_HEADERS_APR1_O.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_11_HEADERS_APR1_O.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_11_HEADERS_APR1_O.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_11_HEADERS_APR1_O.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			
			//Construccion de la cabecera de destino sin repeticion
			TYPE_11_HEADERS_APR1_D = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_11_HEADERS_APR1_D.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_11_HEADERS_APR1_D.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_DESTINO) != null){
				TYPE_11_HEADERS_APR1_D.put(ExcelConstants.IMSI_DESTINO, elements.get(ExcelConstants.IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_DESTINO) != null){
				TYPE_11_HEADERS_APR1_D.put(ExcelConstants.IMEI_DESTINO, elements.get(ExcelConstants.IMEI_DESTINO));
			}
			
			//Construccion de la parte final.
			TYPE_11_HEADERS_APR1_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_11_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_11_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_11_HEADERS_APR1_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 11 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_11_HEADERS_APR1_C1,TYPE_11_HEADERS_APR1_O,TYPE_11_HEADERS_APR1_D,TYPE_11_HEADERS_APR1_C2);
	}
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo12() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_12_HEADERS_APR2_C1,TYPE_12_HEADERS_APR2_A,elements,TYPE_12_HEADERS_APR2_B,TYPE_12_HEADERS_APR2_C2,TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_12),ExcelConstants.TYPE_12_HEADERS);
			// *********************************************************************************************************************************
			// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
			// Constituidos por: <Entero que representa la posicion dentro de la linea de configuracion TIPO_12,Nombre modificado de esa columna
			// *********************************************************************************************************************************
					
			//Construccion de la cabecera inicial
			TYPE_12_HEADERS_APR2_C1 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_12_HEADERS_APR2_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_12_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_12_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}
			
			//Construccion de la cabecera de origen sin repeticion
			TYPE_12_HEADERS_APR2_A = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_12_HEADERS_APR2_A.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_12_HEADERS_APR2_A.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_12_HEADERS_APR2_A.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_12_HEADERS_APR2_A.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			
			//Construccion de la cabecera de destino sin repeticion
			TYPE_12_HEADERS_APR2_B = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_12_HEADERS_APR2_B.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_12_HEADERS_APR2_B.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_DESTINO) != null){
				TYPE_12_HEADERS_APR2_B.put(ExcelConstants.IMSI_DESTINO, elements.get(ExcelConstants.IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_DESTINO) != null){
				TYPE_12_HEADERS_APR2_B.put(ExcelConstants.IMEI_DESTINO, elements.get(ExcelConstants.IMEI_DESTINO));
			}

			//Construccion de la parte con localizaciones de origen
			TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.CGI_ORIGEN, elements.get(ExcelConstants.CGI_ORIGEN));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LATITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LONGITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.DIRECCION_CELDA_ORIGEN, elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.PROVINCIA_CELDA_ORIGEN, elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LOCALIDAD_CELDA_ORIGEN, elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN));
			}
			
			//Construccion de la parte con localizaciones de destino
			TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.CGI_DESTINO, elements.get(ExcelConstants.CGI_DESTINO));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LATITUD_CELDA_DESTINO, elements.get(ExcelConstants.LATITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LONGITUD_CELDA_DESTINO, elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.DIRECCION_CELDA_DESTINO, elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.PROVINCIA_CELDA_DESTINO, elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO) != null){
				TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LOCALIDAD_CELDA_DESTINO, elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO));
			}
			
			//Construccion de la parte final.
			TYPE_12_HEADERS_APR2_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_12_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_12_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_12_HEADERS_APR2_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
			
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 12 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_12_HEADERS_APR2_C1,TYPE_12_HEADERS_APR2_A,TYPE_12_HEADERS_APR2_B,TYPE_12_HEADERS_APR2_C2,TYPE_12_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_12_MULTIPLICITY_APPROACH2_DESTINATION);
	}
	
	/**
	 * Creacion de los mapas que contienen las cabeceras junto con el entero que indica la posicion del elemento.
	 * @return
	 * @throws FileNotFoundException
	 * @throws RdhiManagerException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo13() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_13_HEADERS_APR2_C1,TYPE_13_HEADERS_APR2_A,elements,TYPE_13_HEADERS_APR2_B,TYPE_13_HEADERS_APR2_C2,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_13),ExcelConstants.TYPE_13_HEADERS);
			// *********************************************************************************************************************************
			// Creacion de mapas para ser utilizados como referencia de los nombres de los campos
			// Constituidos por: <Entero que representa la posicion dentro de la linea de configuracion TIPO_13,Nombre modificado de esa columna
			// *********************************************************************************************************************************
					
			//Construccion de la cabecera inicial
			TYPE_13_HEADERS_APR2_C1 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_13_HEADERS_APR2_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_13_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_13_HEADERS_APR2_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}

			//Construccion de la cabecera de origen sin repeticion
			TYPE_13_HEADERS_APR2_A = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			if(elements.get(ExcelConstants.NOMBRE_CLIENTE_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.NOMBRE_CLIENTE_ORIGEN, elements.get(ExcelConstants.NOMBRE_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.APELLIDO_CLIENTE_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.APELLIDO_CLIENTE_ORIGEN, elements.get(ExcelConstants.APELLIDO_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.DIRECCION_CLIENTE_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.DIRECCION_CLIENTE_ORIGEN, elements.get(ExcelConstants.DIRECCION_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.TIPO_DOCUMENTO_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.TIPO_DOCUMENTO_ORIGEN, elements.get(ExcelConstants.TIPO_DOCUMENTO_ORIGEN));
			}
			if(elements.get(ExcelConstants.DOCUMENTO_ORIGEN) != null){
				TYPE_13_HEADERS_APR2_A.put(ExcelConstants.DOCUMENTO_ORIGEN, elements.get(ExcelConstants.DOCUMENTO_ORIGEN));
			}
			
			//Construccion de la cabecera de destino sin repeticion
			TYPE_13_HEADERS_APR2_B = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.IMSI_DESTINO, elements.get(ExcelConstants.IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.IMEI_DESTINO, elements.get(ExcelConstants.IMEI_DESTINO));
			}
			if(elements.get(ExcelConstants.NOMBRE_CLIENTE_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.NOMBRE_CLIENTE_DESTINO, elements.get(ExcelConstants.NOMBRE_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.APELLIDO_CLIENTE_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.APELLIDO_CLIENTE_DESTINO, elements.get(ExcelConstants.APELLIDO_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.DIRECCION_CLIENTE_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.DIRECCION_CLIENTE_DESTINO, elements.get(ExcelConstants.DIRECCION_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.TIPO_DOCUMENTO_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.TIPO_DOCUMENTO_DESTINO, elements.get(ExcelConstants.TIPO_DOCUMENTO_DESTINO));
			}
			if(elements.get(ExcelConstants.DOCUMENTO_DESTINO) != null){
				TYPE_13_HEADERS_APR2_B.put(ExcelConstants.DOCUMENTO_DESTINO, elements.get(ExcelConstants.DOCUMENTO_DESTINO));
			}
			
			//Construccion de la parte final.
			TYPE_13_HEADERS_APR2_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_13_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_13_HEADERS_APR2_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_13_HEADERS_APR2_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_1) != null){
				TYPE_13_HEADERS_APR2_C2.put(ExcelConstants.TIPO_EVENTO_1, elements.get(ExcelConstants.TIPO_EVENTO_1));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_2) != null){
				TYPE_13_HEADERS_APR2_C2.put(ExcelConstants.TIPO_EVENTO_2, elements.get(ExcelConstants.TIPO_EVENTO_2));
			}
			
			//Construccion de la parte con localizaciones de origen
			TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.CGI_ORIGEN, elements.get(ExcelConstants.CGI_ORIGEN));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LATITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LATITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LONGITUD_CELDA_ORIGEN, elements.get(ExcelConstants.LONGITUD_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.DIRECCION_CELDA_ORIGEN, elements.get(ExcelConstants.DIRECCION_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.PROVINCIA_CELDA_ORIGEN, elements.get(ExcelConstants.PROVINCIA_CELDA_ORIGEN));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN.put(ExcelConstants.LOCALIDAD_CELDA_ORIGEN, elements.get(ExcelConstants.LOCALIDAD_CELDA_ORIGEN));
			}

			
			//Construccion de la parte con localizaciones de destino
			TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.CGI_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.CGI_DESTINO, elements.get(ExcelConstants.CGI_DESTINO));
			}
			if(elements.get(ExcelConstants.LATITUD_CELDA_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LATITUD_CELDA_DESTINO, elements.get(ExcelConstants.LATITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LONGITUD_CELDA_DESTINO, elements.get(ExcelConstants.LONGITUD_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.DIRECCION_CELDA_DESTINO, elements.get(ExcelConstants.DIRECCION_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.PROVINCIA_CELDA_DESTINO, elements.get(ExcelConstants.PROVINCIA_CELDA_DESTINO));
			}
			if(elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO) != null){
				TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION.put(ExcelConstants.LOCALIDAD_CELDA_DESTINO, elements.get(ExcelConstants.LOCALIDAD_CELDA_DESTINO));
			}
			
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 13 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_13_HEADERS_APR2_C1,TYPE_13_HEADERS_APR2_A,TYPE_13_HEADERS_APR2_B,TYPE_13_HEADERS_APR2_C2,TYPE_13_MULTIPLICITY_APPROACH2_ORIGEN,TYPE_13_MULTIPLICITY_APPROACH2_DESTINATION);
	}
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo14() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_14_HEADERS_APR1_C1,TYPE_14_HEADERS_APR1_O,TYPE_14_HEADERS_APR1_D,TYPE_14_HEADERS_APR1_C2,elements;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_14),ExcelConstants.TYPE_14_HEADERS);
			TYPE_14_HEADERS_APR1_C1 = new LinkedHashMap<String, String>();
			
			
			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_14_HEADERS_APR1_C1.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_14_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_14_HEADERS_APR1_C1.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}

			TYPE_14_HEADERS_APR1_O = new LinkedHashMap<String, String>();
			
			
			if(elements.get(ExcelConstants.SENTIDO_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.SENTIDO_ORIGEN, elements.get(ExcelConstants.SENTIDO_ORIGEN));
			}
			if(elements.get(ExcelConstants.NUMERO_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.NUMERO_ORIGEN, elements.get(ExcelConstants.NUMERO_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMSI_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.IMSI_ORIGEN, elements.get(ExcelConstants.IMSI_ORIGEN));
			}
			if(elements.get(ExcelConstants.IMEI_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.IMEI_ORIGEN, elements.get(ExcelConstants.IMEI_ORIGEN));
			}
			if(elements.get(ExcelConstants.NOMBRE_CLIENTE_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.NOMBRE_CLIENTE_ORIGEN, elements.get(ExcelConstants.NOMBRE_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.APELLIDO_CLIENTE_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.APELLIDO_CLIENTE_ORIGEN, elements.get(ExcelConstants.APELLIDO_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.DIRECCION_CLIENTE_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.DIRECCION_CLIENTE_ORIGEN, elements.get(ExcelConstants.DIRECCION_CLIENTE_ORIGEN));
			}
			if(elements.get(ExcelConstants.TIPO_DOCUMENTO_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.TIPO_DOCUMENTO_ORIGEN, elements.get(ExcelConstants.TIPO_DOCUMENTO_ORIGEN));
			}
			if(elements.get(ExcelConstants.DOCUMENTO_ORIGEN) != null){
				TYPE_14_HEADERS_APR1_O.put(ExcelConstants.DOCUMENTO_ORIGEN, elements.get(ExcelConstants.DOCUMENTO_ORIGEN));
			}
			
			//Construccion de la cabecera de destino sin repeticion
			TYPE_14_HEADERS_APR1_D = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.SENTIDO_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.SENTIDO_DESTINO, elements.get(ExcelConstants.SENTIDO_DESTINO));
			}
			if(elements.get(ExcelConstants.NUMERO_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.NUMERO_DESTINO, elements.get(ExcelConstants.NUMERO_DESTINO));
			}
			if(elements.get(ExcelConstants.IMSI_IMSI_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.IMSI_IMSI_DESTINO, elements.get(ExcelConstants.IMSI_IMSI_DESTINO));
			}
			if(elements.get(ExcelConstants.IMEI_IMEI_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.IMEI_IMEI_DESTINO, elements.get(ExcelConstants.IMEI_IMEI_DESTINO));
			}
			if(elements.get(ExcelConstants.NOMBRE_CLIENTE_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.NOMBRE_CLIENTE_DESTINO, elements.get(ExcelConstants.NOMBRE_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.APELLIDO_CLIENTE_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.APELLIDO_CLIENTE_DESTINO, elements.get(ExcelConstants.APELLIDO_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.DIRECCION_CLIENTE_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.DIRECCION_CLIENTE_DESTINO, elements.get(ExcelConstants.DIRECCION_CLIENTE_DESTINO));
			}
			if(elements.get(ExcelConstants.TIPO_DOCUMENTO_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.TIPO_DOCUMENTO_DESTINO, elements.get(ExcelConstants.TIPO_DOCUMENTO_DESTINO));
			}
			if(elements.get(ExcelConstants.DOCUMENTO_DESTINO) != null){
				TYPE_14_HEADERS_APR1_D.put(ExcelConstants.DOCUMENTO_DESTINO, elements.get(ExcelConstants.DOCUMENTO_DESTINO));
			}
			
			TYPE_14_HEADERS_APR1_C2 = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO) != null){
				TYPE_14_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_INICIO, elements.get(ExcelConstants.FECHA_HORA_INICIO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN) != null){
				TYPE_14_HEADERS_APR1_C2.put(ExcelConstants.FECHA_HORA_FIN, elements.get(ExcelConstants.FECHA_HORA_FIN));
			}
			if(elements.get(ExcelConstants.DURACION) != null){
				TYPE_14_HEADERS_APR1_C2.put(ExcelConstants.DURACION, elements.get(ExcelConstants.DURACION));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_1) != null){
				TYPE_14_HEADERS_APR1_C2.put(ExcelConstants.TIPO_EVENTO_1, elements.get(ExcelConstants.TIPO_EVENTO_1));
			}
			if(elements.get(ExcelConstants.TIPO_EVENTO_2) != null){
				TYPE_14_HEADERS_APR1_C2.put(ExcelConstants.TIPO_EVENTO_2, elements.get(ExcelConstants.TIPO_EVENTO_2));
			}
			
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 14 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_14_HEADERS_APR1_C1,TYPE_14_HEADERS_APR1_O,TYPE_14_HEADERS_APR1_D,TYPE_14_HEADERS_APR1_C2);
	}
	@SuppressWarnings("unchecked")
	public List<LinkedHashMap<String,String>> construirCabecerasTipo17() throws RdhiManagerException {
		LinkedHashMap<String,String> TYPE_17_HEADERS,TYPE_17_MULTIPLICITY_B,TYPE_17_MULTIPLICITY_A,elements;
		try {
			elements = new ExcelConfigurationFileMgr().obtainHeaderInfo(Utiles.readExcelConfig(ExcelConstants.TIPO_17),ExcelConstants.TYPE_17_HEADERS);
			TYPE_17_HEADERS = new LinkedHashMap<String,String>();
			
			

			if(elements.get(ExcelConstants.RECORD_NUMBER) != null){
				TYPE_17_HEADERS.put(ExcelConstants.RECORD_NUMBER, elements.get(ExcelConstants.RECORD_NUMBER));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO) != null){
				TYPE_17_HEADERS.put(ExcelConstants.ADDITIONAL_CONTACT_INFO, elements.get(ExcelConstants.ADDITIONAL_CONTACT_INFO));
			}
			if(elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO) != null){
				TYPE_17_HEADERS.put(ExcelConstants.ADDITIONAL_OTHER_INFO, elements.get(ExcelConstants.ADDITIONAL_OTHER_INFO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_IP) != null){
				TYPE_17_HEADERS.put(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_IP, elements.get(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_IP));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_IP) != null){
				TYPE_17_HEADERS.put(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_IP, elements.get(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_IP));
			}

			if(elements.get(ExcelConstants.DURACION_ASIGNACION_IP) != null){
				TYPE_17_HEADERS.put(ExcelConstants.DURACION_ASIGNACION_IP, elements.get(ExcelConstants.DURACION_ASIGNACION_IP));
			}

			if(elements.get(ExcelConstants.NUMERO_LINEA_GPRS) != null){
				TYPE_17_HEADERS.put(ExcelConstants.NUMERO_LINEA_GPRS, elements.get(ExcelConstants.NUMERO_LINEA_GPRS));
			}

			if(elements.get(ExcelConstants.NUMERO_LINEA_ADSL) != null){
				TYPE_17_HEADERS.put(ExcelConstants.NUMERO_LINEA_ADSL, elements.get(ExcelConstants.NUMERO_LINEA_ADSL));
			}

			
			TYPE_17_MULTIPLICITY_B = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.IPV4) != null){
				TYPE_17_MULTIPLICITY_B.put(ExcelConstants.IPV4, elements.get(ExcelConstants.IPV4));
			}
			if(elements.get(ExcelConstants.IPV6) != null){
				TYPE_17_MULTIPLICITY_B.put(ExcelConstants.IPV6, elements.get(ExcelConstants.IPV6));
			}
			
			TYPE_17_MULTIPLICITY_A = new LinkedHashMap<String,String>();
			
			if(elements.get(ExcelConstants.IPV6_CON_RANGO) != null){
				TYPE_17_MULTIPLICITY_A.put(ExcelConstants.IPV6_CON_RANGO, elements.get(ExcelConstants.IPV6_CON_RANGO));
			}
			if(elements.get(ExcelConstants.RANGO_IPV6) != null){
				TYPE_17_MULTIPLICITY_A.put(ExcelConstants.RANGO_IPV6, elements.get(ExcelConstants.RANGO_IPV6));
			}
			if(elements.get(ExcelConstants.PUERTO_ASIGNADO) != null){
				TYPE_17_MULTIPLICITY_A.put(ExcelConstants.PUERTO_ASIGNADO, elements.get(ExcelConstants.PUERTO_ASIGNADO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_PUERTO) != null){
				TYPE_17_MULTIPLICITY_A.put(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_PUERTO, elements.get(ExcelConstants.FECHA_HORA_INICIO_ASIGNACION_PUERTO));
			}
			if(elements.get(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_PUERTO) != null){
				TYPE_17_MULTIPLICITY_A.put(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_PUERTO, elements.get(ExcelConstants.FECHA_HORA_FIN_ASIGNACION_PUERTO));
			}
		}catch(Exception e) {
			Utiles.logError.errorLog(ExcelGeneratorHeaderMgr.class,e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage() + ". Error al construir las cabeceras para el Tipo 17 definidas por el usuario.");
		}
		return Arrays.asList(TYPE_17_HEADERS,TYPE_17_MULTIPLICITY_B,TYPE_17_MULTIPLICITY_A);
	}
}