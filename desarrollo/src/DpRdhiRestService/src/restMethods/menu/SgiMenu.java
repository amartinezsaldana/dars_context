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
@Path(value="/sgiMenu")
public class SgiMenu {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public SgiMenu() {
    	
    }
    
    @GET
    @Produces(value="application/json")
    @Path(value="{roleName}")
    public String getList(@PathParam("roleName") String roleName) throws JSONException {
    	log.infoLog("sgiMenu -- Inicio -- rol : "+ roleName);
    	try {
    		MenuElementResponse mer = new MenuElementResponse();
    		/*FIXME, habilitar el nodo una vez este definido el formulario de creación de los distintos tipos de incidencia*/
    		/*if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR,roleName)){
    			mer.addElement("t_el_1", "Crear incidencias", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiCreateForm", false);
    		}*/
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TODAS,roleName)){
    			mer.addElement("t_el_2","Todas las incidencias", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridAll", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_ABIERTAS,roleName)){
    			mer.addElement("t_el_2","Incidencias abiertas", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridOpen", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TRAMITADAS,roleName)){
    			mer.addElement("t_el_2","Incidencias en tramite", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridConfirm", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_RECHAZADAS,roleName)){
    			mer.addElement("t_el_2","Incidencias rechazadas", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridReject", false);
    		}
    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_CERRADAS,roleName)){
    			mer.addElement("t_el_2","Incidencias cerradas", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridClose", false);
    		}
    		
    		String ret = mer.getElementsResponse();
	    	log.infoLog("sgiMenu -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());

	    	logError.errorLog(SgiMenu.class, "sgiMenu -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
    }
    
    
    
//    /**
//     * Los metodos comentados son ejemplos crear elementos de menu de la regleta que abran submenus.
//     */
//    @GET
//    @Produces(value="application/json")
//    @Path(value="/**url_submenu*/ /**+/*/{roleName}")
//    public String getListExample(@PathParam("roleName") String roleName) throws JSONException {
//    	log.infoLog("sgiMenu -- Inicio -- rol : "+ roleName);
//    	try {
//    		MenuElementResponse mer = new MenuElementResponse();
//    		
//    		/*t_el_x elemento definido en el fichero de configuracion, que se usará para crear el elemento correpsondiente en Ext.js*/
//    		/**/
//    		
//    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HIA,roleName)){
//    			mer.addElement("t_el_x", "Incidencia HIA", /*url del submenu*/, Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHiA", false);
//    		}
//    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HI1,roleName)){
//    			mer.addElement("t_el_x","Incidencias HI1", /*url del submenu*/, Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHi1", false);
//    		}
//    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HDW,roleName)){
//    			mer.addElement("t_el_x","Incidencias Hardware", /*url del submenu*/, Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHdw", false);
//    		}   
//    		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_SFW,roleName)){
//    			mer.addElement("t_el_x","Incidencias Software", /*url del submenu*/, Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridSfw", false);
//    		} 
//    		
//    		String ret = mer.getElementsResponse();
//	    	log.infoLog("sgiMenu -- Fin");
//    		return ret;
//    	} catch (Exception e) {
//    		GenericResponse res = new GenericResponse();
//    		res.setKOResponse(e.getMessage());
//
//	    	logError.errorLog(SgiMenu.class, "sgiMenu -- ERROR: "+e.getMessage(), e);
//			return res.getResponse();
//		}
//    }
    
    
    /**
     * Arbol de grids que cuelga del nodo inicial y que usa el valor "url del submenu" del metodo anterior.
     */
//  /**
//  * Los metodos comentados son ejemplos crear elementos de menu de la regleta que abran submenus.
//  */
// @GET
// @Produces(value="application/json")
// @Path(value="/**param*/ /**+/*/{roleName}")
// public String getDropListNodes(@PathParam("roleName") String roleName) throws JSONException {
// 	log.infoLog("sgiMenu -- Inicio -- rol : "+ roleName);
// 	try {
// 		MenuElementResponse mer = new MenuElementResponse();
// 		
// 		/*t_el_x elemento definido en el fichero de configuracion, que se usará para crear el elemento correpsondiente en Ext.js*/
// 		/**/
// 		
// 		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HIA,roleName)){
// 			mer.addElement("t_el_x", "GRID INC_HIA_PTE", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHiA", false);
// 		}
// 		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HI1,roleName)){
// 			mer.addElement("t_el_x","GRID INC_HIA_REJECT", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHi1", false);
// 		}
// 		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_HDW,roleName)){
// 			mer.addElement("t_el_x","GRID INC_HIA_CLOSED", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridHdw", false);
// 		}   
// 		if (UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_VER_MENU_INC_SFW,roleName)){
// 			mer.addElement("t_el_x","GRID INC_HIA_CONFIRM", "", Utiles.readConfig("url_sgi")+"SGIControlModule/indexDpIntegration.jsp", "sgiGridSfw", false);
// 		} 
// 		
// 		String ret = mer.getElementsResponse();
//	    	log.infoLog("sgiMenu -- Fin");
// 		return ret;
// 	} catch (Exception e) {
// 		GenericResponse res = new GenericResponse();
// 		res.setKOResponse(e.getMessage());
//
//	    	logError.errorLog(SgiMenu.class, "sgiMenu -- ERROR: "+e.getMessage(), e);
//			return res.getResponse();
//		}
// }
    
}
