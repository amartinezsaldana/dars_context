package managers.PreAlta;

import javax.servlet.http.HttpServletRequest;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomCspsDAO;
import exceptions.RdhiManagerException;

public class CheckOnCspChangeMgr extends AbstractMgr{

	public String check(HttpServletRequest req) throws RdhiManagerException {
	
		String row = null;
		
		try 
		{
			String service_id = Utiles.getParameter(req, "service_id");
			String input_id = Utiles.getParameter(req, "input_id");
			
			CustomCspsDAO customCspsDAO = new CustomCspsDAO();
			row = customCspsDAO.checkServiceAndInput(service_id, input_id);
			
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return row;
		
	}

}
