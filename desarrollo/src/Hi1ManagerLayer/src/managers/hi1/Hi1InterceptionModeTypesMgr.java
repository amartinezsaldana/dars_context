package managers.hi1;

import hibernateDaos.Hi1InterceptionModeTypesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1InterceptionModeTypesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente a tipos de Interception_MODE
	 * @param req
	 * @return
	 */
	public String loadInterceptionModeTypes(HttpServletRequest req) throws RdhiManagerException{
	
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
	
			Hi1InterceptionModeTypesDAO hi1InterceptionModeTypesDAO = new Hi1InterceptionModeTypesDAO();
			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, hi1InterceptionModeTypesDAO.getTabla());
		
			beans = hi1InterceptionModeTypesDAO.getBeansHI1(0, inicio, limit, filtros,sort, dir);

			numReg = hi1InterceptionModeTypesDAO.getNumRegistros(0);
			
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
