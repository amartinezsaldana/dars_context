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

@Path(value="/geoIpMenu")

public class GeoIpMenu {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public GeoIpMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("GEOIPMenu -- Inicio --");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		mer.addElement("t_el_1", "Geo IP", "", Utiles.readConfig("url_geoip")+"GeoIp/geoip.jsp", "GeoIpMenu", false);
    		mer.addElement("t_el_1", "Geo Relational", "", Utiles.readConfig("url_geoip")+"RelationGeoIp/relationalgeoip.jsp", "GeoIpMenu", false);
    		String ret = mer.getElementsResponse();
	    	log.infoLog("GeoIpMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(GeoIpMenu.class, "preAltasMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
