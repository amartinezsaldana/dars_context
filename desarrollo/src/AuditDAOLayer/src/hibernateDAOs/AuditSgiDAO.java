// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditSgiBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditSgiDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_SGI";
	public static final String ALIAS = "audit_sgi";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_SGI_ID;
	private String AU_SGI_DATE;
	private int AUDIT_ACION_ID;
	private String USER_NAME;
	private String SGI_REFERENCE_NUMBER;
	private String COD_GRUPO;

	public AuditSgiDAO() {
	}

	public AuditSgiDAO(String AU_SGI_ID, String AU_SGI_DATE,
			int AUDIT_ACION_ID, String USER_NAME, String SGI_REFERENCE_NUMBER,
			String COD_GRUPO) {
		this.AU_SGI_ID = AU_SGI_ID;
		this.AU_SGI_DATE = AU_SGI_DATE;
		this.AUDIT_ACION_ID = AUDIT_ACION_ID;
		this.USER_NAME = USER_NAME;
		this.SGI_REFERENCE_NUMBER = SGI_REFERENCE_NUMBER;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_SGI_ID() {
		return Utiles.esNulo(AU_SGI_ID);
	}

	public void setAU_SGI_ID(String AU_SGI_ID) {
		this.AU_SGI_ID = AU_SGI_ID;
	}

	public String getAU_SGI_DATE() {
		return Utiles.esNulo(AU_SGI_DATE);
	}

	public void setAU_SGI_DATE(String AU_SGI_DATE) {
		this.AU_SGI_DATE = AU_SGI_DATE;
	}

	public int getAUDIT_ACION_ID() {
		return AUDIT_ACION_ID;
	}

	public void setAUDIT_ACION_ID(int AUDIT_ACION_ID) {
		this.AUDIT_ACION_ID = AUDIT_ACION_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getSGI_REFERENCE_NUMBER() {
		return Utiles.esNulo(SGI_REFERENCE_NUMBER);
	}

	public void setSGI_REFERENCE_NUMBER(String SGI_REFERENCE_NUMBER) {
		this.SGI_REFERENCE_NUMBER = SGI_REFERENCE_NUMBER;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_SGI_ID = r.getString("AU_SGI_ID");
			AU_SGI_DATE = r.getString("AU_SGI_DATE");
			AUDIT_ACION_ID = r.getInt("AUDIT_ACION_ID");
			USER_NAME = r.getString("USER_NAME");
			SGI_REFERENCE_NUMBER = r.getString("SGI_REFERENCE_NUMBER");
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
				+ " ( AU_SGI_ID, AU_SGI_DATE, AUDIT_ACION_ID, USER_NAME, SGI_REFERENCE_NUMBER, COD_GRUPO ) Values ( '"
				+ escapeString(this.getAU_SGI_ID()) + "', '"
				+ escapeString(this.getAU_SGI_DATE()) + "', '"
				+ this.getAUDIT_ACION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getSGI_REFERENCE_NUMBER()) + "', '"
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
				+ ".AU_SGI_ID='" + this.getAU_SGI_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_SGI_ID='" + this.getAU_SGI_ID()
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

		ALIAS + ".AU_SGI_ID='" + escapeString(this.getAU_SGI_ID()) + "', " +

		ALIAS + ".AU_SGI_DATE='" + escapeString(this.getAU_SGI_DATE()) + "', " +

		ALIAS + ".AUDIT_ACION_ID='" + this.getAUDIT_ACION_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".SGI_REFERENCE_NUMBER='"
				+ escapeString(this.getSGI_REFERENCE_NUMBER()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "' " +

				" where " + ALIAS + ".AU_SGI_ID='" + this.getAU_SGI_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_SGI_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_SGI_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".SGI_REFERENCE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' ";
	}

	public AuditSgiBean toBean() throws RdhiDAOException {
		try {
			AuditSgiBean obj = new AuditSgiBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
