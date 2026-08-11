package servlets.load;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import hibernateBeans.IncidencesBean;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.IncMgr;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class LoadIncAuditDataServlet
 */
@WebServlet(name = "LoadIncAuditData", urlPatterns = { "/LoadIncAuditData" })
public class LoadIncAuditDataServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();

		try
		{				
			IncMgr incMgr = new IncMgr();
			//Recuperamos un json con los datos a cargar en el formulario de creación de incidencia.
			IncidencesBean incBean = incMgr.loadIncDataForAudit(req);

			Parametro refNumber = new Parametro("ref_number", incBean.getREFERENCE_NUMBER());
			ret.addParametro(refNumber);
			
			//Devolvemos la fecha de auditoria.
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			dateFormatGmt.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));

			Parametro auditDate = new Parametro("audit_date",  dateFormatGmt.format(new Date()));
			ret.addParametro(auditDate);
			
			ret.setSuccess(true);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al cargar los datos de la incidencia para la auditoria --- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}
}
