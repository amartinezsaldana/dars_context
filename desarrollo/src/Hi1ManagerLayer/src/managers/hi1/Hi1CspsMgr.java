package managers.hi1;

import hibernateBeans.CspImplementsCspCasesBean;
import hibernateBeans.CspsBean;
import hibernateDaos.CspImplementsCspCasesDAO;
import hibernateDaos.CspsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.CspConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomCspsDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.CSPS
 *
 */

public class Hi1CspsMgr extends AbstractMgr {
	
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
			/*A pesar de ser el modulo de HI1, utilizamos el filtro RDHI para cargar los filtros de las querys,
			 * debido a que los DAOs heredan de AbstractRDHI y los metodos que se usan en esa clase hacen uso
			 * del filtroRDHI.*/
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, cspsDAO.getTabla());
			
			/* Anadimos filtro para cargar los CSPs que estan dentro del proyecto */
			FiltroRDHI filtroNotHidden = new FiltroRDHI("CSP_HIDDEN_HI1", 0);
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
	 * Metodo que devuelve el CspAlias correspondiente a un CspId (devuelve 3 caracteres)
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getCspNamefromCspId(int cspId) throws RdhiManagerException{
		
		String cspName = null;
		try
		{
			cspName = searchCspById(cspId).getCSP_DESC();
		}
		catch (RdhiManagerException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return cspName;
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
		
		return id;
		
	}
	
	/**
	 * Método para cargar los casos especiales para el envio de peticiones a una operadora.
	 * @param cspsID
	 * @param crId
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public Vector<CspImplementsCspCasesBean> getCspsSpecialCases(int cspsID, int crId)throws RdhiManagerException{
		
		try{
			Vector<CspImplementsCspCasesBean> beans = new Vector<CspImplementsCspCasesBean>();			
			
			CspImplementsCspCasesDAO cspImpCspDao = new CspImplementsCspCasesDAO();	
			String query = "SELECT * FROM "+cspImpCspDao.getTabla()+" WHERE CSP_ROOT_ID = "+cspsID+" AND CATALOG_REQ_ID = "+
					crId+" AND MODULE_ID = "+AuditConstants.HI1_MODULE;
			beans = cspImpCspDao.getVectorBeans(query, 0);
			
			return beans;
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}	
	
	/**
	 * Método para devolver el alias de la operadora a la que se enviarán las peticiones.
	 * @param alias
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public String getAliasCspCargado(String alias)throws RdhiManagerException{
		//Comprobamos si tiene Host Alias y si es así sustituimos el Csp por este
		CspsBean cpsBean = searchCspById(getCspIdFromCspAlias(alias));
		if(cpsBean.getCSP_HOST_ALIAS_HI1().equals(Constants.NOT_AVALIBLE_TEXT)){
			return alias;
		}else{
			return cpsBean.getCSP_HOST_ALIAS_HI1();
		}
	}
	
	/**
	 * Metodo que devolvera el alias de la operadora host en el caso de que sean TME o YOI si se trata de una operadora virtual que tenga TME como CSP HOST
	 * 
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	//Ticket 4199
	public String getCspHostSpCasesAlias(String alias) throws RdhiManagerException{
		//Comprobamos si su Host Alias es TME y en ese caso sustituimos el Csp por este
		CspsBean cspBean = searchCspById(getCspIdFromCspAlias(alias));
		
		if(cspBean.getCSP_HOST_ALIAS_HI1().equals(CspConstants.TME_ALIAS)){
			return cspBean.getCSP_HOST_ALIAS_HI1();
		}
		else if(cspBean.getCSP_HOST_ALIAS_HI1().equals(CspConstants.YOI_ALIAS)){
			return cspBean.getCSP_HOST_ALIAS_HI1();
		}
		else{
			return alias;
		}
	}
	
}