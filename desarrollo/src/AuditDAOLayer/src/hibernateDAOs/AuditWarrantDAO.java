// Generated 22-ene-2018 16:52:42 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.AuditWarrantBean;
import dao.AbstractAuditDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditWarrantDAO extends AbstractAuditDAO {

	public static final String TABLA = "AUDIT_WARRANT";
	public static final String ALIAS = "audit_warrant";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String AU_WARRANT_ID;
	private String AU_WARRANT_DATE;
	private int AUDIT_ACTION_ID;
	private String USER_NAME;
	private String WARRANT_ID_XML;
	private String COD_GRUPO;
	private String ORIGINAL_WARRAN_ID_XML;

	public AuditWarrantDAO() {
	}

	public AuditWarrantDAO(String AU_WARRANT_ID, String AU_WARRANT_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String WARRANT_ID_XML,
			String COD_GRUPO) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.COD_GRUPO = COD_GRUPO;
	}

	public AuditWarrantDAO(String AU_WARRANT_ID, String AU_WARRANT_DATE,
			int AUDIT_ACTION_ID, String USER_NAME, String WARRANT_ID_XML,
			String COD_GRUPO, String ORIGINAL_WARRAN_ID_XML) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
		this.AUDIT_ACTION_ID = AUDIT_ACTION_ID;
		this.USER_NAME = USER_NAME;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.COD_GRUPO = COD_GRUPO;
		this.ORIGINAL_WARRAN_ID_XML = ORIGINAL_WARRAN_ID_XML;
	}

	public String getAU_WARRANT_ID() {
		return Utiles.esNulo(AU_WARRANT_ID);
	}

	public void setAU_WARRANT_ID(String AU_WARRANT_ID) {
		this.AU_WARRANT_ID = AU_WARRANT_ID;
	}

	public String getAU_WARRANT_DATE() {
		return Utiles.esNulo(AU_WARRANT_DATE);
	}

	public void setAU_WARRANT_DATE(String AU_WARRANT_DATE) {
		this.AU_WARRANT_DATE = AU_WARRANT_DATE;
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

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);
	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getORIGINAL_WARRAN_ID_XML() {
		return Utiles.esNulo(ORIGINAL_WARRAN_ID_XML);
	}

	public void setORIGINAL_WARRAN_ID_XML(String ORIGINAL_WARRAN_ID_XML) {
		this.ORIGINAL_WARRAN_ID_XML = ORIGINAL_WARRAN_ID_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AU_WARRANT_ID = r.getString("AU_WARRANT_ID");
			AU_WARRANT_DATE = r.getString("AU_WARRANT_DATE");
			AUDIT_ACTION_ID = r.getInt("AUDIT_ACTION_ID");
			USER_NAME = r.getString("USER_NAME");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			COD_GRUPO = r.getString("COD_GRUPO");
			ORIGINAL_WARRAN_ID_XML = r.getString("ORIGINAL_WARRAN_ID_XML");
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
				+ " ( AU_WARRANT_ID, AU_WARRANT_DATE, AUDIT_ACTION_ID, USER_NAME, WARRANT_ID_XML, COD_GRUPO, ORIGINAL_WARRAN_ID_XML ) Values ( '"
				+ escapeString(this.getAU_WARRANT_ID()) + "', '"
				+ escapeString(this.getAU_WARRANT_DATE()) + "', '"
				+ this.getAUDIT_ACTION_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getWARRANT_ID_XML()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
				+ escapeString(this.getORIGINAL_WARRAN_ID_XML()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AU_WARRANT_ID='" + this.getAU_WARRANT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AU_WARRANT_ID='"
				+ this.getAU_WARRANT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AU_WARRANT_ID='" + escapeString(this.getAU_WARRANT_ID())
				+ "', " +

				ALIAS + ".AU_WARRANT_DATE='"
				+ escapeString(this.getAU_WARRANT_DATE()) + "', " +

				ALIAS + ".AUDIT_ACTION_ID='" + this.getAUDIT_ACTION_ID() + "',"
				+

				ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME())
				+ "', " +

				ALIAS + ".WARRANT_ID_XML='"
				+ escapeString(this.getWARRANT_ID_XML()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".ORIGINAL_WARRAN_ID_XML='"
				+ escapeString(this.getORIGINAL_WARRAN_ID_XML()) + "' " +

				" where " + ALIAS + ".AU_WARRANT_ID='"
				+ this.getAU_WARRANT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AU_WARRANT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".AU_WARRANT_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ID_XML like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".ORIGINAL_WARRAN_ID_XML like '%" + filtro + "%' ";
	}

	public AuditWarrantBean toBean() throws RdhiDAOException {
		try {
			AuditWarrantBean obj = new AuditWarrantBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
