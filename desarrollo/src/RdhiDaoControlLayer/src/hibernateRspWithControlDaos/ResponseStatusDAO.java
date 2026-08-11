// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ResponseStatusBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ResponseStatusDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "RESPONSE_STATUS";
	public static final String ALIAS = "response_status";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RESPONSE_STATUS_ID;
	private String RESPONSE_STATUS_SHOW;
	private String RESPONSE_STATUS_DESC;

	public ResponseStatusDAO() {
	}

	public ResponseStatusDAO(int RESPONSE_STATUS_ID, String RESPONSE_STATUS_SHOW) {
		this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
		this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
	}

	public ResponseStatusDAO(int RESPONSE_STATUS_ID,
			String RESPONSE_STATUS_SHOW, String RESPONSE_STATUS_DESC) {
		this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
		this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
		this.RESPONSE_STATUS_DESC = RESPONSE_STATUS_DESC;
	}

	public int getRESPONSE_STATUS_ID() {
		return RESPONSE_STATUS_ID;
	}

	public void setRESPONSE_STATUS_ID(int RESPONSE_STATUS_ID) {
		this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
	}

	public String getRESPONSE_STATUS_SHOW() {
		return Utiles.esNulo(RESPONSE_STATUS_SHOW);
	}

	public void setRESPONSE_STATUS_SHOW(String RESPONSE_STATUS_SHOW) {
		this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
	}

	public String getRESPONSE_STATUS_DESC() {
		return Utiles.esNulo(RESPONSE_STATUS_DESC);
	}

	public void setRESPONSE_STATUS_DESC(String RESPONSE_STATUS_DESC) {
		this.RESPONSE_STATUS_DESC = RESPONSE_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RESPONSE_STATUS_ID = r.getInt("RESPONSE_STATUS_ID");
			RESPONSE_STATUS_SHOW = r.getString("RESPONSE_STATUS_SHOW");
			RESPONSE_STATUS_DESC = r.getString("RESPONSE_STATUS_DESC");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( RESPONSE_STATUS_ID, RESPONSE_STATUS_SHOW, RESPONSE_STATUS_DESC ) Values ( '"
				+ this.getRESPONSE_STATUS_ID() + "', '"
				+ escapeString(this.getRESPONSE_STATUS_SHOW()) + "', '"
				+ escapeString(this.getRESPONSE_STATUS_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RESPONSE_STATUS_ID='" + this.getRESPONSE_STATUS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_STATUS_ID='"
				+ this.getRESPONSE_STATUS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RESPONSE_STATUS_ID='" + this.getRESPONSE_STATUS_ID() + "'," +

		ALIAS + ".RESPONSE_STATUS_SHOW='"
				+ escapeString(this.getRESPONSE_STATUS_SHOW()) + "', " +

				ALIAS + ".RESPONSE_STATUS_DESC='"
				+ escapeString(this.getRESPONSE_STATUS_DESC()) + "' " +

				" where " + ALIAS + ".RESPONSE_STATUS_ID='"
				+ this.getRESPONSE_STATUS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RESPONSE_STATUS_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_STATUS_SHOW like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_STATUS_DESC like '%" + filtro
				+ "%' ";
	}

	public ResponseStatusBean toBean() throws RdhiDAOException {
		try {
			ResponseStatusBean obj = new ResponseStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
