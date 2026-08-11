// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditPrealtaBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditPrealtaDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_PREALTA";
	public static final String ALIAS = "audit_prealta";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_PREALTA_ID;
	private String AU_PREALTA_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String PREALTA_ID;
	private String COD_GRUPO;

	public AuditPrealtaDAO() {
	}

	public AuditPrealtaDAO(String AU_PREALTA_ID, String AU_PREALTA_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String PREALTA_ID,
			String COD_GRUPO) {
		this.AU_PREALTA_ID = AU_PREALTA_ID;
		this.AU_PREALTA_DATE = AU_PREALTA_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.PREALTA_ID = PREALTA_ID;
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getAU_PREALTA_ID() {
		return Utiles.esNulo(AU_PREALTA_ID);
	}

	public void setAU_PREALTA_ID(String AU_PREALTA_ID) {
		this.AU_PREALTA_ID = AU_PREALTA_ID;
	}

	public String getAU_PREALTA_DATE() {
		return Utiles.esNulo(AU_PREALTA_DATE);
	}

	public void setAU_PREALTA_DATE(String AU_PREALTA_DATE) {
		this.AU_PREALTA_DATE = AU_PREALTA_DATE;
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

	public String getPREALTA_ID() {
		return Utiles.esNulo(PREALTA_ID);
	}

	public void setPREALTA_ID(String PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_PREALTA_ID = r.getString("AU_PREALTA_ID");
			AU_PREALTA_DATE = r.getString("AU_PREALTA_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			PREALTA_ID = r.getString("PREALTA_ID");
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
				+ " ( AU_PREALTA_ID, AU_PREALTA_DATE, AUDIT_ACTION_ID, USER_NAME, PREALTA_ID, COD_GRUPO ) Values ( '"
				+ escapeString(this.getAU_PREALTA_ID()) + "', '"
				+ escapeString(this.getAU_PREALTA_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getPREALTA_ID()) + "', '"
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
				+ ".AU_PREALTA_ID='" + this.getAU_PREALTA_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_PREALTA_ID='"
				+ this.getAU_PREALTA_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_PREALTA_ID='" + escapeString(this.getAU_PREALTA_ID())
				+ "', " +

				ALIAS + ".AU_PREALTA_DATE='"
				+ escapeString(this.getAU_PREALTA_DATE()) + "', " +

				ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "',"
				+

				ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME())
				+ "', " +

				ALIAS + ".PREALTA_ID='" + escapeString(this.getPREALTA_ID())
				+ "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "' " +

				" where " + ALIAS + ".AU_PREALTA_ID='"
				+ this.getAU_PREALTA_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_PREALTA_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_PREALTA_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".PREALTA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' ";
	}

	public AuditPrealtaBean toBean() throws RdhiDAOException {
		try {
			AuditPrealtaBean obj = new AuditPrealtaBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
