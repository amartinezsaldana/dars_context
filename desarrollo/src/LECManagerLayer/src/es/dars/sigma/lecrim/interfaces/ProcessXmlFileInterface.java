package es.dars.sigma.lecrim.interfaces;

import java.io.File;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;

public interface ProcessXmlFileInterface {

	public String processFileAfterValidation(File receivedFile) throws RdhiDAOException, HistoricalException, Exception;

}
