package managers.RequestConstraints;

import java.util.regex.Pattern;

import javax.xml.bind.DatatypeConverter;
import javax.xml.bind.annotation.adapters.HexBinaryAdapter;

import request.beans.InputFieldGenericBean;
import utilities.Utiles;
import utilities.constants.RegExpConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.IPAddress;
import generatedClasses.NAServiceSubscription;
import generatedClasses.NASubscriber;
import generatedClasses.NASubscriber.NaSubscriptions;
import generatedClasses.NetworkAccessRecord;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateDaos.InputFieldsDAO;

public class RequestConstraints2A01Mgr extends AbstractMgr {
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints2A01(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field IP de la base de Datos y la transformamos en un InputFieldBean
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO();
			inputFieldsDAO.setINPUT_FIELD_ID(inputFieldId);
			inputFieldsDAO.select(null, 0);
			InputFieldGenericBean inputFieldGenericBean = new InputFieldGenericBean();
			inputFieldGenericBean.setFieldValue(inputFieldsDAO.getINPUT_FIELD_VALUE());
			requestConstraints = generateRequestConstraints2A01(startDate, endDate, inputFieldGenericBean);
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
	public RequestConstraints generateRequestConstraints2A01(String startDate, String endDate, InputFieldGenericBean inputFieldGenericBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		NetworkAccessRecord networkAccessRecord = new NetworkAccessRecord();
		NASubscriber naSubscriber = new NASubscriber();
		NaSubscriptions naSubscriptions = new NaSubscriptions();
		NAServiceSubscription naServiceSubscription = new NAServiceSubscription();
		IPAddress iPAddress = new IPAddress();
		
		try 
		{
			//Recogemos la informacion del Input Field MAC deL InputFieldBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			naSubscriber.setValidity(timespan);
			
			//Convertir la direccion ip a un objeto de tipo hexBinary
			String ipString = inputFieldGenericBean.getFieldValue();
			if (Pattern.matches(RegExpConstants.RDHI_REGEX_IPv4, ipString))
			{
				byte[] ip = Utiles.mapIpToHexBinary(ipString);
				iPAddress.setIPv4BinaryAddress(ip);
			}
			else if (Pattern.matches(RegExpConstants.RDHI_REGEX_IPv6, ipString))
			{
				byte[] ip = DatatypeConverter.parseHexBinary(ipString.replace(":", ""));
				iPAddress.setIPv6BinaryAddress(ip);
			}
			else if (Pattern.matches(RegExpConstants.RDHI_REGEX_IP_TEXT_ADDR, ipString))
			{
				iPAddress.setIPTextAddress(ipString);
			}
			
			naServiceSubscription.setFixIpAddress(iPAddress);
			naSubscriptions.getNAServiceSubscription().add(naServiceSubscription);
			naSubscriber.setNaSubscriptions(naSubscriptions);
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
