package servlets.search;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import managers.Reception.WithControl.GeneratedExcelsWithControlMgr;
import net.sf.json.JSONArray;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SearchResponsesAttachmentServlet
 */
public class SearchResponsesGeneratedExcelServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la busqueda de los excels de las respuestas de la peticion");
			
			String requestNumber = Utiles.getParameter(req, "requestNumber");		
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			int sentRequestPKId = sentReqMgr.getSentRequestIdPKByRequestNumber(requestNumber);
			GeneratedExcelsWithControlMgr genExcelMgr = new GeneratedExcelsWithControlMgr();
			JSONArray jsonArray = genExcelMgr.getExcelListBySentRequestPKId(sentRequestPKId);
			
			
			if(jsonArray!=null && !jsonArray.isEmpty()){			
			Parametro responsesExcelIdList = new Parametro ("excelIdList" ,jsonArray.toString());
			ret.setSuccess(true);
			ret.addParametro(responsesExcelIdList);
			}
			else{
				//Si no encontramos un excel devolvemos un success false, para procesarlo en js y mostrar un mensaje al usuario.
				ret.setSuccess(false);
				Parametro noExcelFound = new Parametro ("noExcelFound", "true");
				ret.addParametro(noExcelFound);
			}
			Parametro sentRequestId = new Parametro ("sentRequestId" ,sentRequestPKId);
			ret.addParametro(sentRequestId);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al obtener el excel de la BBDD de RDHI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al obtener el excel de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}

}
