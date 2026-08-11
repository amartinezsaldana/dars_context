package managers;

import customDaos.CustomAQDAO;
import utilities.manager.AbstractMgr;


/**
 * Manager encargado de distintas operaciones con las tablas de colas AQ
 * 
 * @author IYD-AQC
 *
 */
public class AQMgr extends AbstractMgr{

	
	/**
	 * Metodo que devuelve el numero de registros de una tabla de colas AQ
	 * 
	 * @param AQTableName
	 * @return
	 * @throws Exception
	 */
	public int getCountRegFromAQTable(String AQTableName) throws Exception{
		CustomAQDAO customAqDao = new CustomAQDAO(); 
		int regCount = 0;
		
		try {
			regCount = customAqDao.executeSelectCount(customAqDao.getSelectCountRegFromAQTable(AQTableName));			
			return regCount;
		}
		catch(Exception e) {
			throw e;
		}
	}
}
