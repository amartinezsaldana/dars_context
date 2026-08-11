package servlets.utils;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import hibernateBeans.SentRequestsBean;
import hibernateRspWithControlBeans.WarrantsBean;
import managers.WarrantsMgr;
import managers.lock.LockItemControlMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class UnlockWarrantsServlet
 */
public class UnlockWarrantsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		LockItemControlMgr lockMgr = new LockItemControlMgr();
		String warrantPkIdList = null;
		String userName = null;
		
		try
		{						
			warrantPkIdList = Utiles.getParameter(req, "warrant_pk_id_list");
			userName = Utiles.getParameter(req, "user_name");
			
			lockMgr.UnlockWarrants(warrantPkIdList, userName);
			
			ret.setSuccess(true);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al desbloquear los Mandamientos -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
