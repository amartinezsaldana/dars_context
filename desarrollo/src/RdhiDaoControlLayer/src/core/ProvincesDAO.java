// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.ProvincesBean;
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

public class ProvincesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PROVINCES";
	public static final String ALIAS = "provinces";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PROVINCE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PROVINCE_ID;
	private String PROVINCE_NAME;
	private long COUNTRY_ID;
	private String PROVINCE_CODE;

	public ProvincesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public ProvincesDAO(String dbConnection) {
		super(dbConnection);
	}

	public ProvincesDAO(String dbConnection, long PROVINCE_ID, String PROVINCE_NAME, long COUNTRY_ID,
			String PROVINCE_CODE) {
		super(dbConnection);
		this.PROVINCE_ID = PROVINCE_ID;
		this.PROVINCE_NAME = PROVINCE_NAME;
		this.COUNTRY_ID = COUNTRY_ID;
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public long getPROVINCE_ID() {
		return PROVINCE_ID;
	}

	public void setPROVINCE_ID(long PROVINCE_ID) {
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public String getPROVINCE_NAME() {
		return Utiles.esNulo(PROVINCE_NAME);
	}

	public void setPROVINCE_NAME(String PROVINCE_NAME) {
		this.PROVINCE_NAME = PROVINCE_NAME;
	}

	public long getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(long COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);
	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PROVINCE_ID = r.getLong("PROVINCE_ID");
			PROVINCE_NAME = r.getString("PROVINCE_NAME");
			COUNTRY_ID = r.getLong("COUNTRY_ID");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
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
			if (jsonData.has("PROVINCE_ID")) {
				PROVINCE_ID = jsonData.getLong("PROVINCE_ID");
			}

			if (jsonData.has("PROVINCE_NAME")) {
				PROVINCE_NAME = jsonData.getString("PROVINCE_NAME");
			}

			if (jsonData.has("COUNTRY_ID")) {
				COUNTRY_ID = jsonData.getLong("COUNTRY_ID");
			}

			if (jsonData.has("PROVINCE_CODE")) {
				PROVINCE_CODE = jsonData.getString("PROVINCE_CODE");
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

		String[] var = { "PROVINCE_ID" };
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
				+ " ( PROVINCE_NAME, COUNTRY_ID, PROVINCE_CODE ) Values ( :PROVINCE_NAME, :COUNTRY_ID, :PROVINCE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PROVINCE_ID, PROVINCE_NAME, COUNTRY_ID, PROVINCE_CODE ) Values ( :PROVINCE_ID, :PROVINCE_NAME, :COUNTRY_ID, :PROVINCE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PROVINCE_ID=:PROVINCE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PROVINCE_ID=:PROVINCE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PROVINCE_ID=:PROVINCE_ID," + ALIAS
				+ ".PROVINCE_NAME= :PROVINCE_NAME ," + ALIAS + ".COUNTRY_ID= :COUNTRY_ID ," + ALIAS
				+ ".PROVINCE_CODE= :PROVINCE_CODE " + " where " + ALIAS + ".PROVINCE_ID=:PROVINCE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return ProvincesBean
	 */
	public ProvincesBean toBean() throws RdhiDAOException {
		try {
			ProvincesBean obj = new ProvincesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
