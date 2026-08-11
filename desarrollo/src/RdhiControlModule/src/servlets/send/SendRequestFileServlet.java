package servlets.send;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.OmvsMgr;
import managers.send.SendRequestFileMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SendRequestFileServlet
 */
public class SendRequestFileServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		SendRequestFileMgr sentReqMgr = new SendRequestFileMgr();
		OmvsMgr omvMgr = new OmvsMgr();
		try
		{
			boolean isOmv = Boolean.parseBoolean(Utiles.getParameter(req, "is_omv"));
			boolean isFteOmv = Boolean.parseBoolean(Utiles.getParameter(req, "is_fte"));
			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
			String generatedFile="";
			
			if(isOmv && isFteOmv && omvMgr.checkCatalogReqIsTraficoByPkId(sentRequestId)){
				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual de Orange");
				sentReqMgr.generateRequestPdf(req);
				generatedFile = sentReqMgr.generateRequestXml(req);

			}else if(isOmv){				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual");
				//En el caso de que sea una operadora virtual, generaremos un pdf en lugar de un xml.
				generatedFile = sentReqMgr.generateRequestPdf(req);

			}else{
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora host");
				//Llamamos al Manager que gestiona las nuevas peticiones
				generatedFile = sentReqMgr.generateRequestXml(req);
			}
			Parametro paramGeneratedFile = new Parametro("generatedFile", generatedFile);
			ret.addParametro(paramGeneratedFile);

			ret.setSuccess(true);
		}
		catch (RdhiCopyFileException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al copiar un fichero. Por favor, p&oacute;ngase en contacto con el equipo de soporte.");
			ret.addParametro(param);
			
			//Parametro que indica que hay que limpiar el formulario, al ser un error en la copia de ficheros
			Parametro param2 = new Parametro("reloadForm", "true");
			ret.addParametro(param2);
			
			errorLog("Error en clase "+getServletName()+" al copiar un fichero -- "+ e.getMessage(),e);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(),e);
		}
		catch(Exception e){
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(),e);
		}
		catch(Throwable e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(), new Exception(e));
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

 
}
