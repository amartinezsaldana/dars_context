package restMethods.userUtils;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import restResponses.GetUserRolesResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

@Path(value="/userRolesAD")
public class GetUserRoles {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public GetUserRoles() {
    	
    }
    
    @GET
    @Produces(value="application/json; charset=UTF-8;")
    @Path(value="{user}")
    public String getPropety(@PathParam("user") String user) throws Exception {
    	log.infoLog("getUserRoles -- Inicio -- usuario : "+ user);
    	try {
    		GetUserRolesResponse uRolesResp = new GetUserRolesResponse();
    		uRolesResp.getUserRolesFromAD(user);

	    	String ret = uRolesResp.getResponse();
	    	log.infoLog("getUserRoles -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse("Error en el login >>>"+e.getMessage());
    		logError.errorLog(GetUserRoles.class, "getUserRoles -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}

    }
}
