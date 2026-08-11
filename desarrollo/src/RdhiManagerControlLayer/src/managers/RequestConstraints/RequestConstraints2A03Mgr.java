package managers.RequestConstraints;

import request.beans.InputFieldGenericBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.NASubscriber;
import generatedClasses.NASubscriber.AllocatedDeviceIDs;
import generatedClasses.NetworkAccessRecord;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints2A03Mgr extends AbstractMgr {
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints2A03(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field IP+PORT de la base de Datos y la transformamos en un InputFieldIpPortBean
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			requestConstraints = generateRequestConstraints2A03(startDate, endDate, inputFieldGenericBean);
			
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
	public RequestConstraints generateRequestConstraints2A03(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		NetworkAccessRecord networkAccessRecord = new NetworkAccessRecord();
		NASubscriber naSubscriber = new NASubscriber();
		AllocatedDeviceIDs allocatedDeviceId = new AllocatedDeviceIDs();
		
		try 
		{
			//Recogemos la informacion del Input Field MAC deL InputFieldBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			naSubscriber.setValidity(timespan);
			
			allocatedDeviceId.getNADeviceId().add(inputFieldGenericBean.getFieldValue());
			naSubscriber.setAllocatedDeviceIDs(allocatedDeviceId);
			networkAccessRecord.setNaSubscriber(naSubscriber);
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
