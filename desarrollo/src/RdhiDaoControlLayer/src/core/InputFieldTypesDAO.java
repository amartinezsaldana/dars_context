// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldTypesBean;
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

public class InputFieldTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_TYPES";
	public static final String ALIAS = "input_field_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "IN_FIELD_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long IN_FIELD_TYPE_ID;
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String IN_FIELD_TYPE_DESC;
	private String IN_FIELD_TYPE_PREALTA;

	public InputFieldTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldTypesDAO(String dbConnection, long IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE) {
		super(dbConnection);
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public InputFieldTypesDAO(String dbConnection, long IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE,
			String IN_FIELD_TYPE_SHOW, String IN_FIELD_TYPE_DESC, String IN_FIELD_TYPE_PREALTA) {
		super(dbConnection);
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public long getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(long IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(IN_FIELD_TYPE_VALUE);
	}

	public void setIN_FIELD_TYPE_VALUE(String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(IN_FIELD_TYPE_SHOW);
	}

	public void setIN_FIELD_TYPE_SHOW(String IN_FIELD_TYPE_SHOW) {
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
	}

	public String getIN_FIELD_TYPE_DESC() {
		return Utiles.esNulo(IN_FIELD_TYPE_DESC);
	}

	public void setIN_FIELD_TYPE_DESC(String IN_FIELD_TYPE_DESC) {
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
	}

	public String getIN_FIELD_TYPE_PREALTA() {
		return Utiles.esNulo(IN_FIELD_TYPE_PREALTA);
	}

	public void setIN_FIELD_TYPE_PREALTA(String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			IN_FIELD_TYPE_ID = r.getLong("IN_FIELD_TYPE_ID");
			IN_FIELD_TYPE_VALUE = r.getString("IN_FIELD_TYPE_VALUE");
			IN_FIELD_TYPE_SHOW = r.getString("IN_FIELD_TYPE_SHOW");
			IN_FIELD_TYPE_DESC = r.getString("IN_FIELD_TYPE_DESC");
			IN_FIELD_TYPE_PREALTA = r.getString("IN_FIELD_TYPE_PREALTA");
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
			if (jsonData.has("IN_FIELD_TYPE_ID")) {
				IN_FIELD_TYPE_ID = jsonData.getLong("IN_FIELD_TYPE_ID");
			}

			if (jsonData.has("IN_FIELD_TYPE_VALUE")) {
				IN_FIELD_TYPE_VALUE = jsonData.getString("IN_FIELD_TYPE_VALUE");
			}

			if (jsonData.has("IN_FIELD_TYPE_SHOW")) {
				IN_FIELD_TYPE_SHOW = jsonData.getString("IN_FIELD_TYPE_SHOW");
			}

			if (jsonData.has("IN_FIELD_TYPE_DESC")) {
				IN_FIELD_TYPE_DESC = jsonData.getString("IN_FIELD_TYPE_DESC");
			}

			if (jsonData.has("IN_FIELD_TYPE_PREALTA")) {
				IN_FIELD_TYPE_PREALTA = jsonData.getString("IN_FIELD_TYPE_PREALTA");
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

		String[] var = { "IN_FIELD_TYPE_ID" };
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
				+ " ( IN_FIELD_TYPE_VALUE, IN_FIELD_TYPE_SHOW, IN_FIELD_TYPE_DESC, IN_FIELD_TYPE_PREALTA ) Values ( :IN_FIELD_TYPE_VALUE, :IN_FIELD_TYPE_SHOW, :IN_FIELD_TYPE_DESC, :IN_FIELD_TYPE_PREALTA )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( IN_FIELD_TYPE_ID, IN_FIELD_TYPE_VALUE, IN_FIELD_TYPE_SHOW, IN_FIELD_TYPE_DESC, IN_FIELD_TYPE_PREALTA ) Values ( :IN_FIELD_TYPE_ID, :IN_FIELD_TYPE_VALUE, :IN_FIELD_TYPE_SHOW, :IN_FIELD_TYPE_DESC, :IN_FIELD_TYPE_PREALTA )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where IN_FIELD_TYPE_ID=:IN_FIELD_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".IN_FIELD_TYPE_ID=:IN_FIELD_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".IN_FIELD_TYPE_ID=:IN_FIELD_TYPE_ID," + ALIAS
				+ ".IN_FIELD_TYPE_VALUE= :IN_FIELD_TYPE_VALUE ," + ALIAS + ".IN_FIELD_TYPE_SHOW= :IN_FIELD_TYPE_SHOW ,"
				+ ALIAS + ".IN_FIELD_TYPE_DESC= :IN_FIELD_TYPE_DESC ," + ALIAS
				+ ".IN_FIELD_TYPE_PREALTA= :IN_FIELD_TYPE_PREALTA " + " where " + ALIAS
				+ ".IN_FIELD_TYPE_ID=:IN_FIELD_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldTypesBean
	 */
	public InputFieldTypesBean toBean() throws RdhiDAOException {
		try {
			InputFieldTypesBean obj = new InputFieldTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
