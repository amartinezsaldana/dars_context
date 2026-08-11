package servlets.util;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import managers.Hi1RequestDuplicateMgr;
import managers.hi1.Hi1RequestsMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckSpecialCaseApiHi1
 */
public class CheckSpecialCaseApiHi1 extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
			Respuesta ret = new Respuesta();
			try{
				infoLog(" -- Comprobamos si hay casos especiales para esta peticion.");
				Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
				int hi1PkId = Utiles.getParameterInt(req, "hi1PkId", 0);
				ArrayList<Integer> jsonCspsIdsList = hi1ReqMgr.checkSpecialCspCasesAPI(hi1PkId);
				JSONObject json = new JSONObject();
				json.put("cspIdList", jsonCspsIdsList);
				
				Parametro param = new Parametro ("jsonCspsList", json.toString());
				ret.addParametro(param);
				
				ret.setSuccess(true);
			
			}catch(RdhiManagerException rdhiE){
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al comprobar si hay casos especiales de hi1 -- "+ rdhiE.getMessage(),rdhiE);
			}catch(Exception e){
				ret.setSuccess(false);
				errorLog("Error en clase "+getServletName()+" al comprobar si hay casos especiales de hi1 -- "+ e.getMessage(),e);
			}	
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	

}
