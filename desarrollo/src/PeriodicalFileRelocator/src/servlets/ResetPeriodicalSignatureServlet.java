package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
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
 * Servlet implementation class ResetPeriodicalSignatureServlet
 */
@WebServlet(name = "ResetPeriodicalSignature", urlPatterns = { "/ResetPeriodicalSignature" })
public class ResetPeriodicalSignatureServlet extends AbstractServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(ConstantsPeriodicalFileRelocator.KEY_TASK_SIGNATURE_HIA);
		
		executorThreadMgr.restart();
		ret.setSuccess(true);
		
		returnUTF(res, ObjectSerializer.BeanToJSON(ret));
	}


}
