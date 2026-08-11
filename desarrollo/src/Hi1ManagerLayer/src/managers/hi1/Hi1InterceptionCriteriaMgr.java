package managers.hi1;

import hibernateDaos.Hi1InterceptionCriteriaDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomHi1InterceptionCriteriaDAO;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1InterceptionCriteriaMgr extends AbstractMgr {

	
	public String loadInterceptionCriteria(HttpServletRequest req) throws RdhiManagerException{
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		int numReg = 0;
		
		String responseMgr = null;
		
		try 
		{
		
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
			int hi1RequestTypeId = Utiles.getParameterInt(req, "hi1_request_type_id", 0);
	
			Hi1InterceptionCriteriaDAO hi1InterceptionCriteriaDao = new Hi1InterceptionCriteriaDAO();
			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, hi1InterceptionCriteriaDao.getTabla());
		
			/*Si recibimos el interc_crit en la request significa que debemos recuperar los datos*/
			FiltroHI1 filtroHi1RequestTypeId = new FiltroHI1("HI1_REQUEST_TYPE_ID", hi1RequestTypeId);
			filtros.add(filtroHi1RequestTypeId);

			CustomHi1InterceptionCriteriaDAO customHi1InterceptionCriteriaDAO = new CustomHi1InterceptionCriteriaDAO();
			String query = customHi1InterceptionCriteriaDAO.getInterceptionCriteriaNotNull(0, inicio, limit, filtros,sort, dir);
			beans = customHi1InterceptionCriteriaDAO.getVectorBeans(query, 0);

			numReg = hi1InterceptionCriteriaDao.getNumRegistros(0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans, numReg);
			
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
