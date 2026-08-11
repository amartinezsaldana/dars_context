// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrealtaStatesBean;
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

public class PrealtaStatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PREALTA_STATES";
	public static final String ALIAS = "prealta_states";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PREALTA_STATE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PREALTA_STATE_ID;
	private String PREALTA_STATE_NAME;

	public PrealtaStatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrealtaStatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrealtaStatesDAO(String dbConnection, long PREALTA_STATE_ID, String PREALTA_STATE_NAME) {
		super(dbConnection);
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public long getPREALTA_STATE_ID() {
		return PREALTA_STATE_ID;
	}

	public void setPREALTA_STATE_ID(long PREALTA_STATE_ID) {
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);
	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_STATE_ID = r.getLong("PREALTA_STATE_ID");
			PREALTA_STATE_NAME = r.getString("PREALTA_STATE_NAME");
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
			if (jsonData.has("PREALTA_STATE_ID")) {
				PREALTA_STATE_ID = jsonData.getLong("PREALTA_STATE_ID");
			}

			if (jsonData.has("PREALTA_STATE_NAME")) {
				PREALTA_STATE_NAME = jsonData.getString("PREALTA_STATE_NAME");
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

		String[] var = { "PREALTA_STATE_ID" };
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
		insert = "Insert into " + TABLA + " ( PREALTA_STATE_NAME ) Values ( :PREALTA_STATE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PREALTA_STATE_ID, PREALTA_STATE_NAME ) Values ( :PREALTA_STATE_ID, :PREALTA_STATE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PREALTA_STATE_ID=:PREALTA_STATE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_STATE_ID=:PREALTA_STATE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PREALTA_STATE_ID=:PREALTA_STATE_ID," + ALIAS
				+ ".PREALTA_STATE_NAME= :PREALTA_STATE_NAME " + " where " + ALIAS
				+ ".PREALTA_STATE_ID=:PREALTA_STATE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrealtaStatesBean
	 */
	public PrealtaStatesBean toBean() throws RdhiDAOException {
		try {
			PrealtaStatesBean obj = new PrealtaStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
