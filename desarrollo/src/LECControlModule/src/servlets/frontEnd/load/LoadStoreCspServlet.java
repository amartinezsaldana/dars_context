package servlets.frontEnd.load;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernateLecBeans.custom.CO000CspBean;
import hibernateLecDaos.custom.CO000CspDAO;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadStoreCspServlet
 */
@WebServlet(name = "LoadStoreCsp", urlPatterns = { "/LoadStoreCsp" })
public class LoadStoreCspServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {
		ArrayList<?> beans = new ArrayList<Object>();
		String responseMgr = "";
		try {
			infoLog("Inicio de carga de las operadoras de BBDD");
			CO000CspDAO cspDao = new CO000CspDAO();
			CO000CspBean cspBean = new CO000CspBean();

			// ArrayList <FilterObject> listaFiltros =
			// FilterUtilities.loadFilterFromCombos(httpReq);
			ArrayList<FilterObject> listaFiltros = FilterUtilities.loadRequestFilter(httpReq);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(httpReq);

			long moduleId = Utiles.getParameterLong(httpReq, "module_id", 0);

			cspDao.setHashMapValue("CO004_CO003_ID", moduleId);
			// Recuperamos el string SQL con filtrado paginacion etc....
			String query = cspDao.getFilterQueryString(cspDao.getConfigCspQuery(), listaFiltros, ordenation, null,
					null);
			beans = cspDao.selectItemsFromDDBB(query, cspBean, cspDao.getHashMap());

			responseMgr = ObjectSerializer.getJsonStore("registros", beans, beans.size());
			infoLog("Operadoras de BBDD cargadas con éxito");
		} catch (Exception e) {
			errorLog("Error en clase " + getServletName() + " al cargar las operadoras de BBDD: " + e.getMessage(), e);
		} finally {
			returnUTF(httpRes, responseMgr);
		}
	}

}
