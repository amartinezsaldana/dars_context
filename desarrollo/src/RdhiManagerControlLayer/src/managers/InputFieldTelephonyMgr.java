package managers;

import javax.servlet.http.HttpServletRequest;

import hibernateBeans.InputFieldTelephonyBean;
import hibernateDaos.InputFieldTelephonyDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldTelephonyMgr extends AbstractMgr {
	/**
	 * Metodo que inserta un inputField de tipo Telefono fijo o Telefono Movil en la tabla INPUT_FIELD_TELEPHONY 	
	 * @param inputFieldTypeId
	 * @param inputFieldValue
	 * @param fieldTypeDesc
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputField(int inputFieldTypeId , int countryId , String inputFieldNumber) throws RdhiManagerException {
			
			int inputFieldId = 0;
		
			try 
			{  	
				//Insertamos el inputField en BD
				InputFieldTelephonyDAO inputField = new InputFieldTelephonyDAO(0, inputFieldTypeId, countryId, inputFieldNumber);
				inputFieldId = inputField.insert(null, 0);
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
	 * Metodo que nos devuelve un objeto InputFieldTelephonyBean a partir de su INPUT_FIELD_TELEPHONY_ID
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldTelephonyBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldTelephonyBean inputPaymentsBean = null;
		
		try 
		{
		    InputFieldTelephonyDAO inputFieldAddrInfDAO = new InputFieldTelephonyDAO();
		    inputFieldAddrInfDAO.setINPUT_FIELD_TELEPHONY_ID(inputFieldId);
		    
		    String queryInputField = inputFieldAddrInfDAO.getSelect();
		    
		    inputPaymentsBean = (InputFieldTelephonyBean) inputFieldAddrInfDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputPaymentsBean;
	}
	/**
	 * Metodo que nos construye un objeto InputFieldTelephonyBean a partir de los valores que tenemos en el formulario
	 */
	public InputFieldTelephonyBean obtainInputFieldTelephonyBean(HttpServletRequest req, int inputFieldTypeId) throws RdhiManagerException
	{
		InputFieldTelephonyBean inputFieldTelephonyBean = new InputFieldTelephonyBean();
		try {
			
			
			String inputFieldNumber = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId);
			int countryId = Utiles.getParameterInt(req, "inputFieldType_"+inputFieldTypeId+"_PhoneCode");
			inputFieldTelephonyBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
			inputFieldTelephonyBean.setCOUNTRY_ID(countryId);
			
			//Anadimos el prefijo al numero de telefono que insertaremos.
			//Omitimos el caso del pais NO IDENTIFICADO para ahorrarnos consultas a BBDD
			String phoneCode = "";
			if(countryId != 999) {
				CountriesMgr countriesMgr = new CountriesMgr();
				phoneCode = countriesMgr.getPhoneCode(countryId);
			}
			inputFieldTelephonyBean.setINPUT_FIELD_NUMBER(phoneCode + inputFieldNumber);

		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return inputFieldTelephonyBean;
	}
}
