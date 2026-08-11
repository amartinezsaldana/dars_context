package hibernateLecDaos.custom;

import hibernateLecDaos.Lc004RequestFilesDAO;

public class CustomLc004RequestFilesDAO extends Lc004RequestFilesDAO{

	/**
	 * Metodo que devuelve la query para obtener la informacion de los ficheros de una peticion a partir de su LC003_ID
	 * @return
	 */
	public String getSelectFileDataByLc003Id() {
		select = "SELECT * FROM " + TABLA + " WHERE LC004_LC003_ID = :P_LC003_ID";
		return select;
	}
}
