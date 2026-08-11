package servlets.delete;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AdditionalAttachmentsMgr;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteAttachmentsListServlet
 */
public class DeleteAttachmentsListServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		int attachId = 0;
		try{	
			infoLog("--> Procedemos al borrado de los adjuntos de las peticiones eliminadas del grid");
			attachId = Utiles.getParameterInt(req, "attach_id");
			AdditionalAttachmentsMgr aAttMgr = new AdditionalAttachmentsMgr();
			aAttMgr.deleteAdditionalAttachmentFiles(attachId);
			ret.setSuccess(true);
		}
		catch (RdhiManagerException mgrE){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al borrar los adjuntos de la peticion de la BBDD para el adjunto:"+attachId+ "-- "+ mgrE.getMessage(),mgrE);
		}catch(IOException ioEx){
			errorLog("Error en clase "+getServletName()+" al borrar los ficheros adjuntos de la peticion del sistemapara el adjunto:"+attachId+"-- "+ ioEx.getMessage(),ioEx);
		}
		catch (Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al borrar los adjuntos de la peticion -- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
