package managers.RequestConstraints;

import request.beans.InputFieldNameBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.PersonName;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldNamesDAO;

public class RequestConstraints1B13Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1B13(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field Name de la base de Datos y la transformamos en un inputFieldBean
			
			InputFieldNamesDAO inputFieldNamesDAO = new InputFieldNamesDAO();
			inputFieldNamesDAO.setINPUT_FIELD_NAME_ID(inputFieldId);
			inputFieldNamesDAO.select(null, 0);
			
			InputFieldNameBean inputFieldNameBean = new InputFieldNameBean();
				
			if(inputFieldNamesDAO.getSALUTATION() != null && !inputFieldNamesDAO.getSALUTATION().isEmpty())
				inputFieldNameBean.setSalutation(inputFieldNamesDAO.getSALUTATION());
			
			if(inputFieldNamesDAO.getSURNAME() != null && !inputFieldNamesDAO.getSURNAME().isEmpty())
				inputFieldNameBean.setSurname(inputFieldNamesDAO.getSURNAME());
			
			if(inputFieldNamesDAO.getSURNAME_PREFIX() != null && !inputFieldNamesDAO.getSURNAME_PREFIX().isEmpty())
				inputFieldNameBean.setSurnamePrefix(inputFieldNamesDAO.getSURNAME_PREFIX());
			
			if(inputFieldNamesDAO.getSURNAME_SUFIX() != null && !inputFieldNamesDAO.getSURNAME_SUFIX().isEmpty())
				inputFieldNameBean.setSurnameSuffix(inputFieldNamesDAO.getSURNAME_SUFIX());
			
			if(inputFieldNamesDAO.getMIDDLE_NAMES() != null && !inputFieldNamesDAO.getMIDDLE_NAMES().isEmpty())
				inputFieldNameBean.setMiddleName(inputFieldNamesDAO.getMIDDLE_NAMES());
			
			if(inputFieldNamesDAO.getFIRSTNAME() != null && !inputFieldNamesDAO.getFIRSTNAME().isEmpty())
				inputFieldNameBean.setName(inputFieldNamesDAO.getFIRSTNAME());
			
			if(inputFieldNamesDAO.getSECOND_SURNAME() != null && !inputFieldNamesDAO.getSECOND_SURNAME().isEmpty())
				inputFieldNameBean.setSecondSurname(inputFieldNamesDAO.getSECOND_SURNAME());
			
			if(inputFieldNamesDAO.getSECOND_SURNAME_PREFIX() != null && !inputFieldNamesDAO.getSECOND_SURNAME_PREFIX().isEmpty())
				inputFieldNameBean.setSecondSurnamePrefix(inputFieldNamesDAO.getSECOND_SURNAME_PREFIX());
			
			if(inputFieldNamesDAO.getSECOND_SURNAME_SUFFIX() != null && !inputFieldNamesDAO.getSECOND_SURNAME_SUFFIX().isEmpty())
				inputFieldNameBean.setSecondSurnameSuffix(inputFieldNamesDAO.getSECOND_SURNAME_SUFFIX());
			
			
			requestConstraints = generateRequestConstraints1B13(startDate, endDate, inputFieldNameBean);
		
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
	public RequestConstraints generateRequestConstraints1B13(String startDate, String endDate, InputFieldNameBean inputFieldNameBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices(); 
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();
		PersonName personName = new PersonName();
		GenericSubscriberInfo genericSubscriberInfo = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo();


		try 
		{
			//Recogemos la informacion del Nombre del inputfieldBean
			
			personName.setSalutation(inputFieldNameBean.getSalutation());
			personName.setSurname(inputFieldNameBean.getSurname());
			personName.setSurnamePrefix(inputFieldNameBean.getSurnamePrefix());
			personName.setSurnameSuffix(inputFieldNameBean.getSurnameSuffix());
			personName.setMiddleNames(inputFieldNameBean.getMiddleName());
			personName.setFirstname(inputFieldNameBean.getName());
			personName.setSecondsurname(inputFieldNameBean.getSecondSurname());
			personName.setSecondsurnamePrefix(inputFieldNameBean.getSecondSurnamePrefix());
			personName.setSecondsurnameSuffix(inputFieldNameBean.getSecondSurnameSuffix());
			
			individualInfo.setName(personName);
			
			genericSubscriberInfo.setIndividualInfo(individualInfo);
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			
			subscribedTelephonyServices.setTimeSpan(timespan);
			
			telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices.getSubscribedTelephonyServices().add(subscribedTelephonyServices);
			
			telephonySubscriber.setSubscribedTelephonyServices(telephonySubscriber_SubscribedTelephonyServicessubscribedTelephonyServices);
			telephonySubscriber.setGenericSubscriberInfo(genericSubscriberInfo);
			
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
