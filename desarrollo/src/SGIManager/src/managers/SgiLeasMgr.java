package managers;

import hibernateBeans.LeasBean;
import hibernateDAOs.LeasDAO;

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
public class SgiLeasMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadSgiLeas(HttpServletRequest req) throws RdhiManagerException{

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = null;

		try 
		{
			LeasDAO leaDAO = new LeasDAO();
			LeasBean leaBean = new LeasBean();
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int leaId = Utiles.getParameterInt(req, "lea_id", 0);
			/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
			if(leaId != 0){
				FilterObject filtroId = new FilterObject("LEA_ID", String.valueOf(leaId), "number", FilterObject.IGUAL , ":LEA_ID", "LEAS", "leas", "", null);
				listaFiltros.add(filtroId);
			}
			//Recuperamos el string SQL con filtrado paginacion etc....
			String query = leaDAO.getFilterQueryString(leaDAO.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
			beans = leaDAO.selectItemsFromDDBB(query, leaBean, leaDAO.getHashMap());
			
			//Recuperamos el numero de registros
			String queryNumReg =  leaDAO.getFilterQueryString(leaDAO.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
			numReg = leaDAO.executeSelectCount(queryNumReg, leaDAO.getHashMap());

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
