package servlets.load;

import java.io.File;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantAttachmentsMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet que comprueba si un Archivo de Mandamiento existe en el sistema de ficheros.
 * Se obtiene en un primer momento la localizacion del fichero y se comprobara si existe o no, en funcion de ello se responde un Success o no.
 */
public class LoadWarrantAttachmentFileSystemServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		
		try {
			
			WarrantAttachmentsMgr warrantsAttachmentMgr = new WarrantAttachmentsMgr();
			
			String ruta = warrantsAttachmentMgr.getWarrantAttachmentPathByServletRequest(req);
			
			File warrantLocation = new File(ruta);
			
			log.infoLog("Verificando la localizacion del Archivo del Mandamiento con ID " + Utiles.getParameter(req, "warrant_id"));

			if(warrantLocation.exists()) {
				ret.addParametro(new Parametro("msg", ruta));
				ret.setSuccess(true);
			}else {
				ret.addParametro(new Parametro("msg", "No se encuentra el Archivo del Mandamiento en el sistema de ficheros"));
				ret.setSuccess(false);
				log.infoErrorLog("No se encuentra el Archivo del Mandamiento en el sistema de ficheros");
			}
		}catch(Exception e) {
			ret.addParametro(new Parametro("msg", e.getMessage()));
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al buscar el Archivo del Mandamiento en el sistema de ficheros -- "+ e.getMessage(),e);
		}finally {
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}