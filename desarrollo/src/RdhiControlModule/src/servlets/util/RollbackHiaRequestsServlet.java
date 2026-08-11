package servlets.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import hibernateBeans.SentRequestsBean;
import hibernateRspWithControlBeans.WarrantsBean;
import managers.WarrantsMgr;
import managers.send.SendRequestFileMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RollbackHi1RequestsServlet
 */
public class RollbackHiaRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		SendRequestFileMgr sentReqMgr = new SendRequestFileMgr();
		String requestPkIdList = null;
		List<String> requestPkIdStringArray;
		ArrayList<Integer> requestPkIdArray = new ArrayList<Integer>();
		
		try
		{						
			requestPkIdList = Utiles.getParameter(req, "request_pk_id_list");
			requestPkIdStringArray = Arrays.asList(requestPkIdList.split(","));
			
			for(String reqPkId : requestPkIdStringArray) {
				requestPkIdArray.add(Integer.parseInt(reqPkId));
			}
			
			sentReqMgr.onFailRollbackRequestPkIdList(requestPkIdArray);
			
			ret.setSuccess(true);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al hacer el rollback de las peticiones de HIA -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
