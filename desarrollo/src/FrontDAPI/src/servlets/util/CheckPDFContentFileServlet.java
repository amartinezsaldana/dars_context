package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantAttachmentsMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class CheckPDFContentFileServlet
 */
public class CheckPDFContentFileServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try{

			WarrantAttachmentsMgr warrantAttMgr = new WarrantAttachmentsMgr();
			String rutaPDF = warrantAttMgr.checkIfWarrantFileExist(req, res);
			Parametro param = new Parametro("rutaPDF", rutaPDF);
			ret.addParametro(param);
			
			ret.setSuccess(true);
			//Parametro param = new Parametro()

		}catch(Exception er){
			errorLog("Error en clase "+getServletName()+" al cargar el PDF adjunto del mandamiento -- "+ er.getMessage(), er);
			ret.setSuccess(false);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}



}
