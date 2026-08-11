// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.util.Date;

import core.AuditRegisterBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class AuditRegisterDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "AUDIT_REGISTER";
	public static final String ALIAS = "audit_register";

	public static final String PRIMARY_KEY_COLUMN_NAME = "AUDIT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long AUDIT_ID;
	private long ACTION_ID;
	private long SENT_REQUEST_ID;
	private long SILC_USER_ID;
	private String AUDIT_DESC;
	private Date AUDIT_DATE_TIME;
	private long CANCEL_REQUEST_ID;
	private long GET_STATUS_REQUEST_ID;
	private String WARRANT_PROCEDURE_NUMBER;

	public AuditRegisterDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AuditRegisterDAO(String dbConnection) {
		super(dbConnection);
	}

	public AuditRegisterDAO(String dbConnection, long AUDIT_ID, long ACTION_ID, Date AUDIT_DATE_TIME) {
		super(dbConnection);
		this.AUDIT_ID = AUDIT_ID;
		this.ACTION_ID = ACTION_ID;
		this.AUDIT_DATE_TIME = AUDIT_DATE_TIME;
	}

	public AuditRegisterDAO(String dbConnection, long AUDIT_ID, long ACTION_ID, long SENT_REQUEST_ID, long SILC_USER_ID,
			String AUDIT_DESC, Date AUDIT_DATE_TIME, long CANCEL_REQUEST_ID, long GET_STATUS_REQUEST_ID,
			String WARRANT_PROCEDURE_NUMBER) {
		super(dbConnection);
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

	public long getAUDIT_ID() {
		return AUDIT_ID;
	}

	public void setAUDIT_ID(long AUDIT_ID) {
		this.AUDIT_ID = AUDIT_ID;
	}

	public long getACTION_ID() {
		return ACTION_ID;
	}

	public void setACTION_ID(long ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getSILC_USER_ID() {
		return SILC_USER_ID;
	}

	public void setSILC_USER_ID(long SILC_USER_ID) {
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

	public long getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;
	}

	public void setCANCEL_REQUEST_ID(long CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public long getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;
	}

	public void setGET_STATUS_REQUEST_ID(long GET_STATUS_REQUEST_ID) {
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
			AUDIT_ID = r.getLong("AUDIT_ID");
			ACTION_ID = r.getLong("ACTION_ID");
			SENT_REQUEST_ID = r.getLong("SENT_REQUEST_ID");
			SILC_USER_ID = r.getLong("SILC_USER_ID");
			AUDIT_DESC = r.getString("AUDIT_DESC");
			AUDIT_DATE_TIME = r.getDate("AUDIT_DATE_TIME");
			CANCEL_REQUEST_ID = r.getLong("CANCEL_REQUEST_ID");
			GET_STATUS_REQUEST_ID = r.getLong("GET_STATUS_REQUEST_ID");
			WARRANT_PROCEDURE_NUMBER = r.getString("WARRANT_PROCEDURE_NUMBER");
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	/**  
	* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	*/
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.has("AUDIT_ID")) {
				AUDIT_ID = jsonData.getLong("AUDIT_ID");
			}

			if (jsonData.has("ACTION_ID")) {
				ACTION_ID = jsonData.getLong("ACTION_ID");
			}

			if (jsonData.has("SENT_REQUEST_ID")) {
				SENT_REQUEST_ID = jsonData.getLong("SENT_REQUEST_ID");
			}

			if (jsonData.has("SILC_USER_ID")) {
				SILC_USER_ID = jsonData.getLong("SILC_USER_ID");
			}

			if (jsonData.has("AUDIT_DESC")) {
				AUDIT_DESC = jsonData.getString("AUDIT_DESC");
			}

			if (jsonData.has("AUDIT_DATE_TIME")) {
				AUDIT_DATE_TIME = Utiles.parseJSONStringToDate(jsonData.getString("AUDIT_DATE_TIME"));
			}

			if (jsonData.has("CANCEL_REQUEST_ID")) {
				CANCEL_REQUEST_ID = jsonData.getLong("CANCEL_REQUEST_ID");
			}

			if (jsonData.has("GET_STATUS_REQUEST_ID")) {
				GET_STATUS_REQUEST_ID = jsonData.getLong("GET_STATUS_REQUEST_ID");
			}

			if (jsonData.has("WARRANT_PROCEDURE_NUMBER")) {
				WARRANT_PROCEDURE_NUMBER = jsonData.getString("WARRANT_PROCEDURE_NUMBER");
			}

		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de " + this.getClass().getName());
		}
	}

	/**
	* 
	* @return 
	*/
	public String[] getPkColumnNames() {

		String[] var = { "AUDIT_ID" };
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
		return namedParameters;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
	* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
	* 
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsert() {
		insert = "Insert into " + TABLA
				+ " ( ACTION_ID, SENT_REQUEST_ID, SILC_USER_ID, AUDIT_DESC, AUDIT_DATE_TIME, CANCEL_REQUEST_ID, GET_STATUS_REQUEST_ID, WARRANT_PROCEDURE_NUMBER ) Values ( :ACTION_ID, :SENT_REQUEST_ID, :SILC_USER_ID, :AUDIT_DESC, :AUDIT_DATE_TIME, :CANCEL_REQUEST_ID, :GET_STATUS_REQUEST_ID, :WARRANT_PROCEDURE_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( AUDIT_ID, ACTION_ID, SENT_REQUEST_ID, SILC_USER_ID, AUDIT_DESC, AUDIT_DATE_TIME, CANCEL_REQUEST_ID, GET_STATUS_REQUEST_ID, WARRANT_PROCEDURE_NUMBER ) Values ( :AUDIT_ID, :ACTION_ID, :SENT_REQUEST_ID, :SILC_USER_ID, :AUDIT_DESC, :AUDIT_DATE_TIME, :CANCEL_REQUEST_ID, :GET_STATUS_REQUEST_ID, :WARRANT_PROCEDURE_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where AUDIT_ID=:AUDIT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".AUDIT_ID=:AUDIT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".AUDIT_ID=:AUDIT_ID," + ALIAS
				+ ".ACTION_ID= :ACTION_ID ," + ALIAS + ".SENT_REQUEST_ID= :SENT_REQUEST_ID ," + ALIAS
				+ ".SILC_USER_ID= :SILC_USER_ID ," + ALIAS + ".AUDIT_DESC= :AUDIT_DESC ," + ALIAS
				+ ".AUDIT_DATE_TIME= :AUDIT_DATE_TIME ," + ALIAS + ".CANCEL_REQUEST_ID= :CANCEL_REQUEST_ID ," + ALIAS
				+ ".GET_STATUS_REQUEST_ID= :GET_STATUS_REQUEST_ID ," + ALIAS
				+ ".WARRANT_PROCEDURE_NUMBER= :WARRANT_PROCEDURE_NUMBER " + " where " + ALIAS + ".AUDIT_ID=:AUDIT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AuditRegisterBean
	 */
	public AuditRegisterBean toBean() throws RdhiDAOException {
		try {
			AuditRegisterBean obj = new AuditRegisterBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
