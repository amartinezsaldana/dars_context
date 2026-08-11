package servlets.generation;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.sigma.generic.factories.FileGenerationFactory;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.SFIConstants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GenerateLecRequestFileServlet
 */
@WebServlet(name = " GenerateLecFile", urlPatterns = { "/GenerateLecFile" })
public class GenerateLecFileServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		FileGenerationFactory fileGenFactory = new FileGenerationFactory();
		ArrayList<String> fileNameArray = new ArrayList<String>();

		try {
			long lc003Id = Long.parseLong(Utiles.getParameter(req, "LEC_REQ_ID"));

			/* Invocamos la implementacion de Lecrim para la generacion de ficheros */
			infoLog("******* Comenzamos la generación del fichero de la petición " + lc003Id + " de LECRIM *******");
			FileGenerationInterface fileGenInterface = fileGenFactory.getMgr(SFIConstants.LECRIM_MODULE_NAME);
			fileNameArray = fileGenInterface.generateRequestFiles(lc003Id);

			String infoLogText = "******* Ficheros ";
			for (String fileName : fileNameArray) {
				infoLogText += "<" + fileName + "> ";
			}
			infoLogText += " generados con éxito para la petición de Lecrim " + lc003Id + " *******";
			infoLog(infoLogText);

			// TODO Hacer el rollback de la peticion entera si falla algun fichero
			ret.setSuccess(true);
		} catch (Exception e) {
			ret.setSuccess(false);
			errorLog("Error en clase " + getServletName() + " al generar el fichero de la petición de LECRIM: "
					+ e.getMessage(), e);
		} finally {
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}

}
