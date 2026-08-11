// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.FlowStatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class FlowStatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "FLOW_STATES";
	public static final String ALIAS = "flow_states";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int FLOW_STATE_ID;
	private String FLOW_STATE_SHOW;
	private String FLOW_STATE_DESC;

	public FlowStatesDAO() {
	}

	public FlowStatesDAO(int FLOW_STATE_ID, String FLOW_STATE_SHOW) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public FlowStatesDAO(int FLOW_STATE_ID, String FLOW_STATE_SHOW,
			String FLOW_STATE_DESC) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public int getFLOW_STATE_ID() {
		return FLOW_STATE_ID;
	}

	public void setFLOW_STATE_ID(int FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public String getFLOW_STATE_SHOW() {
		return Utiles.esNulo(FLOW_STATE_SHOW);
	}

	public void setFLOW_STATE_SHOW(String FLOW_STATE_SHOW) {
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public String getFLOW_STATE_DESC() {
		return Utiles.esNulo(FLOW_STATE_DESC);
	}

	public void setFLOW_STATE_DESC(String FLOW_STATE_DESC) {
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FLOW_STATE_ID = r.getInt("FLOW_STATE_ID");
			FLOW_STATE_SHOW = r.getString("FLOW_STATE_SHOW");
			FLOW_STATE_DESC = r.getString("FLOW_STATE_DESC");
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
				+ " ( FLOW_STATE_ID, FLOW_STATE_SHOW, FLOW_STATE_DESC ) Values ( '"
				+ this.getFLOW_STATE_ID() + "', '"
				+ escapeString(this.getFLOW_STATE_SHOW()) + "', '"
				+ escapeString(this.getFLOW_STATE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".FLOW_STATE_ID='" + this.getFLOW_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".FLOW_STATE_ID='"
				+ this.getFLOW_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".FLOW_STATE_ID='" + this.getFLOW_STATE_ID() + "'," +

		ALIAS + ".FLOW_STATE_SHOW='" + escapeString(this.getFLOW_STATE_SHOW())
				+ "', " +

				ALIAS + ".FLOW_STATE_DESC='"
				+ escapeString(this.getFLOW_STATE_DESC()) + "' " +

				" where " + ALIAS + ".FLOW_STATE_ID='"
				+ this.getFLOW_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".FLOW_STATE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".FLOW_STATE_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".FLOW_STATE_DESC like '%" + filtro + "%' ";
	}

	public FlowStatesBean toBean() throws RdhiDAOException {
		try {
			FlowStatesBean obj = new FlowStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
