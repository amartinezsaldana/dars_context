// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AuditActionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditActionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "AUDIT_ACTIONS";
	public static final String ALIAS = "audit_actions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ACTION_ID;
	private int MODULE_ID;
	private String ACTION_NAME;
	private String ACTION_DESC;
	private String ACTION_SHOW;

	public AuditActionsDAO() {
	}

	public AuditActionsDAO(int ACTION_ID, int MODULE_ID, String ACTION_NAME) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
	}

	public AuditActionsDAO(int ACTION_ID, int MODULE_ID, String ACTION_NAME,
			String ACTION_DESC, String ACTION_SHOW) {
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
		this.ACTION_DESC = ACTION_DESC;
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public int getACTION_ID() {
		return ACTION_ID;
	}

	public void setACTION_ID(int ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getACTION_NAME() {
		return Utiles.esNulo(ACTION_NAME);
	}

	public void setACTION_NAME(String ACTION_NAME) {
		this.ACTION_NAME = ACTION_NAME;
	}

	public String getACTION_DESC() {
		return Utiles.esNulo(ACTION_DESC);
	}

	public void setACTION_DESC(String ACTION_DESC) {
		this.ACTION_DESC = ACTION_DESC;
	}

	public String getACTION_SHOW() {
		return Utiles.esNulo(ACTION_SHOW);
	}

	public void setACTION_SHOW(String ACTION_SHOW) {
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ACTION_ID = r.getInt("ACTION_ID");
			MODULE_ID = r.getInt("MODULE_ID");
			ACTION_NAME = r.getString("ACTION_NAME");
			ACTION_DESC = r.getString("ACTION_DESC");
			ACTION_SHOW = r.getString("ACTION_SHOW");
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
				+ " ( ACTION_ID, MODULE_ID, ACTION_NAME, ACTION_DESC, ACTION_SHOW ) Values ( '"
				+ this.getACTION_ID() + "', '" + this.getMODULE_ID() + "', '"
				+ escapeString(this.getACTION_NAME()) + "', '"
				+ escapeString(this.getACTION_DESC()) + "', '"
				+ escapeString(this.getACTION_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ACTION_ID='" + this.getACTION_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ACTION_ID='" + this.getACTION_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ACTION_ID='" + this.getACTION_ID() + "'," +

		ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

		ALIAS + ".ACTION_NAME='" + escapeString(this.getACTION_NAME()) + "', " +

		ALIAS + ".ACTION_DESC='" + escapeString(this.getACTION_DESC()) + "', " +

		ALIAS + ".ACTION_SHOW='" + escapeString(this.getACTION_SHOW()) + "' " +

		" where " + ALIAS + ".ACTION_ID='" + this.getACTION_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ACTION_ID like '%" + filtro + "%' or"
				+ ALIAS + ".MODULE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ACTION_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".ACTION_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".ACTION_SHOW like '%" + filtro + "%' ";
	}

	public AuditActionsBean toBean() throws RdhiDAOException {
		try {
			AuditActionsBean obj = new AuditActionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
