package customDaos;

import exceptions.RdhiDAOException;
import hibernateDaos.CancelRequestsDAO;

public class CustomCancelRequestsDAO extends CancelRequestsDAO {
	public static final String TABLA = "CANCEL_REQUESTS";
	public static final String ALIAS = "cancel_requests";
	
	public CustomCancelRequestsDAO() {
	}
	

	public CustomCancelRequestsDAO(int dataHeaderId) throws RdhiDAOException{
		try{
			this.setDATA_HEADER_ID(dataHeaderId);
			getByPk(0);
		}finally{
			select=null;
		}
	}
	
	/**
	 * Metodo que devuelve la query necesaria para la seleccion de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionara el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".DATA_HEADER_ID='"
				+ this.getDATA_HEADER_ID() + "'";
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		return super.getDelete();
	}
}
