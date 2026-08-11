package managers.RequestConstraints;

import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyNetworkElement;
import generatedClasses.TelephonyRecord;
import generatedClasses.TimeSpan;

public class RequestConstraints1L04Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1L04(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyNetworkElement telephonyNetworkElement = new TelephonyNetworkElement();
		try 
		{
			//Recogemos la informacion del Input Field IMSI deL InputFieldBean
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			telephonyNetworkElement.setValidity(timespan);
			telephonyRecord.setTelephonyNetworkElement(telephonyNetworkElement);
			retainedDataRecord.setTelephonyRecord(telephonyRecord);
			requestConstraints.setEquals(retainedDataRecord);
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}			
		return requestConstraints;

	}
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion del webService
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1L04() 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		return requestConstraints;

	}

}