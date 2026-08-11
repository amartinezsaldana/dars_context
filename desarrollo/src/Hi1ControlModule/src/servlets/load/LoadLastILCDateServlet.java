package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadLastILCDateServlet
 */
public class LoadLastILCDateServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		try {
			
			Hi1RequestsMgr hi1Mgr = new Hi1RequestsMgr();
			int hi1pkid = Utiles.getParameterInt(req,"hi1_Req_PkId",0);
			
			String finalDate = hi1Mgr.getLastFinalDate(hi1pkid);
			
			Parametro finalDateParam = new Parametro("last_final_date", finalDate);
			ret.addParametro(finalDateParam);
			
			ret.setSuccess(true);
			
		}catch(Exception e) {
			errorLog("Error en clase "+getServletName()+" al recuperar la fecha final. -- "+ e.getMessage(),e);
			ret.setSuccess(false);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
