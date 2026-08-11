package servlets.reception;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import reception.poller.LecrimPollerTaskMgr;

/**
 * Clase para iniciar la tarea periodica de recepción de LECRIM
 * 
 * @author DARS
 *
 */
@WebListener
public class ListenerPollingTaskLecServlet implements ServletContextListener {

	LecrimPollerTaskMgr lptm = null;

	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if (lptm != null) {
			lptm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		lptm = new LecrimPollerTaskMgr();
		lptm.start();
	}

}
