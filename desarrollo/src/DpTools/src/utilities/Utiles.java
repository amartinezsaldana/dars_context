package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Enumeration;
import java.util.Properties;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utilities.constants.Constants;

import exceptions.DpNoPropertyFoundException;

public class Utiles {
	
	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();

	 @SuppressWarnings("finally")
		public static String readConfig(String atribute) throws FileNotFoundException, IOException, URISyntaxException, Exception
	    {
	    	String value = "";
	    	try
	    	{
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
	    
	    /**
	     * Metodo para leer de un archivo de Properties distinto al que esta llamando a esta clase
	     * @param atribute
	     * @param otherProject
	     * @return
	     */
	    @SuppressWarnings("finally")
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
	     * Metodo para leer del archivo de Properties asociado a esta clase
	     * La diferencia con readConfig es que en caso de no existir la propiedad lanzaremos una
	     * excepcion tipo RdhiNoPropertyFoundException. 
	     * 
	     * @param atribute
	     * @param otherProject
	     * @return the propertie
	     * @throws DpNoPropertyFoundException
	     */
	     public static String readConfigWithException(String atribute) throws FileNotFoundException, IOException, URISyntaxException,DpNoPropertyFoundException, Exception
	    {
	    	String value = "";
	    	try
	    	{	
	    		value = Utiles.readConfig(atribute);
	    		if(value == null){
	    			throw new DpNoPropertyFoundException("Propiedad '" + atribute + "' no encontrada.");
	    		}else{
	    			return value;
	    		}
	    	}
	    	catch(DpNoPropertyFoundException e){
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
	    * @throws DpNoPropertyFoundException
	    */
	    public static String readConfigWithException(String atribute, String projectName) throws FileNotFoundException, IOException, URISyntaxException,DpNoPropertyFoundException, Exception
	   {
	   	String value = "";
	   	try
	   	{	
	   		value = Utiles.readConfig(atribute,projectName);
	   		if(value == null){
	   			throw new DpNoPropertyFoundException("Propiedad '" + atribute + "' en el proyecto '" + projectName + "' no encontrada.");
	   		}else{
	   			return value;
	   		}
	   	}
	   	catch(DpNoPropertyFoundException e){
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
	    
	    
	    
	    public static synchronized int parseInt(String param, int defecto){
	        try{
	            int num = Integer.parseInt(param);
	            return num;
	        }catch(Exception e){
	            return defecto;
	        }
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
		/**
		 * Método que redirecciona el flujo al home de DpControlModule
		 * @param req
		 * @param res
		 */
		public static void doRedirectToHome(HttpServletRequest req, HttpServletResponse res)
		{
			try 
			{
				//Generate a random number
				Random randomGenerator = new Random();
				int randomNumber = randomGenerator.nextInt(10000);
				
				//Redirect to DpControlModule home. We add "randomParam" to avoid caching
				System.out.println("\nRequest from => "+req.getServletPath()+"\nSESSION TIME OUT AND REDIRECT TO " + req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+"/DpControlModule?randomParam="+randomNumber);
			
				res.sendRedirect(req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+"/DpControlModule?randomParam="+randomNumber);
			} 
			catch (IOException e) 
			{
				logError.errorLog(Utiles.class, e.getMessage(), e);
			}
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
}
