// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CountriesBean;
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

public class CountriesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "COUNTRIES";
	public static final String ALIAS = "countries";

	public static final String PRIMARY_KEY_COLUMN_NAME = "COUNTRY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long COUNTRY_ID;
	private String COUNTRY_CODE;
	private String COUNTRY_NAME;
	private String PHONE_CODE;

	public CountriesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CountriesDAO(String dbConnection) {
		super(dbConnection);
	}

	public CountriesDAO(String dbConnection, long COUNTRY_ID, String COUNTRY_CODE, String COUNTRY_NAME) {
		super(dbConnection);
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public CountriesDAO(String dbConnection, long COUNTRY_ID, String COUNTRY_CODE, String COUNTRY_NAME,
			String PHONE_CODE) {
		super(dbConnection);
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
		this.PHONE_CODE = PHONE_CODE;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);
	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public String getCOUNTRY_NAME() {
		return Utiles.esNulo(COUNTRY_NAME);
	}

	public void setCOUNTRY_NAME(String COUNTRY_NAME) {
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public String getPHONE_CODE() {
		return Utiles.esNulo(PHONE_CODE);
	}

	public void setPHONE_CODE(String PHONE_CODE) {
		this.PHONE_CODE = PHONE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COUNTRY_ID = r.getLong("COUNTRY_ID");
			COUNTRY_CODE = r.getString("COUNTRY_CODE");
			COUNTRY_NAME = r.getString("COUNTRY_NAME");
			PHONE_CODE = r.getString("PHONE_CODE");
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
			if (jsonData.has("COUNTRY_ID")) {
				COUNTRY_ID = jsonData.getLong("COUNTRY_ID");
			}

			if (jsonData.has("COUNTRY_CODE")) {
				COUNTRY_CODE = jsonData.getString("COUNTRY_CODE");
			}

			if (jsonData.has("COUNTRY_NAME")) {
				COUNTRY_NAME = jsonData.getString("COUNTRY_NAME");
			}

			if (jsonData.has("PHONE_CODE")) {
				PHONE_CODE = jsonData.getString("PHONE_CODE");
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

		String[] var = { "COUNTRY_ID" };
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
				+ " ( COUNTRY_CODE, COUNTRY_NAME, PHONE_CODE ) Values ( :COUNTRY_CODE, :COUNTRY_NAME, :PHONE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( COUNTRY_ID, COUNTRY_CODE, COUNTRY_NAME, PHONE_CODE ) Values ( :COUNTRY_ID, :COUNTRY_CODE, :COUNTRY_NAME, :PHONE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where COUNTRY_ID=:COUNTRY_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".COUNTRY_ID=:COUNTRY_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".COUNTRY_ID=:COUNTRY_ID," + ALIAS
				+ ".COUNTRY_CODE= :COUNTRY_CODE ," + ALIAS + ".COUNTRY_NAME= :COUNTRY_NAME ," + ALIAS
				+ ".PHONE_CODE= :PHONE_CODE " + " where " + ALIAS + ".COUNTRY_ID=:COUNTRY_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CountriesBean
	 */
	public CountriesBean toBean() throws RdhiDAOException {
		try {
			CountriesBean obj = new CountriesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
