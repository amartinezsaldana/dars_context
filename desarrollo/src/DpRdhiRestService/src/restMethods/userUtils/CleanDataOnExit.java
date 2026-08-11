package restMethods.userUtils;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import restResponses.DataCleanResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

@Path(value="/cleanDataOnExit")
public class CleanDataOnExit {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
    
    @GET
    @Produces(value="application/json; charset=UTF-8;")
    @Path(value="{user}")
    public String getPropety(@PathParam("user") String user) throws Exception {
    	log.infoLog("CleanDataOnExit -- Inicio -- usuario : "+ user);
    	try {
    		DataCleanResponse dataCleaner = new DataCleanResponse();
    		dataCleaner.CleanDataBeforeExit(user);
    		
    		String ret = dataCleaner.getResponse();
	    	log.infoLog("CleanDataOnExit -- Fin");
    		return ret;
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse("Error al borrar datos en logOut >>>"+e.getMessage());
    		logError.errorLog(GetUserRoles.class, "CleanDataOnExit -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}

    }
}
