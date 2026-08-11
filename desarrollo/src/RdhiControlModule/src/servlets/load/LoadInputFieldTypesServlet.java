package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.InputFieldTypesMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class LoadInputFieldTypesServlet
 */
public class LoadInputFieldTypesServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		String responseMgr = null;
		try
		{
			infoLog("-- Procedemos a realizar la carga de InputFieldTypes de la BBDD de RDHI");
			int serviceId = Utiles.getParameterInt(req, "service_id",0);
			InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();
			/*Comentado porque no se va a utilizar la propiedad hidden_complex_filtering de forma temporal*/
			//Si el valor de la propiedad definida en el fichero de configuracion es true, recuperaremos los inputField filtrados por servicio.
			//Además añadimos una condicion para que si el valor de servicio no existe haga filtrado normal. 
			/*if(Utiles.readConfig("hidden_complex_filtering").equals("true") && serviceId!=0){
				responseMgr = inputFieldTypesMgr.loadInputFieldTypesByServiceId(req);
			}else{
				responseMgr = inputFieldTypesMgr.loadInputFieldTypes(req);
			}*/
			responseMgr = inputFieldTypesMgr.loadInputFieldTypesByServiceId(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar InputFieldTypes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}

}
