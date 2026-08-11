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
 * Rest para la generacion y visualizacion de peticiones HIA/HIB
 */
@Path(value="/hi1Menu")
public class Hi1Menu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public Hi1Menu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("hi1Menu -- Inicio");
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CREAR,roleName)){
				mer.addElement("t_el_1", "Crear Solicitudes", "", Utiles.readConfig("url_hi1")+"Hi1ControlModule/index.jsp", "hi1f1", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_TODAS,roleName)){
				mer.addElement("t_el_2", "Todas las solicitudes", "", Utiles.readConfig("url_hi1")+"Hi1ControlModule/index.jsp", "hi1g1", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_PENDIENTES,roleName)){
				mer.addElement("t_el_2", "Pendientes", "", Utiles.readConfig("url_hi1")+"Hi1ControlModule/index.jsp", "hi1g2", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_ACTIVAS,roleName)){
				mer.addElement("t_el_2", "Activas", "", Utiles.readConfig("url_hi1")+"Hi1ControlModule/index.jsp", "hi1g3", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_RECHAZADAS,roleName)){
				mer.addElement("t_el_2", "Rechazadas", "", Utiles.readConfig("url_hi1")+"Hi1ControlModule/index.jsp", "hi1g4", false);
			}
			
    		String ret = mer.getElementsResponse();
	    	log.infoLog("hi1Menu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(Hi1Menu.class, "hi1Menu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    	
    }
//
//    @GET
//    @Produces(value="text/plain")
//    @Path(value="{id}")
//    public String getPropety(@PathParam("id") int id) {
//    	if (id > -1 && id < list.length -1) {
//            return list[id];
//        }
//        else {
//            return "Name Not Found";
//        }
//
//    }
//    
//    @GET
//    @Produces(value="text/html")
//    @Path(value="html")
//    public String getHTMLList()
//    {
//    	return "<html><body><p><b>Hello</b></body></html>";
//    }
//    
//    @POST
//    @Produces(value="text/html")
//    @Path(value="form")
//    public String handlePost(@PathParam("name") String name,@PathParam("age") int age)
//    {
//    	return "<html><body><p>name: " + name + "<p>age: " + age;
//    }

}
