// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.DataCategoriesBean;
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

public class DataCategoriesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "DATA_CATEGORIES";
	public static final String ALIAS = "data_categories";

	public static final String PRIMARY_KEY_COLUMN_NAME = "DATA_CATEGORY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long DATA_CATEGORY_ID;
	private String DATA_CATEGORY_VALUE;
	private String DATA_CATEGORY_SHOW;
	private String DATA_CATEGORY_DESC;

	public DataCategoriesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public DataCategoriesDAO(String dbConnection) {
		super(dbConnection);
	}

	public DataCategoriesDAO(String dbConnection, long DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW) {
		super(dbConnection);
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public DataCategoriesDAO(String dbConnection, long DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW, String DATA_CATEGORY_DESC) {
		super(dbConnection);
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public long getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;
	}

	public void setDATA_CATEGORY_ID(long DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public String getDATA_CATEGORY_VALUE() {
		return Utiles.esNulo(DATA_CATEGORY_VALUE);
	}

	public void setDATA_CATEGORY_VALUE(String DATA_CATEGORY_VALUE) {
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
	}

	public String getDATA_CATEGORY_SHOW() {
		return Utiles.esNulo(DATA_CATEGORY_SHOW);
	}

	public void setDATA_CATEGORY_SHOW(String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public String getDATA_CATEGORY_DESC() {
		return Utiles.esNulo(DATA_CATEGORY_DESC);
	}

	public void setDATA_CATEGORY_DESC(String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			DATA_CATEGORY_ID = r.getLong("DATA_CATEGORY_ID");
			DATA_CATEGORY_VALUE = r.getString("DATA_CATEGORY_VALUE");
			DATA_CATEGORY_SHOW = r.getString("DATA_CATEGORY_SHOW");
			DATA_CATEGORY_DESC = r.getString("DATA_CATEGORY_DESC");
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
			if (jsonData.has("DATA_CATEGORY_ID")) {
				DATA_CATEGORY_ID = jsonData.getLong("DATA_CATEGORY_ID");
			}

			if (jsonData.has("DATA_CATEGORY_VALUE")) {
				DATA_CATEGORY_VALUE = jsonData.getString("DATA_CATEGORY_VALUE");
			}

			if (jsonData.has("DATA_CATEGORY_SHOW")) {
				DATA_CATEGORY_SHOW = jsonData.getString("DATA_CATEGORY_SHOW");
			}

			if (jsonData.has("DATA_CATEGORY_DESC")) {
				DATA_CATEGORY_DESC = jsonData.getString("DATA_CATEGORY_DESC");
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

		String[] var = { "DATA_CATEGORY_ID" };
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
				+ " ( DATA_CATEGORY_VALUE, DATA_CATEGORY_SHOW, DATA_CATEGORY_DESC ) Values ( :DATA_CATEGORY_VALUE, :DATA_CATEGORY_SHOW, :DATA_CATEGORY_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( DATA_CATEGORY_ID, DATA_CATEGORY_VALUE, DATA_CATEGORY_SHOW, DATA_CATEGORY_DESC ) Values ( :DATA_CATEGORY_ID, :DATA_CATEGORY_VALUE, :DATA_CATEGORY_SHOW, :DATA_CATEGORY_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where DATA_CATEGORY_ID=:DATA_CATEGORY_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".DATA_CATEGORY_ID=:DATA_CATEGORY_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".DATA_CATEGORY_ID=:DATA_CATEGORY_ID," + ALIAS
				+ ".DATA_CATEGORY_VALUE= :DATA_CATEGORY_VALUE ," + ALIAS + ".DATA_CATEGORY_SHOW= :DATA_CATEGORY_SHOW ,"
				+ ALIAS + ".DATA_CATEGORY_DESC= :DATA_CATEGORY_DESC " + " where " + ALIAS
				+ ".DATA_CATEGORY_ID=:DATA_CATEGORY_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return DataCategoriesBean
	 */
	public DataCategoriesBean toBean() throws RdhiDAOException {
		try {
			DataCategoriesBean obj = new DataCategoriesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
