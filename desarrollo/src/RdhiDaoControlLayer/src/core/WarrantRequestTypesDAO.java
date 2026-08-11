// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.WarrantRequestTypesBean;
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

public class WarrantRequestTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WARRANT_REQUEST_TYPES";
	public static final String ALIAS = "warrant_request_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "WARRANT_REQUEST_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_REQUEST_TYPE_NAME;
	private String WARRANT_REQUEST_TYPE_DESC;

	public WarrantRequestTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public WarrantRequestTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public WarrantRequestTypesDAO(String dbConnection, long WARRANT_REQUEST_TYPE_ID) {
		super(dbConnection);
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public WarrantRequestTypesDAO(String dbConnection, long WARRANT_REQUEST_TYPE_ID, String WARRANT_REQUEST_TYPE_NAME,
			String WARRANT_REQUEST_TYPE_DESC) {
		super(dbConnection);
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public long getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(long WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_NAME);
	}

	public void setWARRANT_REQUEST_TYPE_NAME(String WARRANT_REQUEST_TYPE_NAME) {
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
	}

	public String getWARRANT_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_DESC);
	}

	public void setWARRANT_REQUEST_TYPE_DESC(String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_REQUEST_TYPE_ID = r.getLong("WARRANT_REQUEST_TYPE_ID");
			WARRANT_REQUEST_TYPE_NAME = r.getString("WARRANT_REQUEST_TYPE_NAME");
			WARRANT_REQUEST_TYPE_DESC = r.getString("WARRANT_REQUEST_TYPE_DESC");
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
			if (jsonData.has("WARRANT_REQUEST_TYPE_ID")) {
				WARRANT_REQUEST_TYPE_ID = jsonData.getLong("WARRANT_REQUEST_TYPE_ID");
			}

			if (jsonData.has("WARRANT_REQUEST_TYPE_NAME")) {
				WARRANT_REQUEST_TYPE_NAME = jsonData.getString("WARRANT_REQUEST_TYPE_NAME");
			}

			if (jsonData.has("WARRANT_REQUEST_TYPE_DESC")) {
				WARRANT_REQUEST_TYPE_DESC = jsonData.getString("WARRANT_REQUEST_TYPE_DESC");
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

		String[] var = { "WARRANT_REQUEST_TYPE_ID" };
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
				+ " ( WARRANT_REQUEST_TYPE_NAME, WARRANT_REQUEST_TYPE_DESC ) Values ( :WARRANT_REQUEST_TYPE_NAME, :WARRANT_REQUEST_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( WARRANT_REQUEST_TYPE_ID, WARRANT_REQUEST_TYPE_NAME, WARRANT_REQUEST_TYPE_DESC ) Values ( :WARRANT_REQUEST_TYPE_ID, :WARRANT_REQUEST_TYPE_NAME, :WARRANT_REQUEST_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where WARRANT_REQUEST_TYPE_ID=:WARRANT_REQUEST_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_REQUEST_TYPE_ID=:WARRANT_REQUEST_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".WARRANT_REQUEST_TYPE_ID=:WARRANT_REQUEST_TYPE_ID," + ALIAS
				+ ".WARRANT_REQUEST_TYPE_NAME= :WARRANT_REQUEST_TYPE_NAME ," + ALIAS
				+ ".WARRANT_REQUEST_TYPE_DESC= :WARRANT_REQUEST_TYPE_DESC " + " where " + ALIAS
				+ ".WARRANT_REQUEST_TYPE_ID=:WARRANT_REQUEST_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return WarrantRequestTypesBean
	 */
	public WarrantRequestTypesBean toBean() throws RdhiDAOException {
		try {
			WarrantRequestTypesBean obj = new WarrantRequestTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
