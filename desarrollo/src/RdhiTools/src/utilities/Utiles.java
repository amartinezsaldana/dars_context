package utilities;


import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.net.URISyntaxException;
import java.sql.Blob;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.GregorianCalendar;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.Vector;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.rowset.serial.SerialBlob;
import javax.xml.bind.DatatypeConverter;
import javax.xml.bind.annotation.adapters.HexBinaryAdapter;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.commons.lang.StringUtils;

import utilities.constants.CatalogueRequestsConstants;
import utilities.constants.Constants;
import utilities.constants.ExcelConstants;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;

public class Utiles {

    public static String idioma;

    private static Locale locale =  new Locale("ES","es");
    public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
	    
    //Vectores con las extensiones de cada tipo, para seleccionar los iconos.
    private static Vector<String> wm = new Vector<String>();
    private static Vector<String> mp3 = new Vector<String>();
    public static Vector<?> countItems = new Vector<Object>();
    
	public static String [] obtenerArrayProperty(String property) throws FileNotFoundException, IOException, Exception
    {
        File file = new File(Utiles.class.getResource("/").toURI());
        String filePath = file.getParentFile().getParentFile().getAbsolutePath();
        String fileCfgPath = filePath.concat("/propertyFiles/Configuration.properties");
        String propertyValues = Utiles.getPropertyValue(fileCfgPath, property);
        return propertyValues.split("\\-");
    }
    
    /**
     * Metodo para leer una propiedad del archivo de configuracion de un proyecto distinto
     * @throws Exception 
     * @throws IOException 
     * @throws FileNotFoundException 
     */
	public static String [] obtenerArrayProperty(String property, String projectName) throws FileNotFoundException, IOException, Exception
    {
        File file = new File(Utiles.class.getResource("/").toURI());
        String filePath = file.getParentFile().getParentFile().getAbsolutePath();
        
        //filePath = filePath.substring(0,filePath.indexOf("\\Rdhi")+1);
        filePath = filePath.substring(0,filePath.lastIndexOf("\\")+1);
        filePath = filePath.concat(projectName);
        
        String fileCfgPath = filePath.concat("/propertyFiles/Configuration.properties");
        String propertyValues = Utiles.getPropertyValue(fileCfgPath, property);
        return propertyValues.split("\\-");
    }

    @SuppressWarnings("finally")
	public static String readConfig(String atribute) throws FileNotFoundException, IOException, URISyntaxException, Exception
    {
    	String value = "";
    	try
    	{
    		//LINEAS PARA HACER PRUEBAS CON JUNIT, DESCOMENTAR CUANDO SE UTILICEN Y COMENTAR LAS UTILIZADAS ACTUALMENTE
    		/*
    		ClassLoader classLoader = Utiles.class.getClassLoader();
    		File file2 = new File(classLoader.getResource("Configuration.properties").getFile());
            value = Utiles.getPropertyValue(file2.getAbsolutePath(), atribute);
            */
    		
    		File file = new File(Utiles.class.getResource("/").toURI());
            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
            String fileCfgPath = filePath.concat("/propertyFiles/Configuration.properties");
            value = Utiles.getPropertyValue(fileCfgPath, atribute);
           
    	}
    	catch(FileNotFoundException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(IOException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(URISyntaxException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(Exception e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	finally
    	{
    		return value;
    	}

    }
    
    @SuppressWarnings("finally")
	public static String readExcelConfig(String atribute) throws FileNotFoundException, IOException, URISyntaxException, Exception
    {
    	String value = "";
    	try
    	{
    		File file = new File(Utiles.class.getResource("/").toURI());
            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
            String fileCfgPath = filePath.concat("/propertyFiles/ExcelConfiguration.properties");
            value = Utiles.getPropertyValue(fileCfgPath, atribute);
    	}
    	catch(FileNotFoundException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(IOException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(URISyntaxException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(Exception e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	finally
    	{
    		return value;
    	}
    }
    
    /**
     * Metodo para leer de un archivo de Properties distinto al que esta llamando a esta clase
     * @param atribute
     * @param otherProject
     * @return
     */
    public static String readConfig(String atribute, String projectName) throws FileNotFoundException, IOException, URISyntaxException, Exception
    {
    	String value = "";
    	try
    	{	
    		File file = new File(Utiles.class.getResource("/").toURI());
            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
            filePath = filePath.substring(0,filePath.lastIndexOf("\\")+1);
            filePath = filePath.concat(projectName);

            String fileCfgPath = filePath.concat("/propertyFiles/Configuration.properties");
            value = Utiles.getPropertyValue(fileCfgPath, atribute);
            
            return value;
    	}
    	catch(FileNotFoundException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(IOException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(URISyntaxException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(Exception e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    }

    /**
     * Metodo para leer del archivo de Properties asociado a esta clase
     * La diferencia con readConfig es que en caso de no existir la propiedad lanzaremos una
     * excepcion tipo RdhiNoPropertyFoundException. 
     * 
     * @param atribute
     * @param otherProject
     * @return the propertie
     * @throws RdhiNoPropertyFoundException
     */
     public static String readConfigWithException(String atribute) throws FileNotFoundException, IOException, URISyntaxException,RdhiNoPropertyFoundException, Exception
    {
    	String value = "";
    	try
    	{	
    		value = Utiles.readConfig(atribute);
    		if(value == null || "".equals(value)){
    			throw new RdhiNoPropertyFoundException("Propiedad '" + atribute + "' no encontrada.");
    		}else{
    			return value;
    		}
    	}
    	catch(RdhiNoPropertyFoundException e){
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(Exception e)
	 	{
	 		logError.errorLog(Utiles.class, e.getMessage(), e);
	 		throw(e);
	 	}
    }
    
    /**
    * Metodo para leer de un archivo de Properties distinto al que esta llamando a esta clase
    * La diferencia con readConfig es que en caso de no existir la propiedad lanzaremos una
    * excepcion tipo RdhiNoPropertyFoundException. 
    * 
    * @param atribute
    * @param otherProject
    * @return the propertie
    * @throws RdhiNoPropertyFoundException
    */
    public static String readConfigWithException(String atribute, String projectName) throws FileNotFoundException, IOException, URISyntaxException,RdhiNoPropertyFoundException, Exception
   {
   	String value;
   	try
   	{	
   		value = Utiles.readConfig(atribute,projectName);
   		if(value == null || "".equals(value)){
   			throw new RdhiNoPropertyFoundException("Propiedad '" + atribute + "' en el proyecto '" + projectName + "' no encontrada.");
   		}else{
   			return value;
   		}
   	}
   	catch(RdhiNoPropertyFoundException e){
   		logError.errorLog(Utiles.class, e.getMessage(), e);
   		throw(e);
   	}
   	catch(Exception e)
	{
		logError.errorLog(Utiles.class, e.getMessage(), e);
		throw(e);
	}
   }

    
    public static String readTagBundleFile(String atributte, String idioma) throws FileNotFoundException, IOException, Exception{

        File file = new File(Utiles.class.getResource("/").toURI());
        String filePath = file.getParentFile().getParentFile().getAbsolutePath();
        String fileCfgPath = filePath.concat("/tagBundleFiles/Tags_Bundle_").concat(idioma).concat(".properties");
        String value = Utiles.getPropertyValue(fileCfgPath, atributte.trim());
        return value;
    }
    
    /**
     * Método para leer la propiedad pasada como parámetro del fichero de idiomas. 
     * El idioma estará definido en el fichero configuration.properties del proyecto
     * con la propiedad dwms_language o similar.
     * @param atributte
     * @return
     * @throws FileNotFoundException
     * @throws IOException
     * @throws Exception
     */
    public static String readTagPropertyFromFile(String atributte, String filepath) throws FileNotFoundException, IOException, Exception{

    	String value = Utiles.getPropertyValue(filepath, atributte.trim());
    	return value;
    }
    
    public static synchronized int parseInt(String param){
        return parseInt(param, -1);
    }

    public static synchronized int parseInt(String param, int defecto){
        try{
            int num = Integer.parseInt(param);
            return num;
        }catch(Exception e){
            return defecto;
        }
    }

    public static synchronized double parseDouble(String param){
        return parseDouble(param, 0.0);
    }

    public static synchronized double parseDouble(String param, double defecto){
        try{
            double num = Double.parseDouble(param);
            return num;
        }catch(Exception e){
            return defecto;
        }
    }


    public static final String InvalidChar="<>'";

    public static synchronized boolean validarCaracteres(String palabra)
    {
        char letra;
        for(int i=0; i<palabra.length(); i++){
            letra = palabra.charAt(i);
            if(InvalidChar.lastIndexOf(letra) != -1)
                return false;
        }

        return true;
    }

    /*Comprueba si el string es un numero o no*/
    public static synchronized boolean esNumero(String numero){

        try{
            Integer.parseInt(numero);
            return true;
        }catch(Exception e){
            return false;
        }
    }

    /*Comprueba si el string es un numero o no, recibe un parametro que indica el tipo
      de parseo a realizar.*/
    public static synchronized boolean esNumero(String numero,String tipoParseo){
        if("int".equals(tipoParseo)){
            try{
                Integer.parseInt(numero);
                return true;
            }catch(Exception e){
                return false;
            }
        }else{
            try{
                Float.parseFloat(numero);
                return true;
            }catch(Exception e){
                return false;
            }
        }
    }

    /**
     * Método que devuelve una fecha 00/00/0000,
     * en caso de que el valor sea null
     * 
     * @param valor
     * @return
     */
    public static synchronized String isNullChangeForDate(String valor) {

        String svalor = "";

        if (!"Null".equals(valor) && !"null".equals(valor) && !"Nulo".equals(valor) && valor != null) {
            svalor = valor;

        } else {
            svalor = "00/00/0000";

        }
        //Para que no haya problemas en las asignaciones de valor a los javascript
        return svalor.replaceAll("\r\n", "\\\\r\\\\n");
    }
        
    /**
     * Devolvemos el string a incluir en el insert para los campos de fecha en Oracle
     * @param fecha
     * @return
     * @throws ParseException
     */
    public static synchronized String insertDateOracle(Date fecha){
    	
    	String dateInsert = null;
    	
		if(fecha != null)
    		dateInsert = "TO_TIMESTAMP_TZ('"+fecha+"','DY MON DD HH24:MI:SS TZD YYYY','NLS_DATE_LANGUAGE = ENGLISH')";
    	
		return dateInsert;
    }

    /**
     * Formatemos una fecha del formulario (dd/MM/yy) a un String con formato RDHI (GeneralizedTime)
     * @param fecha
     * @return
     */
    public static synchronized String formatDatetoGeneralizedTimeRDHI(Date fecha){
    	
    	String dateFormatString = null;
    	
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
    	
    	/* Configuramos la zona horaria para que independientemente de la hora del servidor
		 * obtengamos la hora en España */
		sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
		
    	dateFormatString = sdf.format(fecha);
    	
    	return dateFormatString;
    }
    
    /**
     * Recibe como parametros la fecha en formato dd/MM/yyyy y devuelve el String con el formato GeneralizedTime del xml
     * @param fecha
     * @param hora
     * @return
     * @throws RdhiException 
     */
    public static synchronized String formatStringtoGeneralizedTimeRDHI(String fecha) throws RdhiException{
    	
    	String generalizedTimeString = null;
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    
        try
        {
        	sdf1 = new SimpleDateFormat("dd/MM/yyyy");
            dfecha = sdf1.parse(fecha);

			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
			
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			
			generalizedTimeString = sdf.format(dfecha);
        }     
        catch(Exception e)
        {
            logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        return generalizedTimeString;
    	
    }
    /**
     * Método que nos permite devolver de una GeneralizedTime a un formato legible.
     * Formato DD/MM/YYYY HH:MM:SS
     * @param date.
     * @return la fecha formateada.
     */
    public static synchronized String formatGeneralizedTimeRDHItoString(String generalizedDate){
    	//Si tiene el tamaño de un GeneralizedTime lo trataremos. Si no, lo devolveremos igual. Es con la intención de prevenir NullPointerException.
    	if(generalizedDate.length() == Constants.GENERALIZED_TIME_LENGTH) {
			return generalizedDate.substring(6, 8) + "/" + generalizedDate.substring(4, 6) + "/"
					+ generalizedDate.substring(0, 4) + " " + generalizedDate.substring(8, 10) + ":"
					+ generalizedDate.substring(10, 12) + ":" + generalizedDate.substring(12, 14);
    	}else {
    		return generalizedDate;
    	}
    }
    /**
     * Recibe como parametros la fecha en formato dd/MM/yyyy y la hora en formato HH:mm:ss y devuelve el String con el formato GeneralizedTime del xml
     * @param fecha
     * @param hora
     * @return
     * @throws RdhiException 
     */
    public static synchronized String formatStringtoGeneralizedTimeRDHI(String fecha, String hora) throws RdhiException{
    	
    	String generalizedTimeString = null;
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    
        try
        {
        	log.infoLog("Formamos el GeneralizedTime con: "+fecha+" "+hora);
        	sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            dfecha = sdf1.parse(fecha+" "+hora);

			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
			
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			generalizedTimeString = sdf.format(dfecha);
        }     
        catch(Exception e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        log.infoLog("GeneralizedTime formado: "+generalizedTimeString);
        return generalizedTimeString;
    	
    }
    
    /**
     * Recibe como parametros la fecha en formato dd/MM/yyyy y la hora en formato HH:mm:ss, 
     * a este le asignaremos la franga horaria de Europe/Madrid, y devuelve el String 
     * con el formato GeneralizedTime del xml
     * @param fecha
     * @param hora
     * @return
     * @throws RdhiException 
     */
    public static synchronized String formatStringtoGeneralizedTimeRDHIfromWS(String fecha, String hora) throws RdhiException{
    	
    	String generalizedTimeString = null;
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    
        try
        {
        	log.infoLog("Formamos el GeneralizedTime con: "+fecha+" "+hora);
        	sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        	// Damos por hecho que todas las horas que recibimos a través del 
        	// web service van a tener horario de madrid (GMT+1, +2 en verano)
        	sdf1.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
            dfecha = sdf1.parse(fecha+" "+hora);

			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
			
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			generalizedTimeString = sdf.format(dfecha);
        }     
        catch(Exception e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        log.infoLog("GeneralizedTime formado: "+generalizedTimeString);
        return generalizedTimeString;
    	
    }
    
    /**
     * Recibe como parametros la fecha en formato dd/MM/yyyy HH:mm:ss y devuelve el String con el formato GeneralizedTime del xml
     * @param fecha
     * @param hora
     * @return
     * @throws RdhiException 
     */
    public static synchronized String formatStringtoGeneralizedTimeDWMS(String fechaHora) throws RdhiException{
    	
    	String generalizedTimeString = null;
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    
        try
        {
        	log.infoLog("Formamos el GeneralizedTime con: "+fechaHora);
        	sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            dfecha = sdf1.parse(fechaHora);

			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
			
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			generalizedTimeString = sdf.format(dfecha);
        }     
        catch(Exception e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        log.infoLog("GeneralizedTime formado: "+generalizedTimeString);
        return generalizedTimeString;
    	
    }
    
    /**
     * Se crea un objeto Date a partir de la fecha recibida
     * @param fecha
     * @para format
     * @return
     * @throws RdhiException
     */
    public static synchronized Date getDateFromGneralizedTimeRDHI(String fecha, String format) throws RdhiException
    {
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    	
    	try
        {
        	sdf1 = new SimpleDateFormat(format);
        	/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf1.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
            dfecha = sdf1.parse(fecha);
        }     
        catch(Exception e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }
    	
    	return dfecha;
    }
    
    
    
    /**
     * Se crea un objeto Date con la fecha actual configurando la zona horaria como Madrid
     * @para format
     * @return
     * @throws RdhiException
     */
    public static synchronized Date getDateGneralizedTimeRDHIFormat() throws RdhiException
    {
    	Date dfecha;
    	SimpleDateFormat sdf1 = new SimpleDateFormat();
    	
    	try
        {
        	//sdf1 = new SimpleDateFormat(format);
        	/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf1.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
            //dfecha = sdf1.parse(sdf1.format(new Date()));
			dfecha = new Date();
        }     
        catch(Exception e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }
    	
    	return dfecha;
    }

	/**
	 * Método que obtiene la fecha en formato XMLGregorianCalendar a partir de fecha obtenida de BBDD
	 * @param date
	 * @return
	 * @throws DatatypeConfigurationException
	 */
	public static XMLGregorianCalendar getXMLGregorianCalendarFormat(String date) throws Exception{
		XMLGregorianCalendar xmlCalendar = null;
		try {
			String dwmsDate = Utiles.formatGeneralizedTimeRDHItoString(date);
			String format = "dd/MM/yyyy HH:mm:ss";
			SimpleDateFormat sdf1 = new SimpleDateFormat(format);
			Date finalDate =  sdf1.parse(dwmsDate);

			GregorianCalendar gcal = new GregorianCalendar();
			gcal.setTime(finalDate);
			//Configuramos la zona horaria "Europe/Madrid" para obtener el formato YYYY-MM-DDTHH:mm:ss.SSS+00:00
			gcal.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			xmlCalendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);

		} catch (Exception e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		}
		return xmlCalendar;
	}
	
	/**
	 * Método que obtiene la fecha en formato XMLGregorianCalendar a partir de fecha obtenida de BBDD
	 * @param date
	 * @return
	 * @throws DatatypeConfigurationException
	 */
	public static XMLGregorianCalendar getXMLGregorianCalendarZuluFormat(String date) throws Exception{
		XMLGregorianCalendar xmlCalendar = null;
		try {
			String dwmsDate = Utiles.formatGeneralizedTimeRDHItoString(date);
			String format = "dd/MM/yyyy HH:mm:ss";
			SimpleDateFormat sdf1 = new SimpleDateFormat(format);
			Date finalDate =  sdf1.parse(dwmsDate);

			GregorianCalendar gcal = new GregorianCalendar();
			gcal.setTime(finalDate);
			//Configuramos la zona horaria 'Zulu' para obtener el formato YYYY-MM-DDTHH:mm:ss.SSSZ
			gcal.setTimeZone(TimeZone.getTimeZone("Zulu"));
			xmlCalendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);

		} catch (Exception e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		}
		return xmlCalendar;
	}
	
    public static synchronized String esNulo(String valor) {

        String svalor = "";

        if (!"Null".equals(valor) && !"null".equals(valor) && !"Nulo".equals(valor) && valor != null) {
            svalor = valor;

        } else {
            svalor = "";

        }
        //Para que no haya problemas en las asignaciones de valor a los javascript
        return svalor.replaceAll("\r\n", "\\\\r\\\\n");
    }

    public static synchronized String prepareToJSON(String cadena){
        cadena = esNulo(cadena);
        cadena = cadena.replaceAll("\r", "\\\\r");
        cadena = cadena.replaceAll("\n", "\\\\n");
        cadena = cadena.replaceAll("\'","\\\\\'");
        cadena = cadena.replaceAll("\"","\\\\\"");
        return cadena;
    }

    public static synchronized boolean esVacio(String valor){
        if(Utiles.esNulo(valor).equals(""))
            return true;
        return false;

    }

    /**
     * Método que controla los valores nulos de BBDD para los campos de tipo flag
     * @return String texto, texto a escribir.
     * @return String texto, texto a escribir.
     */
    public static synchronized String esNuloFlag(String valor) {

        String svalor = "";

        if (valor != "Null" && valor != "null" && valor != "Nulo"
                && valor != null && !"".equals(valor)) {
            svalor = valor;

        } else {
            svalor = "0";

        }
        return svalor;
    }


    /**
     * Método para Leer una cadena separada por un patron(#), devolviendo una lista con las subcadenas
     * @param cad
     * @param patron .
     * @return ArrayList lista, lista con las subcadenas.
     */
    static public synchronized ArrayList<String> obtenerCadenas(String cad,String patron){
        StringTokenizer st=new StringTokenizer(cad,patron);
        String token=null;
        ArrayList<String> lista=new ArrayList<String>();
        while (st.hasMoreElements()){
            token=st.nextToken();
            lista.add(token);
        }
        return lista;
    }



    static public synchronized boolean isValidDate(String fecha){
        return (fecha.length()>0 && !fecha.equals("0000-00-00"));
    }
    /**
     * Método que recibe una fecha en formato yyyy-mm-dd y devuelve un string con la fecha
     * en formato dd/mm/yyyy
     * @param fecha
     * @return
     * @throws RdhiException 
     */
    static public synchronized String formateaFecha(String fecha) throws RdhiException{

        String value = null;

        try{
        	if(fecha != null)
        	{
        		// Si la fecha contiene el valor por defecto
            	// asignado en desformateaFecha
            	if(fecha.contains("0001-01-01"))
            	{
            		value="";
            	}
            	else
            	{
            		if(fecha.equals("0000-00-00")) throw new Exception ();

                    SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
                    Date dfecha = sdf1.parse(fecha);

                    SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                    
                    /* Configuramos la zona horaria para que independientemente de la hora del servidor
            		 * obtengamos la hora en España */
                    sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
                    
                    value = sdf2.format(dfecha);
            	}
        	}
        	else
            {
            	value = "";
            }
        }catch(Exception e){
            value="";
            logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        return value;

    }


    /**
         * Método que recibe una fecha en formato yyyy-mm-dd y devuelve un string con la fecha
         * en formato dd-mm-yyyy
         * @param fecha
         * @return
     * @throws RdhiException 
         */
        static public synchronized String formateaFechaddMMyyy(String fecha) throws RdhiException{

            String value = null;

            try{

                SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
                Date dfecha = sdf1.parse(fecha);

                SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MM-yyyy");
                
                /* Configuramos la zona horaria para que independientemente de la hora del servidor
        		 * obtengamos la hora en España */
                sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
                
                value = sdf2.format(dfecha);

            }catch(Exception e){
                value="00-00-0000";
                logError.errorLog(Utiles.class, e.getMessage(), e);
                throw new RdhiException(e.getMessage());
            }

            return value;

        }


    static public synchronized String formateaFechayyyyMMdd(String fecha){

        String value = null;

        try{
            SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
            Date dfecha = sdf1.parse(fecha);

            SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy/MM/dd");
            
            /* Configuramos la zona horaria para que independientemente de la hora del servidor
    		 * obtengamos la hora en España */
            sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
            
            value = sdf2.format(dfecha);

        }catch(Exception e){
            value="00-00-0000";
        }
        return value;
    }


    /**
     * Método que recibe una fecha en formato yyyy-mm-dd hh:mm y devuelve un string con la fecha
     * en formato dd/mm/yyyy hh:mm
     * @param fecha
     * @return
     */
    static public synchronized String formateaFechaHora(String fecha){

        String value = fecha;

        try{
            if(fecha != null && !fecha.contains("/"))
            {
                SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date dfecha = sdf1.parse(fecha);

                SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                
                /* Configuramos la zona horaria para que independientemente de la hora del servidor
        		 * obtengamos la hora en España */
                sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
                
                value = sdf2.format(dfecha);
            }
            else if(fecha == null)
            {
            	value = "";
            }
        }catch(Exception e){
            value="";
        }

        return value;
    }


    /**
     * Método que recibe una duracion en segundos y devuelve un string con la hora
     * en formato hh:mm:ss
     * @param hora
     * @return
     */
    static public synchronized String formateaHora(String hora, int isItem){

        String value = null;

        try{

            int hh, ss, mm;
            String horaFormateada;
            Integer n = Integer.parseInt(hora);

            if (isItem == 1)
                n = n / 1000;
            hh = n / 3600;
            n = n % 3600;
            ss = n % 60;
            mm = n /60;

            horaFormateada = String.format("%02d", hh) + ":" + String.format("%02d", mm) + ":" + String.format("%02d", ss);
            if (horaFormateada.equals("00:00:00"))
                horaFormateada = "";
            return horaFormateada;


        }catch(Exception e){
            value="";
        }

        return value;
    }

    /**
     * Método que recibe una duracion en milisegundos y devuelve un string con la hora
     * en formato hh:mm:ss:mseg
     * @param hora
     * @return
     */
    static public synchronized String formateaHoraMiliSeg(String hora, int isItem){

        String value = null;

        try{

            int hh, ss, mm, mseg;
            String horaFormateada;
            Integer n = Integer.parseInt(hora);

            hh = n / 3600000;
            n = n % 3600000;
            mm = n /60000;
            n = n % 60000;
            ss = n / 1000;
            mseg = n % 1000;

            horaFormateada = String.format("%02d", hh) + ":" + String.format("%02d", mm) + ":" + String.format("%02d", ss) + ":" + String.format("%03d", mseg);
            if (horaFormateada.equals("00:00:00:000"))
                horaFormateada = "";
            return horaFormateada;


        }catch(Exception e){
            value="";
        }

        return value;
    }

    /**
     * Método que recibe un string con una duración en formato hh:mm:ss
     * y devuelve la duracion en segundos
     * @param duracion
     * @return
     */
    static public synchronized long desformateaFechaHora(String duracion){

    	long segundos = 0;
    	String fecha[] = duracion.split(" ");
    	String hora = fecha[1];
    	int numDias = 1;

    	int anyo = Integer.parseInt(fecha[0].split("-")[0]);
    	int mes = Integer.parseInt(fecha[0].split("-")[1]);
    	int dia = Integer.parseInt(fecha[0].split("-")[2]);

    	switch (mes){
	    	case 1:
	    	case 3:
	    	case 5:
	    	case 7:
	    	case 8:
	    	case 10:
	    	case 12:
	    		numDias = 31;
	    		break;
	    	case 2:
	    		numDias = 28;
	    		break;
	    	case 4:
	    	case 6:
	    	case 9:
	    	case 11:
	    		numDias = 30;
	    		break;
    	}

    	if (anyo%4 == 0 && mes == 2)
			numDias = 29;

    	long segundosAnyo = (anyo-2010)*365*24*60*60; // Comenzamos a contar a partir de 2010
    	int segundosMes = mes*numDias*24*60*60;
    	int segundosDia = dia*24*60*60;
    	int segundosHora = desformateaHora(hora,0);

    	segundos = segundosAnyo + segundosMes + segundosDia + segundosHora;

    	return segundos;
    }
    /**
     * Método que recibe un string con una duración en formato hh:mm:ss
     * y devuelve la duracion en segundos
     * @param duracion
     * @return
     */
    static public synchronized int desformateaHora(String duracion, int isItem){

        float tiempo = 0;
        float aux = 0;
        int horas = 0;
        int minutos = 0;
        int segundos = 0;
        float miliSeg = 0;

        try
        {
        	String[] camposDuracion = duracion.split(":");
        	int numCampos = camposDuracion.length;
        	switch(numCampos)
        	{
        	case 4:
        		//convertir HH:mm:ss:mseg
        		horas = Integer.valueOf(camposDuracion[0]);
        		minutos = Integer.valueOf(camposDuracion[1]);
        		segundos = Integer.valueOf(camposDuracion[2]);
        		miliSeg = Integer.parseInt(camposDuracion[3]);

        		break;
        	case 3:
        		//convertir HH:mm:ss
        		horas = Integer.valueOf(camposDuracion[0]);
        		minutos = Integer.valueOf(camposDuracion[1]);
        		segundos = Integer.valueOf(camposDuracion[2]);

        		break;
        	case 2:
        		//convertir mm:ss
        		minutos = Integer.valueOf(camposDuracion[0]);
        		segundos = Integer.valueOf(camposDuracion[1]);

        		break;

        	case 1:
        		//convertir ss
        		segundos = Integer.valueOf(camposDuracion[0]);

        		break;
        	default:
        		tiempo = 0;
        	}
        	tiempo = horas*3600+minutos*60+segundos;

            if (isItem == 1)
            {
            	aux = miliSeg/1000;
            	tiempo = horas*3600+minutos*60+segundos+aux;

            	//lo pasamos a milisegundos
            	tiempo = tiempo * 1000;
            }
        }
        catch(Exception e)
        {
            log.infoLog("Util.java: desformateaHora -- Error al parsear la duración: "+duracion);
        }

        return Float.valueOf(tiempo).intValue();
    }

    
    /**
     * Método que devuelve una fecha en formato yyyyMMddHHmmssSSS
     * @param fecha
     */
    static public synchronized String formatDateToMil(Date fecha){
    	
    	String formattedDate = "";
    	try{
    		
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		formattedDate = sdf.format(fecha);
		
    	}catch (Exception e) {
            log.infoLog("Util.java: formatDateToMil >>> Error al obtener la fecha con milisegundos.");
        }
		
		return formattedDate;
    }
    
    /**
     * Método que devuelve una fecha en formato yyyyMMddHHmmss
     * @param fecha
     */
    static public synchronized String formatDateToSec(Date fecha){
    	
    	String formattedDate = "";
    	try{
    		
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		formattedDate = sdf.format(fecha);
		
    	}catch (Exception e) {
            log.infoLog("Util.java: formatDateToMil >>> Error al obtener la fecha con milisegundos.");
        }
		
		return formattedDate;
    }
    
    /**
     * Método que devuelve una fecha en formato yyyyMMddHHmmssSSS
     * @param fecha
     */
    static public synchronized String formatDateToStr(Date fecha){
    	
    	String formattedDate = "";
    	try{
    		
    	SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
		formattedDate = sdf.format(fecha);
		
    	}catch (Exception e) {
            log.infoLog("Util.java: formatDateToMil >>> Error al obtener la fecha con milisegundos.");
        }
		
		return formattedDate;
    }
    
    /**
     * Método para convertir un String en un tipo Calendar
     *
     * @param s
     * @return
     */
    static public Calendar dateString2Calendar(String s)
    {
        SimpleDateFormat df=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss",locale);
        Calendar cal=Calendar.getInstance();

        try
        {
            Date d1 = df.parse(s);
            cal.setTime(d1);
        } catch (ParseException e) {
            log.infoLog("Util.java: dateString2Calendar -- Error al parsear String to Calendar.");
        }
          return cal;
    }

    /**
     * Método para convertir un Calendar en un String
     *
     * @param calendar
     * @return
     */
    static public String Calendar2String(Calendar calendar)
    {
        String stringCalendar = null;
        SimpleDateFormat formatoFechaHora2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss",locale);

        if (calendar != null) {
        	/* Configuramos la zona horaria para que independientemente de la hora del servidor
    		 * obtengamos la hora en España */
            formatoFechaHora2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
            
            stringCalendar = formatoFechaHora2.format(calendar.getTime());
        }
        return stringCalendar;
    }

    /**
     * Método que recibe una fecha en formato dd/mm/yyyy hh:mm y devuelve un string con la fecha
     * en formato yyyy-mm-dd hh:mm
     * @param fecha
     * @return
     * @throws RdhiException 
     */
    static public synchronized String desformateaFechaHora(String fecha, String defaultValue) throws RdhiException{

        String value = null;

        try
        {
        	if(fecha != null && !"".equals(fecha)  && fecha.length() > 0)
        	{
                    SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    Date dfecha = sdf1.parse(fecha);

                    SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    
                    /* Configuramos la zona horaria para que independientemente de la hora del servidor
            		 * obtengamos la hora en España */
                    sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
                    
                    value = sdf2.format(dfecha);
        	}
        	else
        	{
        		value = defaultValue;
        	}
        }
        catch(Exception e)
        {
            value="0001-01-01 00:00:00";
            logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        return value;

    }


    /**
     * Método que recibe una fecha en formato dd/mm/yyyy y devuelve un string con la fecha
     * en formato yyyy-mm-dd
     * @param fecha
     * @return
     * @throws RdhiException 
     */
    static public synchronized String desformateaFecha(String fecha) throws RdhiException{

        String value = null;

        try
        {
        	if(fecha != null && fecha.length() > 0)
        	{
        		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
                Date dfecha = sdf1.parse(fecha);

                SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
                
                /* Configuramos la zona horaria para que independientemente de la hora del servidor
        		 * obtengamos la hora en España */
                sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
                
                value = sdf2.format(dfecha);
        	}
        }
        catch(Exception e)
        {
            value="0000-00-00";
            logError.errorLog(Utiles.class, e.getMessage(), e);
            throw new RdhiException(e.getMessage());
        }

        return value;

    }


    /**
        * Método que recibe una fecha en formato dd-mm-yyyy y devuelve un string con la fecha
        * en formato yyyy-mm-dd
        * @param fecha
        * @return
     * @throws RdhiException 
        */
       static public synchronized String desformateaFechaddMMyyyy(String fecha) throws RdhiException{

           String value = null;

           try{

               SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
               Date dfecha = sdf1.parse(fecha);

               SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
               
               /* Configuramos la zona horaria para que independientemente de la hora del servidor
       		 * obtengamos la hora en España */
               sdf2.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
               
               value = sdf2.format(dfecha);

           }catch(Exception e){
               value="0000-00-00";
               logError.errorLog(Utiles.class, e.getMessage(), e);
               throw new RdhiException(e.getMessage());
           }

           return value;

       }



       /**
        * Metodo utilizado para obtener la fecha del dia en formato dd/mm/yyyy
        */

    public static synchronized String getFechaDia(){

        String fecha="";

        try {
            Calendario calendario = new Calendario();
            fecha = calendario.getFechaFormato("dd/MM/yyyy");
        } catch (Exception e) {
            log.infoLog("Util.java: getFechaDia -- Error al obtener la fecha de hoy.");
        }

        return fecha;
    }
   /**
    * Metodo que nos da la fecha actual así como la hora.
    * @return
    */
   public static synchronized String getFechaConHora() {
	   
	  	DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		// Get the date today using Calendar object.
		Date today = Calendar.getInstance().getTime();        
		// Using DateFormat format method we can create a string 
		// representation of a date with the defined format.
		
		return df.format(today);
   }

   /**
    * Función que comprueba si un email es correcto.
     * @param email
    * @return
    */
   static public synchronized boolean compruebaEmail(String email){
      boolean res = false;
      String emailPat="^[a-zA-Z0-9_]+(\\.[a-zA-Z0-9_]+)*@[a-zA-Z0-9_]+(\\.[a-zA-Z0-9_]+)*\\.[a-zA-Z]{2,3}$";
      res=email.matches(emailPat);
      return res;
   }


   //Funcion utilizada para rellenar con 0 a la izquierda una cadena de tamaño len.
   public static synchronized String padNum(String cadena, int len) {
       int l = len - cadena.length();
       if (l < 0)
           return cadena.substring(0, len);
       if (l == 0)
           return cadena;
       // rellenamos con '0' por la izquierda
       StringBuffer spaces = new StringBuffer(l);
       while (l > 0) {
           spaces.append("0");
           l--;
       }
       return spaces + cadena;
   }

   //Funcion utilizada para rellenar con 0 a la izquierda una cadena de tamaño len. tmb aceptado si te pasan un entero
   public static synchronized String padNum(int numero, int len) {
       String cadena = Integer.toString(numero);
       int l = len - cadena.length();
       if (l < 0)
           return cadena.substring(0, len);
       if (l == 0)
           return cadena;
       // rellenamos con '0' por la izquierda
       StringBuffer spaces = new StringBuffer(l);
       while (l > 0) {
           spaces.append("0");
           l--;
       }
       return spaces + cadena;
   }


   /**
    * Une las cadenas del array list separadas por el separador indicado.
    * @param ArrayList alLista ArrayList de objetos String a unir
    * @param String sSeparador Separador a utilizar en la union
    * @return String Cadena con los datos unidos
    */
    public static synchronized String toStringConSeparador(	ArrayList<?> alLista,
                                                     String sSeparador){
        String sResultado  = "";
        ListIterator<?> lista = null;

        lista = alLista.listIterator();
        while(lista.hasNext()){
        	sResultado = sResultado.concat("#").concat((String)lista.next());
        }
        return sResultado;
    }


    /**
     * Método utilizado para fijar el usuarioBean conectado a la aplicación en sesion
     * @param req
     * @param nombre
     * @param objeto
     */
    public static synchronized void setSessionAttribute(HttpServletRequest req, String nombre, Object objeto){
        HttpSession sesion = req.getSession();
        sesion.setAttribute(nombre, objeto);
    }


    /**
     * Metodo utilizado para obtener un parametro de la sesion
     * @param req
     * @param nombre
     * @param objeto
     */
    public static synchronized Object getSessionAttribute(HttpServletRequest req, String nombre){
        HttpSession sesion = req.getSession();
        return sesion.getAttribute(nombre);
    }

    /**
     * Método estatico utilizado para obtener el usuarioBean de sesion.
     * @param request
     * @return
     */

     public static synchronized CustomUsersBean getUsuarioConectado(HttpServletRequest request){
         HttpSession sesion = request.getSession(false);
         CustomUsersBean user = (CustomUsersBean)sesion.getAttribute(Constants.USERSESION);
         return user;
     }

     /**
      * Método estatico utilizado para obtener el idioma.
      * @param request
      * @return
      */

      public static synchronized String getIdioma(HttpServletRequest request){
          HttpSession sesion = request.getSession();
          String idioma = sesion.getAttribute(Constants.IDIOMA).toString();

          return idioma;
      }


     public static synchronized String getUsuarioConectadoJson(HttpServletRequest request){
         try{
             HttpSession sesion = request.getSession();
             CustomUsersBean user = (CustomUsersBean)sesion.getAttribute(Constants.USERSESION);
             return prepareToJSON(ObjectSerializer.BeanToJSON(user));
         }catch (Exception e) {
        	 logError.errorLog(Utiles.class, e.getMessage(), e);
             return null;
        }
     }

    /**
     * Esta función devuelve la extensión de un fichero pasado como parámetro.
     * @param FileName
     * @return
     */
    public static synchronized String dameExtension(String FileName){
        String extension="";
        StringTokenizer nst= new StringTokenizer(FileName,".");
        int numTokens=nst.countTokens();
        if (numTokens>1) {
            for (int i=0;i<numTokens-1;i++)
                nst.nextToken();
            extension=nst.nextToken();
        }
        return extension.toLowerCase();
    }
    /**
     * Esta función devuelve el nombre de un fichero pasado como parámetro.
     * @param FileName
     * @return
     */
    public static synchronized String dameNombre(String FileName){
        String nombre=FileName;
        //Para evitar errores indepedndientemente de que sistema operativo se suba el fichero...
        FileName=FileName.replaceAll("\\\\", "/");
        StringTokenizer nst= new StringTokenizer(FileName,"/");
        int numTokens=nst.countTokens();
        if (numTokens>1) {
            for (int i=0;i<numTokens;i++){
                nombre=nst.nextToken();

            }
        }

        //Quitamos los espacios en blanco
        nombre=nombre.replaceAll(" ", "");
        nombre=nombre.replaceAll("º", "");
        nombre=nombre.replaceAll("ª", "");

        return nombre;
    }

    public static synchronized boolean compruebaExtension(String extension){
        String []validExtension = {"doc", "pdf","jpg","jpeg","jpe","gif","png","bmp"};
        extension=extension.toLowerCase();
        Vector<String> v = new Vector<String>();
        for(int ext=0; ext<validExtension.length; ext++)
            v.add(validExtension[ext]);

        return v.contains(extension.toLowerCase());
    }

    public static synchronized boolean compruebaExtensionImagen(String extension){
        String []validExtension = {"jpg","jpeg","jpe","gif","png","bmp"};
        extension=extension.toLowerCase();
        Vector<String> v = new Vector<String>();
        for(int ext=0; ext<validExtension.length; ext++)
            v.add(validExtension[ext]);

        return v.contains(extension.toLowerCase());
    }


    /**
     * Método que envia el control del flujo de un servlet a un jsp o servlet
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  salida servlet o JSP destino que será invocado.
     */

    public static synchronized void goTargetForward(HttpServletRequest req, HttpServletResponse res,String salida){
        try{
            RequestDispatcher _dispatcher;
            _dispatcher = req.getRequestDispatcher(salida);
             _dispatcher.forward(req, res);
             return;
        }catch (Exception e){
        	logError.errorLog(Utiles.class, e.getMessage(), e);
        }
        return;
    }

    /**
     * Método que incluye una llamada a un servlet a un JSP.
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  salida servlet o JSP destino que será invocado.
     */

    public static synchronized void goTargetInclude(HttpServletRequest req, HttpServletResponse res,String salida){
        try{
            RequestDispatcher _dispatcher;
            _dispatcher = req.getRequestDispatcher(salida);
             _dispatcher.include(req, res);
             return;
        }catch (Exception e){
        	logError.errorLog(Utiles.class, e.getMessage(), e);
        }
        return;
    }


    public static synchronized String htmlToText(String input)
    {
        if(input == null)
        {
            return null;
        }
        char s[] = input.toCharArray();
        int length = s.length;
        String ret="";
        for(int i = 0; i < length; i++)
        {
            if(s[i] == '&')
            {
                if(i + 3 < length && s[i + 1] == 'l' && s[i + 2] == 't' && s[i + 3] == ';')
                {
                    ret+='<';
                    i += 3;
                    continue;
                }
                if(i + 3 < length && s[i + 1] == 'g' && s[i + 2] == 't' && s[i + 3] == ';')
                {
                    ret+='>';
                    i += 3;
                    continue;
                }
                if(i + 4 < length && s[i + 1] == 'a' && s[i + 2] == 'm' && s[i + 3] == 'p' && s[i + 4] == ';')
                {
                    ret+='&';
                    i += 4;
                    continue;
                }
                if(i + 5 < length && s[i + 1] == 'q' && s[i + 2] == 'u' && s[i + 3] == 'o' && s[i + 4] == 't' && s[i + 5] == ';')
                {
                    ret+='"';
                    i += 5;
                } else
                {
                    ret+='&';
                }
            } else
            {
                ret+=s[i];
            }
        }

        return ret;
    }

    /**
     * Función utilizada para pasar un texto sacado de BBDD a texto html
     * @param texto
     * @return
     */

    public static synchronized String textToHtml(String input)
    {
        if(input == null)
        {
            return null;
        }

        input = input.replaceAll("<", "&lt;");
        input = input.replaceAll(">", "&gt;");
        input = input.replaceAll("\n", "<br>");
        input = input.replaceAll("&", "&amp;");
        input = input.replaceAll("\"", "&quot;");
        input = input.replaceAll("á", "&aacute;");
        input = input.replaceAll("é", "&eacute;");
        input = input.replaceAll("í", "&iacute;");
        input = input.replaceAll("ó", "&oacute;");
        input = input.replaceAll("ú", "&uacute;");
        input = input.replaceAll("ñ", "&ntilde;");

        input = input.replaceAll("Á", "&Aacute;");
        input = input.replaceAll("É", "&Eacute;");
        input = input.replaceAll("Í", "&Iacute;");
        input = input.replaceAll("Ó", "&Oacute;");
        input = input.replaceAll("Ú", "&Uacute;");
        input = input.replaceAll("Ñ", "&Ntilde;");


        return input;
    }
    public static synchronized String truncarCadena(String cadena, int tamano){
        if(cadena.length() < tamano)
            return cadena;

        return cadena.substring(0, tamano)+"...";

    }

    public static synchronized void cargarExtensiones(){
        String []wmExtension = {"mpe","mpg","mpeg","asf","wav", "avi", "wmv","avi"};
        String []mp3Extension = {"mid","midi","mp3","mp2","asf","ogg","m3u"};

        for(int i=0; i<wmExtension.length; i++)
            wm.add(wmExtension[i]);

        for(int i=0; i<mp3Extension.length; i++)
            mp3.add(mp3Extension[i]);


    }

    public static synchronized String getIcono(String path, String fichero){

        String imagen = new String();
        String ext = dameExtension(fichero).toLowerCase();

         if(wm.contains(ext))
            imagen = "<img src='"+path+"icon_wm.gif' border='0'>";
         else if(mp3.contains(ext))
             imagen = "<img src='"+path+"icon_mp3.gif' border='0'>";
         else if(ext.equals("zip"))
             imagen = "<img src='"+path+"icon_zip.gif' border='0'>";
         else if(ext.equals("rar"))
             imagen = "<img src='"+path+"icon_rar.gif' border='0'>";
         else if(ext.equals("doc"))
             imagen = "<img src='"+path+"icon_doc.gif' border='0'>";
         else if(ext.equals("htm") || ext.equals("html"))
             imagen = "<img src='"+path+"icon_htm.gif' border='0'>";
         else if(ext.equals("pdf"))
             imagen = "<img src='"+path+"icon_pdf.gif' border='0'>";
         else if(ext.equals("pps"))
             imagen = "<img src='"+path+"icon_pps.gif' border='0'>";
         else if(ext.equals("ppt"))
             imagen = "<img src='"+path+"icon_ppt.gif' border='0'>";
         else
             imagen = "<img src='"+path+"download.gif' border='0'>";

        return imagen;

    }

    public static synchronized File renombrarFichero(String ini, String fin){
        File fFin = new File(fin);
        fFin = new File(fin);
        File f = new File(ini);
        if(fFin.exists() && !f.equals(fFin))
            fFin.delete();

        f.renameTo(fFin);
        return fFin;
    }

    /**
     * Método que devuelve el valor de la propiedad "propertyName" del
     * fichero especificado en "path"
     *
     * @param path
     * @param propertyName
     * @return String property
     * @throws Exception 
     */
    public static String getPropertyValue(String path, String propertyName) throws FileNotFoundException, IOException, Exception
    {
        String property=null;
        InputStream is = null;
        try
        {
            is = new FileInputStream(path);

            Properties fileProps = new Properties();
            fileProps.load(is);

            property = fileProps.getProperty(propertyName);
            //Ticket: 0002544
            property = property.trim();
        }
        catch (FileNotFoundException e)
        {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
            throw(e);
        } catch (IOException e) {
        	logError.errorLog(Utiles.class, e.getMessage(), e);
        	throw(e);
        }catch (Exception e) {
	    	logError.errorLog(Utiles.class, e.getMessage(), e);
	    	throw(e);
        }finally {
        	if(is != null) {
        		is.close();
        	}
        }

        return property;

    }

    public static String getIdioma() {
        return idioma;
    }

    public static void setIdioma(String idioma) {
        Utiles.idioma = idioma;
    }


    /*
     * Convierte la cadena phone, que contiene un numero de telefono,
     * a otra cadena normalizada (sin caracteres que no sean numericos y
     * con 2 ceros precediendo el prefijo internacional.
     */
    public static String normalizaPhoneNumber(String phone){

        String pStr = phone.replaceAll("[^0-9]","");
        String result="";

        if (pStr.length() <= Constants.PHONE_LENGTH){
        	result = padNum(pStr, Constants.PHONE_LENGTH);
        	result = Constants.DEFAULT_PHONE_PREFIX + result;
        }
        else{
        	result = padNum(pStr, Constants.USER_PHONE_NUMBER_LENGTH);
        }

        return result;
    }


    /*
     * Simplifica y acorta cadenas de texto.
     */
    public static String acortaCadenas(String str, int maxLength){

        String result = str.trim();

        for ( String s : Constants.STRINGS_TRUNCAR){

            if (result.length() <= maxLength)
            	return result.trim();

            result = result.replaceAll(s,"");
        }

        if (result.length() <= maxLength)
        	return result.trim();
        else
        	return result.substring(0, maxLength).trim();
    }

    /**
     * Método que convierte un String a hexadecimal
     * @param str
     * @return
     */
    public static String stringToHex(String str)
    {
    	char[] chars = str.toCharArray();
		StringBuffer strBuffer = new StringBuffer();
		for (int i = 0; i < chars.length; i++)
		{
			strBuffer.append(Integer.toHexString((int) chars[i]));
		}

		return strBuffer.toString();
    }

    /**
     * Método que convierte un tipo de dato BLOB a String
     * @param str
     * @return
     * @throws SQLException
     */
    public static String blobToString(Blob blob)
    {
    	String stringBlob = null;
    	try
    	{
    		byte[] blobData = blob.getBytes(1, (int) blob.length());
        	stringBlob = new String(blobData);
    	}
    	catch(SQLException e)
    	{
    		logError.errorLog(Utiles.class, e.getMessage(), e);
    	}

		return stringBlob;
    }
    
    /**
     * Return null whether the string is empty,
     * string otherwise
     * 
     * @param string
     * @return
     */
    public static String replaceStringWithNull(String string)
    {
    	return (string.equals("")) ? null : string;
    }
    
    /**
     * Método que devuelve el path hasta el WebContent del proyecto
     * 
     * @return
     * @throws RdhiException
     */
    public static String getWebContentPath() throws RdhiException
    {
    	File auxFile;
    	String webContentPath = null;
		try {
			auxFile = new File(Utiles.class.getResource("/").toURI());
		} 
		catch (URISyntaxException e) 
		{
			throw new RdhiException(e.getMessage());
		}
        webContentPath = auxFile.getParentFile().getParentFile().getAbsolutePath();
        
        return webContentPath;
    }
    
    /**
     * Método que devuelve el path hasta WEB-INF/classes/ del proyecto
     * 
     * @return
     * @throws RdhiException
     */
    public static String getResourcesPath() throws RdhiException
    {
    	File auxFile;
    	String resourcesPath = null;
		try {
			auxFile = new File(Utiles.class.getResource("/").toURI());
		} 
		catch (URISyntaxException e) 
		{
			throw new RdhiException(e.getMessage());
		}
        resourcesPath = auxFile.getAbsolutePath();
        
        return resourcesPath;
    }
    
    /**
     * Metodo para buscar el path en un proyecto(projectName) distinto al que esta llamando a esta clase 
     * @param projectName
     * @return
     * @throws RdhiException
     */
    public static String getWebContentPath(String projectName) throws RdhiException
    {
    	File auxFile;
    	String webContentPath = null;
		try {
			auxFile = new File(Utiles.class.getResource("/").toURI());
		} 
		catch (URISyntaxException e) 
		{
			throw new RdhiException(e.getMessage());
		}
        webContentPath = auxFile.getParentFile().getParentFile().getAbsolutePath();
        webContentPath = webContentPath.substring(0,webContentPath.indexOf("\\Rdhi")+1);
        webContentPath = webContentPath.concat(projectName);
        
        return webContentPath;
    }
    
    public static synchronized int getParameterInt(HttpServletRequest request, String param, int defaultValue)
    	    throws ParamRequestException
	{

	    try{
	        String inputStr = getParameter(request, param);
	        if(isEmpty(inputStr))
	            return defaultValue;

	        return Integer.parseInt(inputStr);
	    }catch(Exception e){
	    	logError.errorLog(Utiles.class, e.getMessage(), e);
	    	throw new ParamRequestException("Error procesando parametro.", param, e);
	    }

	}
    
    /**
	 * Método que busca un parametro de la petición por el nombre, si no existe devuelve cadena vacia
     * @param req  Representa la petición que se efectua al servlet.
     * @param name Nombre del parámetro
     * @param defaultValue Nombre por defecto que se le dará al parámetro si no lo encuentra por el nombre
	 */

	public static synchronized String getParameter(HttpServletRequest request, String param)
    {
		String ret = null;
  		try{
 
  			//log.infoLog("character encoding -- "+request.getCharacterEncoding());

  			if(request.getCharacterEncoding()==null)
  				request.setCharacterEncoding(Constants.isoEnc);

  			ret = new String(request.getParameter(param).getBytes(request.getCharacterEncoding()), Constants.encoding);


  	        if(ret == null || ret.equals("NaN"))
  	        {
  	            ret = "";
  	        }

  	        return ret.trim();

  		}catch (Exception e) {
  			return new String();
  		}
    }
	
//	/**
//	 * Método que busca un parametro de la petición por el nombre, si no existe devuelve cadena vacia
//     * @param req  Representa la petición que se efectua al servlet.
//     * @param name Nombre del parámetro
//     * @param defaultValue Nombre por defecto que se le dará al parámetro si no lo encuentra por el nombre
//	 */
//
//	public static synchronized String getParameter(HttpServletRequest request, String param)
//    {
//		String ret = null;
//  		try{
//
//  			//log.infoLog("character encoding -- "+request.getCharacterEncoding());
//
//  			if(request.getCharacterEncoding()==null)
//  				request.setCharacterEncoding(isoEnc);
//
//  			ret = new String(request.getParameter(param).getBytes(request.getCharacterEncoding()), encoding);
//
//
//  	        if(ret == null || ret.equals("NaN"))
//  	        {
//  	            ret = "";
//  	        }
//
//  	        return ret.trim();
//
//  		}catch (Exception e) {
//  			return new String();
//  		}
//    }
	/**
	 * Método que busca un parametro de la petición por el nombre, si no lo encuentra devuelve un valor por defecto.
     * @param req  Representa la petición que se efectua al servlet.
     * @param name Nombre del parámetro
     * @param defaultValue Nombre por defecto que se le dará al parámetro si no lo encuentra por el nombre
	 */
  	public static synchronized String getParameter( HttpServletRequest req, String name, String defaultValue){
		 String _valor = getParameter(req, name);
		 if (_valor == null || "".equals(_valor) || ("null").equals(_valor)) {
			 _valor=defaultValue;
		 }
		 return _valor;
	 	}

	public static synchronized String[] getParameterValues(HttpServletRequest request, String param)
    {
  		try{

  			if(request.getCharacterEncoding()==null)
  				request.setCharacterEncoding(Constants.isoEnc);

  	  		String []params = request.getParameterValues(param);
  	  		String []parseParams = new String[params.length];
  	  		for(int i=0; i<params.length; i++){
  	  			String p = new String(params[i].getBytes(request.getCharacterEncoding()), Constants.encoding);
  	  			//p = parseParam(p);
  	  			parseParams[i] = p;
  	  		}
  	  		return parseParams;

  		}catch (Exception e) {
  			return null;
  		}
    }

	/**
	 * Método que lista todos los parámetros que llegan al servlet
	 * @return void
	 * @param req Representa la petición que se efectua al servlet.
	 */
  	public static void getListParameter(HttpServletRequest req){
	  	 String _valor=null;
	  	 String _nombre=null;
  		 Enumeration<?> _listaNombres=req.getParameterNames();
  		 log.infoLog("************PARAMETROS DE LLEGADA DEL SERVLET : ");
		 while(_listaNombres.hasMoreElements()){
		 	_nombre=(String)_listaNombres.nextElement();
			_valor=getParameter(req, _nombre);
			log.infoLog("* Param -> "+_nombre+"="+_valor+"<-");
			}
		 log.infoLog("************ FIN PARAMETROS DE LLEGADA DEL SERVLET : ");
	 }
  	
  	public static synchronized int getParameterInt(HttpServletRequest request, String param)
  		    throws ParamRequestException{
  			    try{
  			    	String inputStr = Utiles.getParameter(request, param);
  			        return Integer.parseInt(inputStr);
  			    }
  			    catch(Exception e){
  			    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
  			    	throw new ParamRequestException("Error procesando parametro.", param, e);
  			    }
  		    }

  		public static synchronized Date getParameterDate(HttpServletRequest request, String param)
  			    throws ParamRequestException
  			{
  			    try{
  			        String inputStr = Utiles.getParameter(request, param);
  			        if(Utiles.isEmpty(inputStr))
  			            return null;
  			        
  			        return new SimpleDateFormat("dd/MM/yyyy HH24:mm:ss").parse(inputStr);
  			    }catch(Exception e){
  			    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
  			    	throw new ParamRequestException("Error procesando parametro.", param, e);
  			    }

  			}

  		public static synchronized Blob getParameterBlob(HttpServletRequest request, String param)
  			    throws ParamRequestException
  			{
  			    try{
  			        String inputStr = Utiles.getParameter(request, param);
  			        if(Utiles.isEmpty(inputStr))
  			            return null;
  			        
  			        byte[] byteContent = inputStr.getBytes();
  			        Blob blob= new SerialBlob(byteContent);
  			        
  			        return blob;
  			    }catch(Exception e){
  			    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
  			    	throw new ParamRequestException("Error procesando parametro.", param, e);
  			    }

  			}

  		public static synchronized long getParameterLong(HttpServletRequest request, String param)
  				throws ParamRequestException{
		    try{
		        String inputStr = Utiles.getParameter(request, param);
		        return Long.parseLong(inputStr);
		    }catch(Exception e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
		}

		public static synchronized long getParameterLong(HttpServletRequest request, String param, long defaultValue)
		    throws ParamRequestException{
		    try
		    {
			    String inputStr = Utiles.getParameter(request, param);
			    if(Utiles.isEmpty(inputStr))
			        return defaultValue;

		        return Long.parseLong(inputStr);

		    }catch(NumberFormatException e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }

		}

		public static synchronized boolean getParameterBoolean(HttpServletRequest request, String param) throws ParamRequestException
		{
			try {
			    String inputStr = Utiles.getParameter(request, param);
			    return Boolean.parseBoolean(inputStr);
			}catch(Exception e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
		}

		public static synchronized int getParameterTinyInt(HttpServletRequest request, String param)
		{
			int tinyint;
		    String inputStr = Utiles.getParameter(request, param);
		    if("true".equals(inputStr) || "on".equals(inputStr))
		    {
		    	tinyint = 1;
		    }
		    else
		    {
		    	tinyint = 0;
		    }
		    return tinyint;
		}

		public static synchronized byte getParameterByte(HttpServletRequest request, String param)
		    throws ParamRequestException{

		    try{
		    	String inputStr = Utiles.getParameter(request, param);
		        return Byte.parseByte(inputStr);
		    }catch(Exception e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
		}

		public static synchronized double getParameterDouble(HttpServletRequest request, String param)
	    throws ParamRequestException
	    {
		    try{
		    	String inputStr = Utiles.getParameter(request, param);
		        return Double.parseDouble(inputStr);
		    }catch(NumberFormatException e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
	    }

		public static synchronized double getParameterDouble(HttpServletRequest request, String param, double defaultValue)
		throws ParamRequestException{
		    try{
		    	String inputStr = Utiles.getParameter(request, param);
		    	if(Utiles.isEmpty(inputStr))
		    		return defaultValue;
		        return Double.parseDouble(inputStr);
		    }catch(NumberFormatException e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
		}

		public static synchronized float getParameterFloat(HttpServletRequest request, String param)
		throws ParamRequestException
		{
			try{
				String inputStr = Utiles.getParameter(request, param);
				return Float.parseFloat(inputStr);
			}catch(NumberFormatException e)
			{
				Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
			    throw new ParamRequestException("Error procesando parametro.", param, e);
			}
		}

		public static synchronized float getParameterFloat(HttpServletRequest request, String param, float defaultValue)
		throws ParamRequestException{
		    try{
		    	String inputStr = Utiles.getParameter(request, param);
		    	if(Utiles.isEmpty(inputStr))
		    		return defaultValue;
		        return Float.parseFloat(inputStr);
		    }catch(NumberFormatException e){
		    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		        throw new ParamRequestException("Error procesando parametro.", param, e);
		    }
		}

		public static synchronized String getParameterUrl(HttpServletRequest request, String param)
		    throws ParamRequestException{
		    String ret = Utiles.getParameter(request, param);
		    if(ret.length() > 0 && !ret.startsWith("http://") && !ret.startsWith("https://") && !ret.startsWith("ftp://"))
		    {
		        throw new ParamRequestException("El parametro debe tener http:// or https:// or ftp:// !.", param);
		    }
		    return ret;
		}
  			
	public static synchronized boolean isEmpty(String param){
		if(param==null || param.trim().length()==0)
			return true;
		return false;
	}
	
	/**
	 * Método utilizado para mapear un dato antes de realizar una operación Marshal
	 * 
	 * El Marshal ya se encarga internamente de realizar la conversión a hexadecimal
	 * 
	 * @param stringNumber
	 * @return
	 */
	public static synchronized byte[] mapStringToTelephonyElementID(String stringNumber)
	{	
		byte[] numberInBytes = null;
		
		if(stringNumber != null)
			numberInBytes = stringNumber.getBytes();
		
		return numberInBytes;
	}
	
	/**
	 * Método que convierte un String a hexadecimal (hexBinary)
	 * 
	 * @param stringNumber
	 * @return
	 */
	public static synchronized byte[] mapStringtoHexBinary(String stringNumber)
	{	
		
		HexBinaryAdapter hexBinaryAdapter = new HexBinaryAdapter();
		
		if(stringNumber.length() % 2 != 0)
			stringNumber = "0"+stringNumber;
		
		byte[] hexBinaryNumber = hexBinaryAdapter.unmarshal(stringNumber);
			
		return hexBinaryNumber;
	}
	
	/**
	 * Metodo que convierte una direccion IPv4 a hexadecimal. Elimina los puntos de la direccion y cada bloque lo pasa a hexadecimal
	 * 
	 * @param ipString Direccion ip separada por puntos
	 * @return
	 */
	public static synchronized byte[] mapIpToHexBinary(String ipString)
	{
		String[] stringNumber = ipString.split("\\.");
		String hex = "", bloque = "";
		Long longNumber;
		
		for (int i = 0; i < stringNumber.length; ++i)
		{
			longNumber = Long.parseLong(stringNumber[i]);
			bloque = Long.toHexString(longNumber);
			if(bloque.length() % 2 != 0)
				bloque = "0" + bloque;
			hex = hex.concat(bloque);		
		}
		
		return DatatypeConverter.parseHexBinary(hex);
		
	}
	
	/**
	 * Metodo para convertir una direccion MAC a hexadecimal
	 * 
	 * @param ipString
	 * @return
	 */
	public static synchronized byte[] mapMacToHexBinary(String ipString)
	{
		String stringNumber = ipString.replace(":", "");
		return mapStringtoHexBinary(stringNumber);
	}
	
	/**
	 * Metodo para formatear una direccion IPv4 en hexadecimal
	 * 
	 * @param hexIp Direccion ip en hexadecimal
	 * @return
	 * @throws RdhiException
	 */
	public static synchronized String mapHexBinaryIpToIpV4(String hexIp)
	{
		String ipAddress = "";

		if (hexIp != null && !hexIp.isEmpty())
		{	
			//Formateamos la cadena, anadiendo un punto cada dos caracteres y convirtiendo estos dos caracteres a decimal
			ipAddress = Integer.parseInt(hexIp.substring(0, 2), 16) + "." + Integer.parseInt(hexIp.substring(2, 4), 16) + "." + Integer.parseInt(hexIp.substring(4, 6), 16) + "." + Integer.parseInt(hexIp.substring(6), 16);
		}
		
		return ipAddress; 
	}
	
	/**
	 * Metodo para formatear una direccion IPv6 en hexadecimal
	 * 
	 * @param hexIp Direccion ip en hexadecimal
	 * @return
	 * @throws RdhiException
	 */
	public static synchronized String mapHexBinaryIpToIpV6(String hexIp)
	{
		String ipAddress = "";

		if (hexIp != null && !hexIp.isEmpty())
		{
			//Formateamos la cadena, anadiendo : cada cuatro caracteres
			ipAddress = hexIp.substring(0, 4) + ":" + hexIp.substring(4, 8) + ":" + hexIp.substring(8, 12) + ":" + hexIp.substring(12, 16) + ":" + hexIp.substring(16, 20) + ":" + hexIp.substring(20, 24) + ":" + hexIp.substring(24, 28) + ":" + hexIp.substring(28);
		}
		
		return ipAddress;
	}
	
	/**
	 * Nos permite generar el RequestNumber a partir de
	 * los diferentes campos.
	 * @param LEA
	 * @param idNum
	 * @param yy
	 * @param catalogueRequestID
	 * @param CSP
	 * @param requestAuth
	 * @return
	 */
	public static synchronized String generateRequestNumber(String LEA,String CSP,String catalogueRequestID,String idNum){
		String idNumberWithoutYY= idNum.substring(0,idNum.length()-2);
		String yy = idNum.substring(idNum.length()-2, idNum.length());
		for(int i = 0 ; i <= 5 - idNumberWithoutYY.length() ; i++){
			String temp = "0"+idNumberWithoutYY;
			idNumberWithoutYY = temp;
		}
		return LEA+"_"+CSP+"_R"+catalogueRequestID+"_"+idNumberWithoutYY+"_"+yy;		
	}
	/**
	 * Método que genera el rdhWarrantId a partir de los argumentos.
	 * @param LEA
	 * @param secuentialWarrantId
	 * @return
	 */
	public static synchronized String generateRdhWarrantId(String LEA ,String creationWarrant , String inputWarrantId){
		//Rellenamos con ceros hasta 7 valores.
		String formattedNumWarrantId = StringUtils.leftPad(inputWarrantId, 7, "0");
		/* Cogemos las 2 últimas cifras del año */
	
		String yy = creationWarrant.substring(8,10);
		/* Formateamos el número del warrant id, rellenando con "0" por la izqda. hasta 7 caracteres */
		
		String warrantId = LEA+"_"+yy+"_"+formattedNumWarrantId;
		
		return warrantId;
	}
	
	/**
	 * Metodo para convertir un Object a un array de bytes
	 * 
	 * @param obj
	 * @return
	 * @throws RdhiException
	 */
	public static synchronized byte[] convertObjectToByteArray(Object obj) throws RdhiException {
	    ByteArrayOutputStream out = new ByteArrayOutputStream();
	    ObjectOutputStream os;

	    try {
			os = new ObjectOutputStream(out);
			os.writeObject(obj);
		}
	    catch (IOException e) {
	    	Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
	        throw new RdhiException("Error al convertir Object a byte[].", e);
		}
		
	    return out.toByteArray();
	}
	
	/**
	 * Metodo que genera una cadena ( String) a partir de un byte array.
	 * @param bytes
	 * @return
	 */
	public static String bytesToHex(byte[] bytes) {
		char[] hexArray = "0123456789ABCDEF".toCharArray();
	    char[] hexChars = new char[bytes.length * 2];
	    for ( int j = 0; j < bytes.length; j++ ) {
	        int v = bytes[j] & 0xFF;
	        hexChars[j * 2] = hexArray[v >>> 4];
	        hexChars[j * 2 + 1] = hexArray[v & 0x0F];
	    }
	    return new String(hexChars);
	}
	


	/**
	 * Método que, mediante una array de bytes, una ruta y un nobmre crea un fichero 
	 * en dicha ruta, con ese nobmre y con el contenido del array de bytes
	 * @param fileContent el contenido del fichero en bytes
	 * @param fileName nombre del fichero
	 * @param filePath ruta en la que se guardará el fichero
	 * @throws RdhiException 
	 */
  	public static void createFileInPathByBytes(byte[] fileContent,String fileName, String filePath) throws RdhiException{
  		try {
		    //convert array of bytes into file
		    FileOutputStream fileOuputStream = 
	                  new FileOutputStream(filePath+fileName); 
		    fileOuputStream.write(fileContent);
		    fileOuputStream.close();
        }catch(Exception e){
        	throw new RdhiException(e.getMessage(), e);
        }
  	}

  	/**
  	 * Comparador que toma dos enteros y devuelve el mayor.
  	 * @param a
  	 * @param b
  	 * @return
  	 */
  	public static int compareIntegers(int a , int b) {
  		if(a > b) {
  			return a;
  		}else {
  			return b;
  		}
  	}
  	

	/**
	 * Metodo para obtener el numero de OutputType (en base al catalogo) en funcion del CrID
	 * @param crID
	 * @return
	 * @throws RdhiManagerException
	 */
	public static int obtainOutputTypefromCrID (String crID)
	{
		Utiles.log.infoLog("Obteniendo OutputType...");
		
		if(crID.equals(CatalogueRequestsConstants.REQ_1A01)||crID.equals(CatalogueRequestsConstants.REQ_1A02)||crID.equals(CatalogueRequestsConstants.REQ_1A03)
				||crID.equals(CatalogueRequestsConstants.REQ_1A04)||crID.equals(CatalogueRequestsConstants.REQ_1A05)||crID.equals(CatalogueRequestsConstants.REQ_1A07)
				||crID.equals(CatalogueRequestsConstants.REQ_1A08)||crID.equals(CatalogueRequestsConstants.REQ_1A09)||crID.equals(CatalogueRequestsConstants.REQ_1A10)
				||crID.equals(CatalogueRequestsConstants.REQ_1A11)||crID.equals(CatalogueRequestsConstants.REQ_1A12)||crID.equals(CatalogueRequestsConstants.REQ_1A13)
				||crID.equals(CatalogueRequestsConstants.REQ_1A14)||crID.equals(CatalogueRequestsConstants.REQ_1A15)||crID.equals(CatalogueRequestsConstants.REQ_1A16)
				||crID.equals(CatalogueRequestsConstants.REQ_1A17)||crID.equals(CatalogueRequestsConstants.REQ_1A18)||crID.equals(CatalogueRequestsConstants.REQ_1A19))
			return 1;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A06))
			return 2;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A20)||crID.equals(CatalogueRequestsConstants.REQ_1A21)||crID.equals(CatalogueRequestsConstants.REQ_1A22)
				||crID.equals(CatalogueRequestsConstants.REQ_1A23)||crID.equals(CatalogueRequestsConstants.REQ_1A24)||crID.equals(CatalogueRequestsConstants.REQ_1A25)
				||crID.equals(CatalogueRequestsConstants.REQ_1A26)||crID.equals(CatalogueRequestsConstants.REQ_1A27)||crID.equals(CatalogueRequestsConstants.REQ_1A28)
				||crID.equals(CatalogueRequestsConstants.REQ_1A29)||crID.equals(CatalogueRequestsConstants.REQ_1A30)||crID.equals(CatalogueRequestsConstants.REQ_1A31)
				||crID.equals(CatalogueRequestsConstants.REQ_1A32)||crID.equals(CatalogueRequestsConstants.REQ_1A36)||crID.equals(CatalogueRequestsConstants.REQ_1A37)
				||crID.equals(CatalogueRequestsConstants.REQ_1A38)||crID.equals(CatalogueRequestsConstants.REQ_1A39)||crID.equals(CatalogueRequestsConstants.REQ_1A40)
				||crID.equals(CatalogueRequestsConstants.REQ_1A41)||crID.equals(CatalogueRequestsConstants.REQ_1A42)||crID.equals(CatalogueRequestsConstants.REQ_1A43)
				||crID.equals(CatalogueRequestsConstants.REQ_1A44)||crID.equals(CatalogueRequestsConstants.REQ_1A45)||crID.equals(CatalogueRequestsConstants.REQ_1A46)
				||crID.equals(CatalogueRequestsConstants.REQ_1A47)||crID.equals(CatalogueRequestsConstants.REQ_1A48)||crID.equals(CatalogueRequestsConstants.REQ_1A49))
			return 3;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A33)||crID.equals(CatalogueRequestsConstants.REQ_1A34))
			return 4;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A35))
			return 5;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A50)||crID.equals(CatalogueRequestsConstants.REQ_1A51))
			return 6;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1B01)||crID.equals(CatalogueRequestsConstants.REQ_1B02)||crID.equals(CatalogueRequestsConstants.REQ_1B03)
				||crID.equals(CatalogueRequestsConstants.REQ_1B04)||crID.equals(CatalogueRequestsConstants.REQ_1B05)||crID.equals(CatalogueRequestsConstants.REQ_1B06))
			return 7;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1B07)||crID.equals(CatalogueRequestsConstants.REQ_1B08)||crID.equals(CatalogueRequestsConstants.REQ_1B09)
				||crID.equals(CatalogueRequestsConstants.REQ_1B10)||crID.equals(CatalogueRequestsConstants.REQ_1B11)||crID.equals(CatalogueRequestsConstants.REQ_1B12)
				||crID.equals(CatalogueRequestsConstants.REQ_1B13)||crID.equals(CatalogueRequestsConstants.REQ_1B14))
			return 8;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1C01) || crID.equals(CatalogueRequestsConstants.REQ_1C02) || crID.equals(CatalogueRequestsConstants.REQ_1C03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1C04) || crID.equals(CatalogueRequestsConstants.REQ_1C05) || crID.equals(CatalogueRequestsConstants.REQ_1C06)
				|| crID.equals(CatalogueRequestsConstants.REQ_1C07) || crID.equals(CatalogueRequestsConstants.REQ_1C08) || crID.equals(CatalogueRequestsConstants.REQ_1C09)
				|| crID.equals(CatalogueRequestsConstants.REQ_1D01) || crID.equals(CatalogueRequestsConstants.REQ_1D02) || crID.equals(CatalogueRequestsConstants.REQ_1D03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1D04) || crID.equals(CatalogueRequestsConstants.REQ_1D05) || crID.equals(CatalogueRequestsConstants.REQ_1D06)
				|| crID.equals(CatalogueRequestsConstants.REQ_1D07) || crID.equals(CatalogueRequestsConstants.REQ_1D08) || crID.equals(CatalogueRequestsConstants.REQ_1E01)
				|| crID.equals(CatalogueRequestsConstants.REQ_1E02) || crID.equals(CatalogueRequestsConstants.REQ_1E03) || crID.equals(CatalogueRequestsConstants.REQ_1E04)
				|| crID.equals(CatalogueRequestsConstants.REQ_1E05) || crID.equals(CatalogueRequestsConstants.REQ_1E06) || crID.equals(CatalogueRequestsConstants.REQ_1E07)
				|| crID.equals(CatalogueRequestsConstants.REQ_1E08) || crID.equals(CatalogueRequestsConstants.REQ_1E09))
			return 9;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1C10) || crID.equals(CatalogueRequestsConstants.REQ_1C11) || crID.equals(CatalogueRequestsConstants.REQ_1C12)
				|| crID.equals(CatalogueRequestsConstants.REQ_1C13) || crID.equals(CatalogueRequestsConstants.REQ_1C14) || crID.equals(CatalogueRequestsConstants.REQ_1C15)
				|| crID.equals(CatalogueRequestsConstants.REQ_1D09) || crID.equals(CatalogueRequestsConstants.REQ_1D10) || crID.equals(CatalogueRequestsConstants.REQ_1D11)
				|| crID.equals(CatalogueRequestsConstants.REQ_1D12) || crID.equals(CatalogueRequestsConstants.REQ_1D13) || crID.equals(CatalogueRequestsConstants.REQ_1D14)
				|| crID.equals(CatalogueRequestsConstants.REQ_1E10) || crID.equals(CatalogueRequestsConstants.REQ_1E11) || crID.equals(CatalogueRequestsConstants.REQ_1E12)
				|| crID.equals(CatalogueRequestsConstants.REQ_1E13) || crID.equals(CatalogueRequestsConstants.REQ_1E14) || crID.equals(CatalogueRequestsConstants.REQ_1E15)
				|| crID.equals(CatalogueRequestsConstants.REQ_1G01))
			return 10;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1F01) || crID.equals(CatalogueRequestsConstants.REQ_1F02) || crID.equals(CatalogueRequestsConstants.REQ_1F03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1F04) || crID.equals(CatalogueRequestsConstants.REQ_1F05) || crID.equals(CatalogueRequestsConstants.REQ_1F12))
			return 11;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1F06) || crID.equals(CatalogueRequestsConstants.REQ_1F07) || crID.equals(CatalogueRequestsConstants.REQ_1F08)
				|| crID.equals(CatalogueRequestsConstants.REQ_1F09) || crID.equals(CatalogueRequestsConstants.REQ_1F10) || crID.equals(CatalogueRequestsConstants.REQ_1F11))
			return 12;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1G02) || crID.equals(CatalogueRequestsConstants.REQ_1G03) || crID.equals(CatalogueRequestsConstants.REQ_1H10)
				|| crID.equals(CatalogueRequestsConstants.REQ_1H11) || crID.equals(CatalogueRequestsConstants.REQ_1H12) || crID.equals(CatalogueRequestsConstants.REQ_1H13)
				|| crID.equals(CatalogueRequestsConstants.REQ_1H14) || crID.equals(CatalogueRequestsConstants.REQ_1H15) || crID.equals(CatalogueRequestsConstants.REQ_1I10)
				|| crID.equals(CatalogueRequestsConstants.REQ_1I11) || crID.equals(CatalogueRequestsConstants.REQ_1I12) || crID.equals(CatalogueRequestsConstants.REQ_1I13)
				|| crID.equals(CatalogueRequestsConstants.REQ_1I14) || crID.equals(CatalogueRequestsConstants.REQ_1I15))
			return 13;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1H01) || crID.equals(CatalogueRequestsConstants.REQ_1H02) || crID.equals(CatalogueRequestsConstants.REQ_1H03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1H04) || crID.equals(CatalogueRequestsConstants.REQ_1H05) || crID.equals(CatalogueRequestsConstants.REQ_1H06)
				|| crID.equals(CatalogueRequestsConstants.REQ_1H07) || crID.equals(CatalogueRequestsConstants.REQ_1H08) || crID.equals(CatalogueRequestsConstants.REQ_1H09)
				|| crID.equals(CatalogueRequestsConstants.REQ_1I01) || crID.equals(CatalogueRequestsConstants.REQ_1I02) || crID.equals(CatalogueRequestsConstants.REQ_1I03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1I04) || crID.equals(CatalogueRequestsConstants.REQ_1I05) || crID.equals(CatalogueRequestsConstants.REQ_1I06)
				|| crID.equals(CatalogueRequestsConstants.REQ_1I07) || crID.equals(CatalogueRequestsConstants.REQ_1I08) || crID.equals(CatalogueRequestsConstants.REQ_1I09)
				|| crID.equals(CatalogueRequestsConstants.REQ_1J01) || crID.equals(CatalogueRequestsConstants.REQ_1J02) || crID.equals(CatalogueRequestsConstants.REQ_1J03)
				|| crID.equals(CatalogueRequestsConstants.REQ_1J04) || crID.equals(CatalogueRequestsConstants.REQ_1J05) || crID.equals(CatalogueRequestsConstants.REQ_1J06)
				|| crID.equals(CatalogueRequestsConstants.REQ_1J07) || crID.equals(CatalogueRequestsConstants.REQ_1J08) || crID.equals(CatalogueRequestsConstants.REQ_1J09)
				|| crID.equals(CatalogueRequestsConstants.REQ_1J10) || crID.equals(CatalogueRequestsConstants.REQ_1J11) || crID.equals(CatalogueRequestsConstants.REQ_1J12)
				|| crID.equals(CatalogueRequestsConstants.REQ_1J13) || crID.equals(CatalogueRequestsConstants.REQ_1J14) || crID.equals(CatalogueRequestsConstants.REQ_1J15))
			return 14;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1L01) || crID.equals(CatalogueRequestsConstants.REQ_1L02) || crID.equals(CatalogueRequestsConstants.REQ_1L03))
			return 15;
		else if(crID.equals(CatalogueRequestsConstants.REQ_2A01) || crID.equals(CatalogueRequestsConstants.REQ_2A02))
			return 16;
		else if(crID.equals(CatalogueRequestsConstants.REQ_2B01) || crID.equals(CatalogueRequestsConstants.REQ_2B02) || crID.equals(CatalogueRequestsConstants.REQ_2B03)
				|| crID.equals(CatalogueRequestsConstants.REQ_2B05) || crID.equals(CatalogueRequestsConstants.REQ_2B06))
			return 17;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3A02) || crID.equals(CatalogueRequestsConstants.REQ_3A03) || crID.equals(CatalogueRequestsConstants.REQ_3A04)
				|| crID.equals(CatalogueRequestsConstants.REQ_3A05) || crID.equals(CatalogueRequestsConstants.REQ_3A06))
			return 18;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3B01))
			return 19;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3B02))
			return 20;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3B03))
			return 21;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3A01))
			return 22;
		else if(crID.equals(CatalogueRequestsConstants.REQ_3A07))
			return 23;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1A52))
			return 24;
		else if(crID.equals(CatalogueRequestsConstants.REQ_1K01) || crID.equals(CatalogueRequestsConstants.REQ_1K02) || crID.equals(CatalogueRequestsConstants.REQ_1K03) || crID.equals(CatalogueRequestsConstants.REQ_1L04)
				|| crID.equals(CatalogueRequestsConstants.REQ_2A03) || crID.equals(CatalogueRequestsConstants.REQ_2A04) || crID.equals(CatalogueRequestsConstants.REQ_2A05)
				|| crID.equals(CatalogueRequestsConstants.REQ_2B04) || crID.equals(CatalogueRequestsConstants.REQ_2E01) || crID.equals(CatalogueRequestsConstants.REQ_2E02)
				|| crID.equals(CatalogueRequestsConstants.REQ_9Z01))
			return 99;
		else 
			return 0;
	}
	/**
	 * Metodo que devuelve la fecha y hora con el formato establecido.
	 * DD\MM\YYYY HH:MM:SS
	 * @return
	 */
	public static String getCurrentDate() {
		  Date dNow = new Date( );
	      SimpleDateFormat ft =  new SimpleDateFormat ("dd/MM/yyyy HH:mm:ss");
	      return ft.format(dNow);
	}
	/**
	 * Metodo que nos devuelve el valor de la variable GENERAR_EXCEL_VACIO del ExcelConfiguration.properties
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws Exception
	 */
	public static boolean getBooleanExcelVacios() throws FileNotFoundException, IOException, URISyntaxException, Exception {
		boolean escribirExcelVacio;
		try{
			//Comprobacion de constante de ExcelConfiguration
			escribirExcelVacio = Boolean.parseBoolean(Utiles.readExcelConfig(ExcelConstants.GENERAR_EXCEL_VACIO));
		}
		catch(Exception e) {
			throw new RdhiException("Se ha producido un error al llamar al retomar la configuración de la variable "+ExcelConstants.GENERAR_EXCEL_VACIO);
		}
		return escribirExcelVacio;
	}
	
	/**
	 * mMetodo que escapa una cadena para crear una query oracle
	 * 
	 * @param param
	 * @return
	 */
	public static String escapeStringFilter(String param)
	{
		String pp = null;
		if(param != null)
		{
			
			pp = param.replaceAll("\\\\", "\\\\\\\\"); //por si viene una barra (\) al final de la cadena
			pp = pp.replaceAll("\'", "\\\\\\'");
			pp = pp.replaceAll("\r", "");
			pp = pp.replaceAll("\"", "\\\"");
			pp = pp.replaceAll("%", "\\\\%");
		}
		return pp;
	}
	
	/**
	 * Método para escapar las comillas simples de un parámetro String de una query SQL a ejecutar en el sistema
	 * @param param
	 * @return
	 * @throws Exception
	 */
	public static String escapeSingleQuote(String param){
		String escapedStr = null;
		try{
			escapedStr = param.replaceAll("'", "''");			
		}catch(Exception e){
			logError.errorLog(Utiles.class, e.getMessage(), e);
		}
		return escapedStr;
	}
	
	/** Funcion que devuelve el color que tendrá DWMS.
	 * @param property Propiedad dentro del Configuration.properties que indica el color.
	 * @return
	 * @throws Exception 
	 */
	public static String getCssColor(String color, String resourcePath) throws Exception {
		try {
			if("RED".equals(color.toUpperCase())) {
				return resourcePath + "ext-theme-neptune-red-all.css";
			}else if("GREEN".equals(color.toUpperCase())) {
				return resourcePath + "ext-theme-neptune-green-all.css";
			}else if("BLACK".equals(color.toUpperCase())) {
				return resourcePath + "ext-theme-neptune-black-all.css";
			}else {
				return resourcePath + "ext-theme-neptune-all.css";
			}
		}catch(Exception e){
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		}
	}
	/**
	 * Funcion que nos indica que color ha sido seleccionado para la aplicación, se realiza esta validacion para los fieldset.
	 * @param property
	 * @return
	 * @throws Exception
	 */
	public static String getFieldSetColor() throws Exception {
		try {
			String colorProperty = readConfigWithException("Color", "DwmsConfig").toUpperCase();
			if("RED".equals(colorProperty)) {
				return "RED";
			}else if("GREEN".equals(colorProperty)) {
				return "GREEN";
			}else if("BLACK".equals(colorProperty)) {
				return "BLACK";
			}else {
				return "BLUE";
			}
		}catch(URISyntaxException e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		} catch (IOException e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Método que formatea una lista para devolver sus items en una cadena separados por comas.
	 * @param lista
	 * @return
	 * @throws Exception
	 */
	public static String formatListToString(ArrayList<String> lista) throws Exception{
		
		String stringList="";
		
		try{
			
			stringList = lista.toString().replace("[", "");
			stringList = stringList.replace("]", "");
			
		}catch (Exception e) {
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
		}
		return stringList;
	}
	
	public static String getNombrePetitionFromResponseFileName(String responseFileName) {
		String tokens[] = responseFileName.split("_");
		String nombrePetition = tokens[0] +"_" + tokens[1] +"_" + tokens[2] +"_" + tokens[3] +"_" + tokens[4];
		return nombrePetition;
	}
	
	/**
	 * Metodo que indica si la aplicacion ha sido desplegada en PFN
	 */
	public static boolean isPFN() throws FileNotFoundException, IOException, URISyntaxException, Exception {
		String org = Utiles.readConfigWithException("organization","DwmsConfig");
		if(Constants.ORG_PFN.equals(org)) {
			return true;
		}
		return false;
	}
	/**
	 * Metodo que indica si la aplicacion ha sido desplegada en DGP
	 */
	public static boolean isDGP() throws FileNotFoundException, IOException, URISyntaxException, Exception {
		String org = Utiles.readConfigWithException("organization","DwmsConfig");
		if(Constants.ORG_DGP.equals(org)) {
			return true;
		}
		return false;
	}
	/**
	 * Metodo que indica si la aplicacion ha sido desplegada en GC
	 */
	public static boolean isGC() throws FileNotFoundException, IOException, URISyntaxException, Exception {
		String org = Utiles.readConfigWithException("organization","DwmsConfig");
		if(Constants.ORG_GC.equals(org)) {
			return true;
		}
		return false;
	}
	
	/**
	 * Método al que pasandole como parámetro una fecha y los días que se quieren sumar o restar,
	 * se obtiene la fecha despues de la suma o la resta
	 * @param fecha
	 * @param dias
	 * @return
	 */
	public static Date addDaysToDate(Date fecha, int dias){
		
		Calendar calendar = Calendar.getInstance();		
		calendar.setTime(fecha); // Configuramos la fecha que se recibe	
		calendar.add(Calendar.DAY_OF_YEAR, dias);  // numero de días a añadir, o restar en caso de días<0

		return calendar.getTime(); // Devuelve el objeto Date con los nuevos días añadidos
		
	}
	

	
	/**
	 * Método para parsear una fecha recibida de un json con un formato especifico
	 * @param JSONString
	 * @return
	 * @throws Exception
	 */
	public static Date parseJSONStringToDate(String JSONString) throws Exception{
		Date parsedDate = new Date();
		try {
			SimpleDateFormat JSONDateFormat = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
			parsedDate = JSONDateFormat.parse(JSONString);
		} catch(Exception e){
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
        }
		return parsedDate;
	}
	
	/**
	 * Método para parsear una fecha recibida de un json con un formato especifico
	 * @param JSONString
	 * @return
	 * @throws Exception
	 */
	public static Timestamp parseJSONStringToTimestamp(String JSONString) throws Exception{
		Timestamp parsedTimestamp = null;
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss.SSS");
			Date parsedDate = dateFormat.parse(JSONString);
			parsedTimestamp = new java.sql.Timestamp(parsedDate.getTime());
		} catch(Exception e){
			logError.errorLog(Utiles.class, e.getMessage(), e);
			throw e;
        }
		return parsedTimestamp;
	}

	 /**
     * Método que devuelve una fecha en formato yyyyMMddHHmmss para LECRIM
     * @param fecha
     */
    static public synchronized String formatDateToSecLec(Date fecha){
    	
    	String formattedDate = "";
    	try{
    		
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		formattedDate = sdf.format(fecha);
		
    	}catch (Exception e) {
            log.infoLog("Util.java: formatDateToSecLec >>> Error al obtener la fecha con segundos.");
        }
		
		return formattedDate;
    }
	
    
    
    
    
    
    
    
    
    
    
    
    
    //TODO Refactorizar y tener una sola clase de utilidades
    /////////////FUNCIONES DE FECHAS RECUPERADAS DEL UTILESMGR Del Modulo de lecrim///////////////
    
	
	/**
	 * FORMAT DATE CONSTANTS
	 */
	public static final String DATE_FORMAT_SLASH_DDMMYYYY = "dd/MM/yyyy";
	public static final String DATE_FORMAT_DDMMYYYYHHMMSS = "ddMMyyyyHHmmss";
	public static final String JS_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
	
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
    
}