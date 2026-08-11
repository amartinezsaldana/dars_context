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

@Path(value="/facebookMenu")

public class FacebookMenu {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public FacebookMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("UAHMenu -- Inicio --");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		mer.addElement("t_el_1", "OSINT", "", Utiles.readConfig("url_facebook")+"FacebookModule/FacebookOSINT.jsp", "facebook_menu", false);
    		mer.addElement("t_el_1", "Relacion entre perfiles", "", Utiles.readConfig("url_facebook")+"FacebookModule/FacebookComun.jsp", "facebook_menu", false);
    		mer.addElement("t_el_1", "Informacion de un objetivo", "", Utiles.readConfig("url_facebook")+"FacebookModule/FacebookObjetivo.jsp", "facebook_menu", false);
    		mer.addElement("t_el_1", "Otros", "", Utiles.readConfig("url_facebook")+"FacebookModule/FacebookMultiples.jsp", "facebook_menu", false);
    		mer.addElement("t_el_1", "Perfiles descargados", "", Utiles.readConfig("url_facebook")+"FacebookModule/FacebookNeo4j.jsp", "facebook_menu", false);
    		String ret = mer.getElementsResponse();
	    	log.infoLog("FacebookMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(FacebookMenu.class, "FacebookMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
