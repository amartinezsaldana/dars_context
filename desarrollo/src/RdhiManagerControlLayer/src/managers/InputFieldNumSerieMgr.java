package managers;

import hibernateBeans.InputFieldNumSerieBean;
import hibernateDaos.InputFieldNumSerieDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldNumSerieMgr extends AbstractMgr{
	
	/**
	 * A partir de una peticion obtenemos el InputFieldBean de tipo Numero de Serie
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldNumSerieBean obtainInputFieldNumSerieBean(HttpServletRequest req)
	{
		
		InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
		
		String tipoNumSerie = Utiles.getParameter(req, "inputFieldType_16_tipoNumSerie");
		String numSerie = Utiles.getParameter(req, "inputFieldType_16_NumSerie");

		inputFieldNumSerieBean.setINPUT_FIELD_NUM_SERIE_ID(0);
		inputFieldNumSerieBean.setINPUT_FIELD_TYPE_ID(16);//El unico Input Field Type de Numero de Serie es el 16
		inputFieldNumSerieBean.setDEVICE_ID_TYPE(tipoNumSerie);
		inputFieldNumSerieBean.setTELEPHONY_DEVICE_ID(numSerie);


		return inputFieldNumSerieBean;
	}
	
	/**
	 * A partir de los datos del grid, montamos el input field a insertar en la BBDD
	 * @param rowDataFromGrid
	 * @return InputFieldNumSerieBean
	 * @throws RdhiManagerException
	 */
	public InputFieldNumSerieBean obtainInputFieldNumSerieBean(JSONObject rowDataFromGrid)
	{
		
		InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
		
		String tipoNumSerie = rowDataFromGrid.getString("serialTypeId");
		String numSerie = rowDataFromGrid.getString("serialNumber");

		inputFieldNumSerieBean.setINPUT_FIELD_NUM_SERIE_ID(0);
		inputFieldNumSerieBean.setINPUT_FIELD_TYPE_ID(16);//El unico Input Field Type de Numero de Serie es el 16
		inputFieldNumSerieBean.setDEVICE_ID_TYPE(tipoNumSerie);
		inputFieldNumSerieBean.setTELEPHONY_DEVICE_ID(numSerie);


		return inputFieldNumSerieBean;
	}
	
	/**
	 * Metodo que inserta un inputField de tipo Numero de Serie en la tabla INPUT_FIELD_NUM_SERIE
	 * @param inputFieldValue
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldNumSerie(InputFieldNumSerieBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldNumSerieDAO inputFieldNumSerieDAO = new InputFieldNumSerieDAO();		
			inputFieldNumSerieDAO.beanToODB(inputFieldValue);
			inputFieldId = inputFieldNumSerieDAO.insert(null, 0);	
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
	public InputFieldNumSerieBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldNumSerieBean inputFieldNumSerieBean = null;
		
		try 
		{
		    InputFieldNumSerieDAO inputSerieDAO = new InputFieldNumSerieDAO();
		    inputSerieDAO.setINPUT_FIELD_NUM_SERIE_ID(inputFieldId);
		    
		    String queryInputField = inputSerieDAO.getSelect();
		    
		    inputFieldNumSerieBean = (InputFieldNumSerieBean) inputSerieDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldNumSerieBean;
	}
}
