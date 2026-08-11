package servlets.send;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CancelRequestsMgr;
import managers.HistoricalFlowStateMgr;
import managers.XmlGenerationMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class SendCancelRequestServlet
 */
public class SendCancelRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
      
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el envio de una petición de cancelación");
						
			//Recogemos de la peticion el Id de la Peticion de cancelacion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			int cancelRequestId = Utiles.getParameterInt(req, "cancel_request_id",0);
			
			//Llamamos al Manager que gestiona las nuevas peticiones
			XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
			String generatedFile = xmlGenerationMgr.generateCancelXml(cancelRequestId);
			
			CancelRequestsMgr cancelRequestsMgr = new CancelRequestsMgr();
			int sentRequestId =  cancelRequestsMgr.obtainSentRequestIdToCancel(cancelRequestId);
			
			String userId = (String) Utiles.getSessionAttribute(req,Constants.USERNAME);

			new HistoricalFlowStateMgr().updateHistoricalStatusByFlowState(sentRequestId, Constants.CANCEL_SENT_STATE, userId, generatedFile,AuditConstants.HIA_MODULE);
			
			Parametro paramGeneratedFile = new Parametro("generatedFile", generatedFile);
			ret.addParametro(paramGeneratedFile);
			
			Parametro sentRequestIdCancelled = new Parametro("sentRequestId", sentRequestId);
			ret.addParametro(sentRequestIdCancelled);
			
			ret.setSuccess(true);
		}
		catch (RdhiCopyFileException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al copiar un xml. Por favor, p&oacute;ngase en contacto con el equipo de soporte.");
			ret.addParametro(param);
			
			//Parametro que indica que hay que limpiar el formulario, al ser un error en la copia de ficheros
			Parametro param2 = new Parametro("reloadForm", "true");
			ret.addParametro(param2);
			
			errorLog("Error en clase "+getServletName()+" al copiar un xml -- "+ e.getMessage(),e);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una petición de cancelación -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
