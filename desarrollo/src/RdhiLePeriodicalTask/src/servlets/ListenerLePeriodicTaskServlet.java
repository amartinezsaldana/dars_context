package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import main.LePeriodicTaskMgr;


/**
 * 
 * @author DARS
 *
 */
public class ListenerLePeriodicTaskServlet implements ServletContextListener {
	LePeriodicTaskMgr ptm = null;
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(ptm != null){
			ptm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		ptm = new LePeriodicTaskMgr();
		ptm.start();
	}

}
