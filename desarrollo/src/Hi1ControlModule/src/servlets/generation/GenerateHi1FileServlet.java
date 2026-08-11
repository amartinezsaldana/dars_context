package servlets.generation;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.sigma.generic.factories.FileGenerationFactory;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import managers.hi1.Hi1RequestsMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.SFIConstants;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class GenerateHi1FileServlet
 */
@WebServlet(name = " GenerateHi1File", urlPatterns = { "/GenerateHi1File" })
public class GenerateHi1FileServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		Respuesta ret = new Respuesta();
		FileGenerationFactory fileGenFactory = new FileGenerationFactory();
		ArrayList<String> fileNameArray = new ArrayList<String>();
		
		try{
			long hi1ReqPkId = Long.parseLong(Utiles.getParameter(req, "hi1_request_id"));
			
			/* Invocamos la implementacion de HI1 para la generacion de ficheros */
			infoLog("******* Comenzamos la generación del fichero de la petición " + hi1ReqPkId + " de HI1 *******");
			FileGenerationInterface fileGenInterface = fileGenFactory.getMgr(SFIConstants.ILC_MODULE_NAME);
			fileNameArray = fileGenInterface.generateRequestFiles(hi1ReqPkId);
			
			String infoLogText = "******* Ficheros ";
			for(String fileName: fileNameArray) {
				infoLogText += "<"+fileName+"> ";
			}
			infoLogText += " generados con éxito para la petición de HI1 " + hi1ReqPkId + " *******";
			infoLog(infoLogText);
			
			ret.setSuccess(true);
		}catch(Exception e){
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al generar el fichero de la peticion de HI1 -- "+ e.getMessage(),e);
		}catch(Throwable thrw) {
			ret.setSuccess(false);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}

	}


}
