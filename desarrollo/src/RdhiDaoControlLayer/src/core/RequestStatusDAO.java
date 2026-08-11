// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.RequestStatusBean;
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

public class RequestStatusDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "REQUEST_STATUS";
	public static final String ALIAS = "request_status";

	public static final String PRIMARY_KEY_COLUMN_NAME = "REQUEST_STATUS_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long REQUEST_STATUS_ID;
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;

	public RequestStatusDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public RequestStatusDAO(String dbConnection) {
		super(dbConnection);
	}

	public RequestStatusDAO(String dbConnection, long REQUEST_STATUS_ID, String REQUEST_STATUS_NAME) {
		super(dbConnection);
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public RequestStatusDAO(String dbConnection, long REQUEST_STATUS_ID, String REQUEST_STATUS_NAME,
			String REQUEST_STATUS_SHOW) {
		super(dbConnection);
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public long getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(long REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public String getREQUEST_STATUS_NAME() {
		return Utiles.esNulo(REQUEST_STATUS_NAME);
	}

	public void setREQUEST_STATUS_NAME(String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_SHOW() {
		return Utiles.esNulo(REQUEST_STATUS_SHOW);
	}

	public void setREQUEST_STATUS_SHOW(String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REQUEST_STATUS_ID = r.getLong("REQUEST_STATUS_ID");
			REQUEST_STATUS_NAME = r.getString("REQUEST_STATUS_NAME");
			REQUEST_STATUS_SHOW = r.getString("REQUEST_STATUS_SHOW");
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
			if (jsonData.has("REQUEST_STATUS_ID")) {
				REQUEST_STATUS_ID = jsonData.getLong("REQUEST_STATUS_ID");
			}

			if (jsonData.has("REQUEST_STATUS_NAME")) {
				REQUEST_STATUS_NAME = jsonData.getString("REQUEST_STATUS_NAME");
			}

			if (jsonData.has("REQUEST_STATUS_SHOW")) {
				REQUEST_STATUS_SHOW = jsonData.getString("REQUEST_STATUS_SHOW");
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

		String[] var = { "REQUEST_STATUS_ID" };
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
				+ " ( REQUEST_STATUS_NAME, REQUEST_STATUS_SHOW ) Values ( :REQUEST_STATUS_NAME, :REQUEST_STATUS_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( REQUEST_STATUS_ID, REQUEST_STATUS_NAME, REQUEST_STATUS_SHOW ) Values ( :REQUEST_STATUS_ID, :REQUEST_STATUS_NAME, :REQUEST_STATUS_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where REQUEST_STATUS_ID=:REQUEST_STATUS_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REQUEST_STATUS_ID=:REQUEST_STATUS_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".REQUEST_STATUS_ID=:REQUEST_STATUS_ID," + ALIAS
				+ ".REQUEST_STATUS_NAME= :REQUEST_STATUS_NAME ," + ALIAS + ".REQUEST_STATUS_SHOW= :REQUEST_STATUS_SHOW "
				+ " where " + ALIAS + ".REQUEST_STATUS_ID=:REQUEST_STATUS_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return RequestStatusBean
	 */
	public RequestStatusBean toBean() throws RdhiDAOException {
		try {
			RequestStatusBean obj = new RequestStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
