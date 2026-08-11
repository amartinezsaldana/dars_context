package managers.RequestConstraints;

import request.beans.InputFieldAuthenticationInfoBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.AuthenticationInfo;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.NationalTelephonyBillingDetails;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyBillingDetails;
import generatedClasses.TelephonyRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldAuthInfDAO;

public class RequestConstraints1B05Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1B05(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field PASAPORTE de la base de Datos y la transformamos en un inputFieldBean
			InputFieldAuthInfDAO inputFieldsDAO = new InputFieldAuthInfDAO();
			inputFieldsDAO.setINPUT_FIELD_AUTH_INF_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean = new InputFieldAuthenticationInfoBean();
			inputFieldAuthenticationInfoBean.setDocumentNumber(inputFieldsDAO.getINPUT_FIELD_AUTH_INF_DOCUMENT());
			inputFieldAuthenticationInfoBean.setNationality(inputFieldsDAO.getINPUT_FIELD_AUTH_INF_TYPE());
			
			requestConstraints = generateRequestConstraints1B05(startDate, endDate, inputFieldAuthenticationInfoBean);
		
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
	 * @param inputFieldAuthenticationInfoBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1B05(String startDate, String endDate, InputFieldAuthenticationInfoBean inputFieldAuthenticationInfoBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		AuthenticationInfo authenticationInfo = new AuthenticationInfo();
		GenericSubscriberInfo genericSubscriberInfo = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo();
		NationalTelephonyBillingDetails nationalTelephonyBillingDetails = new NationalTelephonyBillingDetails();
		TelephonyBillingDetails telephonyBillingDetails = new TelephonyBillingDetails();


		try 
		{
			//Recogemos la informacion del PASAPORTE del inputfieldBean
			

			authenticationInfo.setAuthenticationType(inputFieldAuthenticationInfoBean.getNationality());
			authenticationInfo.setAuthenticationNumber(inputFieldAuthenticationInfoBean.getDocumentNumber());
			
			individualInfo.setAuthenticationInfo(authenticationInfo);
			
			genericSubscriberInfo.setIndividualInfo(individualInfo);
			nationalTelephonyBillingDetails.setUserIdentification(genericSubscriberInfo);
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			
			telephonyBillingDetails.setValidity(timespan);	
			
			telephonyBillingDetails.setNationalTelephonyBillingDetails(nationalTelephonyBillingDetails);
			
			telephonyRecord.setTelephonyBillingDetails(telephonyBillingDetails);
			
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
