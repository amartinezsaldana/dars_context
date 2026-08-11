package managers;

import hibernateBeans.IncTypesBean;
import hibernateDAOs.IncTypesDAO;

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

public class SgiIncTypesMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadIncTypes(HttpServletRequest req) throws RdhiManagerException{

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = null;

		try 
		{
			IncTypesDAO incTypesDao = new IncTypesDAO();
			IncTypesBean incTypesBean = new IncTypesBean();
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int incTypeId = Utiles.getParameterInt(req, "inc_type_id", 0);
			/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
			if(incTypeId != 0){
				FilterObject filtroId = new FilterObject("INC_TYPE_PK_ID", String.valueOf(incTypeId), "number", FilterObject.IGUAL , ":INC_TYPE_PK_ID", "INC_TYPES", "inc_types", "", null);
				listaFiltros.add(filtroId);
			}
			//Añadimos un filtro para solo mostrar los tipos de incidencias VISIBLES
			FilterObject filtroId = new FilterObject("INC_TYPE_VISIBLE", String.valueOf(1), "number", FilterObject.IGUAL , ":INC_TYPE_VISIBLE", "INC_TYPES", "inc_types", "", null);
			listaFiltros.add(filtroId);
			
			//Recuperamos el string SQL con filtrado paginacion etc....
			String query = incTypesDao.getFilterQueryString(incTypesDao.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
			beans = incTypesDao.selectItemsFromDDBB(query, incTypesBean, incTypesDao.getHashMap());
			
			//Recuperamos el numero de registros
			String queryNumReg =  incTypesDao.getFilterQueryString(incTypesDao.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
			numReg = incTypesDao.executeSelectCount(queryNumReg, incTypesDao.getHashMap());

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
