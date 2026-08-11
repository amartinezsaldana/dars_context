package es.dars.sigma.generic.interfaces;

import java.io.File;
import java.util.ArrayList;

import hibernateLecBeans.Fc003DestinatariosBean;

public interface ControlFileInterface {
	

	/**
	 * Funcion encargada de enviar los ficheros de las peticiones a sus destinatarios
	 * 
	 * @param oficioId
	 * @throws Exception
	 */
	public void sendRequestFile(File reqFile, ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray) throws Exception;
	
	
	/**
	 * Funcion encargada de firmar los ficheros
	 * 
	 * @param fileName
	 * @param filePath
	 * @throws Exception
	 */
	public void signRequestFile(String fileName, String filePath) throws Exception;
	
	
	/**
	 * Funcion encargada de generar los ficheros
	 * 
	 * @throws Exception
	 */
	public String fileGeneration(int hi1ReqPkId, long cspInfoValue, int infoPathId, long fc002Id, long fc001Id) throws Exception;

}
