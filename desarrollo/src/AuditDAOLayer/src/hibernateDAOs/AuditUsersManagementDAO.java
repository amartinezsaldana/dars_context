// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditUsersManagementBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditUsersManagementDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_USERS_MANAGEMENT";
	public static final String ALIAS = "audit_users_management";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_USER_MANAGEMENT_ID;
	private String AU_USER_MANAGEMENT_DATE;
	private int AUDIT_ACTION_ID;
	private String USERNAME;
	private String ACTION_GIVEN_USER_NAME;
	private String DESCRIPTION;
	private String COD_GRUPO;

	public AuditUsersManagementDAO() {
	}

	public AuditUsersManagementDAO(String AU_USER_MANAGEMENT_ID,
			String AU_USER_MANAGEMENT_DATE, int AUDIT_ACTION_ID) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public AuditUsersManagementDAO(String AU_USER_MANAGEMENT_ID,
			String AU_USER_MANAGEMENT_DATE, int AUDIT_ACTION_ID,
			String USERNAME, String ACTION_GIVEN_USER_NAME, String DESCRIPTION,
			String COD_GRUPO) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USERNAME = USERNAME;
		this.ACTION_GIVEN_USER_NAME = ACTION_GIVEN_USER_NAME;
		this.DESCRIPTION = DESCRIPTION;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_USER_MANAGEMENT_ID() {
		return Utiles.esNulo(AU_USER_MANAGEMENT_ID);
	}

	public void setAU_USER_MANAGEMENT_ID(String AU_USER_MANAGEMENT_ID) {
		this.AU_USER_MANAGEMENT_ID = AU_USER_MANAGEMENT_ID;
	}

	public String getAU_USER_MANAGEMENT_DATE() {
		return Utiles.esNulo(AU_USER_MANAGEMENT_DATE);
	}

	public void setAU_USER_MANAGEMENT_DATE(String AU_USER_MANAGEMENT_DATE) {
		this.AU_USER_MANAGEMENT_DATE = AU_USER_MANAGEMENT_DATE;
	}

	public int getAUDIT_ACTION_ID() {
		return AUDIT_ACTION_ID;
	}

	public void setAUDIT_ACTION_ID(int AUDIT_ACTION_ID) {
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
	}

	public String getUSERNAME() {
		return Utiles.esNulo(USERNAME);
	}

	public void setUSERNAME(String USERNAME) {
		this.USERNAME = USERNAME;
	}

	public String getACTION_GIVEN_USER_NAME() {
		return Utiles.esNulo(ACTION_GIVEN_USER_NAME);
	}

	public void setACTION_GIVEN_USER_NAME(String ACTION_GIVEN_USER_NAME) {
		this.ACTION_GIVEN_USER_NAME = ACTION_GIVEN_USER_NAME;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);
	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_USER_MANAGEMENT_ID = r.getString("AU_USER_MANAGEMENT_ID");
			AU_USER_MANAGEMENT_DATE = r.getString("AU_USER_MANAGEMENT_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USERNAME = r.getString("USERNAME");
			ACTION_GIVEN_USER_NAME = r.getString("ACTION_GIVEN_USER_NAME");
			DESCRIPTION = r.getString("DESCRIPTION");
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
				+ " ( AU_USER_MANAGEMENT_ID, AU_USER_MANAGEMENT_DATE, AUDIT_ACTION_ID, USERNAME, ACTION_GIVEN_USER_NAME, DESCRIPTION, COD_GRUPO ) Values ( '"
				+ escapeString(this.getAU_USER_MANAGEMENT_ID()) + "', '"
				+ escapeString(this.getAU_USER_MANAGEMENT_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSERNAME()) + "', '"
				+ escapeString(this.getACTION_GIVEN_USER_NAME()) + "', '"
				+ escapeString(this.getDESCRIPTION()) + "', '"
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
				+ ".AU_USER_MANAGEMENT_ID='" + this.getAU_USER_MANAGEMENT_ID()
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
				+ " where " + ALIAS + ".AU_USER_MANAGEMENT_ID='"
				+ this.getAU_USER_MANAGEMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_USER_MANAGEMENT_ID='"
				+ escapeString(this.getAU_USER_MANAGEMENT_ID()) + "', " +

				ALIAS + ".AU_USER_MANAGEMENT_DATE='"
				+ escapeString(this.getAU_USER_MANAGEMENT_DATE()) + "', " +

				ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "',"
				+

				ALIAS + ".USERNAME='" + escapeString(this.getUSERNAME())
				+ "', " +

				ALIAS + ".ACTION_GIVEN_USER_NAME='"
				+ escapeString(this.getACTION_GIVEN_USER_NAME()) + "', " +

				ALIAS + ".DESCRIPTION='" + escapeString(this.getDESCRIPTION())
				+ "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "' " +

				" where " + ALIAS + ".AU_USER_MANAGEMENT_ID='"
				+ this.getAU_USER_MANAGEMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_USER_MANAGEMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".AU_USER_MANAGEMENT_DATE like '%" + filtro
				+ "%' or" + ALIAS + ".AUDIT_ACTION_ID like '%" + filtro
				+ "%' or" + ALIAS + ".USERNAME like '%" + filtro + "%' or"
				+ ALIAS + ".ACTION_GIVEN_USER_NAME like '%" + filtro + "%' or"
				+ ALIAS + ".DESCRIPTION like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' ";
	}

	public AuditUsersManagementBean toBean() throws RdhiDAOException {
		try {
			AuditUsersManagementBean obj = new AuditUsersManagementBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
