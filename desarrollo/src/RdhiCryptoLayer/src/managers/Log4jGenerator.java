package managers;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jGenerator {

	public String className = "";
	Logger basicLogger = LogManager.getLogger();
	Logger auditLogger = LogManager.getLogger("utilities.Log4jGeneratorAudit");

	public Log4jGenerator() {

	}

	/**
	 * M&eacute;todo que genera una traza de info en el log.
	 * 
	 * @param msg
	 *            Texto a imprimir.
	 */
	public void infoLog(String msg) {
		String cadena = "-" + "\\" + "-" +"\t";
		
		cadena+=">> Message : [";
		// Se introduce un espacio para que sean 5 caracteres (INFO )
		basicLogger.log(Level.INFO," " + className + cadena + msg + "]");
	}

	/**
	 * M&eacute;todo que genera una traza de error en el log.
	 * 
	 * @param msg
	 *            Texto a imprimir.
	 */
	public void infoErrorLog(String msg) {
		String cadena = "-" + "\\" + "-" +"\t"
				+ ">> Message : [";
		basicLogger.log(Level.ERROR, className + cadena + msg + "]");
	}

	/**
	 * M&eacute;todo que genera una traza de error en el log.
	 * 
	 * @param msg
	 *            Texto a imprimir.
	 */
	public void auditLog(String msg) {
		auditLogger.info(className + msg);
	}

}
