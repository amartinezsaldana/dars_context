package restMethods;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import restMethods.userUtils.GetUserRoles;
import restResponses.GetPassExpirationTimeResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

/**
 * Servicio para obtener el tiempo de expiración de la password de un usuario del AD
 * @author LHC
 *
 */
@Path(value="/getPassExpirationTime")
public class GetPassExpirationTime {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	public GetPassExpirationTime() {}
	
	@GET
    @Produces(value="application/json; charset=UTF-8;")
    @Path(value="{user}")
	public String getPropety(@PathParam("user") String user) throws Exception {
		log.infoLog("getPassExpirationTime -- Inicio -- usuario : "+ user);
		try {
			GetPassExpirationTimeResponse resp = new GetPassExpirationTimeResponse();
			resp.getPassExpirationTimeFromAD(user);
			
			String ret = resp.getResponse();
	    	log.infoLog("getPassExpirationTime -- Fin");
    		return ret;
		} catch (Exception e) {
			GenericResponse res = new GenericResponse();
    		res.setKOResponse("Error al obtener el tiempo de expiracion de la pass >>> "+e.getMessage());
    		logError.errorLog(GetUserRoles.class, "getPassExpirationTime -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}
	}
	
}
