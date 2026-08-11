// Generated 04-jun-2019 11:41:22 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos.custom;

import hibernateLecDaos.Lc022OficioAttachmentDAO;

public class CustomLc022OficioAttachmentDAO extends Lc022OficioAttachmentDAO {

	private static final long serialVersionUID = 1L;


	/**
	 * Metodo que devuelve la query para obtener los datos del adjunto de un Oficio a partir de su id
	 * 
	 * @return
	 */
	public String getSelectAttachmentByOficioId() {
		
		String  query = "SELECT * FROM "+ TABLA +" WHERE LC022_LC002_ID = :P_LC022_LC002_ID";
		return query;
	}	
	
	/**
	 * Metodo que devuelve la query para obtener los datos del adjunto de un Oficio
	 * 
	 * @return
	 */
	public String getSelectOficioAttachmentByOficioId() {
		update = "SELECT * FROM " + TABLA + " WHERE LC022_LC002_ID = :P_OFICIO_ID";
		return update;
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el adjunto del Oficio
	 * 
	 * @return
	 */
	public String getUpdateOficioAttachmentByOficioId() {
		update = "UPDATE " + TABLA + " SET LC022_ATT_FILENAME = :P_FILENAME, LC022_ATT_FILEPATH = :P_FILEPATH WHERE LC022_LC002_ID = :P_OFICIO_ID";
		return update;
	}
}
