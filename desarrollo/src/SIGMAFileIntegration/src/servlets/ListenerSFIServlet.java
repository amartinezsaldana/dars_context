package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import manager.SFITaskMgr;

/**
 * Application Lifecycle Listener implementation class StartSFIServlet
 *
 */
@WebListener
public class ListenerSFIServlet implements ServletContextListener {

	SFITaskMgr stm = null;
	
    /**
     * Default constructor. 
     */
    public ListenerSFIServlet() {

    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    public void contextDestroyed(ServletContextEvent arg0)  { 
         if(stm != null) {
        	 stm.end();
         }
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    public void contextInitialized(ServletContextEvent arg0)  { 
         stm = new SFITaskMgr();
         stm.start();
    }
	
}
