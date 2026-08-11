// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditDrBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditDrDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_DR";
	public static final String ALIAS = "audit_dr";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_DR_ID;
	private String AU_DR_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String DR_REQUEST_ID;
	private String COD_GRUPO;
	private String ORIGINAL_DR_REQUEST_ID;

	public AuditDrDAO() {
	}

	public AuditDrDAO(String AU_DR_ID, String AU_DR_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String DR_REQUEST_ID, String COD_GRUPO) {
		this.AU_DR_ID = AU_DR_ID;
		this.AU_DR_DATE = AU_DR_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.DR_REQUEST_ID = DR_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
	}

	public AuditDrDAO(String AU_DR_ID, String AU_DR_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String DR_REQUEST_ID, String COD_GRUPO,
			String ORIGINAL_DR_REQUEST_ID) {
		this.AU_DR_ID = AU_DR_ID;
		this.AU_DR_DATE = AU_DR_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.DR_REQUEST_ID = DR_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.ORIGINAL_DR_REQUEST_ID = ORIGINAL_DR_REQUEST_ID;
	}

	public String getAU_DR_ID() {
		return Utiles.esNulo(AU_DR_ID);
	}

	public void setAU_DR_ID(String AU_DR_ID) {
		this.AU_DR_ID = AU_DR_ID;
	}

	public String getAU_DR_DATE() {
		return Utiles.esNulo(AU_DR_DATE);
	}

	public void setAU_DR_DATE(String AU_DR_DATE) {
		this.AU_DR_DATE = AU_DR_DATE;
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

	public String getDR_REQUEST_ID() {
		return Utiles.esNulo(DR_REQUEST_ID);
	}

	public void setDR_REQUEST_ID(String DR_REQUEST_ID) {
		this.DR_REQUEST_ID = DR_REQUEST_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getORIGINAL_DR_REQUEST_ID() {
		return Utiles.esNulo(ORIGINAL_DR_REQUEST_ID);
	}

	public void setORIGINAL_DR_REQUEST_ID(String ORIGINAL_DR_REQUEST_ID) {
		this.ORIGINAL_DR_REQUEST_ID = ORIGINAL_DR_REQUEST_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_DR_ID = r.getString("AU_DR_ID");
			AU_DR_DATE = r.getString("AU_DR_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			DR_REQUEST_ID = r.getString("DR_REQUEST_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			ORIGINAL_DR_REQUEST_ID = r.getString("ORIGINAL_DR_REQUEST_ID");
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
				+ " ( AU_DR_ID, AU_DR_DATE, AUDIT_ACTION_ID, USER_NAME, DR_REQUEST_ID, COD_GRUPO, ORIGINAL_DR_REQUEST_ID ) Values ( '"
				+ escapeString(this.getAU_DR_ID()) + "', '"
				+ escapeString(this.getAU_DR_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getDR_REQUEST_ID()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
				+ escapeString(this.getORIGINAL_DR_REQUEST_ID()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AU_DR_ID='" + this.getAU_DR_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_DR_ID='" + this.getAU_DR_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_DR_ID='" + escapeString(this.getAU_DR_ID()) + "', " +

		ALIAS + ".AU_DR_DATE='" + escapeString(this.getAU_DR_DATE()) + "', " +

		ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".DR_REQUEST_ID='" + escapeString(this.getDR_REQUEST_ID())
				+ "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".ORIGINAL_DR_REQUEST_ID='"
				+ escapeString(this.getORIGINAL_DR_REQUEST_ID()) + "' " +

				" where " + ALIAS + ".AU_DR_ID='" + this.getAU_DR_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_DR_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_DR_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".DR_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".ORIGINAL_DR_REQUEST_ID like '%" + filtro + "%' ";
	}

	public AuditDrBean toBean() throws RdhiDAOException {
		try {
			AuditDrBean obj = new AuditDrBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
