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
@Path(value="/oficioMenu")
public class OficioMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public OficioMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("OficioMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
    		mer.addElement("t_el_2","Todos los Oficios", "", Utiles.readConfig("url_oficio")+"LECControlModule/oficioIndex.jsp", "oficioGridAll", false);
    		mer.addElement("t_el_2","Oficios Pendientes", "", Utiles.readConfig("url_oficio")+"LECControlModule/oficioIndex.jsp", "oficioGridPendientes", false);
    		mer.addElement("t_el_2","Oficios Tramitados", "", Utiles.readConfig("url_oficio")+"LECControlModule/oficioIndex.jsp", "oficioGridTramitados", false);
    		
    		String ret = mer.getElementsResponse();
	    	log.infoLog("OficioMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());

	    	logError.errorLog(OficioMenu.class, "OficioMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
    
}
