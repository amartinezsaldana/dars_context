package servlets.send;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import manager.CustomFileGenerationCases.Hi1CustomFileCaseMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SendAPIHi1FileRequestServlet
 */
public class SendAPIHi1FileRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {

		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el envio de una nueva peticion HI1");
			
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1_request_id",0);
			
			String generatedFile="";
			
			/*Llamamos al manager que gestionara toda la generaciï¿½n de ficheros para el mï¿½dulo de ILC*/
			Hi1CustomFileCaseMgr hi1FileMgr = new Hi1CustomFileCaseMgr();
			/*Para el API de HI1, generamos SIEMPRE el XML. Ya que el envï¿½o se hace a Verint*/
			generatedFile = hi1FileMgr.generateILCFilesAPI(hi1RequestPkId, req);
			
			Parametro paramGeneratedFile = new Parametro("generatedFile", generatedFile);
			ret.addParametro(paramGeneratedFile);

			ret.setSuccess(true);
		}
		catch (RdhiCopyFileException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al copiar un fichero. Por favor, p&oacute;ngase en contacto con el equipo de soporte.");
			ret.addParametro(param);
			
			//Parametro que indica que hay que limpiar el formulario, al ser un error en la copia de ficheros
			Parametro param2 = new Parametro("reloadForm", "true");
			ret.addParametro(param2);
			
			errorLog("Error en clase "+getServletName()+" al copiar un xml -- "+ e.getMessage(),e);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion LI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al enviar una nueva peticion LI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}	
	}

}

