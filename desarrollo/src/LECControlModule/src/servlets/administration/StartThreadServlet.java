package servlets.administration;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;
import reception.constants.ConstantsLecControlModule;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.Utiles;

/**
 * Servlet implementation class StartCspPeriodicalSenderServlet
 */
public class StartThreadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StartThreadServlet() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			response.setContentType("text/html;charset=UTF-8");
			//response.setCharacterEncoding("utf8");

			PrintWriter out = response.getWriter();
			JSONObject json = new JSONObject();

			ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr
					.getExecutorThreadMgr(ConstantsLecControlModule.KEY_LEC_CONTROL_MODULE);
			if (!executorThreadMgr.getState().equals("parado")) {
				json.put("Error", "Espere a que el estado sea parado");
			} else {
				json.put("action", "Iniciando la tarea... ");
				executorThreadMgr.start();
			}

			out.write(json.toString());
			out.close();
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), "Error en StartThread de "
					+ ConstantsLecControlModule.KEY_LEC_CONTROL_MODULE + " : " + e.getMessage(), e);

		}
	}

}
