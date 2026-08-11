// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.RequestFieldTypesBean;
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

public class RequestFieldTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "REQUEST_FIELD_TYPES";
	public static final String ALIAS = "request_field_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "REQ_FIELD_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long REQ_FIELD_TYPE_ID;
	private String REQ_FIELD_TYPE_VALUE;
	private String REQ_FIELD_TYPE_SHOW;
	private String REQ_FIELD_TYPE_DESC;

	public RequestFieldTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public RequestFieldTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public RequestFieldTypesDAO(String dbConnection, long REQ_FIELD_TYPE_ID, String REQ_FIELD_TYPE_VALUE) {
		super(dbConnection);
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public RequestFieldTypesDAO(String dbConnection, long REQ_FIELD_TYPE_ID, String REQ_FIELD_TYPE_VALUE,
			String REQ_FIELD_TYPE_SHOW, String REQ_FIELD_TYPE_DESC) {
		super(dbConnection);
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public long getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;
	}

	public void setREQ_FIELD_TYPE_ID(long REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public String getREQ_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(REQ_FIELD_TYPE_VALUE);
	}

	public void setREQ_FIELD_TYPE_VALUE(String REQ_FIELD_TYPE_VALUE) {
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public String getREQ_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(REQ_FIELD_TYPE_SHOW);
	}

	public void setREQ_FIELD_TYPE_SHOW(String REQ_FIELD_TYPE_SHOW) {
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
	}

	public String getREQ_FIELD_TYPE_DESC() {
		return Utiles.esNulo(REQ_FIELD_TYPE_DESC);
	}

	public void setREQ_FIELD_TYPE_DESC(String REQ_FIELD_TYPE_DESC) {
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REQ_FIELD_TYPE_ID = r.getLong("REQ_FIELD_TYPE_ID");
			REQ_FIELD_TYPE_VALUE = r.getString("REQ_FIELD_TYPE_VALUE");
			REQ_FIELD_TYPE_SHOW = r.getString("REQ_FIELD_TYPE_SHOW");
			REQ_FIELD_TYPE_DESC = r.getString("REQ_FIELD_TYPE_DESC");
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
			if (jsonData.has("REQ_FIELD_TYPE_ID")) {
				REQ_FIELD_TYPE_ID = jsonData.getLong("REQ_FIELD_TYPE_ID");
			}

			if (jsonData.has("REQ_FIELD_TYPE_VALUE")) {
				REQ_FIELD_TYPE_VALUE = jsonData.getString("REQ_FIELD_TYPE_VALUE");
			}

			if (jsonData.has("REQ_FIELD_TYPE_SHOW")) {
				REQ_FIELD_TYPE_SHOW = jsonData.getString("REQ_FIELD_TYPE_SHOW");
			}

			if (jsonData.has("REQ_FIELD_TYPE_DESC")) {
				REQ_FIELD_TYPE_DESC = jsonData.getString("REQ_FIELD_TYPE_DESC");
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

		String[] var = { "REQ_FIELD_TYPE_ID" };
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
				+ " ( REQ_FIELD_TYPE_VALUE, REQ_FIELD_TYPE_SHOW, REQ_FIELD_TYPE_DESC ) Values ( :REQ_FIELD_TYPE_VALUE, :REQ_FIELD_TYPE_SHOW, :REQ_FIELD_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( REQ_FIELD_TYPE_ID, REQ_FIELD_TYPE_VALUE, REQ_FIELD_TYPE_SHOW, REQ_FIELD_TYPE_DESC ) Values ( :REQ_FIELD_TYPE_ID, :REQ_FIELD_TYPE_VALUE, :REQ_FIELD_TYPE_SHOW, :REQ_FIELD_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where REQ_FIELD_TYPE_ID=:REQ_FIELD_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REQ_FIELD_TYPE_ID=:REQ_FIELD_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".REQ_FIELD_TYPE_ID=:REQ_FIELD_TYPE_ID," + ALIAS
				+ ".REQ_FIELD_TYPE_VALUE= :REQ_FIELD_TYPE_VALUE ," + ALIAS
				+ ".REQ_FIELD_TYPE_SHOW= :REQ_FIELD_TYPE_SHOW ," + ALIAS + ".REQ_FIELD_TYPE_DESC= :REQ_FIELD_TYPE_DESC "
				+ " where " + ALIAS + ".REQ_FIELD_TYPE_ID=:REQ_FIELD_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return RequestFieldTypesBean
	 */
	public RequestFieldTypesBean toBean() throws RdhiDAOException {
		try {
			RequestFieldTypesBean obj = new RequestFieldTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
