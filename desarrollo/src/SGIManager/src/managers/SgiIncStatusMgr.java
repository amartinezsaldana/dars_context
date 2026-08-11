package managers;

import hibernateBeans.IncStatesBean;
import hibernateDAOs.IncStatesDAO;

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

public class SgiIncStatusMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadIncStates(HttpServletRequest req) throws RdhiManagerException{
			

			ArrayList<?> beans = new ArrayList<Object>();
			int numReg = 0;
			String responseMgr = null;
			try 
			{
				IncStatesDAO IncStatesDao = new IncStatesDAO();
				IncStatesBean IncStatesBean = new IncStatesBean();
				ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
				PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
				OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
				
				int incTypeId = Utiles.getParameterInt(req, "inc_type_id", 0);
				/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
				if(incTypeId != 0){
					FilterObject filtroId = new FilterObject("STATE_PK_ID", String.valueOf(incTypeId), "number", FilterObject.IGUAL , ":STATE_PK_ID", "INC_STATES", "inc_states", "", null);
					listaFiltros.add(filtroId);
				}
				//Recuperamos el string SQL con filtrado paginacion etc....
				String query = IncStatesDao.getFilterQueryString(IncStatesDao.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
				beans = IncStatesDao.selectItemsFromDDBB(query, IncStatesBean, IncStatesDao.getHashMap());
				
				//Recuperamos el numero de registros
				String queryNumReg =  IncStatesDao.getFilterQueryString(IncStatesDao.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
				numReg = IncStatesDao.executeSelectCount(queryNumReg, IncStatesDao.getHashMap());
				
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
