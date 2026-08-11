package restMethods.menu; 

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import org.json.JSONException;

import restResponses.MenuElementResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;

/**
 * Rest para la administracion de usuarios
 * 
 * @author Alvaro
 */
@Path(value="/hiAdminLEAsMenu")
public class HiAdminLEAsMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public HiAdminLEAsMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("hiAdminLEAsMenu -- Inicio");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase("DGP")){
    			mer.addElement("t_el_3", "Gestion de LEAS", "", Utiles.readConfig("url_adminLEAs")+"LEAManagementModule/indexDpIntegration.jsp", "aLp1", false);
    		}
    		String ret = mer.getElementsResponse();
	    	log.infoLog("hiAdminLEAsMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(HiAdminLEAsMenu.class, "hiAdminLEAsMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
