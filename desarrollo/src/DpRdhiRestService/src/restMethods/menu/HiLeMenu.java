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

@Path(value="/hiLeMenu")
public class HiLeMenu {

	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	public HiLeMenu() {

	}
	
	@GET
	@Produces(value="application/json")
	@Path(value="{roleName}")
	public String getList(@PathParam("roleName") String roleName) throws JSONException {
		log.infoLog("HiLeMenu -- Inicio -- rol : "+ roleName);
		try {
			MenuElementResponse mer = new MenuElementResponse();
			
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_CREAR,roleName)){
				mer.addElement("t_el_1", "Crear evidencia legal", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "lef1", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_VER_TODAS,roleName)){
				mer.addElement("t_el_2","Todas", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "leg1", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_VER_TODAS,roleName)){
				mer.addElement("t_el_2","En Curso", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "leg2", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_VER_TODAS,roleName)){
				mer.addElement("t_el_2","Pendientes", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "leg3", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_VER_TODAS,roleName)){
				mer.addElement("t_el_2","Finalizadas", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "leg4", false);
			}
			if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_VER_TODAS,roleName)){
				mer.addElement("t_el_2","Fallidas", "", Utiles.readConfig("url_le")+"RdhiLeControlModule/indexDpIntegration.jsp", "leg5", false);
			}

			String ret = mer.getElementsResponse();
			log.infoLog("HiLeMenu -- Fin");
			return ret;
		} catch (Exception e) {
			GenericResponse res = new GenericResponse();
			res.setKOResponse(e.getMessage());

			logError.errorLog(HiLeMenu.class, "HiLeMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
	}
}
