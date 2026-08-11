// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.UserActionsBean;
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

public class UserActionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "USER_ACTIONS";
	public static final String ALIAS = "user_actions";

	public static final String PRIMARY_KEY_COLUMN_NAME = "USER_ACTION_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long USER_ACTION_ID;
	private String USER_ACTION_NAME;
	private String USER_ACTION_DESC;
	private long USER_ACTION_ACTIVE;
	private String USER_ACTION_ATTR_NAME;

	public UserActionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public UserActionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public UserActionsDAO(String dbConnection, long USER_ACTION_ID, String USER_ACTION_NAME, long USER_ACTION_ACTIVE) {
		super(dbConnection);
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public UserActionsDAO(String dbConnection, long USER_ACTION_ID, String USER_ACTION_NAME, String USER_ACTION_DESC,
			long USER_ACTION_ACTIVE, String USER_ACTION_ATTR_NAME) {
		super(dbConnection);
		this.USER_ACTION_ID = USER_ACTION_ID;
		this.USER_ACTION_NAME = USER_ACTION_NAME;
		this.USER_ACTION_DESC = USER_ACTION_DESC;
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public long getUSER_ACTION_ID() {
		return USER_ACTION_ID;
	}

	public void setUSER_ACTION_ID(long USER_ACTION_ID) {
		this.USER_ACTION_ID = USER_ACTION_ID;
	}

	public String getUSER_ACTION_NAME() {
		return Utiles.esNulo(USER_ACTION_NAME);
	}

	public void setUSER_ACTION_NAME(String USER_ACTION_NAME) {
		this.USER_ACTION_NAME = USER_ACTION_NAME;
	}

	public String getUSER_ACTION_DESC() {
		return Utiles.esNulo(USER_ACTION_DESC);
	}

	public void setUSER_ACTION_DESC(String USER_ACTION_DESC) {
		this.USER_ACTION_DESC = USER_ACTION_DESC;
	}

	public long getUSER_ACTION_ACTIVE() {
		return USER_ACTION_ACTIVE;
	}

	public void setUSER_ACTION_ACTIVE(long USER_ACTION_ACTIVE) {
		this.USER_ACTION_ACTIVE = USER_ACTION_ACTIVE;
	}

	public String getUSER_ACTION_ATTR_NAME() {
		return Utiles.esNulo(USER_ACTION_ATTR_NAME);
	}

	public void setUSER_ACTION_ATTR_NAME(String USER_ACTION_ATTR_NAME) {
		this.USER_ACTION_ATTR_NAME = USER_ACTION_ATTR_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			USER_ACTION_ID = r.getLong("USER_ACTION_ID");
			USER_ACTION_NAME = r.getString("USER_ACTION_NAME");
			USER_ACTION_DESC = r.getString("USER_ACTION_DESC");
			USER_ACTION_ACTIVE = r.getLong("USER_ACTION_ACTIVE");
			USER_ACTION_ATTR_NAME = r.getString("USER_ACTION_ATTR_NAME");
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
			if (jsonData.has("USER_ACTION_ID")) {
				USER_ACTION_ID = jsonData.getLong("USER_ACTION_ID");
			}

			if (jsonData.has("USER_ACTION_NAME")) {
				USER_ACTION_NAME = jsonData.getString("USER_ACTION_NAME");
			}

			if (jsonData.has("USER_ACTION_DESC")) {
				USER_ACTION_DESC = jsonData.getString("USER_ACTION_DESC");
			}

			if (jsonData.has("USER_ACTION_ACTIVE")) {
				USER_ACTION_ACTIVE = jsonData.getLong("USER_ACTION_ACTIVE");
			}

			if (jsonData.has("USER_ACTION_ATTR_NAME")) {
				USER_ACTION_ATTR_NAME = jsonData.getString("USER_ACTION_ATTR_NAME");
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

		String[] var = { "USER_ACTION_ID" };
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
				+ " ( USER_ACTION_NAME, USER_ACTION_DESC, USER_ACTION_ACTIVE, USER_ACTION_ATTR_NAME ) Values ( :USER_ACTION_NAME, :USER_ACTION_DESC, :USER_ACTION_ACTIVE, :USER_ACTION_ATTR_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( USER_ACTION_ID, USER_ACTION_NAME, USER_ACTION_DESC, USER_ACTION_ACTIVE, USER_ACTION_ATTR_NAME ) Values ( :USER_ACTION_ID, :USER_ACTION_NAME, :USER_ACTION_DESC, :USER_ACTION_ACTIVE, :USER_ACTION_ATTR_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where USER_ACTION_ID=:USER_ACTION_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".USER_ACTION_ID=:USER_ACTION_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".USER_ACTION_ID=:USER_ACTION_ID," + ALIAS
				+ ".USER_ACTION_NAME= :USER_ACTION_NAME ," + ALIAS + ".USER_ACTION_DESC= :USER_ACTION_DESC ," + ALIAS
				+ ".USER_ACTION_ACTIVE= :USER_ACTION_ACTIVE ," + ALIAS
				+ ".USER_ACTION_ATTR_NAME= :USER_ACTION_ATTR_NAME " + " where " + ALIAS
				+ ".USER_ACTION_ID=:USER_ACTION_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return UserActionsBean
	 */
	public UserActionsBean toBean() throws RdhiDAOException {
		try {
			UserActionsBean obj = new UserActionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
