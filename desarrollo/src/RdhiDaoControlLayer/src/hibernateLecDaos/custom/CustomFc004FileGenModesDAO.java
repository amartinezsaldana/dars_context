package hibernateLecDaos.custom;

import hibernateLecDaos.Fc004FileGenModesDAO;

public class CustomFc004FileGenModesDAO extends Fc004FileGenModesDAO{

	
	/**
	 * Metodo que devuelve la query para obtener los modos de generacion de un fichero a partir de un FC001_ID con una configuracion extra especifica
	 * @return
	 */
	public String getSelectFileGenModesByFc001IdWithExtraConfig() {
		select = "SELECT * FROM " + TABLA + " WHERE FC004_FC001_ID = :P_FC001_ID AND FC004_FC005_ID = :P_FC005_ID";
		return select;
	}
}
