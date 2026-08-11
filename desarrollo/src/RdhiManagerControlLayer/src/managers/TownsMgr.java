package managers;

import hibernateBeans.TownsBean;
import hibernateDaos.TownsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomTownsDAO;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.TOWNS
 *
 */
public class TownsMgr extends AbstractMgr {

/**
 * Metodo que se encargar de realizar la busqueda para cargar 
 * el combo correspondiente
 * 
 * @param req
 * @return
 */
public String loadTowns(HttpServletRequest req) throws RdhiManagerException{
		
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
			String provinceCode = Utiles.getParameter(req, "province_code");
			Boolean has_court = Utiles.getParameterBoolean(req, "has_court");
	
			TownsDAO townsDAO = new TownsDAO();
			Vector filtros = cargarFiltrosRDHI(req, townsDAO.getTabla());
			
			if(has_court == true)
				filtros.add(new FiltroRDHI("HAS_COURT","1"));
			
			if (provinceCode != null && !provinceCode.isEmpty())
		    	filtros.add(new FiltroRDHI("PROVINCE_CODE",provinceCode));
		
			beans = townsDAO.getBeans(0, inicio, limit, filtros,sort, dir);

			numReg = beans.size();
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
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

	/**
	 * Metodo para recuperar los datos de la ciudad a partir de su codigo de ciudad.
	 * @param townCode
	 * @return
	 * @throws RdhiManagerException
	 */
	public TownsBean getTownByTownCode(String townCode)  throws RdhiManagerException{
		TownsBean townBean = new TownsBean();
		try{
			CustomTownsDAO custTownDao = new CustomTownsDAO();
			custTownDao.setTOWN_CODE(townCode);
			townBean = (TownsBean) custTownDao.getBeanObject(custTownDao.getSelectTownByCode(), 0);
		}catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		return townBean;

	}
}
