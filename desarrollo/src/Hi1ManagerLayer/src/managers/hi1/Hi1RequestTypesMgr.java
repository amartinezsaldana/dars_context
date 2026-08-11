package managers.hi1;

import hibernateDaos.Hi1RequestTypeDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

public class Hi1RequestTypesMgr extends AbstractMgr {
	
public String loadRequestTypes(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
			
			Hi1RequestTypeDAO hi1RequestTypeDAO = new Hi1RequestTypeDAO();
			Vector filtros1 = cargarFiltrosRDHI(req, hi1RequestTypeDAO.getTabla());					
//			Añadimos filtro para devolver solo los elementos enabled
			FiltroRDHI filtroGc = new FiltroRDHI("HI1_REQUEST_TYPE_ENABLE", Constants.VISIBILITY_YES);
			filtros1.add(filtroGc);
			
			beans = hi1RequestTypeDAO.getBeans(0, inicio, limit, filtros1, sort, dir);

			numReg = hi1RequestTypeDAO.getNumRegistros(0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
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
