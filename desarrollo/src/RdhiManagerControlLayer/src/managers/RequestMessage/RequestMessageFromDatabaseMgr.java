package managers.RequestMessage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.NationalRequestParameters;
import generatedClasses.RequestConstraints;
import generatedClasses.RequestMessage;

public class RequestMessageFromDatabaseMgr extends AbstractMgr {
	
	/**
	 * Metodo que genera el bloque requestMessage del XML a partir de una peticion insertada en base de datos
	 * @param catalogueRequestCode
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @param requestPriority
	 * @param deliveryPointHIB
	 * @param nationalRequestParameters
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestMessage generateRequestMessageFromDataBase(String catalogueRequestCode, String startDate, String endDate, int inputFieldId, String requestPriority, 
			String deliveryPointHIB, NationalRequestParameters nationalRequestParameters) throws RdhiManagerException {
		
		
		RequestMessage requestMessage = new RequestMessage();
		RequestConstraints requestParameters = new RequestConstraints();
		Class<?> c;
		
		try
		{
			
			//BLOQUE REQUEST_MESSAGE
			byte[] requestPriorityXML = Utiles.mapStringtoHexBinary(requestPriority);
			requestMessage.setRequestPriority(requestPriorityXML);
			
			if(deliveryPointHIB != null && !deliveryPointHIB.isEmpty())
				requestMessage.setDeliveryPointHIB(deliveryPointHIB);
			
			requestMessage.setNationalRequestParameters(nationalRequestParameters);
			
			//BLOQUE REQUEST CONSTRAINTS
			//Para cada peticion llamamos al manager correspondiente que genere las RequestConstraints que correspondan
			
			String managerToUse = Constants.PACKAGE_REQUEST_CONSTRAINTS+"RequestConstraints"+catalogueRequestCode+"Mgr";
			String methodToUse = "generateRequestConstraints"+catalogueRequestCode;
			
			c = Class.forName(managerToUse);
			Constructor<?> cons = c.getConstructor();
			Object object = cons.newInstance();
			Method method = object.getClass().getMethod(methodToUse, String.class, String.class, int.class);
			
			 Object value = method.invoke(object, startDate, endDate, inputFieldId);
			 
			requestParameters = (RequestConstraints) value;
			
			requestMessage.setRequestParameters(requestParameters);
		
		}
		catch (ClassNotFoundException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException("La petici&oacute;n "+catalogueRequestCode+" no est&aacute; implementada en el m&oacute;dulo de env&iacute;o" , e);
		} 
		catch (IllegalArgumentException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (IllegalAccessException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (InvocationTargetException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (SecurityException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (NoSuchMethodException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (InstantiationException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return requestMessage;
	}

}
