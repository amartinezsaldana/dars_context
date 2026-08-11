package servlets.search;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AdditionalAttachmentsMgr;
import managers.SentRequestsMgr;
import net.sf.json.JSONArray;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SearchResponsesAttachmentServlet
 */
public class SearchResponsesAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la búsqueda de los adjuntos de las respuestas de la petición");
			
			String requestNumber = Utiles.getParameter(req, "requestNumber");		
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			int sentRequestPKId = sentReqMgr.getSentRequestIdPKByRequestNumber(requestNumber);
			AdditionalAttachmentsMgr attachMgr = new AdditionalAttachmentsMgr();
			JSONArray jsonArray = attachMgr.getAttachMentListBySentRequestPKId(sentRequestPKId);
			
			
			if(jsonArray!=null && !jsonArray.isEmpty()){			
			Parametro responsesAttachList = new Parametro ("attachmentsIdList" ,jsonArray.toString());
			ret.setSuccess(true);
			ret.addParametro(responsesAttachList);
			}
			else{
				//Si no encontramos un attachmente devolvemos un success false, para procesarlo en js y mostrar un mensaje al usuario.
				ret.setSuccess(false);
				Parametro noAttachFound = new Parametro ("noAttachFound", "true");
				ret.addParametro(noAttachFound);
			}
			Parametro sentRequestId = new Parametro ("sentRequestId" ,sentRequestPKId);
			ret.addParametro(sentRequestId);
			
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al obtener el adjunto de la BBDD de RDHI");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al obtener el adjunto de la BBDD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}

}
