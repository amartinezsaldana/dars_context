// Generated 18-jul-2018 12:21:05 by Hibernate Tools 3.4.0.CR1
package hibernateLecDaos.custom;

import hibernateLecDaos.Fc001FileGenerationDAO;

public class CustomFc001FileGenerationDAO extends Fc001FileGenerationDAO {

	/**
	 * Metodo que devuelve la query para obtener los datos de generacion a partir del CSP_ID, LEA_ID, MODULE_ID y CATALOGUE_ID
	 * 
	 * @return
	 */
	public String getSelectFileGeneration() {
		select = "SELECT * FROM " + TABLA + " WHERE "
				+ "FC001_MODULE_ID = :P_MODULE_ID AND "
				+ "FC001_CSP_ID = :P_CSP_ID AND "
				+ "FC001_LEA_ID = :P_LEA_ID AND "
				+ "FC001_CATALOG_ID = :P_CATALOG_ID";
		return select;
	}
}
