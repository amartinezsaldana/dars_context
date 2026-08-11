package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;
import managers.RollbackMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class RollbackCreationHi1APIServlet
 */
public class RollbackCreationHi1APIServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;
	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
		
			Utiles.log.infoLog("Borrando peticiones que se han generado de forma erronea");
			
			int warrantPkId = Utiles.getParameterInt(req, "warrantId",0);
			
			RollbackMgr rollbackMgr = new RollbackMgr();
			//recuperamos la lista de LIID para hacer el rollback de auditoria
			String LiidArray = rollbackMgr.getHi1FromDeletedWarrantPkId(warrantPkId);
			//borramos los datos aportados
			rollbackMgr.deleteHi1InputFields(warrantPkId);
			//borramos las peticiones del mandamiento
			rollbackMgr.deleteHi1RequestFromWarrantPkIdAPI(warrantPkId);
			//borramos el mandamiento
			rollbackMgr.deleteWarrantFromRollbackAPI(req);
			
			//devuelve las peticiones que se han borrado
			Parametro param = new Parametro("liid_list", LiidArray);
			
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		catch(Exception e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
