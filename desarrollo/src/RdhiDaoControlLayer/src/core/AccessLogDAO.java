// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.util.Date;

import core.AccessLogBean;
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

public class AccessLogDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "ACCESS_LOG";
	public static final String ALIAS = "access_log";

	public static final String PRIMARY_KEY_COLUMN_NAME = "ACCESS_LOG_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long ACCESS_LOG_ID;
	private long SILC_USER_ID;
	private String ACCESS_IP;
	private Date ACCESS_DATE_TIME;

	public AccessLogDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AccessLogDAO(String dbConnection) {
		super(dbConnection);
	}

	public AccessLogDAO(String dbConnection, long ACCESS_LOG_ID, long SILC_USER_ID, Date ACCESS_DATE_TIME) {
		super(dbConnection);
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public AccessLogDAO(String dbConnection, long ACCESS_LOG_ID, long SILC_USER_ID, String ACCESS_IP,
			Date ACCESS_DATE_TIME) {
		super(dbConnection);
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_IP = ACCESS_IP;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public long getACCESS_LOG_ID() {
		return ACCESS_LOG_ID;
	}

	public void setACCESS_LOG_ID(long ACCESS_LOG_ID) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
	}

	public long getSILC_USER_ID() {
		return SILC_USER_ID;
	}

	public void setSILC_USER_ID(long SILC_USER_ID) {
		this.SILC_USER_ID = SILC_USER_ID;
	}

	public String getACCESS_IP() {
		return Utiles.esNulo(ACCESS_IP);
	}

	public void setACCESS_IP(String ACCESS_IP) {
		this.ACCESS_IP = ACCESS_IP;
	}

	public Date getACCESS_DATE_TIME() {
		return ACCESS_DATE_TIME;
	}

	public void setACCESS_DATE_TIME(Date ACCESS_DATE_TIME) {
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ACCESS_LOG_ID = r.getLong("ACCESS_LOG_ID");
			SILC_USER_ID = r.getLong("SILC_USER_ID");
			ACCESS_IP = r.getString("ACCESS_IP");
			ACCESS_DATE_TIME = r.getDate("ACCESS_DATE_TIME");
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
			if (jsonData.has("ACCESS_LOG_ID")) {
				ACCESS_LOG_ID = jsonData.getLong("ACCESS_LOG_ID");
			}

			if (jsonData.has("SILC_USER_ID")) {
				SILC_USER_ID = jsonData.getLong("SILC_USER_ID");
			}

			if (jsonData.has("ACCESS_IP")) {
				ACCESS_IP = jsonData.getString("ACCESS_IP");
			}

			if (jsonData.has("ACCESS_DATE_TIME")) {
				ACCESS_DATE_TIME = Utiles.parseJSONStringToDate(jsonData.getString("ACCESS_DATE_TIME"));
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

		String[] var = { "ACCESS_LOG_ID" };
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
				+ " ( SILC_USER_ID, ACCESS_IP, ACCESS_DATE_TIME ) Values ( :SILC_USER_ID, :ACCESS_IP, :ACCESS_DATE_TIME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( ACCESS_LOG_ID, SILC_USER_ID, ACCESS_IP, ACCESS_DATE_TIME ) Values ( :ACCESS_LOG_ID, :SILC_USER_ID, :ACCESS_IP, :ACCESS_DATE_TIME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where ACCESS_LOG_ID=:ACCESS_LOG_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ACCESS_LOG_ID=:ACCESS_LOG_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".ACCESS_LOG_ID=:ACCESS_LOG_ID," + ALIAS
				+ ".SILC_USER_ID= :SILC_USER_ID ," + ALIAS + ".ACCESS_IP= :ACCESS_IP ," + ALIAS
				+ ".ACCESS_DATE_TIME= :ACCESS_DATE_TIME " + " where " + ALIAS + ".ACCESS_LOG_ID=:ACCESS_LOG_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AccessLogBean
	 */
	public AccessLogBean toBean() throws RdhiDAOException {
		try {
			AccessLogBean obj = new AccessLogBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
