package servlets.load;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.PreAlta.InputFieldTypesMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPreAltaInputFieldTypesServlet
 */
public class LoadPreAltaInputFieldTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de Datos aportados de la BBDD de RDHI");
			
			InputFieldTypesMgr InputFieldTypesMgr = new InputFieldTypesMgr();
			String responseMgr = InputFieldTypesMgr.loadInputFieldTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Input Fields de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		
	}

}
