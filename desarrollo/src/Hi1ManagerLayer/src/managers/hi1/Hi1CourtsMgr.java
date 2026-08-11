package managers.hi1;

import hibernateBeans.CourtsBean;
import hibernateDaos.CourtsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1CourtsMgr extends AbstractMgr {

	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * @param req
	 * @return
	 */
	public String loadCourts(HttpServletRequest req) throws RdhiManagerException{
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
			int townId = Utiles.getParameterInt(req, "town_id",-1);
	
			CourtsDAO courtsDAO = new CourtsDAO();
			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, courtsDAO.getTabla());
			
			//Aquellos juzgados con el COURT_CODE vacio no los mostramos
			filtros.add(new FiltroHI1("COURT_CODE"," ",FiltroHI1.STRING,FiltroHI1.DISTINTO));
			
			if (townId != -1)
		    	filtros.add(new FiltroHI1("TOWN_ID",townId));
		
			beans = courtsDAO.getBeansHI1(0, inicio, limit, filtros,sort, dir);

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
	 * Metodo que recupera los datos de un juzgado en función de su ID
	 * @param req
	 * @return
	 */
	public CourtsBean loadCourtsById(HttpServletRequest req) throws RdhiManagerException{
		
		Vector<?> beans = new Vector<Object>();
		CourtsDAO courtsDAO = new CourtsDAO();
		CourtsBean courtBean = new CourtsBean();
		try 
		{

			int courtId = Utiles.getParameterInt(req, "COURT_ID", 0);

			courtsDAO.setCOURT_ID(courtId);
			courtsDAO.getSelect();		
			
			beans = courtsDAO.getBeans(0);
			//Recuperamos el único registro con el beans.get(0), ya que no debe venir vacio.
			courtBean = (CourtsBean) beans.get(0);
				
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
		
		return courtBean;
	}
	
	
	
}
