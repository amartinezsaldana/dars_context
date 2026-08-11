package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import periodicClasses.ExcelRequestTaskMgr;

/**
 * Application Lifecycle Listener implementation class StartSFIServlet
 *
 */
@WebListener
public class ListenerExcelReqServlet implements ServletContextListener {

	ExcelRequestTaskMgr exreqtm = null;
	
    /**
     * Default constructor. 
     */
    public ListenerExcelReqServlet() {

    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    public void contextDestroyed(ServletContextEvent arg0)  { 
         if(exreqtm != null) {
        	 exreqtm.end();
         }
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    public void contextInitialized(ServletContextEvent arg0)  { 
    	exreqtm = new ExcelRequestTaskMgr();
    	exreqtm.start();
    }
	
}
