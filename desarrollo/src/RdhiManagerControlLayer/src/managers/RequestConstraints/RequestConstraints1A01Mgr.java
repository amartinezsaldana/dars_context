package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.SubscribedTelephonyServices.RegisteredNumbers;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldTelephonyDAO;

public class RequestConstraints1A01Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1A01(String startDate, String endDate, int inputFieldId) 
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
			
			requestConstraints = generateRequestConstraints1A01(startDate, endDate, inputFieldGenericBean);
			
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
	public RequestConstraints generateRequestConstraints1A01(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices(); 
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();
		RegisteredNumbers registeredNumbers = new RegisteredNumbers();
		
		
		try 
		{
			//Recogemos la informacion del Input Field MSISDN deL InputFieldBean
			
			registeredNumbers.getPartyNumber().add(inputFieldGenericBean.getFieldValue());
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			
			subscribedTelephonyServices.setRegisteredNumbers(registeredNumbers);
			subscribedTelephonyServices.setTimeSpan(timespan);
			
			telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices.getSubscribedTelephonyServices().add(subscribedTelephonyServices);
			
			telephonySubscriber.setSubscribedTelephonyServices(telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices);
			
			telephonyRecord.setTelephonySubscriber(telephonySubscriber);
			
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
