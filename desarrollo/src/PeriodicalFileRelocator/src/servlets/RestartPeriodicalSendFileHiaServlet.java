package servlets;


import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import constants.ConstantsPeriodicalFileRelocator;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RestartPeriodicalSendFileHiaServlet
 */
@WebServlet(name = "RestartPeriodicalSendFileHia", urlPatterns = { "/RestartPeriodicalSendFileHia" })
public class RestartPeriodicalSendFileHiaServlet extends AbstractServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(ConstantsPeriodicalFileRelocator.KEY_TASK_SEND_HIA);
		
		executorThreadMgr.restart();
		ret.setSuccess(true);
		
		returnUTF(res, ObjectSerializer.BeanToJSON(ret));
	}


}
