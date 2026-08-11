// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.UserActionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class UserActionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "USER_ACTIONS";
	public static final String ALIAS = "user_actions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int USER_ACTION_ID;
	private String USER_ACTION_NAME;
	private String USER_ACTION_DESC;
	private int USER_ACTION_ACTIVE;
	private String USER_ACTION_ATTR_NAME;

	public UserActionsDAO() {
	}

	public UserActionsDAO(int USER_ACTION_ID, String USER_ACTION_NAME,
			int USER_ACTION_ACTIVE) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public UserActionsDAO(int USER_ACTION_ID, String USER_ACTION_NAME,
			String USER_ACTION_DESC, int USER_ACTION_ACTIVE,
			String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_DESC = USER_ACTION_DESC;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public int getUSER_ACTION_ID() {
		return USER_ACTION_ID;
	}

	public void setUSER_ACTION_ID(int USER_ACTION_ID) {
		this.USER_ACTION_ID = USER_ACTION_ID;
	}

	public String getUSER_ACTION_NAME() {
		return Utiles.esNulo(USER_ACTION_NAME);
	}

	public void setUSER_ACTION_NAME(String USER_ACTION_NAME) {
		this.USER_ACTION_NAME = USER_ACTION_NAME;
	}

	public String getUSER_ACTION_DESC() {
		return Utiles.esNulo(USER_ACTION_DESC);
	}

	public void setUSER_ACTION_DESC(String USER_ACTION_DESC) {
		this.USER_ACTION_DESC = USER_ACTION_DESC;
	}

	public int getUSER_ACTION_ACTIVE() {
		return USER_ACTION_ACTIVE;
	}

	public void setUSER_ACTION_ACTIVE(int USER_ACTION_ACTIVE) {
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public String getUSER_ACTION_ATTR_NAME() {
		return Utiles.esNulo(USER_ACTION_ATTR_NAME);
	}

	public void setUSER_ACTION_ATTR_NAME(String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			USER_ACTION_ID = r.getInt("USER_ACTION_ID");
			USER_ACTION_NAME = r.getString("USER_ACTION_NAME");
			USER_ACTION_DESC = r.getString("USER_ACTION_DESC");
			USER_ACTION_ACTIVE = r.getInt("USER_ACTION_ACTIVE");
			USER_ACTION_ATTR_NAME = r.getString("USER_ACTION_ATTR_NAME");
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
				+ " ( USER_ACTION_ID, USER_ACTION_NAME, USER_ACTION_DESC, USER_ACTION_ACTIVE, USER_ACTION_ATTR_NAME ) Values ( '"
				+ this.getUSER_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_ACTION_NAME()) + "', '"
				+ escapeString(this.getUSER_ACTION_DESC()) + "', '"
				+ this.getUSER_ACTION_ACTIVE() + "', '"
				+ escapeString(this.getUSER_ACTION_ATTR_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".USER_ACTION_ID='" + this.getUSER_ACTION_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".USER_ACTION_ID='"
				+ this.getUSER_ACTION_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".USER_ACTION_ID='" + this.getUSER_ACTION_ID() + "'," +

		ALIAS + ".USER_ACTION_NAME='"
				+ escapeString(this.getUSER_ACTION_NAME()) + "', " +

				ALIAS + ".USER_ACTION_DESC='"
				+ escapeString(this.getUSER_ACTION_DESC()) + "', " +

				ALIAS + ".USER_ACTION_ACTIVE='" + this.getUSER_ACTION_ACTIVE()
				+ "'," +

				ALIAS + ".USER_ACTION_ATTR_NAME='"
				+ escapeString(this.getUSER_ACTION_ATTR_NAME()) + "' " +

				" where " + ALIAS + ".USER_ACTION_ID='"
				+ this.getUSER_ACTION_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".USER_ACTION_ID like '%" + filtro + "%' or"
				+ ALIAS + ".USER_ACTION_NAME like '%" + filtro + "%' or"
				+ ALIAS + ".USER_ACTION_DESC like '%" + filtro + "%' or"
				+ ALIAS + ".USER_ACTION_ACTIVE like '%" + filtro + "%' or"
				+ ALIAS + ".USER_ACTION_ATTR_NAME like '%" + filtro + "%' ";
	}

	public UserActionsBean toBean() throws RdhiDAOException {
		try {
			UserActionsBean obj = new UserActionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
