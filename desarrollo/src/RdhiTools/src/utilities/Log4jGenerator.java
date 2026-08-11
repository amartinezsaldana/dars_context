package utilities;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import utilities.constants.Constants;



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
		String cadena = Constants.RDHI_LOG_USERNAME + "\\" + StringUtils.rightPad(getHostname(), 10, " ") +"\t";
		
		cadena+=">> Message : [";
		// Se introduce un espacio para que sean 5 caracteres (INFO )
		basicLogger.info(" " + className + cadena + msg + "]");
	}
	
	public void debugLog(String msg) {
		String cadena = Constants.RDHI_LOG_USERNAME + "\\" + StringUtils.rightPad(getHostname(), 10, " ") +"\t";
		
		cadena+=">> Message : [";
		// Se introduce un espacio para que sean 5 caracteres (INFO )
		basicLogger.debug(" " + className + cadena + msg + "]");
	}
	
	public boolean isDebugLevel(){
		return basicLogger.isDebugEnabled();
	}

	/**
	 * M&eacute;todo que genera una traza de error en el log.
	 * 
	 * @param msg
	 *            Texto a imprimir.
	 */
	public void infoErrorLog(String msg) {
		String cadena = Constants.RDHI_LOG_USERNAME + "\\" + StringUtils.rightPad(getHostname(), 10, " ") +"\t"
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
			infoErrorLog("No se ha podido obtener el Hostname");
		}
		return hostname;
	}
}
