package hibernateLecDaos.custom;

import hibernateLecDaos.Fc003DestinatariosDAO;

public class CustomFc003DestinatariosDAO extends Fc003DestinatariosDAO{

	/**
	 * Metodo que devuelve la query para obtener los destinatarios de un fichero a partir de su FC001_ID y su FC002_ID 
	 * @return
	 */
	public String getSelectDestinatarioByFc001IdAndFc002Id() {
		select = "SELECT * FROM " + TABLA + " WHERE FC003_FC001_ID = :P_FC001_ID AND FC003_FC002_ID = :P_FC002_ID";
		return select;
	}
}
