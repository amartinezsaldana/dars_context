package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantsMgr;
import managers.send.SendRequestFileMgr;

import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class MoveWarrantRequestsServlet
 */
public class MoveWarrantRequestsServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		SendRequestFileMgr sentFileMgr = new SendRequestFileMgr();			
		WarrantsMgr warrantMgr = new WarrantsMgr();
		String response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		String warrantIdXml = null;
		int warrantPkId = 0;
		
		try
		{						
			warrantIdXml = Utiles.getParameter(req, "warrant_id_xml");
			warrantPkId = Utiles.getParameterInt(req, "warrant_pk_id");
			
			infoLog("-- Procedemos comprobar el estado de las peticiones del mandamiento: "+warrantIdXml);
			if(warrantMgr.isLastWarrantPetition(warrantIdXml)){
				infoLog("-- Procedemos a publicar en la cola correspondiente el mandamiento: "+warrantIdXml);
				sentFileMgr.publishWarrant(warrantPkId, warrantIdXml);
				infoLog("-- Se ha publicado correctamente en la cola el mandamiento: "+warrantIdXml);
			}
			
			response = Constants.RDHI_REQUEST_RESPONSE_OK;
			ret.setSuccess(true);
			
		}catch(RdhiManagerException e){
			ret.setSuccess(false);			
			errorLog("Error en clase "+getServletName()+" al mover los ficheros de las peticiones del mandamiento -- "+ e.getMessage(),e);
		}catch (RdhiCopyFileException e){
			ret.setSuccess(false);			
			errorLog("Error en clase "+getServletName()+" al mover los ficheros de las peticiones del mandamiento -- "+ e.getMessage(),e);
		}catch(Exception e){
			ret.setSuccess(false);			
			errorLog("Error en clase "+getServletName()+" en el envio de peticiones del mandamiento -- "+ e.getMessage(),e);
		}
		finally{
			if(response.equals(Constants.RDHI_REQUEST_RESPONSE_FAIL)) {
				sentFileMgr.onFailRollbackWarrant(warrantPkId);	
			}
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
}
