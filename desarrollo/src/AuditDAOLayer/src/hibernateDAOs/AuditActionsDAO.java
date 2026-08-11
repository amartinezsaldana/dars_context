// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditActionsBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditActionsDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_ACTIONS";
	public static final String ALIAS = "audit_actions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int AU_ACTION_ID;
	private int MODULE_ID;
	private String AU_ACTION_DESC;
	private String AU_ACTION_SHOW;
	private String AU_ACTION_STRING;
	private String DB_TABLE;

	public AuditActionsDAO() {
	}

	public AuditActionsDAO(int AU_ACTION_ID, int MODULE_ID,
			String AU_ACTION_DESC, String AU_ACTION_SHOW,
			String AU_ACTION_STRING, String DB_TABLE) {
		this.AU_ACTION_ID = AU_ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.AU_ACTION_DESC = AU_ACTION_DESC;
		this.AU_ACTION_SHOW = AU_ACTION_SHOW;
		this.AU_ACTION_STRING = AU_ACTION_STRING;
		this.DB_TABLE = DB_TABLE;
	}

	public int getAU_ACTION_ID() {
		return AU_ACTION_ID;
	}

	public void setAU_ACTION_ID(int AU_ACTION_ID) {
		this.AU_ACTION_ID = AU_ACTION_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getAU_ACTION_DESC() {
		return Utiles.esNulo(AU_ACTION_DESC);
	}

	public void setAU_ACTION_DESC(String AU_ACTION_DESC) {
		this.AU_ACTION_DESC = AU_ACTION_DESC;
	}

	public String getAU_ACTION_SHOW() {
		return Utiles.esNulo(AU_ACTION_SHOW);
	}

	public void setAU_ACTION_SHOW(String AU_ACTION_SHOW) {
		this.AU_ACTION_SHOW = AU_ACTION_SHOW;
	}

	public String getAU_ACTION_STRING() {
		return Utiles.esNulo(AU_ACTION_STRING);
	}

	public void setAU_ACTION_STRING(String AU_ACTION_STRING) {
		this.AU_ACTION_STRING = AU_ACTION_STRING;
	}

	public String getDB_TABLE() {
		return Utiles.esNulo(DB_TABLE);
	}

	public void setDB_TABLE(String DB_TABLE) {
		this.DB_TABLE = DB_TABLE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_ACTION_ID = r.getInt("AU_ACTION_ID");
			MODULE_ID = r.getInt("MODULE_ID");
			AU_ACTION_DESC = r.getString("AU_ACTION_DESC");
			AU_ACTION_SHOW = r.getString("AU_ACTION_SHOW");
			AU_ACTION_STRING = r.getString("AU_ACTION_STRING");
			DB_TABLE = r.getString("DB_TABLE");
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
				+ " ( AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE ) Values ( '"
				+ this.getAU_ACTION_ID() + "', '" + this.getMODULE_ID()
				+ "', '" + escapeString(this.getAU_ACTION_DESC()) + "', '"
				+ escapeString(this.getAU_ACTION_SHOW()) + "', '"
				+ escapeString(this.getAU_ACTION_STRING()) + "', '"
				+ escapeString(this.getDB_TABLE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AU_ACTION_ID='" + this.getAU_ACTION_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_ACTION_ID='"
				+ this.getAU_ACTION_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_ACTION_ID='" + this.getAU_ACTION_ID() + "'," +

		ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

		ALIAS + ".AU_ACTION_DESC='" + escapeString(this.getAU_ACTION_DESC())
				+ "', " +

				ALIAS + ".AU_ACTION_SHOW='"
				+ escapeString(this.getAU_ACTION_SHOW()) + "', " +

				ALIAS + ".AU_ACTION_STRING='"
				+ escapeString(this.getAU_ACTION_STRING()) + "', " +

				ALIAS + ".DB_TABLE='" + escapeString(this.getDB_TABLE()) + "' "
				+

				" where " + ALIAS + ".AU_ACTION_ID='" + this.getAU_ACTION_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_ACTION_ID like '%" + filtro + "%' or"
				+ ALIAS + ".MODULE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".AU_ACTION_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".AU_ACTION_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".AU_ACTION_STRING like '%" + filtro + "%' or" + ALIAS
				+ ".DB_TABLE like '%" + filtro + "%' ";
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
