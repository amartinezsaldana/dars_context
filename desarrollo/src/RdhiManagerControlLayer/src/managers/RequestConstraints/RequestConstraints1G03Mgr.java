package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.Location;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyNetworkElement;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonyServiceUsage;
import generatedClasses.TimeSpan;
import generatedClasses.TelephonyServiceUsage.PartyInformation;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints1G03Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1G03(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();

		try 
		{
			//Recogemos la informacion del Input Field CELLID de la base de Datos y la transformamos en un inputFieldBean
			
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			
			requestConstraints = generateRequestConstraints1G03(startDate, endDate, inputFieldGenericBean);
		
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
	public RequestConstraints generateRequestConstraints1G03(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyServiceUsage telephonyServiceUsage = new TelephonyServiceUsage();
		PartyInformation partyInformation = new PartyInformation();
		TelephonyPartyInformation telephonyPartyInformation = new TelephonyPartyInformation(); 
		TelephonyNetworkElement telephonyNetworkElement = new TelephonyNetworkElement();
		Location location = new Location();

		try 
		{
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			telephonyServiceUsage.setCommunicationTime(timespan);
			
			//Convertimos el CELLID en formato HexBinary
			String cellIdString = inputFieldGenericBean.getFieldValue();
			location.setGlobalCellID(cellIdString);
			telephonyNetworkElement.setCellInformation(location);
			telephonyPartyInformation.setDetailedLocation(telephonyNetworkElement);
			partyInformation.getTelephonyPartyInformation().add(telephonyPartyInformation);
			telephonyServiceUsage.setPartyInformation(partyInformation);
			telephonyRecord.setTelephonyServiceUsage(telephonyServiceUsage);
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

