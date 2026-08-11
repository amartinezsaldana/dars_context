package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Properties;

public class Utiles {

	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();

	/**
	 * funcion para leer las pripiedades de fichero de configuracion
	 * 
	 * @param atribute
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws Exception
	 */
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
		//Ticket: 0002544
		return property.trim();

	}
}
