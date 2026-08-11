package servlets.search;

import hibernateBeans.InputFieldTypesBean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.InputFieldTypesMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SearchInputFieldTypesServlet
 */
public class SearchInputFieldTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la búsqueda del Input Field necesario para la petición del catálogo");
			
			InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
			InputFieldTypesBean inputFieldTypeBean = inputFieldTypesMgr.searchInputFieldType(Integer.parseInt(Utiles.getParameter(req, "cr_id")));
			
			Parametro paramInputFieldType = new Parametro("inputFieldType", inputFieldTypeBean.getIN_FIELD_TYPE_SHOW());
			ret.addParametro(paramInputFieldType);
			
			Parametro paramInputFieldTypeId = new Parametro("inputFieldTypeId", inputFieldTypeBean.getIN_FIELD_TYPE_ID());
			ret.addParametro(paramInputFieldTypeId);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al obtener Input Fields de la BBDD de RDHI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al obtener Input Fields de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
