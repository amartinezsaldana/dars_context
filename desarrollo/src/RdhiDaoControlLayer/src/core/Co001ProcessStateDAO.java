// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Co001ProcessStateBean;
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

public class Co001ProcessStateDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CO001_PROCESS_STATE";
	public static final String ALIAS = "co001_process_state";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CO001_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CO001_ID;
	private String CO001_PROCESS_STATE_DESC;

	public Co001ProcessStateDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Co001ProcessStateDAO(String dbConnection) {
		super(dbConnection);
	}

	public Co001ProcessStateDAO(String dbConnection, long CO001_ID, String CO001_PROCESS_STATE_DESC) {
		super(dbConnection);
		this.CO001_ID = CO001_ID;
		this.CO001_PROCESS_STATE_DESC = CO001_PROCESS_STATE_DESC;
	}

	public long getCO001_ID() {
		return CO001_ID;
	}

	public void setCO001_ID(long CO001_ID) {
		this.CO001_ID = CO001_ID;
	}

	public String getCO001_PROCESS_STATE_DESC() {
		return Utiles.esNulo(CO001_PROCESS_STATE_DESC);
	}

	public void setCO001_PROCESS_STATE_DESC(String CO001_PROCESS_STATE_DESC) {
		this.CO001_PROCESS_STATE_DESC = CO001_PROCESS_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CO001_ID = r.getLong("CO001_ID");
			CO001_PROCESS_STATE_DESC = r.getString("CO001_PROCESS_STATE_DESC");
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
			if (jsonData.has("CO001_ID")) {
				CO001_ID = jsonData.getLong("CO001_ID");
			}

			if (jsonData.has("CO001_PROCESS_STATE_DESC")) {
				CO001_PROCESS_STATE_DESC = jsonData.getString("CO001_PROCESS_STATE_DESC");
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

		String[] var = { "CO001_ID" };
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
		insert = "Insert into " + TABLA + " ( CO001_PROCESS_STATE_DESC ) Values ( :CO001_PROCESS_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CO001_ID, CO001_PROCESS_STATE_DESC ) Values ( :CO001_ID, :CO001_PROCESS_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CO001_ID=:CO001_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CO001_ID=:CO001_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CO001_ID=:CO001_ID," + ALIAS
				+ ".CO001_PROCESS_STATE_DESC= :CO001_PROCESS_STATE_DESC " + " where " + ALIAS + ".CO001_ID=:CO001_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Co001ProcessStateBean
	 */
	public Co001ProcessStateBean toBean() throws RdhiDAOException {
		try {
			Co001ProcessStateBean obj = new Co001ProcessStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
