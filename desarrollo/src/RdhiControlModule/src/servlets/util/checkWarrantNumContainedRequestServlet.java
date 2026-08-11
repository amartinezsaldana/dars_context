package servlets.util;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import managers.WarrantsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import customBeans.CustomWarrantsBean;

/**
 * Servlet implementation class checkWarrantNumContainedRequestServlet
 */
public class checkWarrantNumContainedRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		WarrantsMgr warrantsMgr = new WarrantsMgr();
		SentRequestsMgr sentReqMgr = new SentRequestsMgr();
		CustomWarrantsBean custWarrantBean = new CustomWarrantsBean();
		int sentRequestPkid =0;
		
		try
		{
			infoLog("-- Procedemos a comprobar el numero de peticiones del mandamiento.");
			Parametro validationParam = new Parametro ("mostrarMsg" ,"false");;
			String requestNumber = Utiles.getParameter(req, "request_number");
			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao =  warrantsMgr.getWarrantFromRequestNumber(requestNumber);
			custWarrantBean = warrantsMgr.getNumRequests(warrantDao.getWARRANT_ID_XML());
			
			sentRequestPkid = sentReqMgr.getSentRequestIdPKByRequestNumber(requestNumber);
			
			if(warrantDao.getNUM_CONTAINED_REQUESTS() == (custWarrantBean.getNUM_REQUESTS_DONE()+1) ){
				validationParam = new Parametro ("mostrarMsg" ,"true");
			}
			
			ret.addParametro(validationParam);
			Parametro reqPkId = new Parametro ("requestPkId" ,sentRequestPkid);
			ret.addParametro(reqPkId);
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" Error al comprobar el numero de peticiones del mandamiento -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

    

}
