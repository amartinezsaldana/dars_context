package managers;

import hibernateBeans.InputFieldAddrInfBean;
import hibernateBeans.InputFieldAuthInfBean;
import hibernateBeans.InputFieldCoordinatesBean;
import hibernateBeans.InputFieldIpPortBean;
import hibernateBeans.InputFieldNamesBean;
import hibernateBeans.InputFieldNumSerieBean;
import hibernateBeans.InputFieldPaymentsBean;
import hibernateBeans.InputFieldTelephonyBean;
import hibernateBeans.InputFieldsBean;
import hibernateBeans.ProvincesBean;
import hibernateBeans.TownsBean;
import hibernateDaos.InputFieldAddrInfDAO;
import hibernateDaos.InputFieldAuthInfDAO;
import hibernateDaos.InputFieldCoordinatesDAO;
import hibernateDaos.InputFieldIpPortDAO;
import hibernateDaos.InputFieldNamesDAO;
import hibernateDaos.InputFieldNumSerieDAO;
import hibernateDaos.InputFieldPaymentsDAO;
import hibernateDaos.InputFieldTelephonyDAO;
import hibernateDaos.InputFieldsDAO;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomInputFieldsDAO;
import customDaos.WithControl.CustomTownsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldsMgr extends AbstractMgr {
	
/**
 * Metodo que inserta un inputField de tipo Generico en la tabla INPUT_FIELDS	
 * @param inputFieldTypeId
 * @param inputFieldValue
 * @param fieldTypeDesc
 * @return
 * @throws RdhiManagerException
 */
public int insertInputField(int inputFieldTypeId, String inputFieldValue, String fieldTypeDesc) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el inputField en BD
			InputFieldsDAO inputFieldsDAO = new InputFieldsDAO(0, inputFieldTypeId, inputFieldValue, fieldTypeDesc);
			inputFieldId = inputFieldsDAO.insert(null, 0);	
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldId;
	}
/**
 * Metodo que nos devuelve un objeto InputField a partir de su INPUT_FIELD_ID
 * @param inputFieldId
 * @return
 * @throws RdhiManagerException
 */
public InputFieldsBean obtainInputField(int inputFieldId) throws RdhiManagerException {
	
	InputFieldsBean inputPaymentsBean = null;
	
	try 
	{
	    InputFieldsDAO inputFieldAddrInfDAO = new InputFieldsDAO();
	    inputFieldAddrInfDAO.setINPUT_FIELD_ID(inputFieldId);
	    
	    String queryInputField = inputFieldAddrInfDAO.getSelect();
	    
	    inputPaymentsBean = (InputFieldsBean) inputFieldAddrInfDAO.getBeanObject(queryInputField, 0);
	    
	} 
	catch (RdhiDAOException e) 
	{
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}

	return inputPaymentsBean;
}

/**
 * Método que nos devuelve un Bean del tipo de inputFieldType a partir del inputFieldId 
 * @param inputFieldTypeId
 * @param inputFieldId
 * @return
 */
public Object obtainInputFieldData(int inputFieldTypeId, int inputFieldId)  throws RdhiManagerException{
	
	Object inputBeanObject = null;
	
	try{
		switch(inputFieldTypeId){

		/*INPUT FIELD TELEFONO*/
		case 1:
		case 2:
			InputFieldTelephonyMgr telMgr = new InputFieldTelephonyMgr();
			inputBeanObject = telMgr.obtainInputField(inputFieldId);
			break;
			
		/*INPUT FIELD SIMPLE*/
		case 3:
		case 4:
		case 5:	
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
		case 99:
			InputFieldsMgr inputMgr = new InputFieldsMgr();
			inputBeanObject = inputMgr.obtainInputField(inputFieldId);
			break;
		/*INPUT FIELD PAYMENT*/
		case 21:
		case 22:
			InputFieldPaymentInfMgr payMgr = new InputFieldPaymentInfMgr();
			inputBeanObject =  payMgr.obtainInputField(inputFieldId);
			break;
		/*INPUT FIELD AUTH*/	
		case 6:
		case 7:
		case 8:
		case 9:
			InputFieldAuthInfMgr infMgr = new InputFieldAuthInfMgr();
			inputBeanObject = infMgr.obtainInputField(inputFieldId);
			break;
		
		
		/*INPUT FIELD ADDRESS INFO*/
		case 11:
		case 13:
			
			InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();
			inputBeanObject = inputFieldAddrInfMgr.obtainInputField(inputFieldId);
			
			InputFieldAddrInfBean inputFieldAddrBean=  (InputFieldAddrInfBean) inputBeanObject;
			CustomTownsDAO  custTownDao = new CustomTownsDAO();
			/*Recuperamos el townID para sobreescribir el valor de TOWN_CODE en lugar de usar townCodeXml, para la carga de los combos del frontEnd*/
			int townId = custTownDao.getTownId(inputFieldAddrBean.getTOWN_CODE());
			inputFieldAddrBean.setTOWN_CODE(String.valueOf(townId));
			inputBeanObject = inputFieldAddrBean;
			break;
		
		/*INPUT FIELD NAMES*/
		case 10:
			InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
			inputBeanObject =  inputFieldNamesMgr.obtainInputField(inputFieldId);		
			break;
			
		/*INPUT FIELD COORDINATES*/
		case 15:
			InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
			inputBeanObject = inputFieldCoordinatesMgr.obtainInputField(inputFieldId);
					
			break;
		
		/*INPUT FIELD NUM_SERIE*/
		case 16:
			
			InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
			inputBeanObject = inputFieldNumSerieMgr.obtainInputField(inputFieldId);
					
			break;
			
		/*INPUT FIELD IP_PORT*/
		case 18:
			
			InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
			inputBeanObject = inputFieldIpPortMgr.obtainInputField(inputFieldId);
			
			break;	
		}
		
	}catch(Exception e){
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
	
	return inputBeanObject;
}

public String obtainInputFieldDataToResponse(HttpServletRequest req) throws RdhiManagerException{
	
	int inputFieldTypeId=0;
	int inputFieldId=0;
	String responseMgr= null;
	Object beanObject = null;
	
	try{
		inputFieldTypeId = Utiles.getParameterInt(req, "inputFieldType",0);
		inputFieldId = Utiles.getParameterInt(req, "inputFieldId",0);
		
		beanObject =  obtainInputFieldData(inputFieldTypeId, inputFieldId);
		responseMgr = ObjectSerializer.BeanToJSON(beanObject);
		
	}catch (Exception e) {
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
	return responseMgr;	
}

/**
 * Método para borrar los inputFields de una lista en función del tipo 
 * @param listaIds
 * @param inFieldTypeId
 */
public void deleteInputFieldData(ArrayList<String> listaIds, int inFieldTypeId) throws RdhiManagerException{
	
	try{
		CustomInputFieldsDAO customInFieldDao = new CustomInputFieldsDAO();
		String queryIField="";
		
		switch(inFieldTypeId){
		/*INPUT FIELD TELEFONO*/
		case 1:
		case 2:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldsDAO.TABLA, "INPUT_FIELD_TELEPHONY_ID");
			CustomInputFieldsDAO inputTelephoneDao = new CustomInputFieldsDAO();
			inputTelephoneDao.executeParamQuery(0, queryIField);
			break;
		/*INPUT FIELD SIMPLE*/
		case 3:
		case 4:
		case 5:	
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
		case 99:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldsDAO.TABLA, "INPUT_FIELD_ID");
			CustomInputFieldsDAO inputFDao = new CustomInputFieldsDAO();
			inputFDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD PAYMENT*/
		case 21:
		case 22:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldPaymentsDAO.TABLA, "INPUT_FIELD_PAYMENT_ID");			
			CustomInputFieldsDAO inputFPaymentDao = new CustomInputFieldsDAO();
			inputFPaymentDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD AUTH*/	
		case 6:
		case 7:
		case 8:
		case 9:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldAuthInfDAO.TABLA, "INPUT_FIELD_AUTH_INF_ID");			
			CustomInputFieldsDAO inputFAuthDao = new CustomInputFieldsDAO();
			inputFAuthDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD ADDRESS INFO*/
		case 11:
		case 13:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldAddrInfDAO.TABLA, "INPUT_FIELD_ADD_INF_ID");			
			CustomInputFieldsDAO inputFAddDao = new CustomInputFieldsDAO();
			inputFAddDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD NAMES*/
		case 10:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldNamesDAO.TABLA, "INPUT_FIELD_NAME_ID");			
			CustomInputFieldsDAO inputFNamesDao = new CustomInputFieldsDAO();
			inputFNamesDao.executeParamQuery(0, queryIField);
			break;
			
		/*INPUT FIELD COORDINATES*/
		case 15:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldCoordinatesDAO.TABLA, "INPUT_FIELD_COORD_ID");			
			CustomInputFieldsDAO inputFCoordDao = new CustomInputFieldsDAO();
			inputFCoordDao.executeParamQuery(0, queryIField);
			
			break;
		
		/*INPUT FIELD NUM_SERIE*/
		case 16:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldNumSerieDAO.TABLA, "INPUT_FIELD_NUM_SERIE_ID");			
			CustomInputFieldsDAO inputFNumSerieDao = new CustomInputFieldsDAO();
			inputFNumSerieDao.executeParamQuery(0, queryIField);
				
			break;
			
		/*INPUT FIELD IP_PORT*/
		case 18:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldIpPortDAO.TABLA, "INPUT_FIELD_IP_PORT_ID");			
			CustomInputFieldsDAO inputFIpPortDao = new CustomInputFieldsDAO();
			inputFIpPortDao.executeParamQuery(0, queryIField);
			
			break;			
		}
		
	}catch (Exception e) {
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
}


/**
 * Método para obtener la cadena de los datos aportados formateada por tipo de dato.
 * @param inputFieldTypeId
 * @param inputFieldId
 * @return
 * @throws RdhiManagerException
 */
public String obtainInputDataString(int inputFieldTypeId, int inputFieldId)  throws RdhiManagerException{
	
	String datoAportado = null;

	InputFieldPaymentInfMgr payMgr = new InputFieldPaymentInfMgr();
	try{
		switch(inputFieldTypeId){

		/*INPUT FIELD TELEFONO*/
		case 1:
		case 2:
			InputFieldTelephonyMgr inputTelephonyMgr = new InputFieldTelephonyMgr();
			InputFieldTelephonyBean inputFieldTelephonyBean = inputTelephonyMgr.obtainInputField(inputFieldId);
			datoAportado = inputFieldTelephonyBean.getINPUT_FIELD_NUMBER();
			break;
		/*INPUT FIELD SIMPLE*/
		case 3:
		case 4:
		case 5:	
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
			InputFieldsMgr inputMgr = new InputFieldsMgr();
			InputFieldsBean inFieldBean = inputMgr.obtainInputField(inputFieldId);
			
			datoAportado = inFieldBean.getINPUT_FIELD_VALUE();
			break;
		/*INPUT FIELD PAYMENT*/
		case 21:
			InputFieldPaymentsBean inFieldPayBeanCard  =  payMgr.obtainInputField(inputFieldId);			
			
			datoAportado = "Tarjeta de crédito: " +inFieldPayBeanCard.getINPUT_FIELD_PAYMENT_METHOD_NUM()+" importe: "
			+inFieldPayBeanCard.getINPUT_FIELD_PAYMENT_AMOUNT()+" fecha: "+ 
					Utiles.formatGeneralizedTimeRDHItoString(inFieldPayBeanCard.getINPUT_FIELD_PAYMENT_DATE());
			break;
		case 22:
			InputFieldPaymentsBean inFieldPayBeanAccount  =  payMgr.obtainInputField(inputFieldId);			
			
			datoAportado = "Cuenta bancaria: " +inFieldPayBeanAccount.getINPUT_FIELD_PAYMENT_METHOD_NUM()+" importe: "
			+inFieldPayBeanAccount.getINPUT_FIELD_PAYMENT_AMOUNT()+" fecha: "+ 
					Utiles.formatGeneralizedTimeRDHItoString(inFieldPayBeanAccount.getINPUT_FIELD_PAYMENT_DATE());
			
			break;
		/*INPUT FIELD AUTH*/	
		case 6:
		case 7:
		case 8:
		case 9:
			InputFieldAuthInfMgr infMgr = new InputFieldAuthInfMgr();
			InputFieldAuthInfBean inFieldAuthBean = infMgr.obtainInputField(inputFieldId);
			datoAportado = inFieldAuthBean.getINPUT_FIELD_AUTH_INF_TYPE()+"-"+inFieldAuthBean.getINPUT_FIELD_AUTH_INF_DOCUMENT();
			break;
		
		
		/*INPUT FIELD ADDRESS INFO*/
		case 11:
		case 13:
			InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();
			InputFieldAddrInfBean inputFieldAddrBean = inputFieldAddrInfMgr.obtainInputField(inputFieldId);
			
			TownsMgr townMg = new TownsMgr();
			TownsBean townBean = new TownsBean();
			townBean = townMg.getTownByTownCode(inputFieldAddrBean.getTOWN_CODE());
			
			ProvincesMgr provMgr = new ProvincesMgr();
			ProvincesBean provBean = new ProvincesBean();
			provBean = provMgr.loadProvinceByCode(inputFieldAddrBean.getPROVINCE_CODE());
			
			datoAportado = "Calle: "+ inputFieldAddrBean.getSTREET_NAME() +", Nº:"+inputFieldAddrBean.getBUILDING_NUMBER() +" "
					+ townBean.getTOWN_SHOW() +"," + provBean.getPROVINCE_NAME() +", "+ inputFieldAddrBean.getCOUNTRY_CODE();
			 if(!inputFieldAddrBean.getPOSTAL_CODE().isEmpty()){
				 datoAportado+= "("+inputFieldAddrBean.getPOSTAL_CODE()+")";
			 }
			 
			break;
		
		/*INPUT FIELD NAMES*/
		case 10:
			InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
			InputFieldNamesBean inNamesBean =  inputFieldNamesMgr.obtainInputField(inputFieldId);	
			
			datoAportado = (inNamesBean.getSALUTATION().isEmpty() ? "" : " " + inNamesBean.getSALUTATION()+ "")
					+ inNamesBean.getFIRSTNAME() + " "
					+ (inNamesBean.getMIDDLE_NAMES().isEmpty() ? "" : " " + inNamesBean.getMIDDLE_NAMES() + " ")
					+ (inNamesBean.getSURNAME_PREFIX().isEmpty() ? "" : " " + inNamesBean.getSURNAME_PREFIX() + " ")
					+ inNamesBean.getSURNAME() + " "
					+ (inNamesBean.getSURNAME_SUFIX().isEmpty() ? "" : " " + inNamesBean.getSURNAME_SUFIX() + "")
					+ (inNamesBean.getSECOND_SURNAME_PREFIX().isEmpty() ? "" : " " + inNamesBean.getSECOND_SURNAME_PREFIX() + "")
					+ (inNamesBean.getSECOND_SURNAME().isEmpty() ? "" : " " + inNamesBean.getSECOND_SURNAME() + "")
					+ (inNamesBean.getSECOND_SURNAME_SUFFIX().isEmpty() ? "" : " " + inNamesBean.getSECOND_SURNAME_SUFFIX());
			break;
			
		/*INPUT FIELD COORDINATES*/
		case 15:
			InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
			InputFieldCoordinatesBean inputCoorBean= inputFieldCoordinatesMgr.obtainInputField(inputFieldId);
			
			datoAportado = "Longitud: "+inputCoorBean.getLONGITUDE() +" Latitud: " +inputCoorBean.getLATITUDE()+" MapDatum: "+ inputCoorBean.getMAP_DATUM()
					+ " Azimuth: " + (inputCoorBean.getAZIMUTH().isEmpty() ? "-" : "" + inputCoorBean.getAZIMUTH());
			break;
		
		/*INPUT FIELD NUM_SERIE*/
		case 16:
			
			InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
			InputFieldNumSerieBean inNumSerieBean = new InputFieldNumSerieBean();
			inNumSerieBean = inputFieldNumSerieMgr.obtainInputField(inputFieldId);
					
			datoAportado = inNumSerieBean.getNATIONAL_TELEPHONY_DEVICE();
			/*TODO Se deja el código comentado por si fuese necesaria una distinción en un futuro
			 * a la hora de generar las carátulas PDF*/
//			if(inNumSerieBean.getDEVICE_ID_TYPE().equalsIgnoreCase("MAC")){
//				
//			}else if(inNumSerieBean.getDEVICE_ID_TYPE().equalsIgnoreCase("IMEI")){
//				
//			}else if(inNumSerieBean.getDEVICE_ID_TYPE().equalsIgnoreCase("desconocido")){
//				
//			}
			break;
			
		/*INPUT FIELD IP_PORT*/
		case 18:
			
			InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
			InputFieldIpPortBean inIpPortBean = inputFieldIpPortMgr.obtainInputField(inputFieldId);
			
			if(!inIpPortBean.getIP_V4_BINARY_ADD().isEmpty()){
				datoAportado = "IPv4: "+inIpPortBean.getIP_V4_BINARY_ADD();
			}else if(!inIpPortBean.getIP_V6_BINARY_ADD().isEmpty()){
				datoAportado = "IPv6: "+ inIpPortBean.getIP_V6_BINARY_ADD();
			}else if (!inIpPortBean.getIP_TEXT_ADD().isEmpty()){
				datoAportado = "IP-Text: "+ inIpPortBean.getIP_TEXT_ADD();
			}
			datoAportado = datoAportado + " Puerto: " +inIpPortBean.getPORT_NUMBER();
			break;
		
		case 99:
			datoAportado = "El dato aportado es el fichero adjunto en la petición";
			break;
		}
		
		
	}catch(Exception e){
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
	
	return datoAportado;
}

/**
 * Método para borrar los inputFields de una lista en función del tipo 
 * @param listaIds
 * @param inFieldTypeId
 */
public void deleteInputFieldData(String listaIds, int inFieldTypeId) throws RdhiManagerException{
	
	try{
		CustomInputFieldsDAO customInFieldDao = new CustomInputFieldsDAO();
		String queryIField="";
		
		switch(inFieldTypeId){
		/*INPUT FIELD TELEFONO*/
		case 1:
		case 2:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldTelephonyDAO.TABLA, "INPUT_FIELD_TELEPHONY_ID");
			CustomInputFieldsDAO inputTelefono = new CustomInputFieldsDAO();
			inputTelefono.executeParamQuery(0, queryIField);
			break;
		/*INPUT FIELD SIMPLE*/
		case 3:
		case 4:
		case 5:	
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
		case 99:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldsDAO.TABLA, "INPUT_FIELD_ID");
			CustomInputFieldsDAO inputFDao = new CustomInputFieldsDAO();
			inputFDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD PAYMENT*/
		case 21:
		case 22:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldPaymentsDAO.TABLA, "INPUT_FIELD_PAYMENT_ID");			
			CustomInputFieldsDAO inputFPaymentDao = new CustomInputFieldsDAO();
			inputFPaymentDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD AUTH*/	
		case 6:
		case 7:
		case 8:
		case 9:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldAuthInfDAO.TABLA, "INPUT_FIELD_AUTH_INF_ID");			
			CustomInputFieldsDAO inputFAuthDao = new CustomInputFieldsDAO();
			inputFAuthDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD ADDRESS INFO*/
		case 11:
		case 13:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldAddrInfDAO.TABLA, "INPUT_FIELD_ADD_INF_ID");			
			CustomInputFieldsDAO inputFAddDao = new CustomInputFieldsDAO();
			inputFAddDao.executeParamQuery(0, queryIField);
			
			break;
		/*INPUT FIELD NAMES*/
		case 10:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldNamesDAO.TABLA, "INPUT_FIELD_NAME_ID");			
			CustomInputFieldsDAO inputFNamesDao = new CustomInputFieldsDAO();
			inputFNamesDao.executeParamQuery(0, queryIField);
			break;
			
		/*INPUT FIELD COORDINATES*/
		case 15:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldCoordinatesDAO.TABLA, "INPUT_FIELD_COORD_ID");			
			CustomInputFieldsDAO inputFCoordDao = new CustomInputFieldsDAO();
			inputFCoordDao.executeParamQuery(0, queryIField);
			
			break;
		
		/*INPUT FIELD NUM_SERIE*/
		case 16:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldNumSerieDAO.TABLA, "INPUT_FIELD_NUM_SERIE_ID");			
			CustomInputFieldsDAO inputFNumSerieDao = new CustomInputFieldsDAO();
			inputFNumSerieDao.executeParamQuery(0, queryIField);
				
			break;
			
		/*INPUT FIELD IP_PORT*/
		case 18:
			queryIField = customInFieldDao.getDeleteQueryFromInputFields(listaIds, InputFieldIpPortDAO.TABLA, "INPUT_FIELD_IP_PORT_ID");			
			CustomInputFieldsDAO inputFIpPortDao = new CustomInputFieldsDAO();
			inputFIpPortDao.executeParamQuery(0, queryIField);
			
			break;			
		}
		
	}catch (Exception e) {
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
}

}
