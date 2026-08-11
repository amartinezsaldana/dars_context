// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AdUsersBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AdUsersDAO extends AbstractRdhiDAO {

	public static final String TABLA = "AD_USERS";
	public static final String ALIAS = "ad_users";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int AD_USER_PK_ID;
	private String USER_CODE;

	public AdUsersDAO() {
	}

	public AdUsersDAO(int AD_USER_PK_ID, String USER_CODE) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
		this.USER_CODE = USER_CODE;
	}

	public int getAD_USER_PK_ID() {
		return AD_USER_PK_ID;
	}

	public void setAD_USER_PK_ID(int AD_USER_PK_ID) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
	}

	public String getUSER_CODE() {
		return Utiles.esNulo(USER_CODE);
	}

	public void setUSER_CODE(String USER_CODE) {
		this.USER_CODE = USER_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AD_USER_PK_ID = r.getInt("AD_USER_PK_ID");
			USER_CODE = r.getString("USER_CODE");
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
				+ " ( AD_USER_PK_ID, USER_CODE ) Values ( '"
				+ this.getAD_USER_PK_ID() + "', '"
				+ escapeString(this.getUSER_CODE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AD_USER_PK_ID='" + this.getAD_USER_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AD_USER_PK_ID='"
				+ this.getAD_USER_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AD_USER_PK_ID='" + this.getAD_USER_PK_ID() + "'," +

		ALIAS + ".USER_CODE='" + escapeString(this.getUSER_CODE()) + "' " +

		" where " + ALIAS + ".AD_USER_PK_ID='" + this.getAD_USER_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AD_USER_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".USER_CODE like '%" + filtro + "%' ";
	}

	public AdUsersBean toBean() throws RdhiDAOException {
		try {
			AdUsersBean obj = new AdUsersBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
