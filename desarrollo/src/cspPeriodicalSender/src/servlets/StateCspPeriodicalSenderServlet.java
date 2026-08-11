package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import constants.ConstantsCspPeriodicalSender;

import net.sf.json.JSONObject;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.Utiles;

/**
 * Servlet implementation class StateCspPeriodicalSenderServlet
 */
public class StateCspPeriodicalSenderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StateCspPeriodicalSenderServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try{
			response.setCharacterEncoding("utf8");

			PrintWriter out = response.getWriter();
			JSONObject json = new JSONObject();
			ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(ConstantsCspPeriodicalSender.KEY_TASK_SENDER);
			json.put( "estado:", executorThreadMgr.getState() );
			
			out.write(json.toString());
			out.close();
		}catch(Exception e){
			Utiles.log.infoErrorLog("Error al obtener el estado del servicio PeriodicalSender: "+ e.getCause().getMessage());
		}
	}

}
