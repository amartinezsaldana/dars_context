package managers.RequestConstraints;

import request.beans.InputFieldAddressBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.AddressInformation;
import generatedClasses.Location;
import generatedClasses.NationalTelephonyLocation;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyLocation;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonyServiceUsage;
import generatedClasses.TelephonyPartyInformation.Locations;
import generatedClasses.TelephonyServiceUsage.PartyInformation;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldAddrInfDAO;

public class RequestConstraints1I09Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1I09(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field Address de la base de Datos y la transformamos en un inputFieldBean
			
			InputFieldAddrInfDAO inputFieldAddrInfDAO = new InputFieldAddrInfDAO();	
			inputFieldAddrInfDAO.setINPUT_FIELD_ADD_INF_ID(inputFieldId);
			inputFieldAddrInfDAO.select(null, 0);
			
			InputFieldAddressBean inputFieldAddressBean = new InputFieldAddressBean();
			
			if(inputFieldAddrInfDAO.getFLAT_NUMBER() != null && !inputFieldAddrInfDAO.getFLAT_NUMBER().isEmpty())
				inputFieldAddressBean.setFlatNumber(inputFieldAddrInfDAO.getFLAT_NUMBER());
			
			if(inputFieldAddrInfDAO.getBUILDING_NAME() != null && !inputFieldAddrInfDAO.getBUILDING_NAME().isEmpty())
				inputFieldAddressBean.setBuildingName(inputFieldAddrInfDAO.getBUILDING_NAME());
			
			if(inputFieldAddrInfDAO.getBUILDING_NUMBER() != null && !inputFieldAddrInfDAO.getBUILDING_NUMBER().isEmpty())
				inputFieldAddressBean.setBuildingNumber(inputFieldAddrInfDAO.getBUILDING_NUMBER());
			
			if(inputFieldAddrInfDAO.getSTREET_NAME() != null && !inputFieldAddrInfDAO.getSTREET_NAME().isEmpty())
				inputFieldAddressBean.setStreetname(inputFieldAddrInfDAO.getSTREET_NAME());
			
			if(inputFieldAddrInfDAO.getPO_BOX() != null && !inputFieldAddrInfDAO.getPO_BOX().isEmpty())
				inputFieldAddressBean.setPoBox(inputFieldAddrInfDAO.getPO_BOX());
			
			if(inputFieldAddrInfDAO.getPOSTAL_CODE() != null && !inputFieldAddrInfDAO.getPOSTAL_CODE().isEmpty())
				inputFieldAddressBean.setPostalCode(inputFieldAddrInfDAO.getPOSTAL_CODE());
			
			if(inputFieldAddrInfDAO.getPROVINCE_CODE() != null && !inputFieldAddrInfDAO.getPROVINCE_CODE().isEmpty())
				inputFieldAddressBean.setProvince(inputFieldAddrInfDAO.getPROVINCE_CODE());
			
			if(inputFieldAddrInfDAO.getTOWN_CODE() != null && !inputFieldAddrInfDAO.getTOWN_CODE().isEmpty())
				inputFieldAddressBean.setCity(inputFieldAddrInfDAO.getTOWN_CODE());
			
			if(inputFieldAddrInfDAO.getCOUNTRY_CODE() != null && !inputFieldAddrInfDAO.getCOUNTRY_CODE().isEmpty())
				inputFieldAddressBean.setCountryCode(inputFieldAddrInfDAO.getCOUNTRY_CODE());

			requestConstraints = generateRequestConstraints1I09(startDate, endDate, inputFieldAddressBean);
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
	public RequestConstraints generateRequestConstraints1I09(String startDate, String endDate, InputFieldAddressBean inputFieldAddressBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyServiceUsage telephonyServiceUsage = new TelephonyServiceUsage();
		TelephonyPartyInformation telephonyPartyInformation = new TelephonyPartyInformation();
		TelephonyLocation telephonyLocation = new TelephonyLocation();
		NationalTelephonyLocation nationalTelephonyLocation = new NationalTelephonyLocation();
		Location location = new Location();		
		Locations locations = new Locations();
		AddressInformation addressInformation = new AddressInformation();


		try 
		{
			//Recogemos la informacion del Input Field Address del inputFieldBean
			
			addressInformation.setFlatNumber(inputFieldAddressBean.getFlatNumber());
			addressInformation.setBuildingName(inputFieldAddressBean.getBuildingName());
			addressInformation.setBuildingNumber(inputFieldAddressBean.getBuildingNumber());
			addressInformation.setStreetName(inputFieldAddressBean.getStreetname());
			addressInformation.setPoBox(inputFieldAddressBean.getPoBox());
			addressInformation.setPostalCode(inputFieldAddressBean.getPostalCode());
			addressInformation.setProvince(inputFieldAddressBean.getProvince());
			addressInformation.setCity(inputFieldAddressBean.getCity());
			addressInformation.setCountry(inputFieldAddressBean.getCountryCode());
			
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			
			addressInformation.setValidity(timespan);
			location.setPostalLocation(addressInformation);
			nationalTelephonyLocation.setNationalLocation(location);
			telephonyLocation.setNationalTelephonyLocation(nationalTelephonyLocation);
			locations.getTelephonyLocation().add(telephonyLocation);
			telephonyPartyInformation.setLocations(locations);
			PartyInformation partyInformation = new PartyInformation();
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
