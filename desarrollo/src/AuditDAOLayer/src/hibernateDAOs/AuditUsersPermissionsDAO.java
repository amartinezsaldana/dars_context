// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditUsersPermissionsBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditUsersPermissionsDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_USERS_PERMISSIONS";
	public static final String ALIAS = "audit_users_permissions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_USER_PERMISSION_ID;
	private String AU_USER_PERMISSION_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String USER_GIVEN_PERMISSIONS_NAME;
	private String ENTITY_PERMISSIONS_NAME;
	private String COD_GRUPO;

	public AuditUsersPermissionsDAO() {
	}

	public AuditUsersPermissionsDAO(String AU_USER_PERMISSION_ID,
			String AU_USER_PERMISSION_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String USER_GIVEN_PERMISSIONS_NAME,
			String ENTITY_PERMISSIONS_NAME, String COD_GRUPO) {
		this.AU_USER_PERMISSION_ID = AU_USER_PERMISSION_ID;
		this.AU_USER_PERMISSION_DATE = AU_USER_PERMISSION_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.USER_GIVEN_PERMISSIONS_NAME = USER_GIVEN_PERMISSIONS_NAME;
		this.ENTITY_PERMISSIONS_NAME = ENTITY_PERMISSIONS_NAME;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_USER_PERMISSION_ID() {
		return Utiles.esNulo(AU_USER_PERMISSION_ID);
	}

	public void setAU_USER_PERMISSION_ID(String AU_USER_PERMISSION_ID) {
		this.AU_USER_PERMISSION_ID = AU_USER_PERMISSION_ID;
	}

	public String getAU_USER_PERMISSION_DATE() {
		return Utiles.esNulo(AU_USER_PERMISSION_DATE);
	}

	public void setAU_USER_PERMISSION_DATE(String AU_USER_PERMISSION_DATE) {
		this.AU_USER_PERMISSION_DATE = AU_USER_PERMISSION_DATE;
	}

	public int getAUDIT_ACTION_ID() {
		return AUDIT_ACTION_ID;
	}

	public void setAUDIT_ACTION_ID(int AUDIT_ACTION_ID) {
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getUSER_GIVEN_PERMISSIONS_NAME() {
		return Utiles.esNulo(USER_GIVEN_PERMISSIONS_NAME);
	}

	public void setUSER_GIVEN_PERMISSIONS_NAME(
			String USER_GIVEN_PERMISSIONS_NAME) {
		this.USER_GIVEN_PERMISSIONS_NAME = USER_GIVEN_PERMISSIONS_NAME;
	}

	public String getENTITY_PERMISSIONS_NAME() {
		return Utiles.esNulo(ENTITY_PERMISSIONS_NAME);
	}

	public void setENTITY_PERMISSIONS_NAME(String ENTITY_PERMISSIONS_NAME) {
		this.ENTITY_PERMISSIONS_NAME = ENTITY_PERMISSIONS_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_USER_PERMISSION_ID = r.getString("AU_USER_PERMISSION_ID");
			AU_USER_PERMISSION_DATE = r.getString("AU_USER_PERMISSION_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			USER_GIVEN_PERMISSIONS_NAME = r
					.getString("USER_GIVEN_PERMISSIONS_NAME");
			ENTITY_PERMISSIONS_NAME = r.getString("ENTITY_PERMISSIONS_NAME");
			COD_GRUPO = r.getString("COD_GRUPO");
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
				+ " ( AU_USER_PERMISSION_ID, AU_USER_PERMISSION_DATE, AUDIT_ACTION_ID, USER_NAME, USER_GIVEN_PERMISSIONS_NAME, ENTITY_PERMISSIONS_NAME, COD_GRUPO ) Values ( '"
				+ escapeString(this.getAU_USER_PERMISSION_ID()) + "', '"
				+ escapeString(this.getAU_USER_PERMISSION_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getUSER_GIVEN_PERMISSIONS_NAME()) + "', '"
				+ escapeString(this.getENTITY_PERMISSIONS_NAME()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AU_USER_PERMISSION_ID='" + this.getAU_USER_PERMISSION_ID()
				+ "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_USER_PERMISSION_ID='"
				+ this.getAU_USER_PERMISSION_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_USER_PERMISSION_ID='"
				+ escapeString(this.getAU_USER_PERMISSION_ID()) + "', " +

				ALIAS + ".AU_USER_PERMISSION_DATE='"
				+ escapeString(this.getAU_USER_PERMISSION_DATE()) + "', " +

				ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "',"
				+

				ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME())
				+ "', " +

				ALIAS + ".USER_GIVEN_PERMISSIONS_NAME='"
				+ escapeString(this.getUSER_GIVEN_PERMISSIONS_NAME()) + "', " +

				ALIAS + ".ENTITY_PERMISSIONS_NAME='"
				+ escapeString(this.getENTITY_PERMISSIONS_NAME()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "' " +

				" where " + ALIAS + ".AU_USER_PERMISSION_ID='"
				+ this.getAU_USER_PERMISSION_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_USER_PERMISSION_ID like '%" + filtro
				+ "%' or" + ALIAS + ".AU_USER_PERMISSION_DATE like '%" + filtro
				+ "%' or" + ALIAS + ".AUDIT_ACTION_ID like '%" + filtro
				+ "%' or" + ALIAS + ".USER_NAME like '%" + filtro + "%' or"
				+ ALIAS + ".USER_GIVEN_PERMISSIONS_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".ENTITY_PERMISSIONS_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".COD_GRUPO like '%" + filtro + "%' ";
	}

	public AuditUsersPermissionsBean toBean() throws RdhiDAOException {
		try {
			AuditUsersPermissionsBean obj = new AuditUsersPermissionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
