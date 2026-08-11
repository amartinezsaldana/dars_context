package managers.Reception.WithControl;

import customDaos.WithControl.CustomCountriesDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
/**
 * Manager para la tabla Countries de la BBDD de Recepcion.
 * @author DARS
 *
 */
public class CountriesWithControlMgr extends AbstractMgr{
	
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
