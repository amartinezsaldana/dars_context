package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import managers.PreAlta.PreAltaMgr;
import managers.PreAlta.PreAltaRequestMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class InsertPreAltaRequestServlet
 */
public class InsertPreAltaRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la insercion managers.PreAlta a la BBDD de RDHI");
			
			PreAltaRequestMgr preAltaReqMgr = new PreAltaRequestMgr();
			PreAltaMgr preAltaMgr = new PreAltaMgr();
			int prealtaRequestId = preAltaMgr.insertPreAltaRequest(req);
			
			infoLog("La Pre-Alta request introducida en BBDD lleva el id: " + prealtaRequestId);
						
			JSONObject json = preAltaReqMgr.getJsonPreAltaReqData(prealtaRequestId);
			
			Parametro jarrayParam = new Parametro("jsonPreAltaReqData", json.toString());
			ret.addParametro(jarrayParam);
			ret.setSuccess(true);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" managers.PreAlta de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
