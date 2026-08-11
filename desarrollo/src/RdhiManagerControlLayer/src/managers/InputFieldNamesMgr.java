package managers;

import hibernateBeans.InputFieldNamesBean;
import hibernateDaos.InputFieldNamesDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldNamesMgr extends AbstractMgr{
	
	
	/**
	 * Metodo que obtiene el InputFieldNamesBean a partir de una request que contenga datos de dicho tipo
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldNamesBean obtainInputFieldNamesBean(HttpServletRequest req) throws RdhiManagerException
	{
		
		InputFieldNamesBean inputFieldNamesBean = new InputFieldNamesBean();
					
		String salutation = Utiles.getParameter(req, "inputFieldType_10_Salutation");
		String name = Utiles.getParameter(req, "inputFieldType_10_Name");
		String middleNames = Utiles.getParameter(req, "inputFieldType_10_MiddleNames");
		String surname = Utiles.getParameter(req, "inputFieldType_10_Surname");
		String surnamePrefix = Utiles.getParameter(req, "inputFieldType_10_SurnamePrefix");
		String surnameSuffix = Utiles.getParameter(req, "inputFieldType_10_SurnameSuffix");
		String surnameSecond = Utiles.getParameter(req, "inputFieldType_10_2ndSurname");
		String surnamePrefix_second = Utiles.getParameter(req, "inputFieldType_10_2ndSurnamePrefix");
		String surnameSuffix_second = Utiles.getParameter(req, "inputFieldType_10_2ndSurnameSuffix");

		inputFieldNamesBean.setINPUT_FIELD_NAME_ID(0);
		inputFieldNamesBean.setINPUT_FIELD_TYPE_ID(10); //El unico Input Field Type de Nombre es el numero 10
		inputFieldNamesBean.setSALUTATION(salutation);
		inputFieldNamesBean.setFIRSTNAME(name);
		inputFieldNamesBean.setMIDDLE_NAMES(middleNames);
		inputFieldNamesBean.setSURNAME(surname);
		inputFieldNamesBean.setSURNAME_PREFIX(surnamePrefix);
		inputFieldNamesBean.setSURNAME_SUFIX(surnameSuffix);
		inputFieldNamesBean.setSECOND_SURNAME(surnameSecond);
		inputFieldNamesBean.setSECOND_SURNAME_PREFIX(surnamePrefix_second);
		inputFieldNamesBean.setSECOND_SURNAME_SUFFIX(surnameSuffix_second);

		return inputFieldNamesBean;
	}
	
	/**
	 * Metodo que obtiene el InputFieldNamesBean a partir del objeto json que contiene los datos del grid.
	 * @param rowDataFromGrid
	 * @return InputFieldNamesBean
	 * @throws RdhiManagerException
	 */
	public InputFieldNamesBean obtainInputFieldNamesBean(JSONObject rowDataFromGrid) throws RdhiManagerException
	{
		
		InputFieldNamesBean inputFieldNamesBean = new InputFieldNamesBean();
					
		String salutation = rowDataFromGrid.getString("salutationCode");
		String name = rowDataFromGrid.getString("personName");
		String middleNames = rowDataFromGrid.getString("midName");
		String surname = rowDataFromGrid.getString("surname1");
		String surnamePrefix = rowDataFromGrid.getString("surname1Prefix");
		String surnameSuffix = rowDataFromGrid.getString("surname1Suffix");
		String surnameSecond = rowDataFromGrid.getString("surname2");
		String surnamePrefix_second = rowDataFromGrid.getString("surname2Prefix");
		String surnameSuffix_second = rowDataFromGrid.getString("surname2Suffix");

		inputFieldNamesBean.setINPUT_FIELD_NAME_ID(0);
		inputFieldNamesBean.setINPUT_FIELD_TYPE_ID(10); //El unico Input Field Type de Nombre es el numero 10
		inputFieldNamesBean.setSALUTATION(salutation);
		inputFieldNamesBean.setFIRSTNAME(name);
		inputFieldNamesBean.setMIDDLE_NAMES(middleNames);
		inputFieldNamesBean.setSURNAME(surname);
		inputFieldNamesBean.setSURNAME_PREFIX(surnamePrefix);
		inputFieldNamesBean.setSURNAME_SUFIX(surnameSuffix);
		inputFieldNamesBean.setSECOND_SURNAME(surnameSecond);
		inputFieldNamesBean.setSECOND_SURNAME_PREFIX(surnamePrefix_second);
		inputFieldNamesBean.setSECOND_SURNAME_SUFFIX(surnameSuffix_second);

		return inputFieldNamesBean;
	}
		
	
	/**
	 * Metodo que inserta un inputField de tipo Name en la tabla INPUT_FIELD_NAMES
	 * @param inputFieldValue
	 * @return inputFieldId
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldNames(InputFieldNamesBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldNamesDAO inputFieldNamesDAO = new InputFieldNamesDAO();		
			inputFieldNamesDAO.beanToODB(inputFieldValue);
			inputFieldId = inputFieldNamesDAO.insert(null, 0);	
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
	public InputFieldNamesBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldNamesBean inputfieldNamesBean = null;
		
		try 
		{
		    InputFieldNamesDAO inputFieldNamesDAO = new InputFieldNamesDAO();
		    inputFieldNamesDAO.setINPUT_FIELD_NAME_ID(inputFieldId);
		    
		    String queryInputField = inputFieldNamesDAO.getSelect();
		    
		    inputfieldNamesBean = (InputFieldNamesBean) inputFieldNamesDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputfieldNamesBean;
	}
}
