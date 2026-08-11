// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ResponseProcessStateBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ResponseProcessStateDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "RESPONSE_PROCESS_STATE";
	public static final String ALIAS = "response_process_state";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RESPONSE_PROCESS_STATE_ID;
	private String RESPONSE_PROCESS_STATE_SHOW;
	private String RESPONSE_PROCESS_STATE_DESC;

	public ResponseProcessStateDAO() {
	}

	public ResponseProcessStateDAO(int RESPONSE_PROCESS_STATE_ID,
			String RESPONSE_PROCESS_STATE_SHOW) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
	}

	public ResponseProcessStateDAO(int RESPONSE_PROCESS_STATE_ID,
			String RESPONSE_PROCESS_STATE_SHOW,
			String RESPONSE_PROCESS_STATE_DESC) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
		this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
	}

	public int getRESPONSE_PROCESS_STATE_ID() {
		return RESPONSE_PROCESS_STATE_ID;
	}

	public void setRESPONSE_PROCESS_STATE_ID(int RESPONSE_PROCESS_STATE_ID) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
	}

	public String getRESPONSE_PROCESS_STATE_SHOW() {
		return Utiles.esNulo(RESPONSE_PROCESS_STATE_SHOW);
	}

	public void setRESPONSE_PROCESS_STATE_SHOW(
			String RESPONSE_PROCESS_STATE_SHOW) {
		this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
	}

	public String getRESPONSE_PROCESS_STATE_DESC() {
		return Utiles.esNulo(RESPONSE_PROCESS_STATE_DESC);
	}

	public void setRESPONSE_PROCESS_STATE_DESC(
			String RESPONSE_PROCESS_STATE_DESC) {
		this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RESPONSE_PROCESS_STATE_ID = r.getInt("RESPONSE_PROCESS_STATE_ID");
			RESPONSE_PROCESS_STATE_SHOW = r
					.getString("RESPONSE_PROCESS_STATE_SHOW");
			RESPONSE_PROCESS_STATE_DESC = r
					.getString("RESPONSE_PROCESS_STATE_DESC");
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
				+ " ( RESPONSE_PROCESS_STATE_ID, RESPONSE_PROCESS_STATE_SHOW, RESPONSE_PROCESS_STATE_DESC ) Values ( '"
				+ this.getRESPONSE_PROCESS_STATE_ID() + "', '"
				+ escapeString(this.getRESPONSE_PROCESS_STATE_SHOW()) + "', '"
				+ escapeString(this.getRESPONSE_PROCESS_STATE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RESPONSE_PROCESS_STATE_ID='"
				+ this.getRESPONSE_PROCESS_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_PROCESS_STATE_ID='"
				+ this.getRESPONSE_PROCESS_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RESPONSE_PROCESS_STATE_ID='"
				+ this.getRESPONSE_PROCESS_STATE_ID() + "'," +

				ALIAS + ".RESPONSE_PROCESS_STATE_SHOW='"
				+ escapeString(this.getRESPONSE_PROCESS_STATE_SHOW()) + "', " +

				ALIAS + ".RESPONSE_PROCESS_STATE_DESC='"
				+ escapeString(this.getRESPONSE_PROCESS_STATE_DESC()) + "' " +

				" where " + ALIAS + ".RESPONSE_PROCESS_STATE_ID='"
				+ this.getRESPONSE_PROCESS_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RESPONSE_PROCESS_STATE_ID like '%"
				+ filtro + "%' or" + ALIAS
				+ ".RESPONSE_PROCESS_STATE_SHOW like '%" + filtro + "%' or"
				+ ALIAS + ".RESPONSE_PROCESS_STATE_DESC like '%" + filtro
				+ "%' ";
	}

	public ResponseProcessStateBean toBean() throws RdhiDAOException {
		try {
			ResponseProcessStateBean obj = new ResponseProcessStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
