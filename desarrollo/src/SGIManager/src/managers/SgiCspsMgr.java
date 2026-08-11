package managers;

import hibernateBeans.CspsBean;
import hibernateDAOs.CspsDAO;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;

public class SgiCspsMgr extends AbstractMgr {


	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadSgiCsps(HttpServletRequest req) throws RdhiManagerException{

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			CspsDAO cspsDAO = new CspsDAO();
			CspsBean cspsBean = new CspsBean();

			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int cspId = Utiles.getParameterInt(req, "csp_id", 0);
			/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
			if(cspId != 0){
				FilterObject filtroId = new FilterObject("CSP_ID", String.valueOf(cspId), "number", FilterObject.IGUAL , ":CSP_ID", CspsDAO.TABLA, CspsDAO.ALIAS, "", null);
				listaFiltros.add(filtroId);
			}
			//Recuperamos el string SQL con filtrado paginacion etc....
			String query = cspsDAO.getFilterQueryString(cspsDAO.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
			beans = cspsDAO.selectItemsFromDDBB(query, cspsBean, cspsDAO.getHashMap());
			
			//Recuperamos el numero de registros
			String queryNumReg =  cspsDAO.getFilterQueryString(cspsDAO.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
			numReg = cspsDAO.executeSelectCount(queryNumReg, cspsDAO.getHashMap());

			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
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
