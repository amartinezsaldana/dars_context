// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditLiBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditLiDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_LI";
	public static final String ALIAS = "audit_li";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_LI_ID;
	private String AU_LI_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String LI_REQUEST_ID;
	private String COD_GRUPO;
	private String ORIGINAL_LI_REQUEST_ID;

	public AuditLiDAO() {
	}

	public AuditLiDAO(String AU_LI_ID, String AU_LI_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String LI_REQUEST_ID, String COD_GRUPO) {
		this.AU_LI_ID = AU_LI_ID;
		this.AU_LI_DATE = AU_LI_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.LI_REQUEST_ID = LI_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
	}

	public AuditLiDAO(String AU_LI_ID, String AU_LI_DATE, int AUDIT_ACTION_ID,
			String USER_NAME, String LI_REQUEST_ID, String COD_GRUPO,
			String ORIGINAL_LI_REQUEST_ID) {
		this.AU_LI_ID = AU_LI_ID;
		this.AU_LI_DATE = AU_LI_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.LI_REQUEST_ID = LI_REQUEST_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.ORIGINAL_LI_REQUEST_ID = ORIGINAL_LI_REQUEST_ID;
	}

	public String getAU_LI_ID() {
		return Utiles.esNulo(AU_LI_ID);
	}

	public void setAU_LI_ID(String AU_LI_ID) {
		this.AU_LI_ID = AU_LI_ID;
	}

	public String getAU_LI_DATE() {
		return Utiles.esNulo(AU_LI_DATE);
	}

	public void setAU_LI_DATE(String AU_LI_DATE) {
		this.AU_LI_DATE = AU_LI_DATE;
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

	public String getLI_REQUEST_ID() {
		return Utiles.esNulo(LI_REQUEST_ID);
	}

	public void setLI_REQUEST_ID(String LI_REQUEST_ID) {
		this.LI_REQUEST_ID = LI_REQUEST_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getORIGINAL_LI_REQUEST_ID() {
		return Utiles.esNulo(ORIGINAL_LI_REQUEST_ID);
	}

	public void setORIGINAL_LI_REQUEST_ID(String ORIGINAL_LI_REQUEST_ID) {
		this.ORIGINAL_LI_REQUEST_ID = ORIGINAL_LI_REQUEST_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_LI_ID = r.getString("AU_LI_ID");
			AU_LI_DATE = r.getString("AU_LI_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			LI_REQUEST_ID = r.getString("LI_REQUEST_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			ORIGINAL_LI_REQUEST_ID = r.getString("ORIGINAL_LI_REQUEST_ID");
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
				+ " ( AU_LI_ID, AU_LI_DATE, AUDIT_ACTION_ID, USER_NAME, LI_REQUEST_ID, COD_GRUPO, ORIGINAL_LI_REQUEST_ID ) Values ( '"
				+ escapeString(this.getAU_LI_ID()) + "', '"
				+ escapeString(this.getAU_LI_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getLI_REQUEST_ID()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
				+ escapeString(this.getORIGINAL_LI_REQUEST_ID()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AU_LI_ID='" + this.getAU_LI_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_LI_ID='" + this.getAU_LI_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_LI_ID='" + escapeString(this.getAU_LI_ID()) + "', " +

		ALIAS + ".AU_LI_DATE='" + escapeString(this.getAU_LI_DATE()) + "', " +

		ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".LI_REQUEST_ID='" + escapeString(this.getLI_REQUEST_ID())
				+ "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".ORIGINAL_LI_REQUEST_ID='"
				+ escapeString(this.getORIGINAL_LI_REQUEST_ID()) + "' " +

				" where " + ALIAS + ".AU_LI_ID='" + this.getAU_LI_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_LI_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_LI_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".LI_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".ORIGINAL_LI_REQUEST_ID like '%" + filtro + "%' ";
	}

	public AuditLiBean toBean() throws RdhiDAOException {
		try {
			AuditLiBean obj = new AuditLiBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
