package servlets.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import hibernateBeans.SentRequestsBean;
import hibernateRspWithControlBeans.WarrantsBean;
import managers.WarrantsMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetHiaRequestsFromWarrantServlet
 */
public class GetHiaRequestsFromWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
		ArrayList<Integer> hiaRequestPkIdArray = new ArrayList<Integer>();
		String requestPkIdList = null;
		
		try
		{						
			int warrantPkId = Utiles.getParameterInt(req, "warrant_pk_id"); 
			infoLog("-- Procedemos a recuperar las peticiones de HIA del Mandamiento "+warrantPkId);

			Vector<SentRequestsBean> hiaRequests = warrantModuleMgr.getHiaRequestsToConfirm(warrantPkId);
			
			for(SentRequestsBean hiaReq: hiaRequests) {
				hiaRequestPkIdArray.add(hiaReq.getSENT_REQUEST_PK_ID());
			}
			
			requestPkIdList = Arrays.toString(hiaRequestPkIdArray.toArray()).replace("[", "").replace("]", "").replaceAll("\\s+","");
			
			Parametro param = new Parametro("request_pk_id_list", requestPkIdList);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar la lista de peticiones de HIA del Mandamiento -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
