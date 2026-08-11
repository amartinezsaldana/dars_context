package servlets.search;

import java.io.File;

import hibernateBeans.AdditionalAttachmentsBean;

import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import customDaos.CustomAdditionalAttachmentDAO;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SearchAdditionalAttachmentIdServlet
 */
public class SearchAdditionalAttachmentIdServlet extends AbstractServlet implements Servlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		CustomAdditionalAttachmentDAO customAdditionalAttachmentDAO = new CustomAdditionalAttachmentDAO();
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la búsqueda del AdditionalAttachment a descargar");
			
			int additionalAttachmentId = Utiles.getParameterInt(req, "additionalAttachmentId");
			String querySentRequest = customAdditionalAttachmentDAO.getSelectById(additionalAttachmentId);
			AdditionalAttachmentsBean beans = (AdditionalAttachmentsBean) customAdditionalAttachmentDAO.getBeanObject(querySentRequest, 0);
			if(beans.getADDITIONAL_ATTACHMENT_PATH() == null || "".equals(beans.getADDITIONAL_ATTACHMENT_PATH()) || !new File(beans.getADDITIONAL_ATTACHMENT_PATH()).exists()){
				ret.setSuccess(false);
				Parametro noAttachFound = new Parametro ("notExist", "true");
				ret.addParametro(noAttachFound);
				return;
			}
			else if(beans.getADDITIONAL_ATTACHMENT_ID()!=0){
				Parametro paramAtachmentId = new Parametro ("attachmentId" , beans.getADDITIONAL_ATTACHMENT_ID());
				ret.addParametro(paramAtachmentId);
				ret.setSuccess(true);
			}
			else {
				//Si no encontramos un attachmente devolvemos un success false, para procesarlo en js y mostrar un mensaje al usuario.
				//Si no encontramos un attachmente devolvemos un success false, para procesarlo en js y mostrar un mensaje al usuario.
				ret.setSuccess(false);
				Parametro noAttachFound = new Parametro ("noAttachmentFound", "true");
				ret.addParametro(noAttachFound);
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
