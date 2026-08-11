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
 * 
 * @author Alvaro
 */
@Path(value="/hiMenu")
public class HiMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public HiMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("hiMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_CREAR_PET,roleName)){
    			mer.addElement("t_el_1", "Crear solicitudes", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiaf1", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_TODAS,roleName)){
    			mer.addElement("t_el_2","Todas las solicitudes", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiag1", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_PENDIENTES,roleName)){
    			mer.addElement("t_el_2","Pendientes", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiag2", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_TRAMITADAS,roleName)){
    			mer.addElement("t_el_2","Tramitadas", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiag3", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_ACTIVAS,roleName)){
    			mer.addElement("t_el_2","Activas", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiag4", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_RECHAZADAS,roleName)){
    			mer.addElement("t_el_2","Rechazadas", "", Utiles.readConfig("url_hia")+"RdhiControlModule/indexDpIntegration.jsp", "hiag5", false);
    		}
    		
    		String ret = mer.getElementsResponse();
	    	log.infoLog("hiMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());

	    	logError.errorLog(HiMenu.class, "hiMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
}
