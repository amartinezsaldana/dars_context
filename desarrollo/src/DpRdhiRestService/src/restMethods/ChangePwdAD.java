package restMethods;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import adBeans.ADUsersBean;

import restResponses.ChangePwdResponse;
import restResponses.base.GenericResponse;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;

import managers.ADMgr;

@Path(value="/changePwd")
public class ChangePwdAD {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    @GET
    @Produces(value="application/json; charset=UTF-8;")
    @Path(value="{user}/{password}/{userRol}")
    public String getPropety(@PathParam("user") String user, @PathParam("password") String password, @PathParam("userRol") String userRol) throws Exception {
    	
		try {
			
			ChangePwdResponse res = new ChangePwdResponse(user);
			
			String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
			String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
			String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
			String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
			
			ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd , ldapServer, ldapSearchBase);
			
			ADUsersBean bean = adMgr.getUserData(user, userRol);
			
			String disName = bean.getDN();
			
			boolean change = adMgr.changePwd(disName, password);
			
			if (change == true){
				return res.getChangePwdResponse();
			} else {
				return res.getChangePwdErrorResponse();
			}
			
			
		} catch (Exception e){
			GenericResponse res = new GenericResponse();
    		res.setKOResponse(e.getMessage());
    		logError.errorLog(ChangePwdAD.class, "ChangePwdAD -- ERROR: "+e.getMessage(), e);
			return res.getResponse();
		}

    }


}
