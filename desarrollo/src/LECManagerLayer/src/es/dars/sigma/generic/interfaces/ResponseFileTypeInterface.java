package es.dars.sigma.generic.interfaces;

import java.io.File;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import files.PathItem;
import generatedClasses.RetainedDataMessage;

public interface ResponseFileTypeInterface {

	public void processDataFile(String sourceXmlPath, RetainedDataMessage message, PathItem pItems) throws RdhiDAOException, HistoricalException, Exception;
}
