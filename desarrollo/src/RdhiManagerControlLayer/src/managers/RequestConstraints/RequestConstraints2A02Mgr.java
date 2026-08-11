package managers.RequestConstraints;


import request.beans.InputFieldIpPortBean;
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
import hibernateDaos.InputFieldIpPortDAO;

public class RequestConstraints2A02Mgr extends AbstractMgr {
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints2A02(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		
		try 
		{
			//Recogemos la informacion del Input Field IP+PORT de la base de Datos y la transformamos en un InputFieldIpPortBean
			InputFieldIpPortDAO inputFieldIpPortDAO = new InputFieldIpPortDAO();
			inputFieldIpPortDAO.setINPUT_FIELD_IP_PORT_ID(inputFieldId);
			inputFieldIpPortDAO.select(null, 0);
			InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
			String ip = "";
			if (inputFieldIpPortDAO.getIP_V4_BINARY_ADD() != null && !inputFieldIpPortDAO.getIP_V4_BINARY_ADD().isEmpty())
				ip = inputFieldIpPortDAO.getIP_V4_BINARY_ADD();
			else if (inputFieldIpPortDAO.getIP_V6_BINARY_ADD() != null && !inputFieldIpPortDAO.getIP_V6_BINARY_ADD().isEmpty())
				ip = inputFieldIpPortDAO.getIP_V6_BINARY_ADD();
			else
				ip = inputFieldIpPortDAO.getIP_TEXT_ADD();
			inputFieldIpPortBean.setIp(ip);
			inputFieldIpPortBean.setPort(inputFieldIpPortDAO.getPORT_NUMBER());
			requestConstraints = generateRequestConstraints2A02(startDate, endDate, inputFieldIpPortBean);
			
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
	public RequestConstraints generateRequestConstraints2A02(String startDate, String endDate, InputFieldIpPortBean inputFieldIpPortBean) 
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
			//Recogemos la informacion del Input Field IP+PORT deL InputFieldIpPortBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			naSubscriber.setValidity(timespan);
			
			//Convertir la direccion ip a un objeto de tipo hexBinary
			String ipString = inputFieldIpPortBean.getIp();
			String portString = new Integer(inputFieldIpPortBean.getPort()).toString();
			/*
			if (Pattern.matches(Utiles.RDHI_REGEX_IPv4, ipString))
			{
				byte[] ip = Utiles.mapIpToHexBinary(ipString);
				iPAddress.setIPv4BinaryAddress(ip);
			}
			else if (Pattern.matches(Utiles.RDHI_REGEX_IPv6, ipString))
			{
				byte[] ip = hexBinaryAdapter.unmarshal(ipString.replace(":", ""));
				iPAddress.setIPv6BinaryAddress(ip);
			}
			else if (Pattern.matches(Utiles.RDHI_REGEX_IP_TEXT_ADDR, ipString))
			{
				iPAddress.setIPTextAddress(ipString);
			}
			*/
			
			/* Metemos IP+puerto en un IPTextAddress, ya que no hay manera de asignar IP+puerto en un naSubscriber element */
			String ipAddress_portNumber = ipString.concat(":").concat(portString);
			iPAddress.setIPTextAddress(ipAddress_portNumber);
			
			/*
			 *
			 *setIPAddressSetOrRangeOrMask.getIPAddress().add(iPAddress);
			iPAddressSetOrRangeOrMask.setSet(setIPAddressSetOrRangeOrMask);
			
			JAXBElement<IPAddressSetOrRangeOrMask> iPAddressSetOrRangeOrMaskElement = objectFactory.createNAAssignedAddressAddressSetOrRangeOrMask(iPAddressSetOrRangeOrMask);
			nAAssignedAddress.getAddressSetOrRangeOrMaskAndPortNumberAndAddressType().add(iPAddressSetOrRangeOrMaskElement);
			
			JAXBElement<BigInteger> portNumberElement = objectFactory.createNAAssignedAddressPortNumber(BigInteger.valueOf(inputFieldIpPortBean.getPort()));
			nAAssignedAddress.getAddressSetOrRangeOrMaskAndPortNumberAndAddressType().add(portNumberElement);
			
			naAssignedAddress.getNAAssignedAddress().add(nAAssignedAddress);
			naServiceUsage.setNaAssignedAddress(naAssignedAddress);
			networkAccessRecord.setNaServiceUsage(naServiceUsage); 
			
			 */
			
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
