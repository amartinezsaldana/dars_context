package servlets.load;

import hibernateBeans.CourtsBean;
import hibernateBeans.ProvincesBean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.CourtsMgr;
import managers.ProvincesMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet para la carga de Combos de Court, PROVINCE y TOWN. Lo haremos desde FrontDAPI
 */
public class LoadCourtDataCombosServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta resp = new Respuesta();
		CourtsBean courtBean = new CourtsBean();
		ProvincesBean provinceBean = new ProvincesBean();
		try
		{
			infoLog("-- Procedemos a realizar la carga de Courts de la BBDD de RDHI filtrado por id");
			
			CourtsMgr courtsMgr = new CourtsMgr();
			ProvincesMgr provinceMgr = new ProvincesMgr();
			courtBean = courtsMgr.loadCourtsById(req);
			//Cargamos la provincia para obtener PROVINCE_CODE, que es el valor que tenemos que setear en el combo.
			provinceBean = provinceMgr.loadProvinceById(courtBean.getPROVINCE_ID());
			
			Parametro provinceIdParam = new Parametro ("provinceCode" , provinceBean.getPROVINCE_CODE());
			resp.addParametro(provinceIdParam);
			Parametro townIdParam = new Parametro ("townId" ,courtBean.getTOWN_ID());
			resp.addParametro(townIdParam);
			
			returnUTF(res, ObjectSerializer.BeanToJSON(resp));
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Courts de la BBDD de RDHI filtrados por id -- "+ e.getMessage(),e);
		}
		catch (Exception e){
			errorLog("Error en clase "+getServletName()+" -- "+ e.getMessage(),e);
		}
		
	}

   
}
