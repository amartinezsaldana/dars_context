package servlets.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernateBeans.Hi1RequestsBean;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GetHi1RequestsFromWarrantServlet
 */
public class GetHi1RequestsFromWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
		String hi1RequestPkIdList = null;
		ArrayList<Integer> hi1RequestPkIdArray = new ArrayList<Integer>();
		
		try
		{						
			int warrantPkId = Utiles.getParameterInt(req, "warrant_pk_id"); 
			infoLog("-- Procedemos a recuperar las peticiones de HI1 del Mandamiento "+warrantPkId);

			Vector<Hi1RequestsBean> hi1Requests = warrantModuleMgr.getHi1RequestsToConfirm(warrantPkId);
			
			for(Hi1RequestsBean hi1Req : hi1Requests) {
				hi1RequestPkIdArray.add(hi1Req.getHI1_REQUEST_PK_ID());
			}
			
			hi1RequestPkIdList = Arrays.toString(hi1RequestPkIdArray.toArray()).replace("[", "").replace("]", "").replaceAll("\\s+","");
			
			Parametro param = new Parametro("hi1_request_pk_id_list", hi1RequestPkIdList);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch(Exception er){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar la lista de peticiones de HI1 del Mandamiento -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
