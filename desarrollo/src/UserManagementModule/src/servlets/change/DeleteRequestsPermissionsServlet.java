package servlets.change;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.Hi1RequestsTreeMgr;
import managers.SentRequestsTreeMgr;
import managers.UserReqPermissionsMgr;
import managers.UserSessionMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import exceptions.RdhiManagerException;

/**
 * Servlet implementation class DeleteRequestsPermissionsServlet
 */
public class DeleteRequestsPermissionsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		
		try
		{
			int elementId = Utiles.getParameterInt(req, "elementId");  //Obtenemos el RequestNumber de la peticion que queremos eliminar
			String selectedUser = Utiles.getParameter(req, "selectedUserName", "");
			int level = Utiles.getParameterInt(req, "nodeLevel");
			int isExtraPerm = Utiles.getParameterInt(req, "extraPerm");
			String elementName = Utiles.getParameter(req, "elementName", "");
			String connectedUserName = UserSessionMgr.getUserName(req);
			String connectedUserGroup = UserSessionMgr.getCodGrupo(req);
			
			UserReqPermissionsMgr userReqPermissionsMgr = new UserReqPermissionsMgr();
			
			if (Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")) == level){
				SentRequestsTreeMgr sentRequestsTreeMgr = new SentRequestsTreeMgr();
				sentRequestsTreeMgr.deleteExtraPermissions(selectedUser, isExtraPerm, elementId, connectedUserName, connectedUserGroup);
				//ILC
				Hi1RequestsTreeMgr hi1RequestsTreeMgr = new Hi1RequestsTreeMgr();
				hi1RequestsTreeMgr.deleteExtraPermissions(selectedUser, isExtraPerm, elementId, connectedUserName, connectedUserGroup);
				
			}
			else if (Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig")) == level){
				SentRequestsTreeMgr sentRequestsTreeMgr = new SentRequestsTreeMgr();
				sentRequestsTreeMgr.deleteExtraPermissions(selectedUser, isExtraPerm, elementId, connectedUserName, connectedUserGroup);
			}
			else if (Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig")) == level){
				Hi1RequestsTreeMgr hi1RequestsTreeMgr = new Hi1RequestsTreeMgr();
				hi1RequestsTreeMgr.deleteExtraPermissions(selectedUser, isExtraPerm, elementId, connectedUserName, connectedUserGroup);
			}
			else if (Integer.parseInt(Utiles.readConfig("LevelCDReq", "DwmsConfig")) == level){
				infoLog("-- Procedemos a cambiar los permisos para la petición "+elementId+" para el usuario "+selectedUser);
				userReqPermissionsMgr.deleteSentRequestsPermissions(elementId, selectedUser, connectedUserName, connectedUserGroup);
			}
			else if (Integer.parseInt(Utiles.readConfig("LevelIlcReq", "DwmsConfig")) == level){
				infoLog("-- Procedemos a cambiar los permisos para la petición "+elementId+" para el usuario "+selectedUser);
				userReqPermissionsMgr.deleteHi1RequestsPermissions(elementId, selectedUser, connectedUserName, connectedUserGroup);
			}
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al asignar permisos -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
