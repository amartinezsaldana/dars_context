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

@Path(value="/preAltasMenu")
public class PreAltasMenu {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public PreAltasMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("PreAltasMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_CREAR,roleName)){
	    		mer.addElement("t_el_1", "Crear Solicitud de Pre-Alta", "", Utiles.readConfig("url_preAltas")+"RdhiPreAltaModule/indexDpIntegration.jsp", "prealtap1", false);
    		}
	    	if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_VER_TODAS,roleName)){
				mer.addElement("t_el_2", "Solicitudes de Pre-Alta", "", Utiles.readConfig("url_preAltas")+"RdhiPreAltaModule/indexDpIntegration.jsp", "prealtag1", false);
    		}
    		String ret = mer.getElementsResponse();
	    	log.infoLog("PreAltasMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(PreAltasMenu.class, "preAltasMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
