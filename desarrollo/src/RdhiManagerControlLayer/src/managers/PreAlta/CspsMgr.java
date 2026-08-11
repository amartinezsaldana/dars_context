package managers.PreAlta;

import hibernateBeans.CspImplementsCrBean;
import hibernateBeans.CspImplementsCrHi1Bean;
import hibernateDaos.CspImplementsCrDAO;
import hibernateDaos.CspImplementsCrHi1DAO;
import hibernateDaos.CspsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomCspsDAO;
import customDaos.WithControl.CustomCspImplementsCrDAO;
import customDaos.WithControl.CustomCspImplementsCrHI1DAO;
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
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{

			String query;
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			CspsDAO cspsDAO = new CspsDAO();
			CustomCspsDAO customCspDao = new CustomCspsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, cspsDAO.getTabla());
			
			/* Anadimos filtro para cargar los CSPs que estan dentro del proyecto */
			FiltroRDHI filtroNotHidden = new FiltroRDHI("CSP_HIDDEN", 0);
			filtros.add(filtroNotHidden);
			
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
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String getCspAliasToPrealta(HttpServletRequest req) throws RdhiManagerException {
		
		String cspAlias = null;
		
		try 
		{
			String csp_id = Utiles.getParameter(req, "csp_id");
			int cspId = Integer.parseInt(csp_id);
			
			CspsDAO cspsDAO = new CspsDAO();
		    cspsDAO.setCSP_ID(cspId);
		    cspsDAO.select(null, 0);
		    
		    cspAlias = cspsDAO.getCSP_ALIAS();
		    
		    if (cspAlias.length() > 3)
				cspAlias = cspAlias.substring(0, 3); //Por si el Alias de la BBDD tiene mas de 3 caracteres nos quedamos con los 3 primeros
			else if(cspAlias.length() < 3)
				cspAlias = StringUtils.leftPad(cspAlias, 3, '0'); //Por si el Alias de la BBDD tiene menos de 3 caracteres rellenamos con ceros
		    	
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return cspAlias;
	}
	
	/**
	 * Método para comprobar si un CSPS implementa determinadas peticiones del catalogo, en funcion del servicio y el tipo de dato aportado.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public boolean checkIfCspsImplementsCatalogReq(HttpServletRequest req) throws RdhiManagerException{
		
		try{
			boolean cspImpCatalog = false;
			
			int cspId = Utiles.getParameterInt(req, "selected_csp", 0);
			int serviceId =  Utiles.getParameterInt(req, "service_id", 0);
			int inputTypeId = Utiles.getParameterInt(req, "input_field_type_id", 0);
			
			CspImplementsCrDAO catalogDao = new CspImplementsCrDAO();
			CustomCspImplementsCrDAO customCatalog = new CustomCspImplementsCrDAO();
			
			String query = customCatalog.queryGetCspImpByCspService(cspId, serviceId, inputTypeId);
			//Vector<CspImplementsCrBean> beans = new Vector<CspImplementsCrBean>();
			
			Vector<CspImplementsCrBean> catalogBeans = catalogDao.getVectorBeans(query, 0);
			/*Si la query devuelve registros, significa que hay peticiones*/
			if(catalogBeans.size()>0){
				cspImpCatalog = true;
			}
			
			return cspImpCatalog;
			
		}catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para comprobar si un CSPS implementa determinadas peticiones del catalogo, en funcion del servicio y el tipo de dato aportado.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public boolean checkIfCspsImplementsHi1CatalogReq(HttpServletRequest req) throws RdhiManagerException{
		
		try{
			boolean cspImpCatalog = false;
			
			int cspId = Utiles.getParameterInt(req, "selected_csp", 0);
			String arrCR_ID =  Utiles.getParameter(req, "arrCR_ID");
			
			CspImplementsCrHi1DAO catalogDao = new CspImplementsCrHi1DAO();
			CustomCspImplementsCrHI1DAO customCatalog = new CustomCspImplementsCrHI1DAO();
			
			String query = customCatalog.queryGetCspImpByCspHi1(cspId, arrCR_ID);
			//Vector<CspImplementsCrBean> beans = new Vector<CspImplementsCrBean>();
			
			Vector<CspImplementsCrHi1Bean> catalogCRVector = catalogDao.getVectorBeans(query, 0);
			/*Si la query devuelve registros, significa que hay peticiones*/
			if(catalogCRVector.size()>0){
				cspImpCatalog = true;
			}
			
			return cspImpCatalog;
			
		}catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}