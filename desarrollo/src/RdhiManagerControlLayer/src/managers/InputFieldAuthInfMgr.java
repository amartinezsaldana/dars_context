package managers;

import hibernateBeans.InputFieldAuthInfBean;
import hibernateDaos.InputFieldAuthInfDAO;

import javax.servlet.http.HttpServletRequest;

import utilities.Utiles;
import utilities.constants.InputFieldsConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldAuthInfMgr extends AbstractMgr {
	

	/**
	 * A partir de una peticion y del inputFieldTypeId obtenemos el InputFieldBean de tipo Address
	 * @param req
	 * @param inputFieldTypeId
	 * @return InputFieldAddrInfBean
	 * @throws RdhiManagerException
	 */
		public InputFieldAuthInfBean obtainInputFieldAddrInfBean(HttpServletRequest req, int inputFieldTypeId) throws RdhiManagerException
	{
		
		InputFieldAuthInfBean inputFieldAuthInfBean = new InputFieldAuthInfBean();
		try {
			
	
		String document = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId);
		String nationality = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_CountryCode");
		switch(inputFieldTypeId){
			case 6:
				inputFieldAuthInfBean.setINPUT_FIELD_AUTH_INF_TYPE(nationality+InputFieldsConstants.RDHI_TYPEID_DNI);
				break;
			case 7:
				inputFieldAuthInfBean.setINPUT_FIELD_AUTH_INF_TYPE(nationality+InputFieldsConstants.RDHI_TYPEID_CIF);
				break;
			case 8:
				inputFieldAuthInfBean.setINPUT_FIELD_AUTH_INF_TYPE(nationality+InputFieldsConstants.RDHI_TYPEID_PASSPORT);
				break;
			case 9:
				inputFieldAuthInfBean.setINPUT_FIELD_AUTH_INF_TYPE(nationality+InputFieldsConstants.RDHI_TYPEID_NIE);
				break;
		}
		inputFieldAuthInfBean.setINPUT_FIELD_AUTH_INF_DOCUMENT(document);
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		
		return inputFieldAuthInfBean;
	}
		
	/**
	 * Metodo que inserta un inputField de tipo Authentification en la tabla INPUT_FIELD_AUTH_INF	
	 * @param inputFieldTypeId
	 * @param inputFieldValue
	 * @param fieldTypeDesc
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldAuthInf(InputFieldAuthInfBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldAuthInfDAO infDAO = new InputFieldAuthInfDAO();
			infDAO.beanToODB(inputFieldValue);
			inputFieldId = infDAO.insert(null, 0);	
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
	public InputFieldAuthInfBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldAuthInfBean inputFieldTypeBean = null;
		
		try 
		{
		    InputFieldAuthInfDAO inputfieldFieldAuthInfDAO = new InputFieldAuthInfDAO();
		    inputfieldFieldAuthInfDAO.setINPUT_FIELD_AUTH_INF_ID(inputFieldId);
		    
		    String queryInputField = inputfieldFieldAuthInfDAO.getSelect();
		    
		    inputFieldTypeBean = (InputFieldAuthInfBean) inputfieldFieldAuthInfDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldTypeBean;	
	}
}
