// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.RoleActionPermissionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class RoleActionPermissionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "ROLE_ACTION_PERMISSIONS";
	public static final String ALIAS = "role_action_permissions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ROLE_ACTION_PERMISSION_ID;
	private int VALUE;
	private String ROLE_NAME;
	private String ACTION_ATTR_NAME;

	public RoleActionPermissionsDAO() {
	}

	public RoleActionPermissionsDAO(int ROLE_ACTION_PERMISSION_ID, int VALUE,
			String ROLE_NAME, String ACTION_ATTR_NAME) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
		this.VALUE = VALUE;
		this.ROLE_NAME = ROLE_NAME;
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public int getROLE_ACTION_PERMISSION_ID() {
		return ROLE_ACTION_PERMISSION_ID;
	}

	public void setROLE_ACTION_PERMISSION_ID(int ROLE_ACTION_PERMISSION_ID) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
	}

	public int getVALUE() {
		return VALUE;
	}

	public void setVALUE(int VALUE) {
		this.VALUE = VALUE;
	}

	public String getROLE_NAME() {
		return Utiles.esNulo(ROLE_NAME);
	}

	public void setROLE_NAME(String ROLE_NAME) {
		this.ROLE_NAME = ROLE_NAME;
	}

	public String getACTION_ATTR_NAME() {
		return Utiles.esNulo(ACTION_ATTR_NAME);
	}

	public void setACTION_ATTR_NAME(String ACTION_ATTR_NAME) {
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ROLE_ACTION_PERMISSION_ID = r.getInt("ROLE_ACTION_PERMISSION_ID");
			VALUE = r.getInt("VALUE");
			ROLE_NAME = r.getString("ROLE_NAME");
			ACTION_ATTR_NAME = r.getString("ACTION_ATTR_NAME");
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
				+ " ( ROLE_ACTION_PERMISSION_ID, VALUE, ROLE_NAME, ACTION_ATTR_NAME ) Values ( '"
				+ this.getROLE_ACTION_PERMISSION_ID() + "', '"
				+ this.getVALUE() + "', '" + escapeString(this.getROLE_NAME())
				+ "', '" + escapeString(this.getACTION_ATTR_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ROLE_ACTION_PERMISSION_ID='"
				+ this.getROLE_ACTION_PERMISSION_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ROLE_ACTION_PERMISSION_ID='"
				+ this.getROLE_ACTION_PERMISSION_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ROLE_ACTION_PERMISSION_ID='"
				+ this.getROLE_ACTION_PERMISSION_ID() + "'," +

				ALIAS + ".VALUE='" + this.getVALUE() + "'," +

				ALIAS + ".ROLE_NAME='" + escapeString(this.getROLE_NAME())
				+ "', " +

				ALIAS + ".ACTION_ATTR_NAME='"
				+ escapeString(this.getACTION_ATTR_NAME()) + "' " +

				" where " + ALIAS + ".ROLE_ACTION_PERMISSION_ID='"
				+ this.getROLE_ACTION_PERMISSION_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ROLE_ACTION_PERMISSION_ID like '%"
				+ filtro + "%' or" + ALIAS + ".VALUE like '%" + filtro
				+ "%' or" + ALIAS + ".ROLE_NAME like '%" + filtro + "%' or"
				+ ALIAS + ".ACTION_ATTR_NAME like '%" + filtro + "%' ";
	}

	public RoleActionPermissionsBean toBean() throws RdhiDAOException {
		try {
			RoleActionPermissionsBean obj = new RoleActionPermissionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
