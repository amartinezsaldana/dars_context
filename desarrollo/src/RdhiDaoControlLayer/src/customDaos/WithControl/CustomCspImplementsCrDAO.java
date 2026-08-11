package customDaos.WithControl;

import hibernateDaos.CspImplementsCrDAO;

public class CustomCspImplementsCrDAO extends CspImplementsCrDAO {

	/**
	 * Formamos la query para comprobar si una operadora implementa las peticiones del catalogo segun los parametros recibidos.
	 * @param cspId
	 * @param serviceId
	 * @param inputFieldId
	 * @return
	 */
	public String queryGetCspImpByCspService(int cspId, int serviceId, int inputFieldId){
		String query = "SELECT * FROM CSP_IMPLEMENTS_CR JOIN CATALOGUE_REQUESTS ON CSP_IMPLEMENTS_CR.CR_ID = CATALOGUE_REQUESTS.CR_ID "+
				" WHERE CSP_ID = "+cspId+" AND SERVICE_ID = "+serviceId+" AND IN_FIELD_TYPE_ID = "+inputFieldId+
				" AND CSP_IMPLEMENTS_CR.CR_IMPLEMENTED = 1 ";
		return query;
	}
}
