package servlets.load;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CountriesMgr;

import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPhoneCodesServlet
 */
@WebServlet("/LoadPhoneCodes")
public class LoadPhoneCodesServlet extends AbstractServlet {
	
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		try
		{
			infoLog("-- Procedemos a realizar la carga de LoadPhoneCodesServlet de la BBDD de RDHI");
			
			CountriesMgr countriesMgr = new CountriesMgr();
		
			String responseMgr = countriesMgr.loadPhoneCodes(req);

			returnUTF(res, responseMgr);
		}
		catch (Exception e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar PhoneCodes de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		
	}
}