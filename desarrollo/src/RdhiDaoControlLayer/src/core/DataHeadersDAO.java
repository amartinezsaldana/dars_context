// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.DataHeadersBean;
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

public class DataHeadersDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "DATA_HEADERS";
	public static final String ALIAS = "data_headers";

	public static final String PRIMARY_KEY_COLUMN_NAME = "DATA_HEADER_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long DATA_HEADER_ID;
	private String TIMESTAMP;
	private long COUNTRY_ID;
	private String REQUEST_NUMBER;
	private long CSP_ID;
	private long WARRANT_ID;

	public DataHeadersDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public DataHeadersDAO(String dbConnection) {
		super(dbConnection);
	}

	public DataHeadersDAO(String dbConnection, long DATA_HEADER_ID, long COUNTRY_ID, long CSP_ID) {
		super(dbConnection);
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.CSP_ID = CSP_ID;
	}

	public DataHeadersDAO(String dbConnection, long DATA_HEADER_ID, long COUNTRY_ID, String REQUEST_NUMBER, long CSP_ID,
			long WARRANT_ID) {
		super(dbConnection);
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ID = WARRANT_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public String getTIMESTAMP() {
		return Utiles.esNulo(TIMESTAMP);
	}

	public void setTIMESTAMP(String TIMESTAMP) {
		this.TIMESTAMP = TIMESTAMP;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getREQUEST_NUMBER() {
		return Utiles.esNulo(REQUEST_NUMBER);
	}

	public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
		this.REQUEST_NUMBER = REQUEST_NUMBER;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(long WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			DATA_HEADER_ID = r.getLong("DATA_HEADER_ID");
			TIMESTAMP = r.getString("TIMESTAMP");
			COUNTRY_ID = r.getLong("COUNTRY_ID");
			REQUEST_NUMBER = r.getString("REQUEST_NUMBER");
			CSP_ID = r.getLong("CSP_ID");
			WARRANT_ID = r.getLong("WARRANT_ID");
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
			if (jsonData.has("DATA_HEADER_ID")) {
				DATA_HEADER_ID = jsonData.getLong("DATA_HEADER_ID");
			}

			if (jsonData.has("TIMESTAMP")) {
				TIMESTAMP = jsonData.getString("TIMESTAMP");
			}

			if (jsonData.has("COUNTRY_ID")) {
				COUNTRY_ID = jsonData.getLong("COUNTRY_ID");
			}

			if (jsonData.has("REQUEST_NUMBER")) {
				REQUEST_NUMBER = jsonData.getString("REQUEST_NUMBER");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("WARRANT_ID")) {
				WARRANT_ID = jsonData.getLong("WARRANT_ID");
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

		String[] var = { "DATA_HEADER_ID" };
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
				+ " ( TIMESTAMP, COUNTRY_ID, REQUEST_NUMBER, CSP_ID, WARRANT_ID ) Values ( :TIMESTAMP, :COUNTRY_ID, :REQUEST_NUMBER, :CSP_ID, :WARRANT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( DATA_HEADER_ID, TIMESTAMP, COUNTRY_ID, REQUEST_NUMBER, CSP_ID, WARRANT_ID ) Values ( :DATA_HEADER_ID, :TIMESTAMP, :COUNTRY_ID, :REQUEST_NUMBER, :CSP_ID, :WARRANT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where DATA_HEADER_ID=:DATA_HEADER_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".DATA_HEADER_ID=:DATA_HEADER_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".DATA_HEADER_ID=:DATA_HEADER_ID," + ALIAS
				+ ".TIMESTAMP= :TIMESTAMP ," + ALIAS + ".COUNTRY_ID= :COUNTRY_ID ," + ALIAS
				+ ".REQUEST_NUMBER= :REQUEST_NUMBER ," + ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS
				+ ".WARRANT_ID= :WARRANT_ID " + " where " + ALIAS + ".DATA_HEADER_ID=:DATA_HEADER_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return DataHeadersBean
	 */
	public DataHeadersBean toBean() throws RdhiDAOException {
		try {
			DataHeadersBean obj = new DataHeadersBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
