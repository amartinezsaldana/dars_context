// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1InputFieldValuesBean;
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

public class Hi1InputFieldValuesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_INPUT_FIELD_VALUES";
	public static final String ALIAS = "hi1_input_field_values";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_ID;
	private String INPUT_FIELD_VALUE;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldValuesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1InputFieldValuesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1InputFieldValuesDAO(String dbConnection, long INPUT_FIELD_ID) {
		super(dbConnection);
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public Hi1InputFieldValuesDAO(String dbConnection, long INPUT_FIELD_ID, String INPUT_FIELD_VALUE,
			long INTERCEPTION_CRITERIA_ID) {
		super(dbConnection);
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);
	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ID = r.getLong("INPUT_FIELD_ID");
			INPUT_FIELD_VALUE = r.getString("INPUT_FIELD_VALUE");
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
			if (jsonData.has("INPUT_FIELD_ID")) {
				INPUT_FIELD_ID = jsonData.getLong("INPUT_FIELD_ID");
			}

			if (jsonData.has("INPUT_FIELD_VALUE")) {
				INPUT_FIELD_VALUE = jsonData.getString("INPUT_FIELD_VALUE");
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

		String[] var = { "INPUT_FIELD_ID" };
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
				+ " ( INPUT_FIELD_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( :INPUT_FIELD_VALUE, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_ID, INPUT_FIELD_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( :INPUT_FIELD_ID, :INPUT_FIELD_VALUE, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_ID=:INPUT_FIELD_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_ID=:INPUT_FIELD_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INPUT_FIELD_ID=:INPUT_FIELD_ID," + ALIAS
				+ ".INPUT_FIELD_VALUE= :INPUT_FIELD_VALUE ," + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID= :INTERCEPTION_CRITERIA_ID " + " where " + ALIAS
				+ ".INPUT_FIELD_ID=:INPUT_FIELD_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1InputFieldValuesBean
	 */
	public Hi1InputFieldValuesBean toBean() throws RdhiDAOException {
		try {
			Hi1InputFieldValuesBean obj = new Hi1InputFieldValuesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
