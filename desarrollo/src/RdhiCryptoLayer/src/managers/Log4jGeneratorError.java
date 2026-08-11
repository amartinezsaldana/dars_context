package managers;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cryptoutilities.Utiles;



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
		
		String stackTrace = e.getStackTrace()[0] + System.getProperty("line.separator");
		for (int i = 1; i < 5 && i < e.getStackTrace().length; i++) {
			stackTrace += "\t\t\t\t   " + e.getStackTrace()[i] + System.getProperty("line.separator");
		}
		
		String inicioCadena = (msg == null)?"": msg.replace("-", "");

		String cadena = inicioCadena + "- <" + e.getClass() + ">"+System.getProperty("line.separator")
				+ ">> [Message] : " + e.getMessage() + System.getProperty("line.separator") 
				+ ">> [Source]  : "	+ classObject.getName() + "."+System.getProperty("line.separator") 
				+ ">> [Stack trace] : "	+ stackTrace + System.getProperty("line.separator") + "Context info"+System.getProperty("line.separator")+"============"+System.getProperty("line.separator")
				+ ">> [Environment.Machine]         : " + "-" + "."+System.getProperty("line.separator")
				+ ">> [CurrentDomain.FriendlyName]  : Unknown"+System.getProperty("line.separator")
				+ ">> [Executing.Assembly.FullName] : " + "-"+ System.getProperty("line.separator") 
				+ ">> [Executing.Assembly.Location] : Unknown"+System.getProperty("line.separator") + System.getProperty("line.separator") + "---------- EOE ----------"+System.getProperty("line.separator");

		basicLogger.log(Level.ERROR, classObject.getName() + ": " + cadena);
	}
}
