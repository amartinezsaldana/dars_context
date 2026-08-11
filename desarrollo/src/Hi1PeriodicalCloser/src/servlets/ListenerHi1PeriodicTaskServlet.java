package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import main.Hi1PeriodicTaskMgr;

public class ListenerHi1PeriodicTaskServlet implements ServletContextListener {

	Hi1PeriodicTaskMgr ptm = null;
	
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(ptm != null){
			ptm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {	
		ptm = new Hi1PeriodicTaskMgr();
		ptm.start();
	}

}
