package managers.hi1;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomHi1NetworkTypesDAO;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1NetworksMgr extends AbstractMgr {
	
	public String loadNetworks(HttpServletRequest req) throws RdhiManagerException{
		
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
			int intercCritId = Utiles.getParameterInt(req, "interc_crit_id", 0);
	
			CustomHi1NetworkTypesDAO customHi1NetworkTypesDao = new CustomHi1NetworkTypesDAO();
			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, customHi1NetworkTypesDao.getTabla());
		
			/*Si recibimos el interc_crit en la request significa que debemos recuperar los datos*/
			FiltroHI1 filtroInterCritId = new FiltroHI1("INTERC_CRIT_ID", intercCritId);
			filtros.add(filtroInterCritId);
			
			String query = customHi1NetworkTypesDao.getSelectNetworksFromIntercCriteria(0, inicio, limit, filtros, sort, dir);
			beans = customHi1NetworkTypesDao.getVectorBeans(query, 0);

			numReg = customHi1NetworkTypesDao.getNumRegistros(0);
			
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
