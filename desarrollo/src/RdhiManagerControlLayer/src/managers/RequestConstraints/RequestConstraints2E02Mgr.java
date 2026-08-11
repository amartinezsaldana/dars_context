package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.AuthenticationInfo;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.NABillingDetails;
import generatedClasses.NationalNABillingDetails;
import generatedClasses.NetworkAccessRecord;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints2E02Mgr extends AbstractMgr {
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints2E02(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field IMEI de la base de Datos y la transformamos en un InputFieldBean
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			requestConstraints = generateRequestConstraints2E02(startDate, endDate, inputFieldGenericBean);
			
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
	public RequestConstraints generateRequestConstraints2E02(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		NetworkAccessRecord networkAccessRecord = new NetworkAccessRecord();
		NABillingDetails naBillingDetails = new NABillingDetails();
		NationalNABillingDetails nationalNABillingDetails = new NationalNABillingDetails();
		
		GenericSubscriberInfo subscriberInformation = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo();
		AuthenticationInfo authenticationInfo = new AuthenticationInfo();

		try 
		{
			//Recogemos la informacion del Input Field IMEI del InputFieldBean
			authenticationInfo.setAuthenticationNumber(inputFieldGenericBean.getFieldValue());
			authenticationInfo.setAuthenticationType("IMEI");
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			naBillingDetails.setValidity(timespan);
			
			individualInfo.setAuthenticationInfo(authenticationInfo);
			subscriberInformation.setIndividualInfo(individualInfo);
			nationalNABillingDetails.setSubscriberIdentification(subscriberInformation);
			naBillingDetails.setNationalNABillingDetails(nationalNABillingDetails);
			networkAccessRecord.setNaBillingDetails(naBillingDetails);
			retainedDataRecord.setNetworkAccess(networkAccessRecord);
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
