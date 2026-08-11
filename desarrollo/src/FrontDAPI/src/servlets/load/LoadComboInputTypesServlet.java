package servlets.load;

import java.io.IOException;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import customDaos.CustomInputFieldTypesDAO;
import exceptions.RdhiManagerException;
import managers.InputFieldTypesMgr;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadComboInputTypesServlet
 */
public class LoadComboInputTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		try
		{
			Vector<?> beans = new Vector<Object>();
			String response = null;
			
			infoLog("-- Procedemos a realizar la carga de InputFieldTypes de la BBDD de RDHI");
			int serviceId = Utiles.getParameterInt(req, "service_id",0);
			int moduleId = Utiles.getParameterInt(req, "module_id",0);
			
			CustomInputFieldTypesDAO customInputFieldTypesDAO = new CustomInputFieldTypesDAO();
			
			Vector<FiltroRDHI> filtros = InputFieldTypesMgr.cargarFiltrosRDHI(req, customInputFieldTypesDAO.getTabla());
			String query = customInputFieldTypesDAO.getSelectInputFieldByConfig(serviceId, filtros, moduleId);
		
			beans = customInputFieldTypesDAO.getVectorBeans(query, 0);
			response = ObjectSerializer.getJsonStore("registros", beans,beans.size());

			returnUTF(res, response);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar InputFieldTypes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
}
