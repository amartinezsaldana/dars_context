package servlets.util;

import java.lang.reflect.Field;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.AccessLogMgr;
import utilities.CustomUsersBean;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ValidarServlet
 */
public class ValidarServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ValidarServlet() {
        super();
    }

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		int silcUserId = 0;
		String silcUserName = null;
		
		try{
			//TODO controlar correctamente la sesion en los iframes
//			infoLog("Procedemos a Validar al UsuarioSilc.");
//		
//			//Recuperamos del contexto de SILC el atributo SILCUSER, que contiene el bean del usuario validado
//			ServletContext callingContext = getServletContext().getContext("/SILC");  
//			Object usuarioSilc = callingContext.getAttribute("SILCUSER");
//			
//			if(usuarioSilc!=null) //Esto implica que ha habido conexion desde SILC
//			{
//				//Obtenemos los campos genericos del ID y el nombre del usuario
//				Field silcUserIdField = usuarioSilc.getClass().getDeclaredField("ID_USUARIO");  
//				Field silcUserNameField = usuarioSilc.getClass().getDeclaredField("USUARIO");
//				
//				//Es necesario ya que los atributos de la clase Usuario.java de SILC son privados
//				silcUserIdField.setAccessible(true);
//				silcUserNameField.setAccessible(true);
//				
//				//Convertimos a int y String los dos atributos
//				silcUserId = (Integer) silcUserIdField.get(usuarioSilc);  
//				silcUserName = (String) silcUserNameField.get(usuarioSilc);
//			}
//			
//			log.infoLog("-- "+req.getRemoteHost());
//			
//			//Insertamos nuevo registro en la tabla access_log
//			AccessLogMgr accessLogMgr = new AccessLogMgr();
//			accessLogMgr.insertAccessLog(silcUserId, req.getRemoteHost());
//			
//			CustomUsersBean silcConnectedUser = new CustomUsersBean();
//			silcConnectedUser.setUSER_ID(silcUserId);
//			silcConnectedUser.setUSER_NAME(silcUserName);
//			Utiles.setSessionAttribute(req, Constants.USERSESION, silcConnectedUser);

			ret.addParametro(new Parametro("msg", "Usuario validado correctamente"));
			ret.setSuccess(true);
			
		}catch (Exception e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al validar usuario");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al validar usuario -- "+ e.getMessage(),e);

		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
