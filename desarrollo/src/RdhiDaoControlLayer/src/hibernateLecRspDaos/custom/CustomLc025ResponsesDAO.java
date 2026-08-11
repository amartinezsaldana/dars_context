// Generated 18-jul-2018 12:21:05 by Hibernate Tools 3.4.0.CR1
package hibernateLecRspDaos.custom;

import hibernateLecRspDaos.Lc025ResponsesDAO;

public class CustomLc025ResponsesDAO extends Lc025ResponsesDAO {


	/**
	 * Metodo que devuelve la query para actualizar el tipo de fichero de respuesta recibido
	 * @return
	 */
	public String getUpdateLc0027IdByLecNumber() {
		update = "UPDATE "+TABLA+" SET LC025_LC027_ID = :P_LC027_ID WHERE LC025_FILENAME = :P_FILENAME";
		return update;
	}

}
