package servlets;

import java.security.Principal;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import utilities.Utiles;
import utilities.UtilesRestConexion;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class DpLoginServlet
 */
public class DpLoginServlet extends AbstractServlet {
	

	private static String userNameSessionName= "userName";
	private static String userNameResponseName= "user_nombre";
	
	private static String userDNSessionName= "userDn";
	private static String userDNResponseName= "dn";
	
	private static String userCodGrupoSessionName= "userCodGupo";
	private static String userCodGrupoResponseName= "cod_grupo";
	
	private static String userRolNameSessionName= "userRoleName";
	private static String userRolNameResponseName= "rol_nombre";
	
	//Atributos para utilizar los valores de nodos del directorio activo almacenados en la BBDD
	private static String userHNodeId = "userNodeId";
	private static String userHNodeCode = "userNodeCode";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Principal p = req.getUserPrincipal();
		String user = p.getName();
		String rol = req.getParameter(Constants.ROLE_PARAM);
		JSONObject jsoRestResponse = new JSONObject();
		try{
			log.infoLog(">>>>> Procedemos a realizar la validacion del usuario");
			
			UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("LoginUrl")+user +"/"+rol);
			log.infoLog("Se va a realizar la llamada al rest " + Utiles.readConfig("LoginUrl")+user +"/"+rol);
			
			jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
			log.infoLog("Url desde la que se ha accedido al sistema:"+req.getRequestURL().toString());
			
			log.infoLog("Validacion: "+ jsoRestResponse.getBoolean("success"));
			
			if( jsoRestResponse.getBoolean("success")){
				@SuppressWarnings("unchecked")
				Iterator<String> iter = jsoRestResponse.getJSONObject("resMsg").keys();
				while (iter.hasNext()) {
				    String key = (String) iter.next();
				    
				    if(key.equals(userNameResponseName)){
				    	Utiles.setSessionAttribute(req, userNameSessionName, jsoRestResponse.getJSONObject("resMsg").get(key));
				    }
				    if(key.equals(userDNResponseName)){
				    	Utiles.setSessionAttribute(req, userDNSessionName, jsoRestResponse.getJSONObject("resMsg").get(key));				    	
				    }
				    if(key.equals(userCodGrupoResponseName)){
				    	Utiles.setSessionAttribute(req, userCodGrupoSessionName, jsoRestResponse.getJSONObject("resMsg").get(key));
				    }
				    if(key.equals(userRolNameResponseName)){
				    	Utiles.setSessionAttribute(req, userRolNameSessionName, jsoRestResponse.getJSONObject("resMsg").get(key));
				    }
				    
				    if(key.equals(userHNodeId)){
				    	Utiles.setSessionAttribute(req, userHNodeId, jsoRestResponse.getJSONObject("resMsg").get(key));
				    }
				    if(key.equals(userHNodeCode)){
				    	Utiles.setSessionAttribute(req, userHNodeCode, jsoRestResponse.getJSONObject("resMsg").get(key));
				    }
				    
				    
				    Utiles.setSessionAttribute(req, key, jsoRestResponse.getJSONObject("resMsg").get(key));
				}
			}
		}
		catch (Exception e) 
		{
			jsoRestResponse = new JSONObject();
			jsoRestResponse.put("success", false);
			jsoRestResponse.put("resMsg", "Error al realizar el login");
			logError.errorLog(DpLoginServlet.class, "Error al realizar el login >>> "+e.getMessage(), e);
		}
		finally
		{
			returnUTF(res, jsoRestResponse.toString());
		}
		
	}

}
