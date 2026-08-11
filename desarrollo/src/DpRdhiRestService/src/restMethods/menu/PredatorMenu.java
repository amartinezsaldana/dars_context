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

@Path(value="/predatorMenu")

public class PredatorMenu {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public PredatorMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("UAHMenu -- Inicio --");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		mer.addElement("t_el_1", "Predator Menu", "", Utiles.readConfig("url_facebook")+"PredatorModule/index.jsp", "predator_menu", false);
    		mer.addElement("t_el_1", "Predator Alertas", "", Utiles.readConfig("url_facebook")+"PredatorModule/alertas.jsp", "predator_menu", false);
    		String ret = mer.getElementsResponse();
	    	log.infoLog("Predator Menu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(TwitterMenu.class, "Predator Menu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
