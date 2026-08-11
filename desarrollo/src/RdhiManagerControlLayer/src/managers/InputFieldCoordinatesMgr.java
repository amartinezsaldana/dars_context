package managers;

import hibernateBeans.InputFieldCoordinatesBean;
import hibernateDaos.InputFieldCoordinatesDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldCoordinatesMgr extends AbstractMgr{
	
	/**
	 * A partir de una peticion obtenemos el InputFieldBean de tipo Coordinates
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldCoordinatesBean obtainInputFieldCoordinatesBean(HttpServletRequest req) throws RdhiManagerException
	{
		
		InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
		
		try {
			String latitude = Utiles.getParameter(req, "inputFieldType_15_Latitude");
			String longitude = Utiles.getParameter(req, "inputFieldType_15_Longitude");
			String azimuth = Utiles.getParameter(req, "inputFieldType_15_Azimuth");
			String mapDatum = Utiles.getParameter(req, "inputFieldType_15_MapDatum");
	
			inputFieldCoordinatesBean.setINPUT_FIELD_COORD_ID(0);
			inputFieldCoordinatesBean.setINPUT_FIELD_TYPE_ID(15); //El unico Input Field Type de Coordenadas es el numero 15
			inputFieldCoordinatesBean.setLATITUDE(latitude.toUpperCase());
			inputFieldCoordinatesBean.setLONGITUDE(longitude.toUpperCase());
			inputFieldCoordinatesBean.setAZIMUTH(azimuth);
			inputFieldCoordinatesBean.setMAP_DATUM(mapDatum);
		
		} catch(Exception e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldCoordinatesBean;
	}
	
	
	/**
	 * A partir de los datos del grid, montamos el input field a insertar en la BBDD
	 * @param rowDataFromGrid
	 * @return InputFieldCoordinatesBean
	 * @throws RdhiManagerException
	 */
	public InputFieldCoordinatesBean obtainInputFieldCoordinatesBean(JSONObject rowDataFromGrid) throws RdhiManagerException
	{
		
		InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
		
		try {
			String latitude = rowDataFromGrid.getString("latitude");
			String longitude = rowDataFromGrid.getString("longitude");
			String azimuth = rowDataFromGrid.getString("azimuth");
			String mapDatum = rowDataFromGrid.getString("mapDatumId");
			
			inputFieldCoordinatesBean.setINPUT_FIELD_COORD_ID(0);
			inputFieldCoordinatesBean.setINPUT_FIELD_TYPE_ID(15); //El unico Input Field Type de Coordenadas es el numero 15
			inputFieldCoordinatesBean.setLATITUDE(latitude.toUpperCase());
			inputFieldCoordinatesBean.setLONGITUDE(longitude.toUpperCase());
			inputFieldCoordinatesBean.setAZIMUTH(azimuth);
			inputFieldCoordinatesBean.setMAP_DATUM(mapDatum);
		
		} catch(Exception e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldCoordinatesBean;
	}
	
	
	/**
	 * Metodo que inserta un inputField de tipo Name en la tabla INPUT_FIELD_COORDINATES
	 * @param inputFieldValue
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldCoordinates(InputFieldCoordinatesBean inputFieldValue) throws RdhiManagerException {
		
		int inputFieldId = 0;
	
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldCoordinatesDAO inputFieldCoordinatesDAO = new InputFieldCoordinatesDAO();		
			inputFieldCoordinatesDAO.beanToODB(inputFieldValue);
			inputFieldId = inputFieldCoordinatesDAO.insert(null, 0);	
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
	public InputFieldCoordinatesBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldCoordinatesBean inputFieldCoordinatesBean = null;
		
		try 
		{
		    InputFieldCoordinatesDAO inputFieldCoordinatesDAO = new InputFieldCoordinatesDAO();
		    inputFieldCoordinatesDAO.setINPUT_FIELD_COORD_ID(inputFieldId);
		    
		    String queryInputField = inputFieldCoordinatesDAO.getSelect();
		    
		    inputFieldCoordinatesBean = (InputFieldCoordinatesBean) inputFieldCoordinatesDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldCoordinatesBean;
	}
}
