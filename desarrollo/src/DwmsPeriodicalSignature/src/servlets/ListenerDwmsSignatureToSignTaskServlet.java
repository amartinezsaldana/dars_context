package servlets;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import periodicClasses.DwmsSignatureToSignTaskMgr;

/**
 * Servlet implementation class ListenerDwmsSignatureToSignTaskServlet
 */
public class ListenerDwmsSignatureToSignTaskServlet implements ServletContextListener {
	DwmsSignatureToSignTaskMgr dstm = null;
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		if(dstm != null){
			dstm.end();
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent arg0){
		dstm = new DwmsSignatureToSignTaskMgr();
		dstm.start();
	}
}
