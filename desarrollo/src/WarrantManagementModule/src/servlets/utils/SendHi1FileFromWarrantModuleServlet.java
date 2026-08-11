package servlets.utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import es.dars.sigma.generic.factories.FileGenerationFactory;
import es.dars.sigma.generic.interfaces.FileGenerationInterface;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;

import manager.CustomFileGenerationCases.Hi1CustomFileCaseMgr;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.SFIConstants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class SendHi1FileFromWarrantModuleServlet
 */
public class SendHi1FileFromWarrantModuleServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar el envio de una nueva peticion HI1 desde el módulo de mandamientos.");
			
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1_request_id",0);
			String generatedFile="";
			
			String config = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
			if(!Boolean.valueOf(config)) {
				/*Llamamos al manager que gestionara toda la generación de ficheros para el módulo de ILC*/
				Hi1CustomFileCaseMgr hi1FileMgr = new Hi1CustomFileCaseMgr();
				/*Para el API de HI1, generamos SIEMPRE el XML. Ya que el envío se hace a Verint*/
				generatedFile = hi1FileMgr.generateILCFiles(hi1RequestPkId, req);
			}
			else {
				FileGenerationFactory fileGenFactory = new FileGenerationFactory();
				FileGenerationInterface fileGenInterface = fileGenFactory.getMgr(SFIConstants.ILC_MODULE_NAME);
				fileGenInterface.generateRequestFiles(hi1RequestPkId);
			}
			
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
		catch(Throwable thrw) {
			ret.setSuccess(false);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}	
		
	}

}
