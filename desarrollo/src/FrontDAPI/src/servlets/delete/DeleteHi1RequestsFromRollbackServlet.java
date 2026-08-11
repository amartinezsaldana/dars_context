package servlets.delete;

import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1RequestsMgr;
import net.sf.json.JSONArray;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteHi1RequestsFromRollbackServlet
 */
public class DeleteHi1RequestsFromRollbackServlet extends AbstractServlet implements Servlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		//Esta funcion se utiliza para borrar las peticiones de Hi1 despues de que haya habido algun error en alguna al haberlas generado.
		Respuesta ret = new Respuesta();

		try{

			infoLog("-- Procedemos a realizar el borrado de las peticiones de Hi1 (rollback)");

			Hi1RequestsMgr hi1RequestsMgr = new Hi1RequestsMgr();
			JSONArray json = hi1RequestsMgr.deletHi1RequestsFromRollback(req);

			Utiles.log.infoLog("Borrado finalizado");

			//Devolvemos la lista de elementos a borrar de la auditoria.
			Parametro param = new Parametro("jsonData", json.toString());
			ret.addParametro(param);

			ret.setSuccess(true);


		} catch(Exception e) {

			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al borrar las peticiones de Pre-Alta de la BBDD --- "+ e.getMessage(),e);

		} finally {

			returnUTF(res, ObjectSerializer.BeanToJSON(ret));

		}

	}



}
