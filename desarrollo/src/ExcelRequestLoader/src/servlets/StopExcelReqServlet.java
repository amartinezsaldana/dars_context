package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.Utiles;

/**
 * Servlet implementation class StopSFIServlet
 */
@WebServlet("/StopExcelReqServlet")
public class StopExcelReqServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StopExcelReqServlet() {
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
			
			String keyTask = request.getParameter("task_key");

			ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(keyTask);
			
			if(executorThreadMgr.getState().equals("iniciado")){
				executorThreadMgr.stop();
				json.put("estado", "Deteniendo proceso "+keyTask);
			}else if(executorThreadMgr.getState().equals("en proceso de parada")){
				json.put("estado", "El proceso "+keyTask+" está siendo detenido");
			}else {
				json.put("estado", "No existe ningún hilo activo para el proceso "+keyTask);
			}
			
			out.write(json.toString());
			out.close();
		}catch(Exception e){
			Utiles.log.infoErrorLog("Error en la parada manual del proceso de ejecución en SFI: "+ e.getCause().getMessage());
		}
	}

}
