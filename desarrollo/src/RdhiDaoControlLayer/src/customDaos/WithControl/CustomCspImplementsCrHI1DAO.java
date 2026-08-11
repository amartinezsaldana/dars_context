package customDaos.WithControl;

import hibernateDaos.CspImplementsCrHi1DAO;

public class CustomCspImplementsCrHI1DAO extends CspImplementsCrHi1DAO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Formamos la query para comprobar si una operadora implementa las peticiones del catalogo segun los parametros recibidos.
	 * @param cspId
	 * @param serviceId
	 * @return
	 */
	public String queryGetCspImpByCspHi1(int cspId, String arrCR_ID){
		String query = "select CSP_IMPLEMENTS_CR_HI1.* " +
		"from CSP_IMPLEMENTS_CR_HI1 " +
		"left join HI1_CATALOGUE_REQUESTS on CSP_IMPLEMENTS_CR_HI1.HI1_CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
		"where CSP_ID = "+ cspId + " and HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID in (" + arrCR_ID + ") and HI1_CR_IMPL = 0";
		return query;
	}
}
