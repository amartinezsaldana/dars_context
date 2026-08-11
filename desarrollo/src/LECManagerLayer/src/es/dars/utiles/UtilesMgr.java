package es.dars.utiles;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

/**
 * CLASE TEMPORAL PARA DEFINIR UTILIDADES COMUNES A VARIOS MANAGERS DE LA APLICACION
 * @author IYD-FCG
 *
 */
public class UtilesMgr extends AbstractMgr {

	
	/**
	 * FORMAT DATE CONSTANTS
	 */
	public static final String DATE_FORMAT_DDMMYYYY = "dd/MM/yyyy";
	public static final String JS_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
	public static final String JASPER_DATE_FORMAT = "dd-MM-yyyy HH:mm:ss";
	
	/**
	 * Método para obtener un date a partir de la cadena de fecha y la cadena del formato
	 * @param dateStr
	 * @param format
	 * @return
	 * @throws Exception
	 */
	public static Date getDateFromString(String dateStr, String format) throws Exception{
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat(format);
			Date parsedDate = dateFormat.parse(dateStr);
			return parsedDate;
		}catch(Exception e) {
			Utiles.log.infoErrorLog("Error al obtener un date a partir de " + dateStr + " y " + format + " : " + e.getMessage());
			throw e;
		}
		
	}
	
	/**
	 * Metodo para obtener un String a partir de un objeto Date con un formato determinado
	 * 
	 * @param date
	 * @param format
	 * @return
	 * @throws Exception
	 */
	public static String getStringFromDate(Date date, String format) throws Exception{
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat(format);
			return dateFormat.format(date);
		}catch(Exception e) {
			throw e;
		}
		
	}

	
	/**
	 * Método para obtener un TimeStamp a partir de la cadena de fecha y la cadena del formato
	 * @param dateStr
	 * @param format
	 * @return
	 * @throws Exception
	 */
	public static Timestamp getTimeStampFromDateString(String dateStr, String format) throws Exception{
		try {
			Date parsedDate = getDateFromString(dateStr, format);
			Timestamp timestamp = new Timestamp(parsedDate.getTime());

			return timestamp;
		}catch(Exception e) {
			Utiles.log.infoErrorLog("Error al obtener un TimeStamp a partir de " + dateStr + " y " + format + " : " + e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve una cadena con la fecha actual con un formato determinado
	 * 
	 * @param format
	 * @return
	 * @throws Exception
	 */
	public static String getTodayDateString(String format) throws Exception{
    	String formattedDate = null;
    	
    	try{  		
	    	SimpleDateFormat sdf = new SimpleDateFormat(format);
			formattedDate = sdf.format(Calendar.getInstance().getTime());
		
			return formattedDate;
    	}catch (Exception e) {
    		Utiles.log.infoErrorLog("Error al devolver la fecha actual con un formato determinado: " + e.getMessage());
           throw e;
        }
	}
	
	/**
	 * Método para recuperar los 2 ultimos digitos de la cadena del año del dia actual
	 * @return
	 * @throws Exception
	 */
	public static String getTodayYearSubStr() throws Exception{
		try {
			int year = Calendar.getInstance().get(Calendar.YEAR);
			String yearStr = String.valueOf(year).substring(2, 4);
			
			return yearStr;	
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve un hashMap con las partes de la fecha necesarias para construir la ruta de los adjuntos
	 * 
	 * @return
	 */
	public static HashMap<String, String> getAttachmentDate(){
		HashMap<String, String> dateMap = new HashMap<String, String>();
		
		try {
			Calendar today = Calendar.getInstance();
			
			/* Obtenemos el año */
			dateMap.put("YEAR", Integer.toString(today.get(Calendar.YEAR)));
			
			/* Obtenemos el mes */
			String monthString = Integer.toString(today.get(Calendar.MONTH)+1);
			String month = null;
			
			if (monthString.length() == 1){
				month = StringUtils.leftPad(monthString, 2, "0");
			} else {
				month = monthString;
			}
			
			dateMap.put("MONTH", month);
			
			/* Obtenemos el dia */
			String dayString = Integer.toString(today.get(Calendar.DAY_OF_MONTH));
			String day = null;
			
			if (dayString.length() == 1){
				day = StringUtils.leftPad(dayString, 2, "0");
			} else {
				day = dayString;
			}	
			
			dateMap.put("DAY", day);
			
			return dateMap;
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	/**
	 * Metodo que convierte un bean a un string formateado en JSON para secargado por el metodo load() de ExtJS en un formulario 
	 * 
	 * @param bean
	 * @return
	 * @throws Exception
	 */
	public static String beanToJSONLoad(Object bean) throws Exception{
		String response = null;
		
		try {
			JSONObject responseObject = new JSONObject();
			responseObject.put("success", true);
			responseObject.put("data", new JSONObject(ObjectSerializer.BeanToJSON(bean)));
			response = responseObject.toString();
			
			return response;
		}catch(Exception e) {
			Utiles.log.infoErrorLog("Error al recuperar los 2 últimos dígitos de la cadena del año del día actual: " + e.getMessage());
			throw e;
		}
	}

}
