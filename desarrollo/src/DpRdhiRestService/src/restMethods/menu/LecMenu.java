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
 * Rest para la generacion y visualizacion de peticiones HIA/HIB
 * 
 * @author Alvaro
 */
@Path(value="/lecMenu")
public class LecMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public LecMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("lecMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
    		mer.addElement("t_el_1","Crear Peticiones Lecrim", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecCreateForm", false);
    		mer.addElement("t_el_2","Todas las peticiones", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecGridAll", false);
    		mer.addElement("t_el_2","Peticiones abiertas", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecGridOpen", false);
    		mer.addElement("t_el_2","Peticiones en tramite", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecGridConfirm", false);
    		mer.addElement("t_el_2","Peticiones rechazadas", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecGridReject", false);
    		mer.addElement("t_el_2","Peticiones cerradas", "", Utiles.readConfig("url_lec")+"LECControlModule/lecIndex.jsp", "lecGridClose", false);

    		String ret = mer.getElementsResponse();
	    	log.infoLog("lecMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());

	    	logError.errorLog(LecMenu.class, "lecMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
    
}
