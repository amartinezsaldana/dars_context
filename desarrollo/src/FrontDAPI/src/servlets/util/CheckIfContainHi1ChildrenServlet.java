package servlets.util;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckIfContainHi1ChildrenServlet
 */
public class CheckIfContainHi1ChildrenServlet extends AbstractServlet {
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		try{

			infoLog("-- Comprobamos si hay peticiones del catalogo que implementan con el servicio y el dato aportado dado.");
			
			Hi1RequestsMgr hi1Mgr = new Hi1RequestsMgr();
			int hi1PkId = Utiles.getParameterInt(req, "hi1PkId", 0);
			ArrayList<Integer> hi1PkIdChildrenList = hi1Mgr.checkIfContainsChildren(hi1PkId);
			
			
			JSONObject json = new JSONObject();
			json.put("hi1PkIdChildrenList", hi1PkIdChildrenList);
			
			Parametro param = new Parametro ("jsonHi1Children", json.toString());
			ret.addParametro(param);
			
			ret.setSuccess(true);
			
		}catch(Exception e){
			errorLog("Error en clase "+getServletName()+" al comprobar las peticiones implementadas por la operadora -- "+ e.getMessage(), e);
			ret.setSuccess(true);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	

}
