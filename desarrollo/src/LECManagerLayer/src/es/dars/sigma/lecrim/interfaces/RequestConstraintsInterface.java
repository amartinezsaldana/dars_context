package es.dars.sigma.lecrim.interfaces;

import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import generatedClasses.RequestConstraints;

public interface RequestConstraintsInterface {

	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception;
}
