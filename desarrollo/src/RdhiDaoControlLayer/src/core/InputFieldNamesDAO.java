// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldNamesBean;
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

public class InputFieldNamesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_NAMES";
	public static final String ALIAS = "input_field_names";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_NAME_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_NAME_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String SALUTATION;
	private String SURNAME;
	private String SURNAME_PREFIX;
	private String SURNAME_SUFIX;
	private String MIDDLE_NAMES;
	private String FIRSTNAME;
	private String SECOND_SURNAME;
	private String SECOND_SURNAME_PREFIX;
	private String SECOND_SURNAME_SUFFIX;

	public InputFieldNamesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldNamesDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldNamesDAO(String dbConnection, long INPUT_FIELD_NAME_ID, long INPUT_FIELD_TYPE_ID, String SURNAME,
			String FIRSTNAME) {
		super(dbConnection);
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SURNAME = SURNAME;
		this.FIRSTNAME = FIRSTNAME;
	}

	public InputFieldNamesDAO(String dbConnection, long INPUT_FIELD_NAME_ID, long INPUT_FIELD_TYPE_ID,
			String SALUTATION, String SURNAME, String SURNAME_PREFIX, String SURNAME_SUFIX, String MIDDLE_NAMES,
			String FIRSTNAME, String SECOND_SURNAME, String SECOND_SURNAME_PREFIX, String SECOND_SURNAME_SUFFIX) {
		super(dbConnection);
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SALUTATION = SALUTATION;
		this.SURNAME = SURNAME;
		this.SURNAME_PREFIX = SURNAME_PREFIX;
		this.SURNAME_SUFIX = SURNAME_SUFIX;
		this.MIDDLE_NAMES = MIDDLE_NAMES;
		this.FIRSTNAME = FIRSTNAME;
		this.SECOND_SURNAME = SECOND_SURNAME;
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public long getINPUT_FIELD_NAME_ID() {
		return INPUT_FIELD_NAME_ID;
	}

	public void setINPUT_FIELD_NAME_ID(long INPUT_FIELD_NAME_ID) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getSALUTATION() {
		return Utiles.esNulo(SALUTATION);
	}

	public void setSALUTATION(String SALUTATION) {
		this.SALUTATION = SALUTATION;
	}

	public String getSURNAME() {
		return Utiles.esNulo(SURNAME);
	}

	public void setSURNAME(String SURNAME) {
		this.SURNAME = SURNAME;
	}

	public String getSURNAME_PREFIX() {
		return Utiles.esNulo(SURNAME_PREFIX);
	}

	public void setSURNAME_PREFIX(String SURNAME_PREFIX) {
		this.SURNAME_PREFIX = SURNAME_PREFIX;
	}

	public String getSURNAME_SUFIX() {
		return Utiles.esNulo(SURNAME_SUFIX);
	}

	public void setSURNAME_SUFIX(String SURNAME_SUFIX) {
		this.SURNAME_SUFIX = SURNAME_SUFIX;
	}

	public String getMIDDLE_NAMES() {
		return Utiles.esNulo(MIDDLE_NAMES);
	}

	public void setMIDDLE_NAMES(String MIDDLE_NAMES) {
		this.MIDDLE_NAMES = MIDDLE_NAMES;
	}

	public String getFIRSTNAME() {
		return Utiles.esNulo(FIRSTNAME);
	}

	public void setFIRSTNAME(String FIRSTNAME) {
		this.FIRSTNAME = FIRSTNAME;
	}

	public String getSECOND_SURNAME() {
		return Utiles.esNulo(SECOND_SURNAME);
	}

	public void setSECOND_SURNAME(String SECOND_SURNAME) {
		this.SECOND_SURNAME = SECOND_SURNAME;
	}

	public String getSECOND_SURNAME_PREFIX() {
		return Utiles.esNulo(SECOND_SURNAME_PREFIX);
	}

	public void setSECOND_SURNAME_PREFIX(String SECOND_SURNAME_PREFIX) {
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
	}

	public String getSECOND_SURNAME_SUFFIX() {
		return Utiles.esNulo(SECOND_SURNAME_SUFFIX);
	}

	public void setSECOND_SURNAME_SUFFIX(String SECOND_SURNAME_SUFFIX) {
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_NAME_ID = r.getLong("INPUT_FIELD_NAME_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			SALUTATION = r.getString("SALUTATION");
			SURNAME = r.getString("SURNAME");
			SURNAME_PREFIX = r.getString("SURNAME_PREFIX");
			SURNAME_SUFIX = r.getString("SURNAME_SUFIX");
			MIDDLE_NAMES = r.getString("MIDDLE_NAMES");
			FIRSTNAME = r.getString("FIRSTNAME");
			SECOND_SURNAME = r.getString("SECOND_SURNAME");
			SECOND_SURNAME_PREFIX = r.getString("SECOND_SURNAME_PREFIX");
			SECOND_SURNAME_SUFFIX = r.getString("SECOND_SURNAME_SUFFIX");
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
			if (jsonData.has("INPUT_FIELD_NAME_ID")) {
				INPUT_FIELD_NAME_ID = jsonData.getLong("INPUT_FIELD_NAME_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("SALUTATION")) {
				SALUTATION = jsonData.getString("SALUTATION");
			}

			if (jsonData.has("SURNAME")) {
				SURNAME = jsonData.getString("SURNAME");
			}

			if (jsonData.has("SURNAME_PREFIX")) {
				SURNAME_PREFIX = jsonData.getString("SURNAME_PREFIX");
			}

			if (jsonData.has("SURNAME_SUFIX")) {
				SURNAME_SUFIX = jsonData.getString("SURNAME_SUFIX");
			}

			if (jsonData.has("MIDDLE_NAMES")) {
				MIDDLE_NAMES = jsonData.getString("MIDDLE_NAMES");
			}

			if (jsonData.has("FIRSTNAME")) {
				FIRSTNAME = jsonData.getString("FIRSTNAME");
			}

			if (jsonData.has("SECOND_SURNAME")) {
				SECOND_SURNAME = jsonData.getString("SECOND_SURNAME");
			}

			if (jsonData.has("SECOND_SURNAME_PREFIX")) {
				SECOND_SURNAME_PREFIX = jsonData.getString("SECOND_SURNAME_PREFIX");
			}

			if (jsonData.has("SECOND_SURNAME_SUFFIX")) {
				SECOND_SURNAME_SUFFIX = jsonData.getString("SECOND_SURNAME_SUFFIX");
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

		String[] var = { "INPUT_FIELD_NAME_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, SALUTATION, SURNAME, SURNAME_PREFIX, SURNAME_SUFIX, MIDDLE_NAMES, FIRSTNAME, SECOND_SURNAME, SECOND_SURNAME_PREFIX, SECOND_SURNAME_SUFFIX ) Values ( :INPUT_FIELD_TYPE_ID, :SALUTATION, :SURNAME, :SURNAME_PREFIX, :SURNAME_SUFIX, :MIDDLE_NAMES, :FIRSTNAME, :SECOND_SURNAME, :SECOND_SURNAME_PREFIX, :SECOND_SURNAME_SUFFIX )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_NAME_ID, INPUT_FIELD_TYPE_ID, SALUTATION, SURNAME, SURNAME_PREFIX, SURNAME_SUFIX, MIDDLE_NAMES, FIRSTNAME, SECOND_SURNAME, SECOND_SURNAME_PREFIX, SECOND_SURNAME_SUFFIX ) Values ( :INPUT_FIELD_NAME_ID, :INPUT_FIELD_TYPE_ID, :SALUTATION, :SURNAME, :SURNAME_PREFIX, :SURNAME_SUFIX, :MIDDLE_NAMES, :FIRSTNAME, :SECOND_SURNAME, :SECOND_SURNAME_PREFIX, :SECOND_SURNAME_SUFFIX )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_NAME_ID=:INPUT_FIELD_NAME_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_NAME_ID=:INPUT_FIELD_NAME_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INPUT_FIELD_NAME_ID=:INPUT_FIELD_NAME_ID,"
				+ ALIAS + ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".SALUTATION= :SALUTATION ," + ALIAS
				+ ".SURNAME= :SURNAME ," + ALIAS + ".SURNAME_PREFIX= :SURNAME_PREFIX ," + ALIAS
				+ ".SURNAME_SUFIX= :SURNAME_SUFIX ," + ALIAS + ".MIDDLE_NAMES= :MIDDLE_NAMES ," + ALIAS
				+ ".FIRSTNAME= :FIRSTNAME ," + ALIAS + ".SECOND_SURNAME= :SECOND_SURNAME ," + ALIAS
				+ ".SECOND_SURNAME_PREFIX= :SECOND_SURNAME_PREFIX ," + ALIAS
				+ ".SECOND_SURNAME_SUFFIX= :SECOND_SURNAME_SUFFIX " + " where " + ALIAS
				+ ".INPUT_FIELD_NAME_ID=:INPUT_FIELD_NAME_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldNamesBean
	 */
	public InputFieldNamesBean toBean() throws RdhiDAOException {
		try {
			InputFieldNamesBean obj = new InputFieldNamesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
