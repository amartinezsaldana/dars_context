package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class NeedSendPetitionsServlet
 */
public class NeedSendPetitionsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		
		Respuesta ret = new Respuesta();
		
		String retStr = "";
		try
		{
			WarrantsMgr warrantsMgr = new WarrantsMgr();
			String warrantId = Utiles.getParameter(req, "WARRANT_ID");
			int numPetitions = Integer.parseInt(Utiles.getParameter(req, "numPetitions"));
			if(warrantsMgr.isLastWarrantPetition(warrantId, numPetitions)){
				retStr="{success: true}";
				ret.setSuccess(true);
			}
			else{
				retStr="{success: false}";
				ret.setSuccess(false);
				
			}
		}
		catch (Exception e)
		{
			retStr="{success: false}";
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al rechazar la petición -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res,retStr);
		}
		
	}
}
