package managers.PreAlta;

import customDaos.WithControl.CustomServicesDAO;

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
public class ServicesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadServices(HttpServletRequest req) throws RdhiManagerException {
		
		String query = "";
		int csp_id = Integer.parseInt(Utiles.getParameter(req, "csp_id"));
		
		int inicio;
		int limit;
		Vector<?> beans = new Vector();
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			CustomServicesDAO servicesDAO = new CustomServicesDAO();
					
			query = servicesDAO.getServicesByCSP(csp_id);
			beans = servicesDAO.getVectorBeans(query, 0);
			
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