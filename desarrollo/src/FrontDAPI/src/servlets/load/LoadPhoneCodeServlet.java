package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CountriesMgr;

import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPhoneCodeServlet
 */
@WebServlet("/LoadPhoneCode")
public class LoadPhoneCodeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		try
		{
			infoLog("-- Procedemos a realizar la carga de LoadPhoneCodeServlet de la BBDD de RDHI");
			
			int countryId = Utiles.getParameterInt(req, "COUNTRY_ID");

			CountriesMgr countriesMgr = new CountriesMgr();
		
			String responseMgr = countriesMgr.getPhoneCode(countryId);

			returnUTF(res, responseMgr);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar PhoneCode de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
	}
}