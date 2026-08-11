// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldTelephonyBean;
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

public class InputFieldTelephonyDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_TELEPHONY";
	public static final String ALIAS = "input_field_telephony";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_TELEPHONY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_TELEPHONY_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long COUNTRY_ID;
	private String INPUT_FIELD_NUMBER;

	public InputFieldTelephonyDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldTelephonyDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldTelephonyDAO(String dbConnection, long INPUT_FIELD_TELEPHONY_ID, long INPUT_FIELD_TYPE_ID,
			long COUNTRY_ID, String INPUT_FIELD_NUMBER) {
		super(dbConnection);
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public long getINPUT_FIELD_TELEPHONY_ID() {
		return INPUT_FIELD_TELEPHONY_ID;
	}

	public void setINPUT_FIELD_TELEPHONY_ID(long INPUT_FIELD_TELEPHONY_ID) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_NUMBER() {
		return Utiles.esNulo(INPUT_FIELD_NUMBER);
	}

	public void setINPUT_FIELD_NUMBER(String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_TELEPHONY_ID = r.getLong("INPUT_FIELD_TELEPHONY_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			COUNTRY_ID = r.getLong("COUNTRY_ID");
			INPUT_FIELD_NUMBER = r.getString("INPUT_FIELD_NUMBER");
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
			if (jsonData.has("INPUT_FIELD_TELEPHONY_ID")) {
				INPUT_FIELD_TELEPHONY_ID = jsonData.getLong("INPUT_FIELD_TELEPHONY_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("COUNTRY_ID")) {
				COUNTRY_ID = jsonData.getLong("COUNTRY_ID");
			}

			if (jsonData.has("INPUT_FIELD_NUMBER")) {
				INPUT_FIELD_NUMBER = jsonData.getString("INPUT_FIELD_NUMBER");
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

		String[] var = { "INPUT_FIELD_TELEPHONY_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, COUNTRY_ID, INPUT_FIELD_NUMBER ) Values ( :INPUT_FIELD_TYPE_ID, :COUNTRY_ID, :INPUT_FIELD_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_TELEPHONY_ID, INPUT_FIELD_TYPE_ID, COUNTRY_ID, INPUT_FIELD_NUMBER ) Values ( :INPUT_FIELD_TELEPHONY_ID, :INPUT_FIELD_TYPE_ID, :COUNTRY_ID, :INPUT_FIELD_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_TELEPHONY_ID=:INPUT_FIELD_TELEPHONY_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_TELEPHONY_ID=:INPUT_FIELD_TELEPHONY_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INPUT_FIELD_TELEPHONY_ID=:INPUT_FIELD_TELEPHONY_ID," + ALIAS
				+ ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".COUNTRY_ID= :COUNTRY_ID ," + ALIAS
				+ ".INPUT_FIELD_NUMBER= :INPUT_FIELD_NUMBER " + " where " + ALIAS
				+ ".INPUT_FIELD_TELEPHONY_ID=:INPUT_FIELD_TELEPHONY_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldTelephonyBean
	 */
	public InputFieldTelephonyBean toBean() throws RdhiDAOException {
		try {
			InputFieldTelephonyBean obj = new InputFieldTelephonyBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
