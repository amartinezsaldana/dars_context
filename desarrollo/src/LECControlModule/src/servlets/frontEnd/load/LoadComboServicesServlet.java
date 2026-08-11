package servlets.frontEnd.load;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernateLecBeans.custom.CustomLecServicesBean;
import hibernateLecDaos.custom.CustomLecServicesDAO;
import utilities.ObjectSerializer;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadComboServicesServlet
 */
@WebServlet(name = "LoadComboServices", urlPatterns = { "/LoadComboServices" })
public class LoadComboServicesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest httpReq, HttpServletResponse httpRes) throws Exception {
		ArrayList<?> beans = new ArrayList<Object>();
		String responseMgr = "";
		try {
			infoLog("Inicio de carga de los servicios de BBDD");
			CustomLecServicesDAO servicesDao = new CustomLecServicesDAO();
			CustomLecServicesBean servicesBean = new CustomLecServicesBean();

			ArrayList<FilterObject> listaFiltros = FilterUtilities.loadFilterFromCombos(httpReq);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(httpReq);

			// Recuperamos el string SQL con filtrado paginacion etc....
			// String customQuery = servicesDao.getQuerySelectAllData();
			// TODO FIXME Recuperar los servicios en funcion de la implementacion de las
			// operadoras seleccionadas.
			String customQuery = " SELECT DISTINCT * FROM SERVICES WHERE SERVICE_ID IN (SELECT DISTINCT LC009_SERVICE_ID FROM LC009_CATALOGUE) ";
			String query = servicesDao.getFilterQueryString(customQuery, listaFiltros, ordenation, null, null);
			beans = servicesDao.selectItemsFromDDBB(query, servicesBean, servicesDao.getHashMap());

			responseMgr = ObjectSerializer.getJsonStore("registros", beans, beans.size());
			infoLog("Servicios de BBDD cargados con éxito");
		} catch (Exception e) {
			errorLog("Error en clase " + getServletName() + " al cargar los servicios de BBDD: " + e.getMessage(), e);
		} finally {
			returnUTF(httpRes, responseMgr);
		}
	}
}
