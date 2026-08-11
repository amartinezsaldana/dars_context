package managers;

import hibernateBeans.CspsBean;
import hibernateDaos.CspsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomCspsDAO;
import customDaos.CustomDataHeadersDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.CSPS
 *
 */
public class CspsMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadCsps(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		int inicio;
		int limit;
		int mod;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		String query;
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			CspsDAO cspsDAO = new CspsDAO();
			CustomCspsDAO customCspDao = new CustomCspsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, cspsDAO.getTabla());
			
			/* Anadimos filtro para cargar los CSPs que estan dentro del proyecto */
			/* Cambio para el ticket 4844 (se comprueba el módulo en el que se está para elegir 
			 * filtro notHidden) */
			mod = Utiles.getParameterInt(req, "module_id",3);
			if (mod == 4) {
				FiltroRDHI filtroNotHidden = new FiltroRDHI("CSP_HIDDEN_HI1", 0);
				filtros.add(filtroNotHidden);
			} else {
				FiltroRDHI filtroNotHidden = new FiltroRDHI("CSP_HIDDEN", 0);
				filtros.add(filtroNotHidden);
			}	
			
			/*Si recibimos el csp_id en la request significa que debemos recuperar los datos
			 * de dicho csp, esto es necesario para los combos paginados que deben ser precargados
			 * con un único valor de todos los posibles.*/
			if(Utiles.getParameterInt(req, "csp_id", 0)!= 0){
				int csp_id = Utiles.getParameterInt(req, "csp_id", 0);
				FiltroRDHI filtroCspId = new FiltroRDHI("CSP_ID", csp_id);
				filtros.add(filtroCspId);
			}
			
			query = customCspDao.getSelectCsps(inicio, limit, filtros,sort, dir);
			beans = cspsDAO.getVectorBeans(query, 0);
			
			customCspDao.getSelectCount(filtros);
			
			int numReg = customCspDao.getNumRegistros(0);
			responseMgr = ObjectSerializer.getJsonStore("registros", beans, numReg);			
				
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
	 * Metodo que devuelve un CspBean correspondiente al CspId que se pasa como entrada
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public CspsBean searchCspById(int cspId) throws RdhiManagerException {
		
		CspsBean cspsBean = null;
		
		try 
		{

		    CspsDAO cspsDAO = new CspsDAO();
		    cspsDAO.setCSP_ID(cspId);
		    
		    String queryCsps = cspsDAO.getSelect();
		    cspsBean = (CspsBean) cspsDAO.getBeanObject(queryCsps, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return cspsBean;
	}
	
	/**
	 * Metodo que devuelve el CspAlias correspondiente a un CspId (devuelve 3 caracteres)
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getCspAliasfromCspId(int cspId) throws RdhiManagerException {
		
		String cspAlias = null;
		
		try 
		{
			cspAlias = searchCspById(cspId).getCSP_ALIAS();
	
			if (cspAlias.length() > 3)
				cspAlias = cspAlias.substring(0, 3); //Por si el Alias de la BBDD tiene mas de 3 caracteres nos quedamos con los 3 primeros
			else if(cspAlias.length() < 3)
				cspAlias = StringUtils.leftPad(cspAlias, 3, '0'); //Por si el Alias de la BBDD tiene menos de 3 caracteres rellenamos con ceros
		    
		} 
		catch (RdhiManagerException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return cspAlias;
	}
	
	/**
	 * 
	 * @param alias
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getCspIdFromCspAlias (String alias) throws RdhiManagerException
	{
		int id = 0;
		
		try 
		{
			//CustomCspsDAO cspsDAO = new CustomCspsDAO();
			CustomCspsDAO cspsDAO = new CustomCspsDAO();
			//cspsDAO.setCSP_ALIAS(alias);
			
			String queryCsps = cspsDAO.getSelectFromAlias(alias);
			CspsBean cspsBean = (CspsBean) cspsDAO.getBeanObject(queryCsps, 0);
			id = cspsBean.getCSP_ID();
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		finally
		{
			return id;
		}
	}

	
	public CspsBean getCspBeanFromAlias (String alias) throws RdhiManagerException{
		
		CspsBean cspsBean = new CspsBean();		
		try 
		{
			CustomCspsDAO cspsDAO = new CustomCspsDAO();
			
			String queryCsps = cspsDAO.getSelectFromAlias(alias);
			cspsBean = (CspsBean) cspsDAO.getBeanObject(queryCsps, 0);
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return cspsBean;
	}
	
	/**
	 * Metodo que devuelve los datos del csp a partir de su CSP_ID
	 * 
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public CspsBean getCspBeanFromId (int cspId) throws RdhiManagerException{
		
		CspsBean cspsBean = new CspsBean();		
		try 
		{
			CustomCspsDAO cspsDAO = new CustomCspsDAO();
			
			String queryCsps = cspsDAO.getSelectFromCspId(cspId);
			cspsBean = (CspsBean) cspsDAO.getBeanObject(queryCsps, 0);
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return cspsBean;
	}
}