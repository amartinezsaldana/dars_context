package utilities;

import java.io.File;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.net.UnknownHostException;
import java.security.CodeSource;
import java.util.ArrayList;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Log4jGeneratorError {
	public String className = "";
	Logger basicLogger = LogManager.getLogger();

	public Log4jGeneratorError() {

	}

	/**
	 * M&eacute;todo que genera una traza de error en el log.
	 * 
	 * @param msg
	 *            Texto a imprimir.
	 */
	public void errorLog(Class<?> classObject, String msg, Exception e) {
		
		//Anadido por peticion del cliente. Ticket 2056
		Utiles.log.infoErrorLog(e.getMessage()+" "+classObject);
		
		ArrayList<String> assemblyInfo = getJarContainingFolder(classObject);

		String stackTrace = e.getStackTrace()[0] + System.getProperty("line.separator");
		for (int i = 1; i < 5 && i < e.getStackTrace().length; i++) {
			stackTrace += "\t\t\t\t   " + e.getStackTrace()[i] + System.getProperty("line.separator");
		}
		
		String inicioCadena = (msg == null)?"": msg.replace("-", "");

		String cadena = inicioCadena + "- <" + e.getClass() + ">"+System.getProperty("line.separator")
				+ ">> [Message] : " + e.getMessage() + System.getProperty("line.separator") + ">> [Source]  : "
				+ classObject.getName() + "."+System.getProperty("line.separator") + ">> [Stack trace] : "
				+ stackTrace + System.getProperty("line.separator") + "Context info"+System.getProperty("line.separator")+"============"+System.getProperty("line.separator")
				+ ">> [Environment.Machine]         : " + getHostname() + "."+System.getProperty("line.separator")
				+ ">> [CurrentDomain.FriendlyName]  : Unknown"+System.getProperty("line.separator")
				+ ">> [Executing.Assembly.FullName] : " + assemblyInfo.get(0)
				+ System.getProperty("line.separator") + ">> [Executing.Assembly.Location] : "
				+ assemblyInfo.get(1) + System.getProperty("line.separator") + System.getProperty("line.separator") + "---------- EOE ----------"+System.getProperty("line.separator");

		basicLogger.log(Level.ERROR, classObject.getName() + ": " + cadena);
	}

	/**
	 * Método que obtiene el nombre del Host en el que está desplegada la
	 * aplicación
	 * 
	 * @return
	 */
	public String getHostname() {
		String hostname = "Unknown";
		try {
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException ex) {
			Utiles.log.infoErrorLog("No se ha podido obtener el Hostname");
		}
		return hostname;
	}

	/**
	 * Método que obtiene el nombre y la localización del jar que contiene la
	 * clase en la que se ha producido la excepción
	 * 
	 * @param classObject
	 * @return
	 */
	@SuppressWarnings("finally")
	private ArrayList<String> getJarContainingFolder(Class<?> classObject) {
		CodeSource codeSource = classObject.getProtectionDomain()
				.getCodeSource();
		
		File jarFile;
		String jarFileAbsolutePath = "Unknown";
		String jarFileName = "Unknown";

		ArrayList<String> assemblyInfo = new ArrayList<String>();

		try {
			if (codeSource.getLocation() != null) {
				String path = classObject.getProtectionDomain().getCodeSource().getLocation().getPath();
				String decodedPath = URLDecoder.decode(path, "UTF-8");
				jarFile = new File(decodedPath);
			} else {
				String path = classObject.getResource(
						classObject.getSimpleName() + ".class").getPath();
				String jarFilePath = path.substring(path.indexOf(":") + 1,
						path.indexOf("!"));
				jarFilePath = URLDecoder.decode(jarFilePath, "UTF-8");
				jarFile = new File(jarFilePath);
			}

			jarFileAbsolutePath = jarFile.getParentFile().getAbsolutePath();

			jarFileName = jarFile.toString().substring(
					jarFileAbsolutePath.length() + 1);
		} catch (Exception e) {
			errorLog(
					getClass(),
					"No se ha podido obtener la localización de la aplicación desplegada",
					e);
		} finally {
			assemblyInfo.add(jarFileName);
			assemblyInfo.add(jarFileAbsolutePath);

			return assemblyInfo;
		}
	}
}
