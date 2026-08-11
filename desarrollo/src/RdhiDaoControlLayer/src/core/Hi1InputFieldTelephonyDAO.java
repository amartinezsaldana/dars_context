// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1InputFieldTelephonyBean;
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

public class Hi1InputFieldTelephonyDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_INPUT_FIELD_TELEPHONY";
	public static final String ALIAS = "hi1_input_field_telephony";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_INPUT_FIELD_TELEPHONY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI1_INPUT_FIELD_TELEPHONY_ID;
	private long COUNTRY_ID;
	private String INPUT_FIELD_TELEPHONY_VALUE;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldTelephonyDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1InputFieldTelephonyDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1InputFieldTelephonyDAO(String dbConnection, long HI1_INPUT_FIELD_TELEPHONY_ID) {
		super(dbConnection);
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public Hi1InputFieldTelephonyDAO(String dbConnection, long HI1_INPUT_FIELD_TELEPHONY_ID, long COUNTRY_ID,
			String INPUT_FIELD_TELEPHONY_VALUE, long INTERCEPTION_CRITERIA_ID) {
		super(dbConnection);
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getHI1_INPUT_FIELD_TELEPHONY_ID() {
		return HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public void setHI1_INPUT_FIELD_TELEPHONY_ID(long HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_TELEPHONY_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TELEPHONY_VALUE);
	}

	public void setINPUT_FIELD_TELEPHONY_VALUE(String INPUT_FIELD_TELEPHONY_VALUE) {
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_INPUT_FIELD_TELEPHONY_ID = r.getLong("HI1_INPUT_FIELD_TELEPHONY_ID");
			COUNTRY_ID = r.getLong("COUNTRY_ID");
			INPUT_FIELD_TELEPHONY_VALUE = r.getString("INPUT_FIELD_TELEPHONY_VALUE");
			INTERCEPTION_CRITERIA_ID = r.getLong("INTERCEPTION_CRITERIA_ID");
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
			if (jsonData.has("HI1_INPUT_FIELD_TELEPHONY_ID")) {
				HI1_INPUT_FIELD_TELEPHONY_ID = jsonData.getLong("HI1_INPUT_FIELD_TELEPHONY_ID");
			}

			if (jsonData.has("COUNTRY_ID")) {
				COUNTRY_ID = jsonData.getLong("COUNTRY_ID");
			}

			if (jsonData.has("INPUT_FIELD_TELEPHONY_VALUE")) {
				INPUT_FIELD_TELEPHONY_VALUE = jsonData.getString("INPUT_FIELD_TELEPHONY_VALUE");
			}

			if (jsonData.has("INTERCEPTION_CRITERIA_ID")) {
				INTERCEPTION_CRITERIA_ID = jsonData.getLong("INTERCEPTION_CRITERIA_ID");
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

		String[] var = { "HI1_INPUT_FIELD_TELEPHONY_ID" };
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
				+ " ( COUNTRY_ID, INPUT_FIELD_TELEPHONY_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( :COUNTRY_ID, :INPUT_FIELD_TELEPHONY_VALUE, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI1_INPUT_FIELD_TELEPHONY_ID, COUNTRY_ID, INPUT_FIELD_TELEPHONY_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( :HI1_INPUT_FIELD_TELEPHONY_ID, :COUNTRY_ID, :INPUT_FIELD_TELEPHONY_VALUE, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI1_INPUT_FIELD_TELEPHONY_ID=:HI1_INPUT_FIELD_TELEPHONY_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_INPUT_FIELD_TELEPHONY_ID=:HI1_INPUT_FIELD_TELEPHONY_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".HI1_INPUT_FIELD_TELEPHONY_ID=:HI1_INPUT_FIELD_TELEPHONY_ID," + ALIAS + ".COUNTRY_ID= :COUNTRY_ID ,"
				+ ALIAS + ".INPUT_FIELD_TELEPHONY_VALUE= :INPUT_FIELD_TELEPHONY_VALUE ," + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID= :INTERCEPTION_CRITERIA_ID " + " where " + ALIAS
				+ ".HI1_INPUT_FIELD_TELEPHONY_ID=:HI1_INPUT_FIELD_TELEPHONY_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1InputFieldTelephonyBean
	 */
	public Hi1InputFieldTelephonyBean toBean() throws RdhiDAOException {
		try {
			Hi1InputFieldTelephonyBean obj = new Hi1InputFieldTelephonyBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
