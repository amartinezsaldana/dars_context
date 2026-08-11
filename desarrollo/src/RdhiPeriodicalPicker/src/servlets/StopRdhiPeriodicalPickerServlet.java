package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import constants.ConstantsRdhiPeriodicalPiker;

import net.sf.jasperreports.web.servlets.AbstractServlet;
import net.sf.json.JSONObject;
import utilities.ExecutorThreadMgr;
import utilities.HashMapExecutorThreadMgr;
import utilities.Utiles;
/**
 * Servlet implementation class StopCspPeriodicalSenderServlet
 */
public class StopRdhiPeriodicalPickerServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StopRdhiPeriodicalPickerServlet() {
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

			ExecutorThreadMgr executorThreadMgr = HashMapExecutorThreadMgr.getExecutorThreadMgr(ConstantsRdhiPeriodicalPiker.KEY_PERIODICAL_PICKER);
			if(!executorThreadMgr.getState().equals("iniciado")){
				json.put("Error", "no existe");
			}else{
				json.put("action", "Iniciando parada");
				executorThreadMgr.stop();
			}
			
			out.write(json.toString());
			out.close();
		}catch(Exception e){
			Utiles.log.infoErrorLog("Error en la parada manual del servicio PeriodicalPicker: "+ e.getCause().getMessage());
		}
	}

}
