package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import managers.periodicalFileRelocatorLauncherMgr;


/**
 * 
 * @author DARS
 *
 */
public class ListenerPeriodicTaskServlet implements ServletContextListener {

	periodicalFileRelocatorLauncherMgr pFRLauncher;
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(pFRLauncher != null){
			pFRLauncher.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		pFRLauncher = new periodicalFileRelocatorLauncherMgr();
		pFRLauncher.start();
	}

}
