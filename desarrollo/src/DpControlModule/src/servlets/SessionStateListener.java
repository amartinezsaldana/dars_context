package servlets;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import utilities.Utiles;
import utilities.UtilesRestConexion;

@WebListener
public class SessionStateListener implements HttpSessionListener{

	@Override
	public void sessionCreated(HttpSessionEvent arg0) {
		//No hacemos nada cuando se crea la sesión.
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent arg0) {
		try{
			Utiles.log.infoLog(">>>>> Procedemos a limpiar los datos del usuario en el logOut");
			String connectedUser =  arg0.getSession().getAttribute("userName").toString();
			
			if(null!=connectedUser && !connectedUser.isEmpty()){
				Utiles.log.infoLog("Procedemos a limpiar los datos del usuario: "+ connectedUser);
				UtilesRestConexion urc = new UtilesRestConexion(Utiles.readConfig("CleanDataOnExit")+connectedUser);
				urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);
			}
			
		}catch (Exception e) 
		{
			Utiles.logError.errorLog(SessionStateListener.class, "Error al realizar la limpieza de datos en el logOut >>> "+e.getMessage(), e);
		}
	}
}