package customDaos.WithControl;

import exceptions.RdhiManagerException;
import hibernateDaos.ServicesDAO;

public class CustomServicesDAO extends ServicesDAO {
	
	public CustomServicesDAO() {
		
	}

	
	/**
	 * Método que devuelve SERVICE_SHOW de la tabla SERVICES filtrados por CSP_ID
	 * 
	 * @param alias
	 * @return
	 */

	public String getServicesByCSP(int csp_id) throws RdhiManagerException {

		select = "select DISTINCT SERVICES.* from SERVICES "
				+ "INNER JOIN CATALOGUE_REQUESTS ON CATALOGUE_REQUESTS.SERVICE_ID = SERVICES.SERVICE_ID "
				+ "WHERE CATALOGUE_REQUESTS.CR_ID IN (SELECT CR_ID FROM CSP_IMPLEMENTS_CR WHERE CSP_ID = " 
				+ csp_id + " AND CR_IMPLEMENTED = 1)";
		return select;
	}
}
