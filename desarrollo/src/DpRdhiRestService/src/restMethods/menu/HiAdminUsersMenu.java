package restMethods.menu; 

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import managers.UsersHiMgr;

import org.json.JSONException;

import restResponses.MenuElementResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.constants.ADConstants;

/**
 * Rest para la administracion de usuarios
 * 
 * @author Alvaro
 */
@Path(value="/hiAdminUsersMenu")
public class HiAdminUsersMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public HiAdminUsersMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("hiAdminUsersMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_VER_ADMIN_PERMISOS,roleName)){
    			mer.addElement("t_el_3", "Gestion de permisos", "", Utiles.readConfig("url_adminUser")+"UserManagementModule/indexDpIntegration.jsp", "aump1", false);
    		}
    		String ret = mer.getElementsResponse();
	    	log.infoLog("hiAdminUsersMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(HiAdminUsersMenu.class, "hiAdminUsersMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
