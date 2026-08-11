package managers.RequestConstraints;

import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;

public class RequestConstraints9Z01Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints9Z01(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();		
		return requestConstraints;

	}
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion del webService
	 * @param startDate
	 * @param endDate
	 * @param inputFieldGenericBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints9Z01() 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();	
		return requestConstraints;

	}

}
