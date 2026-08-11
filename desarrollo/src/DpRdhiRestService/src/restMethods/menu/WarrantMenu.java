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
 * Rest para la generacion y visualizacion de los submenus del grid
 * 
 * @author Inés
 */
@Path(value="/warrantMenu")
public class WarrantMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public WarrantMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("warrantMenu -- Inicio");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VER_PENDIENTES,roleName)){
    			mer.addElement("t_el_2", "Pendientes", "", Utiles.readConfig("url_warrantMenu")+"WarrantManagementModule/index.jsp", "warrantg1", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VER_TRAMITADOS,roleName)){
    			mer.addElement("t_el_2", "Tramitados", "", Utiles.readConfig("url_warrantMenu")+"WarrantManagementModule/index.jsp", "warrantg2", false);
    		}
	    	String ret = mer.getElementsResponse();
	    	log.infoLog("warrantMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(WarrantMenu.class, "warrantMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}