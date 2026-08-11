package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import periodicClasess.cspPeriodicSenderMgr;

/**
 * Clase que se encargara de arrangar la tarea periodica una vez se cargue el contexto de la aplicacion
 */
public class ListenerCspPeriodicSenderServlet implements ServletContextListener {

	private cspPeriodicSenderMgr cpsm = null;
	
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(cpsm != null){
			cpsm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		cpsm = new cspPeriodicSenderMgr();
		cpsm.start();
	}
	
}
