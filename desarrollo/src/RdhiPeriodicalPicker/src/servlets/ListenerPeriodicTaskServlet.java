package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import periodicClasess.PeriodicTaskMgr;

/**
 * 
 * @author DARS
 *
 */
public class ListenerPeriodicTaskServlet implements ServletContextListener {
	PeriodicTaskMgr ptm = null;
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(ptm != null){
			ptm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		ptm = new PeriodicTaskMgr();
		ptm.start();
	}

}
