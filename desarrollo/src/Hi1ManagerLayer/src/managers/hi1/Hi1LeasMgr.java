package managers.hi1;

import hibernateBeans.LeasBean;
import hibernateDaos.LeasDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomLeasDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class Hi1LeasMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadLeas(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			LeasDAO leasDAO = new LeasDAO();
			Vector<FiltroHI1> filtros = cargarFiltrosHI1(req, leasDAO.getTabla());
		
			beans = leasDAO.getBeansHI1(0, inicio, limit, filtros,sort, dir);
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	
	/**
	 * Metodo que comprueba si el alias recibido existe en BBDD
	 * 
	 * @param leaAlias
	 * @return
	 * @throws RdhiManagerException 
	 */
	public boolean existLea(String leaAlias) throws RdhiManagerException
	{
		boolean existLea = false;
		
		try 
		{
			CustomLeasDAO leasDAO = new CustomLeasDAO();
			
			String queryLeas = leasDAO.getSelectFromAlias(leaAlias);
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			if (leasBean != null)
				existLea = true;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return existLea;
	}
	
}
