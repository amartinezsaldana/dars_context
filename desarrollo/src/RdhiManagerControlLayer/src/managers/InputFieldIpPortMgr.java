package managers;

import hibernateBeans.InputFieldIpPortBean;
import hibernateDaos.InputFieldIpPortDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.ValidatorsFunctions;
import utilities.constants.InputFieldsConstants;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldIpPortMgr extends AbstractMgr{
	
	/**
	 * A partir de una peticion obtenemos el InputFieldBean de tipo Ip+Puerto
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldIpPortBean obtainInputFieldIpPortBean(HttpServletRequest req) throws RdhiManagerException
	{
		
		InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
		
		try {

		String ip = Utiles.getParameter(req, "inputFieldType_18_IP");
		int puerto = Utiles.getParameterInt(req, "inputFieldType_18_Port",0);
		
		inputFieldIpPortBean.setINPUT_FIELD_IP_PORT_ID(0);
		inputFieldIpPortBean.setINPUT_FIELD_TYPE_ID(18); //El unico Input Field Type de Ip + Puerto es el 18
		int ipType = ValidatorsFunctions.getIpType(ip);
		
		if(ipType == InputFieldsConstants.RDHI_IPV4_TYPE)  //Validamos si la ip es de tipo v4 o v6 o de tipo texto para insertarla en la columna correspondiente
			inputFieldIpPortBean.setIP_V4_BINARY_ADD(ip);
		else if(ipType == InputFieldsConstants.RDHI_IPV6_TYPE)
			inputFieldIpPortBean.setIP_V6_BINARY_ADD(ip);
		else if(ipType == InputFieldsConstants.RDHI_IP_TEXT_ADDR_TYPE)
			inputFieldIpPortBean.setIP_TEXT_ADD(ip);
		else
		{
			Utiles.log.infoErrorLog("No se ha podido mapear la ip "+ip);
			throw new RdhiManagerException("No se ha podido mapear la ip", new Exception());
		}
	
		inputFieldIpPortBean.setPORT_NUMBER(puerto);
		
		
		} catch(ParamRequestException e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldIpPortBean;
	}
	
	/**
	 * A partir de los datos del Grid, montamos el input field a insertar en la BBDD
	 * @param rowDataFromGrid
	 * @return InputFieldIpPortBean
	 * @throws RdhiManagerException
	 */
	public InputFieldIpPortBean obtainInputFieldIpPortBean(JSONObject rowDataFromGrid) throws RdhiManagerException
	{
		
		InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
		
		try {

		String ip = rowDataFromGrid.getString("IP_18");
		int puerto = rowDataFromGrid.getInt("portNumber");
		
		inputFieldIpPortBean.setINPUT_FIELD_IP_PORT_ID(0);
		inputFieldIpPortBean.setINPUT_FIELD_TYPE_ID(18); //El unico Input Field Type de Ip + Puerto es el 18
		int ipType = ValidatorsFunctions.getIpType(ip);
		
		if(ipType == InputFieldsConstants.RDHI_IPV4_TYPE)  //Validamos si la ip es de tipo v4 o v6 o de tipo texto para insertarla en la columna correspondiente
			inputFieldIpPortBean.setIP_V4_BINARY_ADD(ip);
		else if(ipType == InputFieldsConstants.RDHI_IPV6_TYPE)
			inputFieldIpPortBean.setIP_V6_BINARY_ADD(ip);
		else if(ipType == InputFieldsConstants.RDHI_IP_TEXT_ADDR_TYPE)
			inputFieldIpPortBean.setIP_TEXT_ADD(ip);
		else
		{
			Utiles.log.infoErrorLog("No se ha podido mapear la ip "+ip);
			throw new RdhiManagerException("No se ha podido mapear la ip", new Exception());
		}
	
		inputFieldIpPortBean.setPORT_NUMBER(puerto);
		
		
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldIpPortBean;
	}
	
	/**
	 * Metodo que inserta un inputField de tipo Ip + Puerto en la tabla INPUT_FIELD_IP_PORT
	 * @param inputFieldValue
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldIpPort(InputFieldIpPortBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldIpPortDAO inputFieldIpPortDAO = new InputFieldIpPortDAO();		
			inputFieldIpPortDAO.beanToODB(inputFieldValue);
			inputFieldId = inputFieldIpPortDAO.insert(null, 0);	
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
	public InputFieldIpPortBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldIpPortBean inputIpPortBean = null;
		
		try 
		{
		    InputFieldIpPortDAO inputFieldIpPortDAO = new InputFieldIpPortDAO();
		    inputFieldIpPortDAO.setINPUT_FIELD_IP_PORT_ID(inputFieldId);
		    
		    String queryInputField = inputFieldIpPortDAO.getSelect();
		    
		    inputIpPortBean = (InputFieldIpPortBean) inputFieldIpPortDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputIpPortBean;
	}
}