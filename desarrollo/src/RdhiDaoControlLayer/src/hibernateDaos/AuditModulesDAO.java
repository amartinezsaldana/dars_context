// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AuditModulesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditModulesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "AUDIT_MODULES";
	public static final String ALIAS = "audit_modules";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int MODULE_ID;
	private String MODULE_NAME;
	private String MODULE_SHOW;

	public AuditModulesDAO() {
	}

	public AuditModulesDAO(int MODULE_ID, String MODULE_NAME) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
	}

	public AuditModulesDAO(int MODULE_ID, String MODULE_NAME, String MODULE_SHOW) {
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getMODULE_NAME() {
		return Utiles.esNulo(MODULE_NAME);
	}

	public void setMODULE_NAME(String MODULE_NAME) {
		this.MODULE_NAME = MODULE_NAME;
	}

	public String getMODULE_SHOW() {
		return Utiles.esNulo(MODULE_SHOW);
	}

	public void setMODULE_SHOW(String MODULE_SHOW) {
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			MODULE_ID = r.getInt("MODULE_ID");
			MODULE_NAME = r.getString("MODULE_NAME");
			MODULE_SHOW = r.getString("MODULE_SHOW");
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
		insert = "Insert into " + TABLA
				+ " ( MODULE_ID, MODULE_NAME, MODULE_SHOW ) Values ( '"
				+ this.getMODULE_ID() + "', '"
				+ escapeString(this.getMODULE_NAME()) + "', '"
				+ escapeString(this.getMODULE_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".MODULE_ID='" + this.getMODULE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".MODULE_ID='" + this.getMODULE_ID()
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

		ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

		ALIAS + ".MODULE_NAME='" + escapeString(this.getMODULE_NAME()) + "', " +

		ALIAS + ".MODULE_SHOW='" + escapeString(this.getMODULE_SHOW()) + "' " +

		" where " + ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".MODULE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".MODULE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_SHOW like '%" + filtro + "%' ";
	}

	public AuditModulesBean toBean() throws RdhiDAOException {
		try {
			AuditModulesBean obj = new AuditModulesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
