// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditLeBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditLeDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_LE";
	public static final String ALIAS = "audit_le";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_LE_ID;
	private String AU_LE_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String LE_REFERENCE_NUMBER;
	private String COD_GRUPO;

	public AuditLeDAO() {
	}

	public AuditLeDAO(String AU_LE_ID, String AU_LE_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String LE_REFERENCE_NUMBER, String COD_GRUPO) {
		this.AU_LE_ID = AU_LE_ID;
		this.AU_LE_DATE = AU_LE_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_LE_ID() {
		return Utiles.esNulo(AU_LE_ID);
	}

	public void setAU_LE_ID(String AU_LE_ID) {
		this.AU_LE_ID = AU_LE_ID;
	}

	public String getAU_LE_DATE() {
		return Utiles.esNulo(AU_LE_DATE);
	}

	public void setAU_LE_DATE(String AU_LE_DATE) {
		this.AU_LE_DATE = AU_LE_DATE;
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

	public String getLE_REFERENCE_NUMBER() {
		return Utiles.esNulo(LE_REFERENCE_NUMBER);
	}

	public void setLE_REFERENCE_NUMBER(String LE_REFERENCE_NUMBER) {
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_LE_ID = r.getString("AU_LE_ID");
			AU_LE_DATE = r.getString("AU_LE_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			LE_REFERENCE_NUMBER = r.getString("LE_REFERENCE_NUMBER");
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
				+ " ( AU_LE_ID, AU_LE_DATE, AUDIT_ACTION_ID, USER_NAME, LE_REFERENCE_NUMBER, COD_GRUPO ) Values ( '"
				+ escapeString(this.getAU_LE_ID()) + "', '"
				+ escapeString(this.getAU_LE_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getLE_REFERENCE_NUMBER()) + "', '"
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
				+ ".AU_LE_ID='" + this.getAU_LE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_LE_ID='" + this.getAU_LE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_LE_ID='" + escapeString(this.getAU_LE_ID()) + "', " +

		ALIAS + ".AU_LE_DATE='" + escapeString(this.getAU_LE_DATE()) + "', " +

		ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".LE_REFERENCE_NUMBER='"
				+ escapeString(this.getLE_REFERENCE_NUMBER()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "' " +

				" where " + ALIAS + ".AU_LE_ID='" + this.getAU_LE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_LE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_LE_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".LE_REFERENCE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' ";
	}

	public AuditLeBean toBean() throws RdhiDAOException {
		try {
			AuditLeBean obj = new AuditLeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
