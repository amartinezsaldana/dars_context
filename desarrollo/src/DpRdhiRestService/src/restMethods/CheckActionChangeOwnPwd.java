package restMethods;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import org.json.JSONObject;

import managers.UsersHiMgr;

import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.constants.ADConstants;

@Path(value="/adActionCheck")
public class CheckActionChangeOwnPwd {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    @GET
    @Produces(value="application/json; charset=UTF-8;")
    @Path(value="{user}/{rol}")
    public String getProperty(@PathParam("user") String user, @PathParam("rol") String rol) throws Exception {
    	
    	boolean adAction = false;
    	JSONObject jsoRes = new JSONObject();
    	
		try {

			adAction = UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_CAMBIAR_PROPIA_CONTRASENA, rol);
			jsoRes.put("adAction", adAction);
			jsoRes.put("success", true);
			
			return jsoRes.toString();
			
		} catch (Exception e){
			GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(ChangePwdAD.class, "CheckADAction -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}

    }

}
