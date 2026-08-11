package managers.RequestConstraints;

import request.beans.InputFieldCoordinatesBean;
import utilities.constants.InputFieldsConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.GSMLocation;
import generatedClasses.GSMLocation.GeoCoordinates;
import generatedClasses.Location;
import generatedClasses.MapDatum;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyNetworkElement;
import generatedClasses.TelephonyPartyInformation;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonyServiceUsage;
import generatedClasses.TelephonyServiceUsage.PartyInformation;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldCoordinatesDAO;

public class RequestConstraints1G02Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1G02(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();

		try 
		{
			//Recogemos la informacion del Input Field CELLID de la base de Datos y la transformamos en un inputFieldBean
			
			InputFieldCoordinatesDAO inputFieldCoordinatesDAO = new InputFieldCoordinatesDAO();
			inputFieldCoordinatesDAO.setINPUT_FIELD_COORD_ID(inputFieldId);
			inputFieldCoordinatesDAO.select(null, 0);
			InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
			inputFieldCoordinatesBean.setAzimuth(inputFieldCoordinatesDAO.getAZIMUTH());
			inputFieldCoordinatesBean.setMapDatum(inputFieldCoordinatesDAO.getMAP_DATUM());
			inputFieldCoordinatesBean.setLongitude(inputFieldCoordinatesDAO.getLONGITUDE());
			inputFieldCoordinatesBean.setLatitude(inputFieldCoordinatesDAO.getLATITUDE());
			
			requestConstraints = generateRequestConstraints1G02(startDate, endDate, inputFieldCoordinatesBean);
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
	public RequestConstraints generateRequestConstraints1G02(String startDate, String endDate, InputFieldCoordinatesBean inputFieldCoordinatesBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyServiceUsage telephonyServiceUsage = new TelephonyServiceUsage();
		PartyInformation partyInformation = new PartyInformation();
		TelephonyPartyInformation telephonyPartyInformation = new TelephonyPartyInformation(); 
		Location location = new Location();
		TelephonyNetworkElement telephonyNetworkElement = new TelephonyNetworkElement();
		GSMLocation gsmLocation = new GSMLocation();
		GeoCoordinates geoCoordinates = new GeoCoordinates();
		try 
		{
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			telephonyServiceUsage.setCommunicationTime(timespan);
			
			
			//Control de los valores que puede tener el MapDatum.
			if(inputFieldCoordinatesBean.getMapDatum() != null && inputFieldCoordinatesBean.getMapDatum().toUpperCase().equals(InputFieldsConstants.RDHI_MAP_DATUM_GLOBAL.toUpperCase())){
				geoCoordinates.setMapDatum(MapDatum.W_GS_84); //Segun la definicion debe tomar siempre este valor
			}else if(inputFieldCoordinatesBean.getMapDatum() != null && inputFieldCoordinatesBean.getMapDatum().toUpperCase().equals(InputFieldsConstants.RDHI_MAP_DATUM_SPAIN.toUpperCase())){
				geoCoordinates.setMapDatum(MapDatum.E_TRS_89);
			}
			
			//Si el azimuth viene nulo o vacio, no lo anaidmos al xml
			if(inputFieldCoordinatesBean.getAzimuth() != null && !"".equals(inputFieldCoordinatesBean.getAzimuth()))
				geoCoordinates.setAzimuth(Integer.parseInt(inputFieldCoordinatesBean.getAzimuth()));
			
			geoCoordinates.setLongitude(inputFieldCoordinatesBean.getLongitude());
			geoCoordinates.setLatitude(inputFieldCoordinatesBean.getLatitude());
			
			gsmLocation.setGeoCoordinates(geoCoordinates);
			location.setGsmLocation(gsmLocation);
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