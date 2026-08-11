package managers.PreAlta;

import hibernateDaos.TownsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.FiltroRDHI;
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
public class TownsMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadTowns(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		int inicio;
		int limit;
		
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
			
			String province_code = Utiles.getParameter(req, "province_code");	
	
			TownsDAO townsDAO = new TownsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, townsDAO.getTabla());
			
			FiltroRDHI filtroProvincia = new FiltroRDHI("PROVINCE_CODE", province_code);
			filtros.add(filtroProvincia);
		
			beans = townsDAO.getBeans(0, inicio, limit, filtros,sort, dir);

			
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