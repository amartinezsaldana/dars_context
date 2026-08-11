// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldAuthInfBean;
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

public class InputFieldAuthInfDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_AUTH_INF";
	public static final String ALIAS = "input_field_auth_inf";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_AUTH_INF_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_AUTH_INF_ID;
	private String INPUT_FIELD_AUTH_INF_DOCUMENT;
	private String INPUT_FIELD_AUTH_INF_TYPE;

	public InputFieldAuthInfDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldAuthInfDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldAuthInfDAO(String dbConnection, long INPUT_FIELD_AUTH_INF_ID, String INPUT_FIELD_AUTH_INF_DOCUMENT,
			String INPUT_FIELD_AUTH_INF_TYPE) {
		super(dbConnection);
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public long getINPUT_FIELD_AUTH_INF_ID() {
		return INPUT_FIELD_AUTH_INF_ID;
	}

	public void setINPUT_FIELD_AUTH_INF_ID(long INPUT_FIELD_AUTH_INF_ID) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
	}

	public String getINPUT_FIELD_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_DOCUMENT);
	}

	public void setINPUT_FIELD_AUTH_INF_DOCUMENT(String INPUT_FIELD_AUTH_INF_DOCUMENT) {
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
	}

	public String getINPUT_FIELD_AUTH_INF_TYPE() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_TYPE);
	}

	public void setINPUT_FIELD_AUTH_INF_TYPE(String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_AUTH_INF_ID = r.getLong("INPUT_FIELD_AUTH_INF_ID");
			INPUT_FIELD_AUTH_INF_DOCUMENT = r.getString("INPUT_FIELD_AUTH_INF_DOCUMENT");
			INPUT_FIELD_AUTH_INF_TYPE = r.getString("INPUT_FIELD_AUTH_INF_TYPE");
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
			if (jsonData.has("INPUT_FIELD_AUTH_INF_ID")) {
				INPUT_FIELD_AUTH_INF_ID = jsonData.getLong("INPUT_FIELD_AUTH_INF_ID");
			}

			if (jsonData.has("INPUT_FIELD_AUTH_INF_DOCUMENT")) {
				INPUT_FIELD_AUTH_INF_DOCUMENT = jsonData.getString("INPUT_FIELD_AUTH_INF_DOCUMENT");
			}

			if (jsonData.has("INPUT_FIELD_AUTH_INF_TYPE")) {
				INPUT_FIELD_AUTH_INF_TYPE = jsonData.getString("INPUT_FIELD_AUTH_INF_TYPE");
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

		String[] var = { "INPUT_FIELD_AUTH_INF_ID" };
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
				+ " ( INPUT_FIELD_AUTH_INF_DOCUMENT, INPUT_FIELD_AUTH_INF_TYPE ) Values ( :INPUT_FIELD_AUTH_INF_DOCUMENT, :INPUT_FIELD_AUTH_INF_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_AUTH_INF_ID, INPUT_FIELD_AUTH_INF_DOCUMENT, INPUT_FIELD_AUTH_INF_TYPE ) Values ( :INPUT_FIELD_AUTH_INF_ID, :INPUT_FIELD_AUTH_INF_DOCUMENT, :INPUT_FIELD_AUTH_INF_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_AUTH_INF_ID=:INPUT_FIELD_AUTH_INF_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_ID=:INPUT_FIELD_AUTH_INF_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_ID=:INPUT_FIELD_AUTH_INF_ID," + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_DOCUMENT= :INPUT_FIELD_AUTH_INF_DOCUMENT ," + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_TYPE= :INPUT_FIELD_AUTH_INF_TYPE " + " where " + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_ID=:INPUT_FIELD_AUTH_INF_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldAuthInfBean
	 */
	public InputFieldAuthInfBean toBean() throws RdhiDAOException {
		try {
			InputFieldAuthInfBean obj = new InputFieldAuthInfBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
