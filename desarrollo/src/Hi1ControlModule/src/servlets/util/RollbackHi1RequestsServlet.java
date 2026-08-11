package servlets.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import hibernateBeans.SentRequestsBean;
import hibernateRspWithControlBeans.WarrantsBean;
import managers.WarrantsMgr;
import managers.hi1.Hi1RequestsFileMgr;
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
public class RollbackHi1RequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		Hi1RequestsFileMgr hi1ReqMgr = new Hi1RequestsFileMgr();
		String hi1RequestPkIdList = null;
		List<String> hi1RequestPkIdStringArray;
		ArrayList<Integer> hi1RequestPkIdArray = new ArrayList<Integer>();
		
		try
		{						
			hi1RequestPkIdList = Utiles.getParameter(req, "hi1_request_pk_id_list");
			hi1RequestPkIdStringArray = Arrays.asList(hi1RequestPkIdList.split(","));
			
			for(String reqPkId : hi1RequestPkIdStringArray) {
				hi1RequestPkIdArray.add(Integer.parseInt(reqPkId));
			}
			
			hi1ReqMgr.onFailRollbackHi1RequestPkIdList(hi1RequestPkIdArray);
			
			ret.setSuccess(true);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al hacer el rollback de las peticiones de HI1 -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
