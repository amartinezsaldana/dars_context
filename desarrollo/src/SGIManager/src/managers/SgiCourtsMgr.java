package managers;

import hibernateBeans.CourtsBean;
import hibernateDAOs.CourtsDAO;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.COURTS
 *
 */
public class SgiCourtsMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadSgiCourts(HttpServletRequest req) throws RdhiManagerException{

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = null;

		try 
		{
			CourtsDAO courtsDAO = new CourtsDAO();
			CourtsBean courtBean = new CourtsBean();
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int courtId = Utiles.getParameterInt(req, "court_id", 0);
			/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
			if(courtId != 0){
				FilterObject filtroId = new FilterObject("COURT_ID", String.valueOf(courtId), "number", FilterObject.IGUAL , ":COURT_ID", "COURTS", "courts", "", null);
				listaFiltros.add(filtroId);
			}
			//Recuperamos el string SQL con filtrado paginacion etc....
			String query = courtsDAO.getFilterQueryString(courtsDAO.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
			beans = courtsDAO.selectItemsFromDDBB(query, courtBean, courtsDAO.getHashMap());
			
			//Recuperamos el numero de registros
			String queryNumReg =  courtsDAO.getFilterQueryString(courtsDAO.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
			numReg = courtsDAO.executeSelectCount(queryNumReg, courtsDAO.getHashMap());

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
