package servlets.core;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import customBeans.core.CustomCatalogDrBean;
import customDaos.core.CustomCatalogDrDAO;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadComboCatalogDrServlet
 */
public class LoadComboCatalogDrServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		String responseMgr = null;

			try
			{
				CustomCatalogDrDAO catalogDao = new CustomCatalogDrDAO();
				CustomCatalogDrBean catalogBean = new CustomCatalogDrBean();
				
				ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
				PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
				OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
				
				ordenation.setPropertyColumn(CustomCatalogDrDAO.TABLA+"."+ ordenation.getPropertyColumn());
				
				int serviceId = Utiles.getParameterInt(req, "service_id", 0);
				int inputTypeId = Utiles.getParameterInt(req, "input_field_type_id", 0);
				int cspId = Utiles.getParameterInt(req, "csp_id", 0);
				
			
				//Recuperamos el string SQL con filtrado paginacion etc....
				String query = catalogDao.getFilterQueryString(catalogDao.getQueryLoadData(serviceId, inputTypeId, cspId), listaFiltros, ordenation, pagination, null);
				ArrayList<?> beans = catalogDao.selectItemsFromDDBB(query, catalogBean, catalogDao.getHashMap());
				
				//Recuperamos el numero de registros
				responseMgr = ObjectSerializer.getJsonStore("registros", beans, beans.size());
			
		}catch (Exception e){
			errorLog("Error en clase "+getServletName()+" al cargar las peticiones del catalogo de conservacion de datos -- "+ e.getMessage(),e);
		}finally {
			returnUTF(res, responseMgr);
		}
	}
}
