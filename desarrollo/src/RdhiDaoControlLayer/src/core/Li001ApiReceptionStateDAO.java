// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Li001ApiReceptionStateBean;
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

public class Li001ApiReceptionStateDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LI001_API_RECEPTION_STATE";
	public static final String ALIAS = "li001_api_reception_state";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LI001_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LI001_ID;
	private String LI001_STATE_DESC;

	public Li001ApiReceptionStateDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Li001ApiReceptionStateDAO(String dbConnection) {
		super(dbConnection);
	}

	public Li001ApiReceptionStateDAO(String dbConnection, long LI001_ID, String LI001_STATE_DESC) {
		super(dbConnection);
		this.LI001_ID = LI001_ID;
		this.LI001_STATE_DESC = LI001_STATE_DESC;
	}

	public long getLI001_ID() {
		return LI001_ID;
	}

	public void setLI001_ID(long LI001_ID) {
		this.LI001_ID = LI001_ID;
	}

	public String getLI001_STATE_DESC() {
		return Utiles.esNulo(LI001_STATE_DESC);
	}

	public void setLI001_STATE_DESC(String LI001_STATE_DESC) {
		this.LI001_STATE_DESC = LI001_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LI001_ID = r.getLong("LI001_ID");
			LI001_STATE_DESC = r.getString("LI001_STATE_DESC");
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
			if (jsonData.has("LI001_ID")) {
				LI001_ID = jsonData.getLong("LI001_ID");
			}

			if (jsonData.has("LI001_STATE_DESC")) {
				LI001_STATE_DESC = jsonData.getString("LI001_STATE_DESC");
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

		String[] var = { "LI001_ID" };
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
		insert = "Insert into " + TABLA + " ( LI001_STATE_DESC ) Values ( :LI001_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( LI001_ID, LI001_STATE_DESC ) Values ( :LI001_ID, :LI001_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LI001_ID=:LI001_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LI001_ID=:LI001_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LI001_ID=:LI001_ID," + ALIAS
				+ ".LI001_STATE_DESC= :LI001_STATE_DESC " + " where " + ALIAS + ".LI001_ID=:LI001_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Li001ApiReceptionStateBean
	 */
	public Li001ApiReceptionStateBean toBean() throws RdhiDAOException {
		try {
			Li001ApiReceptionStateBean obj = new Li001ApiReceptionStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
