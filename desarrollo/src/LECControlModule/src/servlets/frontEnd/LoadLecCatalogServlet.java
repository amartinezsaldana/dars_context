package servlets.frontEnd;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernateLecBeans.Lc009CatalogueBean;
import hibernateLecDaos.Lc009CatalogueDAO;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadLecCourtsServlet Clase para cargar el
 * catalogo de peticiones de lecrim
 */
@WebServlet(name = "LoadLecCatalog", urlPatterns = { "/LoadLecCatalog" })
public class LoadLecCatalogServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {

		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		String responseMgr = "";
		try {
			infoLog("Inicio de carga de peticiones del catálogo de LECRIM");
			Lc009CatalogueDAO lc009CatalogDao = new Lc009CatalogueDAO();
			Lc009CatalogueBean lc009CatalogBean = new Lc009CatalogueBean();

			ArrayList<FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int serviceId = Utiles.getParameterInt(req, "service_id", 0);
			int inputTypeId = Utiles.getParameterInt(req, "input_field_type", 0);
			/* Añadimos filtrado en caso de que tengamos un valor por defecto en el combo */
			if (inputTypeId != 0) {
				FilterObject filtroId = new FilterObject("LC009_IN_FIELD_TYP_ID", String.valueOf(inputTypeId), "number",
						FilterObject.IGUAL, ":LC009_IN_FIELD_TYP_ID", lc009CatalogDao.getTabla(),
						lc009CatalogDao.getAlias(), "", null);
				listaFiltros.add(filtroId);
			}
			/* Añadimos filtrado por id del servicio */
			if (serviceId != 0) {
				FilterObject filtroId = new FilterObject("LC009_SERVICE_ID", String.valueOf(serviceId), "number",
						FilterObject.IGUAL, ":LC009_SERVICE_ID", lc009CatalogDao.getTabla(), lc009CatalogDao.getAlias(),
						"", null);
				listaFiltros.add(filtroId);
			}
			// Recuperamos el string SQL con filtrado paginacion etc....
			String query = lc009CatalogDao.getFilterQueryString(lc009CatalogDao.getQuerySelectAllData(), listaFiltros,
					ordenation, pagination, null);
			beans = lc009CatalogDao.selectItemsFromDDBB(query, lc009CatalogBean, lc009CatalogDao.getHashMap());

			// Recuperamos el numero de registros
			String queryNumReg = lc009CatalogDao.getFilterQueryString(lc009CatalogDao.getQuerySelectNumReg(),
					listaFiltros, null, null, null);
			numReg = lc009CatalogDao.executeSelectCount(queryNumReg, lc009CatalogDao.getHashMap());

			responseMgr = ObjectSerializer.getJsonStore("registros", beans, numReg);
			infoLog("Peticiones del catálogo de LECRIM cargadas con éxito");
		} catch (Exception e) {
			errorLog("Error en clase " + getServletName() + " al cargar las peticiones del catálogo de LECRIM: "
					+ e.getMessage(), e);
		} finally {
			returnUTF(res, responseMgr);
		}

	}
}
