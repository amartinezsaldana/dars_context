package servlets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exceptions.RdhiManagerException;

import managers.le.DwmsLegalEvicencesMgr;

import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class InsertLERequestServlet
 */
@SuppressWarnings("serial")
public class InsertLERequestServlet extends AbstractServlet {

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Respuesta ret = new Respuesta();
		
		try
		{
			infoLog("-- Procedemos a realizar la insercion de una de las peticiones para la LE");
			
			DwmsLegalEvicencesMgr dleMgr = new DwmsLegalEvicencesMgr();
			int lepPkId = dleMgr.insertLEPetition(req);
			
			infoLog("La LE petition introducida en BBDD lleva el id: " + lepPkId);
			
			Parametro jarrayParam = new Parametro("jsonLEpetitionData", lepPkId);
			ret.addParametro(jarrayParam);
			ret.setSuccess(true);
			
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" managers.PreAlta de la BBDD de RDHI --- "+ e.getMessage(),e);
		}
		finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}
	
}
