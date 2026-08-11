package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.DataHeadersMgr;
import managers.OmvsMgr;
import managers.SentRequestsMgr;
import managers.send.SendRequestFileMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SendRequestFileFromWarrantModuleServlet
 */
public class SendRequestFileFromWarrantModuleServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
				
		Respuesta ret = new Respuesta();
		SendRequestFileMgr sendReqFileMgr = new SendRequestFileMgr();
		DataHeadersMgr dataHeaderMgr = new DataHeadersMgr();
		OmvsMgr omvMgr = new OmvsMgr();
		boolean isOmv = false;
		boolean isFteOmv = false;
		String generatedFile="";
		
		try
		{
			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);			
			
			//Recuperamos el CSP_ID de la peticion
			int cspId = dataHeaderMgr.getCspIdFromRequestPkId(sentRequestId);
			
			//Comprobamos si la operadora es Omv y si es de FTE
			isOmv = omvMgr.checkCspIsOmvFromCspId(cspId);
			isFteOmv = omvMgr.checkCspIsOmvFTEFromCspId(cspId);
			
			if(isOmv && isFteOmv && omvMgr.checkCatalogReqIsTraficoByPkId(sentRequestId)){
				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual de Orange");
				sendReqFileMgr.generateRequestPdf(req);
				generatedFile = sendReqFileMgr.generateRequestXml(req);

			}else if(isOmv){				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual");
				//En el caso de que sea una operadora virtual, generaremos un pdf en lugar de un xml.
				generatedFile = sendReqFileMgr.generateRequestPdf(req);

			}else{
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora host");
				//Llamamos al Manager que gestiona las nuevas peticiones
				generatedFile = sendReqFileMgr.generateRequestXml(req);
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
		catch (Throwable t) {
			errorLog("Throwable en "+getServletName()+" al enviar una nueva peticion RDHI -- "+ t.getMessage(), new Exception(t));
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
		
//		// TODO Auto-generated method stub
//		
//		Respuesta ret = new Respuesta();
//		
//		try
//		{
//			infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI");
//						
//			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
//			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
//			
//			//Llamamos al Manager que gestiona las nuevas peticiones
//			XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
//			String generatedFile = xmlGenerationMgr.generateXml(sentRequestId,req);
//			
//			Parametro paramGeneratedFile = new Parametro("generatedFile", generatedFile);
//			ret.addParametro(paramGeneratedFile);
//			
//			ret.setSuccess(true);
//		}
//		catch (RdhiCopyFileException e)
//		{
//			ret.setSuccess(false);
//			Parametro param = new Parametro("msg", "Error al copiar un xml. Por favor, p&oacute;ngase en contacto con el equipo de soporte.");
//			ret.addParametro(param);
//			
//			//Parametro que indica que hay que limpiar el formulario, al ser un error en la copia de ficheros
//			Parametro param2 = new Parametro("reloadForm", "true");
//			ret.addParametro(param2);
//			
//			errorLog("Error en clase "+getServletName()+" al copiar un xml -- "+ e.getMessage(),e);
//		}
//		catch (RdhiManagerException e)
//		{
//			ret.setSuccess(false);
//			Parametro param = new Parametro("msg", e.getMessage());
//			ret.addParametro(param);
//			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(),e);
//		}
//		finally
//		{
//			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
//		}
//		
		
	}
    
}
