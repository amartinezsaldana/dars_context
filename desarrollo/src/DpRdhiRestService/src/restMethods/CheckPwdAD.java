package restMethods;

import java.net.URISyntaxException;
import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import managers.ADMgr;
import adBeans.ADUsersBean;

import restResponses.ChangePwdResponse;
import restResponses.base.GenericResponse;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;

@Path(value="/checkPwd")
public class CheckPwdAD {
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	 @GET
     @Produces(value="application/json; charset=UTF-8;")
     @Path(value="{user}/{password}/{rolName}")
     public String getPropety(@PathParam("user") String userName, @PathParam("password") String pass, @PathParam("rolName") String rolName) throws URISyntaxException, NullPointerException,  NamingException, Exception {
	    	
			try {
				
				//Obtenemos las propiedades necesarias
		        String filter = "";
				Hashtable<String, String> env = new Hashtable<String, String>();
				ChangePwdResponse res = new ChangePwdResponse(userName);
				
				String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig"); 
				String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
				String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
				String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
				
				ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd , ldapServer, ldapSearchBase);
				ADUsersBean bean = adMgr.getUserData(userName, rolName);
				
				String providerUrl = (String) adMgr.getCtx().getEnvironment().get("java.naming.provider.url");
				
		        // Configure our directory context environment.
		        env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
		        env.put(Context.PROVIDER_URL, providerUrl);
		        env.put(Context.SECURITY_AUTHENTICATION, "simple");
		        env.put(Context.SECURITY_PRINCIPAL, bean.getDN()); //Distinguised Name para un usuario concreto
		        env.put(Context.SECURITY_CREDENTIALS, pass); //PASSWORD
		        
				//Iniciamos el context LDAP		
				InitialDirContext context = new InitialDirContext(env);//devuelve una conexión al server del AD
				 
				return res.getChangePwdResponse();

			} catch (Exception e){
				GenericResponse genRes = new GenericResponse();
				genRes.setKOResponse(e.getMessage());
	    		logError.errorLog(ChangePwdAD.class, "CheckPwdAD -- ERROR: "+e.getMessage(), e);
				return genRes.getResponse();
			}		
	 }

}
