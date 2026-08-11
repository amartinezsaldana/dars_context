// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Rs001TemplatesBean;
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

public class Rs001TemplatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "RS001_TEMPLATES";
	public static final String ALIAS = "rs001_templates";

	public static final String PRIMARY_KEY_COLUMN_NAME = "RS001_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long RS001_ID;
	private long RS001_INFO_PATH_ID;
	private String RS001_FILE_NAME;
	private long RS001_RS002_ID;

	public Rs001TemplatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Rs001TemplatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Rs001TemplatesDAO(String dbConnection, long RS001_ID, long RS001_RS002_ID) {
		super(dbConnection);
		this.RS001_ID = RS001_ID;
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public Rs001TemplatesDAO(String dbConnection, long RS001_ID, long RS001_INFO_PATH_ID, String RS001_FILE_NAME,
			long RS001_RS002_ID) {
		super(dbConnection);
		this.RS001_ID = RS001_ID;
		this.RS001_INFO_PATH_ID = RS001_INFO_PATH_ID;
		this.RS001_FILE_NAME = RS001_FILE_NAME;
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public long getRS001_ID() {
		return RS001_ID;
	}

	public void setRS001_ID(long RS001_ID) {
		this.RS001_ID = RS001_ID;
	}

	public long getRS001_INFO_PATH_ID() {
		return RS001_INFO_PATH_ID;
	}

	public void setRS001_INFO_PATH_ID(long RS001_INFO_PATH_ID) {
		this.RS001_INFO_PATH_ID = RS001_INFO_PATH_ID;
	}

	public String getRS001_FILE_NAME() {
		return Utiles.esNulo(RS001_FILE_NAME);
	}

	public void setRS001_FILE_NAME(String RS001_FILE_NAME) {
		this.RS001_FILE_NAME = RS001_FILE_NAME;
	}

	public long getRS001_RS002_ID() {
		return RS001_RS002_ID;
	}

	public void setRS001_RS002_ID(long RS001_RS002_ID) {
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RS001_ID = r.getLong("RS001_ID");
			RS001_INFO_PATH_ID = r.getLong("RS001_INFO_PATH_ID");
			RS001_FILE_NAME = r.getString("RS001_FILE_NAME");
			RS001_RS002_ID = r.getLong("RS001_RS002_ID");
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
			if (jsonData.has("RS001_ID")) {
				RS001_ID = jsonData.getLong("RS001_ID");
			}

			if (jsonData.has("RS001_INFO_PATH_ID")) {
				RS001_INFO_PATH_ID = jsonData.getLong("RS001_INFO_PATH_ID");
			}

			if (jsonData.has("RS001_FILE_NAME")) {
				RS001_FILE_NAME = jsonData.getString("RS001_FILE_NAME");
			}

			if (jsonData.has("RS001_RS002_ID")) {
				RS001_RS002_ID = jsonData.getLong("RS001_RS002_ID");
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

		String[] var = { "RS001_ID" };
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
				+ " ( RS001_INFO_PATH_ID, RS001_FILE_NAME, RS001_RS002_ID ) Values ( :RS001_INFO_PATH_ID, :RS001_FILE_NAME, :RS001_RS002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( RS001_ID, RS001_INFO_PATH_ID, RS001_FILE_NAME, RS001_RS002_ID ) Values ( :RS001_ID, :RS001_INFO_PATH_ID, :RS001_FILE_NAME, :RS001_RS002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where RS001_ID=:RS001_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".RS001_ID=:RS001_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".RS001_ID=:RS001_ID," + ALIAS
				+ ".RS001_INFO_PATH_ID= :RS001_INFO_PATH_ID ," + ALIAS + ".RS001_FILE_NAME= :RS001_FILE_NAME ," + ALIAS
				+ ".RS001_RS002_ID= :RS001_RS002_ID " + " where " + ALIAS + ".RS001_ID=:RS001_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Rs001TemplatesBean
	 */
	public Rs001TemplatesBean toBean() throws RdhiDAOException {
		try {
			Rs001TemplatesBean obj = new Rs001TemplatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
