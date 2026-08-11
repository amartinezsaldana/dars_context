package managers;

import hibernateBeans.InputFieldAddrInfBean;
import hibernateDaos.InputFieldAddrInfDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.TownsDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldAddrInfMgr extends AbstractMgr {
	

	/**
	 * A partir de una peticion y del inputFieldTypeId obtenemos el InputFieldBean de tipo Address
	 * @param req
	 * @param inputFieldTypeId
	 * @return InputFieldAddrInfBean
	 * @throws RdhiManagerException
	 */
		public InputFieldAddrInfBean obtainInputFieldAddrInfBean(HttpServletRequest req, int inputFieldTypeId) throws RdhiManagerException
	{
		
		InputFieldAddrInfBean inputFieldAddrInfBean = new InputFieldAddrInfBean();
		
		try {
			
	
		String streetName = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_StreetName");
		String buildingNumber = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_BuldingNumber");
		String flatNumber = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_FlatNumber");
		String buildingName = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_BuldingName");
		String poBox = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_PoBox");
		String postalCode = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_PostalCode");
		int town_id = Utiles.getParameterInt(req, "inputFieldType_"+inputFieldTypeId+"_Town",0);
		int province_id = Utiles.getParameterInt(req, "inputFieldType_"+inputFieldTypeId+"_Province",0);
		String country = Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_Country");
	
		ProvincesDAO provincesDAO = new ProvincesDAO();
		provincesDAO.setPROVINCE_ID(province_id);
		provincesDAO.select(null, 0);
		
		TownsDAO townsDAO = new TownsDAO();
		townsDAO.setTOWN_ID(town_id);
		townsDAO.select(null, 0);
		
		inputFieldAddrInfBean.setINPUT_FIELD_ADD_INF_ID(0);
		inputFieldAddrInfBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
		inputFieldAddrInfBean.setSTREET_NAME(streetName);
		inputFieldAddrInfBean.setBUILDING_NUMBER(buildingNumber);
		inputFieldAddrInfBean.setFLAT_NUMBER(flatNumber);
		inputFieldAddrInfBean.setBUILDING_NAME(buildingName);
		inputFieldAddrInfBean.setPO_BOX(poBox);
		inputFieldAddrInfBean.setPOSTAL_CODE(postalCode);
		inputFieldAddrInfBean.setTOWN_CODE(townsDAO.getTOWN_CODE_XML());
		inputFieldAddrInfBean.setPROVINCE_CODE(provincesDAO.getPROVINCE_CODE());
		inputFieldAddrInfBean.setCOUNTRY_CODE(country);
		
		} catch (ParamRequestException e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		
		return inputFieldAddrInfBean;
	}
	
	/**
	 * A partir de una peticion y del inputFieldTypeId obtenemos el InputFieldBean de tipo Address
	 * @param req
	 * @param inputFieldTypeId
	 * @return InputFieldAddrInfBean
	 * @throws RdhiManagerException
	 */
		public InputFieldAddrInfBean obtainInputFieldAddrInfBean(JSONObject rowDataFromGrid, int inputFieldTypeId) throws RdhiManagerException
	{
		
		InputFieldAddrInfBean inputFieldAddrInfBean = new InputFieldAddrInfBean();
		
		try {			
	
		String streetName = rowDataFromGrid.getString("streetName_"+inputFieldTypeId);
		String buildingNumber = rowDataFromGrid.getString("buildingNumber_"+inputFieldTypeId);
		String flatNumber = rowDataFromGrid.getString("floorNumber_"+inputFieldTypeId);
		String buildingName = rowDataFromGrid.getString("buildingName_"+inputFieldTypeId);
		String poBox =rowDataFromGrid.getString("poBox_"+inputFieldTypeId);
		String postalCode = rowDataFromGrid.getString("postalCode_"+inputFieldTypeId);
		int town_id = rowDataFromGrid.getInt("townId_"+inputFieldTypeId);
		int province_id = rowDataFromGrid.getInt("provinceId_"+inputFieldTypeId);
		String country = rowDataFromGrid.getString("countryId_"+inputFieldTypeId);
	
		ProvincesDAO provincesDAO = new ProvincesDAO();
		provincesDAO.setPROVINCE_ID(province_id);
		provincesDAO.select(null, 0);
		
		TownsDAO townsDAO = new TownsDAO();
		townsDAO.setTOWN_ID(town_id);
		townsDAO.select(null, 0);
		
		inputFieldAddrInfBean.setINPUT_FIELD_ADD_INF_ID(0);
		inputFieldAddrInfBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
		inputFieldAddrInfBean.setSTREET_NAME(streetName);
		inputFieldAddrInfBean.setBUILDING_NUMBER(buildingNumber);
		inputFieldAddrInfBean.setFLAT_NUMBER(flatNumber);
		inputFieldAddrInfBean.setBUILDING_NAME(buildingName);
		inputFieldAddrInfBean.setPO_BOX(poBox);
		inputFieldAddrInfBean.setPOSTAL_CODE(postalCode);
		inputFieldAddrInfBean.setTOWN_CODE(townsDAO.getTOWN_CODE_XML());
		inputFieldAddrInfBean.setPROVINCE_CODE(provincesDAO.getPROVINCE_CODE());
		inputFieldAddrInfBean.setCOUNTRY_CODE(country);
		
		} catch (ParamRequestException e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
		
		return inputFieldAddrInfBean;
	}
		
	/**
	 * Metodo que inserta un inputField de tipo Address en la tabla INPUT_FIELD_ADDR_INF	
	 * @param inputFieldTypeId
	 * @param inputFieldValue
	 * @param fieldTypeDesc
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldAddrInf(InputFieldAddrInfBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldAddrInfDAO inputFieldAddrInfDAO = new InputFieldAddrInfDAO();		
			inputFieldAddrInfDAO.beanToODB(inputFieldValue);
			inputFieldId = inputFieldAddrInfDAO.insert(null, 0);	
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
	public InputFieldAddrInfBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldAddrInfBean inputFieldTypeBean = null;
		
		try 
		{
		    InputFieldAddrInfDAO inputFieldAddrInfDAO = new InputFieldAddrInfDAO();
		    inputFieldAddrInfDAO.setINPUT_FIELD_ADD_INF_ID(inputFieldId);
		    
		    String queryInputField = inputFieldAddrInfDAO.getSelect();
		    
		    inputFieldTypeBean = (InputFieldAddrInfBean) inputFieldAddrInfDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldTypeBean;
	}
}