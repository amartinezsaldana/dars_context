// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.ServicesBean;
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

public class ServicesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "SERVICES";
	public static final String ALIAS = "services";

	public static final String PRIMARY_KEY_COLUMN_NAME = "SERVICE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;

	public ServicesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public ServicesDAO(String dbConnection) {
		super(dbConnection);
	}

	public ServicesDAO(String dbConnection, long SERVICE_ID, String SERVICE_VALUE) {
		super(dbConnection);
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public ServicesDAO(String dbConnection, long SERVICE_ID, String SERVICE_VALUE, String SERVICE_SHOW,
			String SERVICE_DESC) {
		super(dbConnection);
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_VALUE() {
		return Utiles.esNulo(SERVICE_VALUE);
	}

	public void setSERVICE_VALUE(String SERVICE_VALUE) {
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public String getSERVICE_SHOW() {
		return Utiles.esNulo(SERVICE_SHOW);
	}

	public void setSERVICE_SHOW(String SERVICE_SHOW) {
		this.SERVICE_SHOW = SERVICE_SHOW;
	}

	public String getSERVICE_DESC() {
		return Utiles.esNulo(SERVICE_DESC);
	}

	public void setSERVICE_DESC(String SERVICE_DESC) {
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SERVICE_ID = r.getLong("SERVICE_ID");
			SERVICE_VALUE = r.getString("SERVICE_VALUE");
			SERVICE_SHOW = r.getString("SERVICE_SHOW");
			SERVICE_DESC = r.getString("SERVICE_DESC");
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
			if (jsonData.has("SERVICE_ID")) {
				SERVICE_ID = jsonData.getLong("SERVICE_ID");
			}

			if (jsonData.has("SERVICE_VALUE")) {
				SERVICE_VALUE = jsonData.getString("SERVICE_VALUE");
			}

			if (jsonData.has("SERVICE_SHOW")) {
				SERVICE_SHOW = jsonData.getString("SERVICE_SHOW");
			}

			if (jsonData.has("SERVICE_DESC")) {
				SERVICE_DESC = jsonData.getString("SERVICE_DESC");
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

		String[] var = { "SERVICE_ID" };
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
				+ " ( SERVICE_VALUE, SERVICE_SHOW, SERVICE_DESC ) Values ( :SERVICE_VALUE, :SERVICE_SHOW, :SERVICE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( SERVICE_ID, SERVICE_VALUE, SERVICE_SHOW, SERVICE_DESC ) Values ( :SERVICE_ID, :SERVICE_VALUE, :SERVICE_SHOW, :SERVICE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where SERVICE_ID=:SERVICE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".SERVICE_ID=:SERVICE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".SERVICE_ID=:SERVICE_ID," + ALIAS
				+ ".SERVICE_VALUE= :SERVICE_VALUE ," + ALIAS + ".SERVICE_SHOW= :SERVICE_SHOW ," + ALIAS
				+ ".SERVICE_DESC= :SERVICE_DESC " + " where " + ALIAS + ".SERVICE_ID=:SERVICE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return ServicesBean
	 */
	public ServicesBean toBean() throws RdhiDAOException {
		try {
			ServicesBean obj = new ServicesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
