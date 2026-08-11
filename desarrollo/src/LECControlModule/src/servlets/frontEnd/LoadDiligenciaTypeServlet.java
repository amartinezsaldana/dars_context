package servlets.frontEnd;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernateLecBeans.Lc024DiligenciaTypeBean;
import hibernateLecDaos.Lc024DiligenciaTypeDAO;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadDiligenciaTypeServlet
 */
@WebServlet(name = "LoadDiligenciaType", urlPatterns = { "/LoadDiligenciaType" })
public class LoadDiligenciaTypeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {

		ArrayList<?> beans = new ArrayList<Object>();
		String responseMgr = "";
		try {
			long defaultId = Utiles.getParameterLong(httpReq, "defaultId", 0);
			infoLog("Inicio de carga de tipos de diligencias de la BBDD");
			Lc024DiligenciaTypeDAO lc024DiligTypeDao = new Lc024DiligenciaTypeDAO();
			Lc024DiligenciaTypeBean lc024DiligTypeBean = new Lc024DiligenciaTypeBean();

			ArrayList<FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(httpReq);
			// PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(httpReq);

			/* Añadimos filtrado en caso de que tengamos un valor por defecto en el combo */
			if (defaultId != 0) {
				FilterObject filtroParentId = new FilterObject("LC024_ID", String.valueOf(defaultId), "number",
						FilterObject.IGUAL, ":LC024_ID", Lc024DiligenciaTypeDAO.TABLA, Lc024DiligenciaTypeDAO.ALIAS, "",
						null);
				listaFiltros.add(filtroParentId);
			}
			// Recuperamos el string SQL con filtrado paginacion etc....
			String query = lc024DiligTypeDao.getFilterQueryString(lc024DiligTypeDao.getQuerySelectAllData(),
					listaFiltros, ordenation, null, null);
			beans = lc024DiligTypeDao.selectItemsFromDDBB(query, lc024DiligTypeBean, lc024DiligTypeDao.getHashMap());

			responseMgr = ObjectSerializer.getJsonStore("registros", beans, beans.size());
			infoLog("Tipos de diligencias de la BBDD cargadas");
		} catch (Exception e) {
			errorLog("Error en clase " + getServletName() + " al cargar los tipos de diligencias de la BBDD: "
					+ e.getMessage(), e);
		} finally {
			returnUTF(httpRes, responseMgr);
		}

	}
}
