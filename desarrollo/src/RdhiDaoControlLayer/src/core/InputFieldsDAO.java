// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldsBean;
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

public class InputFieldsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELDS";
	public static final String ALIAS = "input_fields";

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
	private long INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_VALUE;
	private String FIELD_TYPE_DESC;

	public InputFieldsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldsDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldsDAO(String dbConnection, long INPUT_FIELD_ID, long INPUT_FIELD_TYPE_ID, String INPUT_FIELD_VALUE,
			String FIELD_TYPE_DESC) {
		super(dbConnection);
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);
	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public String getFIELD_TYPE_DESC() {
		return Utiles.esNulo(FIELD_TYPE_DESC);
	}

	public void setFIELD_TYPE_DESC(String FIELD_TYPE_DESC) {
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ID = r.getLong("INPUT_FIELD_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			INPUT_FIELD_VALUE = r.getString("INPUT_FIELD_VALUE");
			FIELD_TYPE_DESC = r.getString("FIELD_TYPE_DESC");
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

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("INPUT_FIELD_VALUE")) {
				INPUT_FIELD_VALUE = jsonData.getString("INPUT_FIELD_VALUE");
			}

			if (jsonData.has("FIELD_TYPE_DESC")) {
				FIELD_TYPE_DESC = jsonData.getString("FIELD_TYPE_DESC");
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
				+ " ( INPUT_FIELD_TYPE_ID, INPUT_FIELD_VALUE, FIELD_TYPE_DESC ) Values ( :INPUT_FIELD_TYPE_ID, :INPUT_FIELD_VALUE, :FIELD_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, INPUT_FIELD_VALUE, FIELD_TYPE_DESC ) Values ( :INPUT_FIELD_ID, :INPUT_FIELD_TYPE_ID, :INPUT_FIELD_VALUE, :FIELD_TYPE_DESC )";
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
				+ ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".INPUT_FIELD_VALUE= :INPUT_FIELD_VALUE ,"
				+ ALIAS + ".FIELD_TYPE_DESC= :FIELD_TYPE_DESC " + " where " + ALIAS
				+ ".INPUT_FIELD_ID=:INPUT_FIELD_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldsBean
	 */
	public InputFieldsBean toBean() throws RdhiDAOException {
		try {
			InputFieldsBean obj = new InputFieldsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
