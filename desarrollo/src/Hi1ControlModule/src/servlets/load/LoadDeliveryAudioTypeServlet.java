package servlets.load;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.hi1.Hi1DeliveryAudioTypesMgr;
import exceptions.RdhiManagerException;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadDeliveryAudioTypeServlet
 */
public class LoadDeliveryAudioTypeServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		try
		{
			infoLog("-- Procedemos a realizar la carga de DELIVERY_AUDIO_TYPES de la BBDD de HI1");
			
			Hi1DeliveryAudioTypesMgr hi1DeliveryAudioTypesMgr = new Hi1DeliveryAudioTypesMgr();
			String responseMgr = hi1DeliveryAudioTypesMgr.loadDeliveryAudioTypes(req);

			returnUTF(res, responseMgr);
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error en clase "+getServletName()+" al cargar Priorities de la BBDD de HI1 -- "+ e.getMessage(),e);
		}
		
	}

    
}
