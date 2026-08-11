package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyNetworkElement;
import generatedClasses.TelephonyRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldTelephonyDAO;

public class RequestConstraints1L01Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1L01(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field MSISDN de la base de Datos y la transformamos en un InputFieldBean
			
			InputFieldTelephonyDAO inputFieldsDAO = new InputFieldTelephonyDAO();
			inputFieldsDAO.setINPUT_FIELD_TELEPHONY_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_NUMBER());
			
			requestConstraints = generateRequestConstraints1L01(startDate, endDate, inputFieldGenericBean);
			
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
	 * @param startDate
	 * @param endDate
	 * @param inputFieldGenericBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1L01(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyNetworkElement telephonyNetworkElement = new TelephonyNetworkElement();
		try 
		{
			//Recogemos la informacion del Input Field MSISDN deL InputFieldBean
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			telephonyNetworkElement.setValidity(timespan);
			telephonyNetworkElement.setTelephonyNetworkID(Utiles.mapStringToTelephonyElementID(inputFieldGenericBean.getFieldValue()));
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
}
