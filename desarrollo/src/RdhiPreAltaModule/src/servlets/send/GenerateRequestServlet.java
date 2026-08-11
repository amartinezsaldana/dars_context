package servlets.send;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.OmvsMgr;
import managers.UserSessionMgr;
import managers.PreAlta.HIARequestsMgr;
import managers.send.SendRequestFileMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GenerateRequestServlet
 */
public class GenerateRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		String userRoleName = null;
		HIARequestsMgr hiaRequestsMgr = new HIARequestsMgr();
		SendRequestFileMgr sentReqMgr = new SendRequestFileMgr();
		OmvsMgr omvMgr = new OmvsMgr();
		try
		{
			infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI que proviene de la PREALTA");
						
			//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
			int prealtaRequestId = Utiles.getParameterInt(req, "prealtaRequestId");
		
			boolean isOmv = Boolean.parseBoolean(Utiles.getParameter(req, "is_omv"));
			boolean isFteOmv = Boolean.parseBoolean(Utiles.getParameter(req, "is_fte"));
			String generatedFile="";
			
			if(isOmv && isFteOmv && omvMgr.checkCatalogReqIsTraficoByPkId(sentRequestId)){
				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual de Orange desde el modulo de preAltas");
				sentReqMgr.generateRequestPdf(req);
				generatedFile = sentReqMgr.generateRequestXml(req);

			}else if(isOmv){				
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora virtual desde el modulo de preAltas");
				//En el caso de que sea una operadora virtual, generaremos un pdf en lugar de un xml.
				generatedFile = sentReqMgr.generateRequestPdf(req);

			}else{
				infoLog("-- Procedemos a realizar el envio de una nueva peticion RDHI para una operadora host desde el modulo de preAltas");
				//Llamamos al Manager que gestiona las nuevas peticiones
				generatedFile = sentReqMgr.generateRequestXml(req);
			}
			
			userRoleName = UserSessionMgr.getUserRoleName(req);
			//BorrComent al probar el correcto funcionamiento de las acciones
//			String roleSAdmin = Utiles.readConfig("RolSuperAdmin", "DwmsConfig");
//			String roleAdmin = Utiles.readConfig("RolAdmin", "DwmsConfig");
//			if((null != roleSAdmin && !roleSAdmin.isEmpty() && roleSAdmin.equalsIgnoreCase(userRoleName)) || (null != roleAdmin && !roleAdmin.isEmpty() && roleAdmin.equalsIgnoreCase(userRoleName))) {
//				hiaRequestsMgr.updatePrealtaRequestStatus(prealtaRequestId, Constants.PREALTA_REQUEST_GENERADA);
//			}
			
			hiaRequestsMgr.updatePrealtaRequestStatus(prealtaRequestId, Constants.PREALTA_REQUEST_GENERADA);
			
			Parametro paramGeneratedFile = new Parametro("generatedFile", generatedFile);
			ret.addParametro(paramGeneratedFile);
			infoLog(" ---- Archivo generado correctamente!!!! ");
			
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
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(),e);
		}
		catch(Exception e){
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}


}
