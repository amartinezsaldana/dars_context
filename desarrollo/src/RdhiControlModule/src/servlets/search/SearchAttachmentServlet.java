package servlets.search;

import hibernateDaos.SentRequestsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import customDaos.CustomSentRequestsDAO;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SearchAttachmentServlet
 */
public class SearchAttachmentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		CustomSentRequestsDAO customSentRequestsDAO = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la búsqueda del attachment a descargar");
			
			String requestNumber = Utiles.getParameter(req, "requestNumber");
			customSentRequestsDAO.setREQUEST_NUMBER(requestNumber);
			String querySentRequest = customSentRequestsDAO.getSelectFromRequestNumber(requestNumber);
			sentReqDao.getBean(null, querySentRequest, 0);
			
			if(sentReqDao.getADDITIONAL_ATTACHMENT_ID()!=0){
			Parametro paramAtachmentId = new Parametro ("attachmentId" ,sentReqDao.getADDITIONAL_ATTACHMENT_ID());
			ret.addParametro(paramAtachmentId);
				ret.setSuccess(true);
			}
			else{
				//Si no encontramos un attachmente devolvemos un success false, para procesarlo en js y mostrar un mensaje al usuario.
				ret.setSuccess(false);
			}
			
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
