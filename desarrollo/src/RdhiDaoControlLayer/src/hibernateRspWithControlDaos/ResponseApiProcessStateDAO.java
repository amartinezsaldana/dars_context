// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ResponseApiProcessStateBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ResponseApiProcessStateDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "RESPONSE_API_PROCESS_STATE";
	public static final String ALIAS = "response_api_process_state";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RSP_API_PROCESS_STATE_ID;
	private String RSP_API_PROCESS_STATE_SHOW;
	private String RSP_API_PROCESS_STATE_DESC;

	public ResponseApiProcessStateDAO() {
	}

	public ResponseApiProcessStateDAO(int RSP_API_PROCESS_STATE_ID) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
	}

	public ResponseApiProcessStateDAO(int RSP_API_PROCESS_STATE_ID,
			String RSP_API_PROCESS_STATE_SHOW, String RSP_API_PROCESS_STATE_DESC) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
		this.RSP_API_PROCESS_STATE_SHOW = RSP_API_PROCESS_STATE_SHOW;
		this.RSP_API_PROCESS_STATE_DESC = RSP_API_PROCESS_STATE_DESC;
	}

	public int getRSP_API_PROCESS_STATE_ID() {
		return RSP_API_PROCESS_STATE_ID;
	}

	public void setRSP_API_PROCESS_STATE_ID(int RSP_API_PROCESS_STATE_ID) {
		this.RSP_API_PROCESS_STATE_ID = RSP_API_PROCESS_STATE_ID;
	}

	public String getRSP_API_PROCESS_STATE_SHOW() {
		return Utiles.esNulo(RSP_API_PROCESS_STATE_SHOW);
	}

	public void setRSP_API_PROCESS_STATE_SHOW(String RSP_API_PROCESS_STATE_SHOW) {
		this.RSP_API_PROCESS_STATE_SHOW = RSP_API_PROCESS_STATE_SHOW;
	}

	public String getRSP_API_PROCESS_STATE_DESC() {
		return Utiles.esNulo(RSP_API_PROCESS_STATE_DESC);
	}

	public void setRSP_API_PROCESS_STATE_DESC(String RSP_API_PROCESS_STATE_DESC) {
		this.RSP_API_PROCESS_STATE_DESC = RSP_API_PROCESS_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RSP_API_PROCESS_STATE_ID = r.getInt("RSP_API_PROCESS_STATE_ID");
			RSP_API_PROCESS_STATE_SHOW = r
					.getString("RSP_API_PROCESS_STATE_SHOW");
			RSP_API_PROCESS_STATE_DESC = r
					.getString("RSP_API_PROCESS_STATE_DESC");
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
				+ " ( RSP_API_PROCESS_STATE_ID, RSP_API_PROCESS_STATE_SHOW, RSP_API_PROCESS_STATE_DESC ) Values ( '"
				+ this.getRSP_API_PROCESS_STATE_ID() + "', '"
				+ escapeString(this.getRSP_API_PROCESS_STATE_SHOW()) + "', '"
				+ escapeString(this.getRSP_API_PROCESS_STATE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RSP_API_PROCESS_STATE_ID='"
				+ this.getRSP_API_PROCESS_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RSP_API_PROCESS_STATE_ID='"
				+ this.getRSP_API_PROCESS_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RSP_API_PROCESS_STATE_ID='"
				+ this.getRSP_API_PROCESS_STATE_ID() + "'," +

				ALIAS + ".RSP_API_PROCESS_STATE_SHOW='"
				+ escapeString(this.getRSP_API_PROCESS_STATE_SHOW()) + "', " +

				ALIAS + ".RSP_API_PROCESS_STATE_DESC='"
				+ escapeString(this.getRSP_API_PROCESS_STATE_DESC()) + "' " +

				" where " + ALIAS + ".RSP_API_PROCESS_STATE_ID='"
				+ this.getRSP_API_PROCESS_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RSP_API_PROCESS_STATE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RSP_API_PROCESS_STATE_SHOW like '%"
				+ filtro + "%' or" + ALIAS
				+ ".RSP_API_PROCESS_STATE_DESC like '%" + filtro + "%' ";
	}

	public ResponseApiProcessStateBean toBean() throws RdhiDAOException {
		try {
			ResponseApiProcessStateBean obj = new ResponseApiProcessStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
