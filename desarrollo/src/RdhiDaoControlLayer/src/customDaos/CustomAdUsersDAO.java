package customDaos;

import hibernateDaos.AdUsersDAO;

public class CustomAdUsersDAO extends AdUsersDAO{
		
		
	/**
	 * Metodod que devuelve la query para obtener el id de usuario
	 * 
	 * @param userCode
	 * @return
	 */
		public String getSelectAdUserByUserCode(String userCode) {
			select = "SELECT * FROM " + TABLA + " WHERE USER_CODE = '" + userCode + "'";
			return select;
		}
}
