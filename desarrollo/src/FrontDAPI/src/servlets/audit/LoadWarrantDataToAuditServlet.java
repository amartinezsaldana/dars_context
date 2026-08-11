package servlets.audit;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadWarrantDataToAuditServlet
 */
public class LoadWarrantDataToAuditServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{			
			int warrantPkId = Utiles.getParameterInt(req, "warrant_pk_id", 0);
			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao.setWARRANT_PK_ID(warrantPkId);
			warrantDao.select(null,0);
			
			Parametro warrantIdXml = new Parametro("warrant_id_xml", warrantDao.getWARRANT_ID_XML());
			ret.addParametro(warrantIdXml);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos del mandamiento para auditarlo --- "+ e.getMessage(),e);
		}catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos del mandamiento para auditarlo --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

}
