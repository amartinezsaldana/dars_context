package es.dars.sigma.generic.interfaces;

import java.io.File;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;

public interface ReceptionInterface {
	
	/**
	 * Función encargada de procesar un fichero recibido y realizar las operaciones necesarias para completar el flujo esperado.
	 * @param receivedFile
	 * @throws RdhiDAOException
	 * @throws Exception
	 * @throws Throwable
	 */
	public void processReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception;
	
	/**
	 * Función encargada de validar un fichero recibido. 
	 * @param receivedFile
	 * @return Validación true o false
	 * @throws RdhiDAOException
	 * @throws Exception
	 * @throws Throwable
	 */
	public boolean validateReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception;
}
