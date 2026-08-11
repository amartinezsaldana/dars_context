package managers;

import hibernateBeans.ProvincesBean;
import hibernateDaos.ProvincesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomProvincesDAO;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.PROVINCES
 *
 */
public class ProvincesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadProvinces(HttpServletRequest req) throws RdhiManagerException {
		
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
			
			int loadNoIdentificado = Utiles.getParameterInt(req, "loadNoIdentificado", 0);
			int countryCode = Utiles.getParameterInt(req, "country_code", 0);
			int loadOthers = Utiles.getParameterInt(req, "load_Others", 0);
	
			ProvincesDAO provincesDAO = new ProvincesDAO();
			Vector filtros = cargarFiltrosRDHI(req, provincesDAO.getTabla());
			
			//Cargamos las provincias del pais seleccionado.
			if (countryCode != 0){
				FiltroRDHI filt = new FiltroRDHI();
				if(loadOthers == 0){
					filt = new FiltroRDHI("COUNTRY_ID", countryCode);
				}else{
					//Tendremos que cargar el valor NO_IDENTIFICADO de la tabla de provincias
					filt = new FiltroRDHI("COUNTRY_ID",Constants.COUNTRY_CODE_NO_IDENTIF, FiltroRDHI.NUMERIC, FiltroRDHI.IGUAL);
				}
		    	filtros.add(filt);
			}
			
			//Si no queremos cargar el valor de provincia NO IDENTIFICADO, anadimos el filtro para no cargar ese valor
			if (loadNoIdentificado == 0)
			{
				FiltroRDHI f = new FiltroRDHI("PROVINCE_ID", Constants.PROVINCE_CODE_NO_IDENTIF, FiltroRDHI.NUMERIC, FiltroRDHI.DISTINTO, provincesDAO.getTabla());
				filtros.add(f);
			}
		
			beans = provincesDAO.getBeans(0, inicio, limit, filtros,sort, dir);

			numReg = provincesDAO.getNumRegistros(0);
			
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
	
	
	/**
	 * Método para recuperar los datos de una provincia a partir de su id.
	 * @param provinceId
	 * @return
	 * @throws RdhiManagerException 
	 */
	 
	public ProvincesBean loadProvinceById(int provinceId) throws RdhiManagerException{
		
		Vector<?> beans = new Vector<Object>();
		ProvincesDAO provinceDAO = new ProvincesDAO();
		ProvincesBean provinceBean = new ProvincesBean();
		try 
		{
			provinceDAO.setPROVINCE_ID(provinceId);
			provinceDAO.getSelect();		
			
			beans = provinceDAO.getBeans(0);
			//Recuperamos el único registro con el beans.get(0), ya que no debe venir vacio.
			provinceBean = (ProvincesBean) beans.get(0);
				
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
		
		return provinceBean;
		
	}
	
	/**
	 * Metodo para recuperar los datos de una provincia por su código
	 * @param provinceId
	 * @return
	 * @throws RdhiManagerException
	 */
	public ProvincesBean loadProvinceByCode(String provinceCode) throws RdhiManagerException{


		ProvincesBean provinceBean = new ProvincesBean();
		try 
		{
			CustomProvincesDAO customProvDao = new CustomProvincesDAO();
			customProvDao.setPROVINCE_CODE(provinceCode);
			provinceBean = (ProvincesBean) customProvDao.getBeanObject(customProvDao.getSelectProvinceByCode(), 0);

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

		return provinceBean;

	}
}