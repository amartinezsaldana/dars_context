package managers.RequestConstraints;


import utilities.Utiles;
import utilities.constants.InputFieldsConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyDevice;
import generatedClasses.TelephonyRecord;
import generatedClasses.TimeSpan;
import request.beans.InputFieldNumSerieBean;
import hibernateDaos.InputFieldNumSerieDAO;

public class RequestConstraints1K03Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1K03(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field MSISDN de la base de Datos y la transformamos en un InputFieldBean
			InputFieldNumSerieDAO inputFieldsDAO= new InputFieldNumSerieDAO();
			inputFieldsDAO.setINPUT_FIELD_NUM_SERIE_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
			inputFieldNumSerieBean.setTelephonyDeviceID(inputFieldsDAO.getTELEPHONY_DEVICE_ID());
			String deviceType = inputFieldsDAO.getDEVICE_ID_TYPE();
			
			//Los tipos de dispositivo son diferentes en la BBDD que en el XSD.
			if(deviceType.equals(InputFieldsConstants.RDHI_DEVICETYPE_RAW_MAC)){
				deviceType = InputFieldsConstants.RDHI_DEVICETYPE_MAC;
			}else if(deviceType.equals(InputFieldsConstants.RDHI_DEVICETYPE_RAW_IMEI)){
				deviceType = InputFieldsConstants.RDHI_DEVICETYPE_IMEI;
			}else if(deviceType.equals(InputFieldsConstants.RDHI_DEVICETYPE_RAW_UNKNOWN)){
				deviceType = InputFieldsConstants.RDHI_DEVICETYPE_UNKNOWN;
			}
			
			inputFieldNumSerieBean.setDeviceIdType(deviceType);
			requestConstraints = generateRequestConstraints1K03(startDate, endDate, inputFieldNumSerieBean);
			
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
	public RequestConstraints generateRequestConstraints1K03(String startDate, String endDate, InputFieldNumSerieBean inputFieldNumSerieBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyDevice telephonyDevice = new TelephonyDevice();
		telephonyDevice.setDeviceIDType(inputFieldNumSerieBean.getDeviceIdType());
		if(inputFieldNumSerieBean.getDeviceIdType().equals(InputFieldsConstants.RDHI_DEVICETYPE_MAC)){
			telephonyDevice.setTelephonyDeviceID(Utiles.mapStringToTelephonyElementID(inputFieldNumSerieBean.getTelephonyDeviceID()));
		}else{
			telephonyDevice.setTelephonyDeviceID(Utiles.mapStringToTelephonyElementID(inputFieldNumSerieBean.getTelephonyDeviceID()));
		}
		
		
		try 
		{
			//Recogemos la informacion del Input Field MSISDN deL InputFieldBean
		
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			telephonyDevice.setValidity(timespan);
			telephonyRecord.setTelephonyDevice(telephonyDevice);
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
