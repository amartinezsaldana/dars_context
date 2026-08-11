package managers;

import hibernateDaos.CountriesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomCountriesDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CountriesMgr extends AbstractMgr{
	
	public String getCountryCode(int countryId) throws RdhiManagerException {
			
			String countryCode = null;
			
			try 
			{
				CountriesDAO countriesDAO = new CountriesDAO();
				countriesDAO.setCOUNTRY_ID(countryId);
				countriesDAO.select(null, 0);
				countryCode = countriesDAO.getCOUNTRY_CODE();
			    
			} 
			catch (RdhiManagerException e) 
			{
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
				
			} catch (Exception e) 
			{			
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
	
			return countryCode;
		}
	/**
	 * Metodo que nos devuelve el prefijo del pais que se le pasa como parametro.
	 * CountryId 1 ( Espana ), devuelve 34
	 */
	public String getPhoneCode(int countryId) throws RdhiManagerException {
		
		String countryCode = null;
		
		try 
		{
			CountriesDAO countriesDAO = new CountriesDAO();
			countriesDAO.setCOUNTRY_ID(countryId);
			countriesDAO.select(null, 0);
			countryCode = countriesDAO.getPHONE_CODE();
		    
		} 
		catch (RdhiManagerException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		} catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return countryCode;
	}
	
	public String loadCountriesCodes(HttpServletRequest req) throws RdhiManagerException{
			Utiles.log.infoLog("Se procede a la carga del conjunto de paises");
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
				CountriesDAO countriesDAO = new CountriesDAO();
				Vector filtros = cargarFiltrosRDHI(req, countriesDAO.getTabla());
				
				beans = countriesDAO.getBeans(0, inicio, limit, filtros,sort, dir);
	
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
	 * Metodo para cargar los códigos de telefono con un filtrado que nos permita solo seleccionar los paises con un codigo telefonico definido
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadPhoneCodes(HttpServletRequest req) throws RdhiManagerException{
		Utiles.log.infoLog("Se procede a la carga del conjunto de paises");
		String responseMgr = null;
		CustomCountriesDAO customCountriesDao;
		try 
		{
				//Cargamos el numero de peticiones realizadas para el mandamiento en estado confirmadas y/o enviadas a CSP
				customCountriesDao = new CustomCountriesDAO();
				String queryRequest = customCountriesDao.getSelectFromPhoneCodes();
				Vector beans = customCountriesDao.getVectorBeans(queryRequest, 0);
				responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	 * Metodo para obtener el id del pais por codigo de pais
	 * 
	 * @param countryCode
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getCountryIdFromCountryCode (String countryCode) throws RdhiManagerException
	{
		CustomCountriesDAO customCountriesDao = new CustomCountriesDAO();
		
		try 
		{
			String query = customCountriesDao.getSelectFromCode(countryCode);
			customCountriesDao.getBean(null, query, 0);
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
		
		return customCountriesDao.getCOUNTRY_ID();
	}

}
