// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Rs002TemplatesTypesBean;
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

public class Rs002TemplatesTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "RS002_TEMPLATES_TYPES";
	public static final String ALIAS = "rs002_templates_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "RS002_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long RS002_ID;
	private String RS002_NAME;
	private String RS002_SHOW_NAME;

	public Rs002TemplatesTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Rs002TemplatesTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Rs002TemplatesTypesDAO(String dbConnection, long RS002_ID) {
		super(dbConnection);
		this.RS002_ID = RS002_ID;
	}

	public Rs002TemplatesTypesDAO(String dbConnection, long RS002_ID, String RS002_NAME, String RS002_SHOW_NAME) {
		super(dbConnection);
		this.RS002_ID = RS002_ID;
		this.RS002_NAME = RS002_NAME;
		this.RS002_SHOW_NAME = RS002_SHOW_NAME;
	}

	public long getRS002_ID() {
		return RS002_ID;
	}

	public void setRS002_ID(long RS002_ID) {
		this.RS002_ID = RS002_ID;
	}

	public String getRS002_NAME() {
		return Utiles.esNulo(RS002_NAME);
	}

	public void setRS002_NAME(String RS002_NAME) {
		this.RS002_NAME = RS002_NAME;
	}

	public String getRS002_SHOW_NAME() {
		return Utiles.esNulo(RS002_SHOW_NAME);
	}

	public void setRS002_SHOW_NAME(String RS002_SHOW_NAME) {
		this.RS002_SHOW_NAME = RS002_SHOW_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RS002_ID = r.getLong("RS002_ID");
			RS002_NAME = r.getString("RS002_NAME");
			RS002_SHOW_NAME = r.getString("RS002_SHOW_NAME");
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
			if (jsonData.has("RS002_ID")) {
				RS002_ID = jsonData.getLong("RS002_ID");
			}

			if (jsonData.has("RS002_NAME")) {
				RS002_NAME = jsonData.getString("RS002_NAME");
			}

			if (jsonData.has("RS002_SHOW_NAME")) {
				RS002_SHOW_NAME = jsonData.getString("RS002_SHOW_NAME");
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

		String[] var = { "RS002_ID" };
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
		insert = "Insert into " + TABLA + " ( RS002_NAME, RS002_SHOW_NAME ) Values ( :RS002_NAME, :RS002_SHOW_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( RS002_ID, RS002_NAME, RS002_SHOW_NAME ) Values ( :RS002_ID, :RS002_NAME, :RS002_SHOW_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where RS002_ID=:RS002_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".RS002_ID=:RS002_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".RS002_ID=:RS002_ID," + ALIAS
				+ ".RS002_NAME= :RS002_NAME ," + ALIAS + ".RS002_SHOW_NAME= :RS002_SHOW_NAME " + " where " + ALIAS
				+ ".RS002_ID=:RS002_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Rs002TemplatesTypesBean
	 */
	public Rs002TemplatesTypesBean toBean() throws RdhiDAOException {
		try {
			Rs002TemplatesTypesBean obj = new Rs002TemplatesTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
