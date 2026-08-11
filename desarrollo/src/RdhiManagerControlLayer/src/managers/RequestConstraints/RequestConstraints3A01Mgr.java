package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.ContactDetails;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.MessageRecord;
import generatedClasses.MsgSubscriber;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints3A01Mgr extends AbstractMgr {
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints3A01(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field EMAIL de la base de Datos y la transformamos en un InputFieldBean
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			requestConstraints = generateRequestConstraints3A01(startDate, endDate, inputFieldGenericBean);
			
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
	public RequestConstraints generateRequestConstraints3A01(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		MessageRecord messageRecord = new MessageRecord();
		MsgSubscriber msgSubscriber = new MsgSubscriber(); 
		GenericSubscriberInfo genericSubscriberInfo = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo(); 
		ContactDetails contactDetails = new ContactDetails();
		
		try 
		{
			//Recogemos la informacion del Input Field EMAIL deL InputFieldBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			msgSubscriber.setValidity(timespan);
			
			contactDetails.setEmailAddress(inputFieldGenericBean.getFieldValue());
			individualInfo.setContactAddress(contactDetails);
			genericSubscriberInfo.setIndividualInfo(individualInfo);
			msgSubscriber.setSubscriber(genericSubscriberInfo);
			messageRecord.setMsgSubscriber(msgSubscriber);
			retainedDataRecord.setMessageRecord(messageRecord);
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
