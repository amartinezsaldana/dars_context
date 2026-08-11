package managers.PreAlta;

import customDaos.WithControl.CustomInputFieldTypesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;



import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.CSPS
 *
 */
public class InputFieldTypesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadInputFieldTypes(HttpServletRequest req) throws RdhiManagerException {
		
		String query = "";
		int service_id = Integer.parseInt(Utiles.getParameter(req, "service_id"));
		
		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
			
			CustomInputFieldTypesDAO customInputFieldTypesDAO = new CustomInputFieldTypesDAO();
			
			query = customInputFieldTypesDAO.getInputFieldTypesByServices(service_id);
			beans = customInputFieldTypesDAO.getVectorBeans(query, 0);
					
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	
	
	

}