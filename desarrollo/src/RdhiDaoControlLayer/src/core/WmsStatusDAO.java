// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.WmsStatusBean;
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

public class WmsStatusDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WMS_STATUS";
	public static final String ALIAS = "wms_status";

	public static final String PRIMARY_KEY_COLUMN_NAME = "WMS_STATUS_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long WMS_STATUS_ID;
	private String WMS_STATUS_VALUE;
	private String WMS_STATUS_SHOW;
	private String WMS_STATUS_DESC;

	public WmsStatusDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public WmsStatusDAO(String dbConnection) {
		super(dbConnection);
	}

	public WmsStatusDAO(String dbConnection, long WMS_STATUS_ID, String WMS_STATUS_VALUE, String WMS_STATUS_SHOW) {
		super(dbConnection);
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public WmsStatusDAO(String dbConnection, long WMS_STATUS_ID, String WMS_STATUS_VALUE, String WMS_STATUS_SHOW,
			String WMS_STATUS_DESC) {
		super(dbConnection);
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public long getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(long WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_STATUS_VALUE() {
		return Utiles.esNulo(WMS_STATUS_VALUE);
	}

	public void setWMS_STATUS_VALUE(String WMS_STATUS_VALUE) {
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
	}

	public String getWMS_STATUS_SHOW() {
		return Utiles.esNulo(WMS_STATUS_SHOW);
	}

	public void setWMS_STATUS_SHOW(String WMS_STATUS_SHOW) {
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public String getWMS_STATUS_DESC() {
		return Utiles.esNulo(WMS_STATUS_DESC);
	}

	public void setWMS_STATUS_DESC(String WMS_STATUS_DESC) {
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WMS_STATUS_ID = r.getLong("WMS_STATUS_ID");
			WMS_STATUS_VALUE = r.getString("WMS_STATUS_VALUE");
			WMS_STATUS_SHOW = r.getString("WMS_STATUS_SHOW");
			WMS_STATUS_DESC = r.getString("WMS_STATUS_DESC");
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
			if (jsonData.has("WMS_STATUS_ID")) {
				WMS_STATUS_ID = jsonData.getLong("WMS_STATUS_ID");
			}

			if (jsonData.has("WMS_STATUS_VALUE")) {
				WMS_STATUS_VALUE = jsonData.getString("WMS_STATUS_VALUE");
			}

			if (jsonData.has("WMS_STATUS_SHOW")) {
				WMS_STATUS_SHOW = jsonData.getString("WMS_STATUS_SHOW");
			}

			if (jsonData.has("WMS_STATUS_DESC")) {
				WMS_STATUS_DESC = jsonData.getString("WMS_STATUS_DESC");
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

		String[] var = { "WMS_STATUS_ID" };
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
				+ " ( WMS_STATUS_VALUE, WMS_STATUS_SHOW, WMS_STATUS_DESC ) Values ( :WMS_STATUS_VALUE, :WMS_STATUS_SHOW, :WMS_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( WMS_STATUS_ID, WMS_STATUS_VALUE, WMS_STATUS_SHOW, WMS_STATUS_DESC ) Values ( :WMS_STATUS_ID, :WMS_STATUS_VALUE, :WMS_STATUS_SHOW, :WMS_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where WMS_STATUS_ID=:WMS_STATUS_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WMS_STATUS_ID=:WMS_STATUS_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".WMS_STATUS_ID=:WMS_STATUS_ID," + ALIAS
				+ ".WMS_STATUS_VALUE= :WMS_STATUS_VALUE ," + ALIAS + ".WMS_STATUS_SHOW= :WMS_STATUS_SHOW ," + ALIAS
				+ ".WMS_STATUS_DESC= :WMS_STATUS_DESC " + " where " + ALIAS + ".WMS_STATUS_ID=:WMS_STATUS_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return WmsStatusBean
	 */
	public WmsStatusBean toBean() throws RdhiDAOException {
		try {
			WmsStatusBean obj = new WmsStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
