package hibernateLecDaos.custom;

import hibernateLecDaos.Co004ModuleCspConfigDAO;

public class CustomCo004ModuleCspConfigDAO extends Co004ModuleCspConfigDAO{

	/**
	 * Metodo que devuelve la query para obtener los datos de configuracion de una CSP a partir de su CSP_ID
	 * @return
	 */
	public String getSelectCspConfigByCspId() {
		select = "SELECT * FROM " + TABLA + " WHERE CO004_CSP_ID = :P_CSP_ID";
		return select;
	}
}
