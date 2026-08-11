package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import constants.ConstantsDwmsPeriodicalSignature;

import net.sf.json.JSONObject;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.Utiles;

/**
 * Servlet implementation class StartDwmsPeriodicalSignatureServlet
 */
@WebServlet(name = "StartDwmsPeriodicalSignature", urlPatterns = { "/StartDwmsPeriodicalSignature" })
public class StartDwmsPeriodicalSignatureServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StartDwmsPeriodicalSignatureServlet() {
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
			response.setContentType("text/html;charset=UTF-8");
			//response.setCharacterEncoding("utf8");
				
			PrintWriter out = response.getWriter();
			JSONObject json = new JSONObject();

			ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(ConstantsDwmsPeriodicalSignature.KEY_TASK_SIGNATURE);
			if(!executorThreadMgr.getState().equals("parado")){
				json.put("Error", "Espere a que el estado sea parado");
			}else{
				json.put("action", "Iniciando la tarea... ");
				executorThreadMgr.start();
			}
			
			out.write(json.toString());
			out.close();
		}catch(Exception e){
			Utiles.log.infoErrorLog("Error en el inicio manual del servicio PeriodicalSignature: "+ e.getCause().getMessage());
		}
	}

}
