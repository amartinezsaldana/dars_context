package servlets.save;

import hibernateBeans.AdHierarchyNodesBean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.ADDBMgr;
import managers.UserSessionMgr;
import managers.PreAlta.HIARequestsMgr;
import managers.PreAlta.PreAltaMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SaveNewHIAPetitionServlet
 */
public class SaveNewHIAPetitionServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		HIARequestsMgr hiaRequestsMgr = new HIARequestsMgr();
		String userName = null;
		String userRoleName = null;
		
		try {
			
			infoLog("--- Procedemos a guardar las peticiones HIA que provienen de la Prealta_REQUEST");

			int prealtaRequestId = Utiles.getParameterInt(req, "prealtaRequestId");
			int prealtaId = Utiles.getParameterInt(req, "prealtaId");
			int warrantId = Utiles.getParameterInt(req, "idWarrant");
			int warrantAttachmentId = Utiles.getParameterInt(req, "warrantAttachmentId");
			
			//Cogemos el codigo de grupo seleccionado por el usuario en la generacion de la preAlta.
			String codGrupo = Utiles.getParameter(req, "user_cod_grupo");
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			if(null != UserSessionMgr.getUserName(req) && !UserSessionMgr.getUserName(req).isEmpty()){
				userRoleName = UserSessionMgr.getUserRoleName(req);
				userName = UserSessionMgr.getUserName(req);
			}
				
			int sentRequestPkId = hiaRequestsMgr.insertSentRequestFromPrealta(prealtaRequestId, prealtaId, warrantId, codGrupo, warrantAttachmentId, userRoleName, userName, ADHNodeId);
			
			//BorrComent al probar el correcto funcionamiento de las acciones
//			String rolGestorUsuarios = Utiles.readConfig("RolGestorUsuarios", "DwmsConfig");
//			String rolOperador = Utiles.readConfig("RolOperador", "DwmsConfig");
//			if((null != rolGestorUsuarios && !rolGestorUsuarios.isEmpty() && rolGestorUsuarios.equalsIgnoreCase(userRoleName)) || (null != rolOperador && !rolOperador.isEmpty() && rolOperador.equalsIgnoreCase(userRoleName))) {
//				hiaRequestsMgr.updatePrealtaRequestStatus(prealtaRequestId, Constants.PREALTA_REQUEST_GENERADA);
//			}
			
			hiaRequestsMgr.updatePrealtaRequestStatus(prealtaRequestId, Constants.PREALTA_REQUEST_GENERADA);
			
			if (sentRequestPkId != 0){	
				PreAltaMgr prealtaMgr = new PreAltaMgr();
				prealtaMgr.checkPrealtaId(prealtaId);
				Parametro param = new Parametro("sentRequestPkId", sentRequestPkId);
				ret.addParametro(param);
				ret.setSuccess(true);
			} else {
				ret.setSuccess(false);
			}
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva peticion HIA");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva peticion HIA -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar una nueva peticion HIA");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar una nueva peticion HIA -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
