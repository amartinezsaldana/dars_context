package managers.hi1;

import hibernateDaos.Hi1DeliveryAudioTypeDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1DeliveryAudioTypesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de cargar los datos de la tabla HI1_DELIVERY_AUDIO_TYPES
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadDeliveryAudioTypes(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			Hi1DeliveryAudioTypeDAO hi1DeliveryAudioTypeDao = new Hi1DeliveryAudioTypeDAO();
			Vector filtros = cargarFiltrosRDHI(req, hi1DeliveryAudioTypeDao.getTabla());
		
			beans = hi1DeliveryAudioTypeDao.getBeansHI1(0, inicio, limit, filtros,sort, dir);

			numReg = hi1DeliveryAudioTypeDao.getNumRegistros(0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	
	public String getDeliveryAudioTypeName (int deliveryAudioTypeId) throws RdhiManagerException {
		
		String deliveryAudioTypeName = null;
		
		try {
			
			Hi1DeliveryAudioTypeDAO hi1DeliveryAudioTypeDao = new Hi1DeliveryAudioTypeDAO();
			hi1DeliveryAudioTypeDao.setHI1_DELIVERY_AUDIO_TYPE_ID(deliveryAudioTypeId);
			hi1DeliveryAudioTypeDao.select(null, 0);
			
			deliveryAudioTypeName = hi1DeliveryAudioTypeDao.getHI1_DELIVERY_AUDIO_TYPE_DESC();
			
		}
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return deliveryAudioTypeName;
		
	}

}
