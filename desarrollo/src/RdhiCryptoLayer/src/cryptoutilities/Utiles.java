package cryptoutilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Properties;

import managers.Log4jGenerator;
import managers.Log4jGeneratorError;


public class Utiles {
	 public static Log4jGenerator log = new Log4jGenerator();
	 public static Log4jGeneratorError logError = new Log4jGeneratorError();
	 
		public static String readConfig(String atribute) throws FileNotFoundException, IOException, URISyntaxException, Exception
	    {
	    	String value = "";
	    	try
	    	{
	    		File file = new File(Utiles.class.getResource("/").toURI());
	            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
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

	        try
	        {
	            InputStream is = new FileInputStream(path);

	            Properties fileProps = new Properties();
	            fileProps.load(is);

	            property = fileProps.getProperty(propertyName);
	            //Ticket: 0002544
	            property = property.trim();
		        return property;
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
	            filePath = filePath.substring(0,filePath.indexOf("\\Rdhi")+1);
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
}