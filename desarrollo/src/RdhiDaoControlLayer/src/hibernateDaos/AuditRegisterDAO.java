// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import java.util.Date;

import hibernateBeans.AuditRegisterBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AuditRegisterDAO extends AbstractRdhiDAO {

	public static final String TABLA = "AUDIT_REGISTER";
	public static final String ALIAS = "audit_register";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int AUDIT_ID;
	private int ACTION_ID;
	private int SENT_REQUEST_ID;
	private int SILC_USER_ID;
	private String AUDIT_DESC;
	private Date AUDIT_DATE_TIME;
	private int CANCEL_REQUEST_ID;
	private int GET_STATUS_REQUEST_ID;
	private String WARRANT_PROCEDURE_NUMBER;

	public AuditRegisterDAO() {
	}

	public AuditRegisterDAO(int AUDIT_ID, int ACTION_ID, Date AUDIT_DATE_TIME) {
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public AuditRegisterDAO(int AUDIT_ID, int ACTION_ID, int SENT_REQUEST_ID,
			int SILC_USER_ID, String AUDIT_DESC, Date AUDIT_DATE_TIME,
			int CANCEL_REQUEST_ID, int GET_STATUS_REQUEST_ID,
			String WARRANT_PROCEDURE_NUMBER) {
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.AUDIT_DESC = AUDIT_DESC;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.WARRANT_PROCEDURE_NUMBER = WARRANT_PROCEDURE_NUMBER;
	}

	public int getAUDIT_ID() {
		return AUDIT_ID;
	}

	public void setAUDIT_ID(int AUDIT_ID) {
		this.AUDIT_ID = AUDIT_ID;
	}

	public int getACTION_ID() {
		return ACTION_ID;
	}

	public void setACTION_ID(int ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(int SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public int getSILC_USER_ID() {
		return SILC_USER_ID;
	}

	public void setSILC_USER_ID(int SILC_USER_ID) {
		this.SILC_USER_ID = SILC_USER_ID;
	}

	public String getAUDIT_DESC() {
		return Utiles.esNulo(AUDIT_DESC);
	}

	public void setAUDIT_DESC(String AUDIT_DESC) {
		this.AUDIT_DESC = AUDIT_DESC;
	}

	public Date getAUDIT_DATE_TIME() {
		return AUDIT_DATE_TIME;
	}

	public void setAUDIT_DATE_TIME(Date AUDIT_DATE_TIME) {
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public int getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;
	}

	public void setCANCEL_REQUEST_ID(int CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public int getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;
	}

	public void setGET_STATUS_REQUEST_ID(int GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
	}

	public String getWARRANT_PROCEDURE_NUMBER() {
		return Utiles.esNulo(WARRANT_PROCEDURE_NUMBER);
	}

	public void setWARRANT_PROCEDURE_NUMBER(String WARRANT_PROCEDURE_NUMBER) {
		this.WARRANT_PROCEDURE_NUMBER = WARRANT_PROCEDURE_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AUDIT_ID = r.getInt("AUDIT_ID");
			ACTION_ID = r.getInt("ACTION_ID");
			SENT_REQUEST_ID = r.getInt("SENT_REQUEST_ID");
			SILC_USER_ID = r.getInt("SILC_USER_ID");
			AUDIT_DESC = r.getString("AUDIT_DESC");
			AUDIT_DATE_TIME = r.getDate("AUDIT_DATE_TIME");
			CANCEL_REQUEST_ID = r.getInt("CANCEL_REQUEST_ID");
			GET_STATUS_REQUEST_ID = r.getInt("GET_STATUS_REQUEST_ID");
			WARRANT_PROCEDURE_NUMBER = r.getString("WARRANT_PROCEDURE_NUMBER");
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
				+ " ( AUDIT_ID, ACTION_ID, SENT_REQUEST_ID, SILC_USER_ID, AUDIT_DESC, AUDIT_DATE_TIME, CANCEL_REQUEST_ID, GET_STATUS_REQUEST_ID, WARRANT_PROCEDURE_NUMBER ) Values ( '"
				+ this.getAUDIT_ID() + "', '" + this.getACTION_ID() + "', '"
				+ this.getSENT_REQUEST_ID() + "', '" + this.getSILC_USER_ID()
				+ "', '" + escapeString(this.getAUDIT_DESC()) + "', "
				+ Utiles.insertDateOracle(this.getAUDIT_DATE_TIME()) + ", '"
				+ this.getCANCEL_REQUEST_ID() + "', '"
				+ this.getGET_STATUS_REQUEST_ID() + "', '"
				+ escapeString(this.getWARRANT_PROCEDURE_NUMBER()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AUDIT_ID='" + this.getAUDIT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AUDIT_ID='" + this.getAUDIT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AUDIT_ID='" + this.getAUDIT_ID() + "'," +

		ALIAS + ".ACTION_ID='" + this.getACTION_ID() + "'," +

		ALIAS + ".SENT_REQUEST_ID='" + this.getSENT_REQUEST_ID() + "'," +

		ALIAS + ".SILC_USER_ID='" + this.getSILC_USER_ID() + "'," +

		ALIAS + ".AUDIT_DESC='" + escapeString(this.getAUDIT_DESC()) + "', " +

		ALIAS + ".AUDIT_DATE_TIME='" + this.getAUDIT_DATE_TIME() + "'," +

		ALIAS + ".CANCEL_REQUEST_ID='" + this.getCANCEL_REQUEST_ID() + "'," +

		ALIAS + ".GET_STATUS_REQUEST_ID='" + this.getGET_STATUS_REQUEST_ID()
				+ "'," +

				ALIAS + ".WARRANT_PROCEDURE_NUMBER='"
				+ escapeString(this.getWARRANT_PROCEDURE_NUMBER()) + "' " +

				" where " + ALIAS + ".AUDIT_ID='" + this.getAUDIT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AUDIT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".ACTION_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SENT_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SILC_USER_ID like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".AUDIT_DATE_TIME like '%" + filtro + "%' or" + ALIAS
				+ ".CANCEL_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".GET_STATUS_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_PROCEDURE_NUMBER like '%" + filtro + "%' ";
	}

	public AuditRegisterBean toBean() throws RdhiDAOException {
		try {
			AuditRegisterBean obj = new AuditRegisterBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
