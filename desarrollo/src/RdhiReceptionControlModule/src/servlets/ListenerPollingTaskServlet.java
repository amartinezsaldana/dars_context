package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import pollerClasses.PollerTaskMgr;



/**
 * 
 * @author DARS
 *
 */
public class ListenerPollingTaskServlet implements ServletContextListener {
	PollerTaskMgr ptm = null;
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(ptm != null){
			ptm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		ptm = new PollerTaskMgr();
		ptm.start();
	}

}
