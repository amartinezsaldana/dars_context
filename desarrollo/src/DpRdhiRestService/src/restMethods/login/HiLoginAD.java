package restMethods.login;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import restResponses.LoginResponse;
import restResponses.base.GenericResponse;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

@Path(value="/hiLoginAD")
public class HiLoginAD {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    public HiLoginAD() {
    	
    }
    
    @GET
    @Produces(value="application/json; charset=ISO-8859-1; pageEncoding=\"ISO-8859-1\"")
    //@Produces(value="application/json; charset=UTF-8; pageEncoding=\"UTF-8\"")
    @Path(value="{user}/{rol}")
    public String getPropety(@PathParam("user") String user,@PathParam("rol") String rol) throws Exception {
    	log.infoLog("hiLoginAD -- Inicio -- usuario : "+ user);
    	try {
      		LoginResponse lr = new LoginResponse();
    		lr.getUserAD(user, rol);
	    	String ret =lr.getLoginResponse(); //de aqui se obtiene una respuesta 
	    	log.infoLog("hiLoginAD -- Fin");
    		return ret;
    		
    	} catch (Exception e) {
    		GenericResponse res = new GenericResponse();
    		res.setKOResponse("Error en el login >>>"+e.getMessage());
    		logError.errorLog(HiLoginAD.class, "hiLoginAD -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}

    }
}
