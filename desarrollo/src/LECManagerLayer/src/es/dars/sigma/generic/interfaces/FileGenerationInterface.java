package es.dars.sigma.generic.interfaces;

import java.util.ArrayList;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;

public interface FileGenerationInterface {
	
	/**
	 * Funcion encargada de generar los ficheros de las peticiones de Lecrim
	 * 
	 * @param lc003Id
	 * @throws RdhiDAOException
	 * @throws HistoricalException
	 * @throws Exception
	 * @throws Throwable
	 */
	public ArrayList<String> generateRequestFiles(long reqId) throws RdhiDAOException, HistoricalException, Exception;

}
