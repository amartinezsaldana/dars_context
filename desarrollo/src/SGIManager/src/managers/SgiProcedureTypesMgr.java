package managers;

import hibernateBeans.ProcedureTypesBean;
import hibernateDAOs.ProcedureTypesDAO;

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

public class SgiProcedureTypesMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadSgiProcTypes(HttpServletRequest req) throws RdhiManagerException{

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			ProcedureTypesDAO procTypeDao = new ProcedureTypesDAO();
			ProcedureTypesBean procTypeBean = new ProcedureTypesBean();

			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int procTypeId = Utiles.getParameterInt(req, "proc_type_id", 0);
			/*Añadimos filtrado en caso de que tengamos un valor por defecto en el combo*/
			if(procTypeId != 0){
				FilterObject filtroId = new FilterObject("PROCEDURE_TYPE_ID", String.valueOf(procTypeId), "number", FilterObject.IGUAL , ":PROCEDURE_TYPE_ID", "PROCEDURE_TYPES", "procedure_types", "", null);
				listaFiltros.add(filtroId);
			}
			//Recuperamos el string SQL con filtrado paginacion etc....
			String query = procTypeDao.getFilterQueryString(procTypeDao.getQuerySelectAllData(), listaFiltros, ordenation, pagination, null);
			beans = procTypeDao.selectItemsFromDDBB(query, procTypeBean, procTypeDao.getHashMap());
			
			//Recuperamos el numero de registros
			String queryNumReg =  procTypeDao.getFilterQueryString(procTypeDao.getQuerySelectNumReg(),listaFiltros, ordenation, null, null);
			numReg = procTypeDao.executeSelectCount(queryNumReg, procTypeDao.getHashMap());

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
