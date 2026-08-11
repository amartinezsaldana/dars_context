package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints1A03Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1A03(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field MSISDN de la base de Datos y la transformamos en un inputFieldBean
			
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			
			requestConstraints = generateRequestConstraints1A03(startDate, endDate, inputFieldGenericBean);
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
	public RequestConstraints generateRequestConstraints1A03(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices(); 
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();


		try 
		{
			//Recogemos la informacion del Input Field IMSI del inputFieldBean
			
			String imsiString = inputFieldGenericBean.getFieldValue();
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			
			subscribedTelephonyServices.setIMSI(imsiString);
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
