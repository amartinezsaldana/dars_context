// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AdUsersBean;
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

public class AdUsersDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "AD_USERS";
	public static final String ALIAS = "ad_users";

	public static final String PRIMARY_KEY_COLUMN_NAME = "AD_USER_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long AD_USER_PK_ID;
	private String USER_CODE;

	public AdUsersDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AdUsersDAO(String dbConnection) {
		super(dbConnection);
	}

	public AdUsersDAO(String dbConnection, long AD_USER_PK_ID, String USER_CODE) {
		super(dbConnection);
		this.AD_USER_PK_ID = AD_USER_PK_ID;
		this.USER_CODE = USER_CODE;
	}

	public long getAD_USER_PK_ID() {
		return AD_USER_PK_ID;
	}

	public void setAD_USER_PK_ID(long AD_USER_PK_ID) {
		this.AD_USER_PK_ID = AD_USER_PK_ID;
	}

	public String getUSER_CODE() {
		return Utiles.esNulo(USER_CODE);
	}

	public void setUSER_CODE(String USER_CODE) {
		this.USER_CODE = USER_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AD_USER_PK_ID = r.getLong("AD_USER_PK_ID");
			USER_CODE = r.getString("USER_CODE");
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
			if (jsonData.has("AD_USER_PK_ID")) {
				AD_USER_PK_ID = jsonData.getLong("AD_USER_PK_ID");
			}

			if (jsonData.has("USER_CODE")) {
				USER_CODE = jsonData.getString("USER_CODE");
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

		String[] var = { "AD_USER_PK_ID" };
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
		insert = "Insert into " + TABLA + " ( USER_CODE ) Values ( :USER_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( AD_USER_PK_ID, USER_CODE ) Values ( :AD_USER_PK_ID, :USER_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where AD_USER_PK_ID=:AD_USER_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AD_USER_PK_ID=:AD_USER_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".AD_USER_PK_ID=:AD_USER_PK_ID," + ALIAS
				+ ".USER_CODE= :USER_CODE " + " where " + ALIAS + ".AD_USER_PK_ID=:AD_USER_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AdUsersBean
	 */
	public AdUsersBean toBean() throws RdhiDAOException {
		try {
			AdUsersBean obj = new AdUsersBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
