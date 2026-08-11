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

@Path(value="/MetadataPictureMenu")

public class MetadataPictureMenu {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public MetadataPictureMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("MetadataMenu -- Inicio --");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		mer.addElement("t_el_1", "Imagenes", "", Utiles.readConfig("url_facebook")+"PictureMetadataExtractModule/MetadataExtractor.jsp", "metadata_menu", false);
    		String ret = mer.getElementsResponse();
	    	log.infoLog("MetadataMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(MetadataPictureMenu.class, "preAltasMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}