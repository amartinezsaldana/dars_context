// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.QueryTypesBean;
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

public class QueryTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "QUERY_TYPES";
	public static final String ALIAS = "query_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "QUERY_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long QUERY_TYPE_ID;
	private String QUERY_TYPE_VALUE;
	private String QUERY_TYPE_SHOW;
	private String QUERY_TYPE_DESC;

	public QueryTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public QueryTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public QueryTypesDAO(String dbConnection, long QUERY_TYPE_ID, String QUERY_TYPE_VALUE) {
		super(dbConnection);
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public QueryTypesDAO(String dbConnection, long QUERY_TYPE_ID, String QUERY_TYPE_VALUE, String QUERY_TYPE_SHOW,
			String QUERY_TYPE_DESC) {
		super(dbConnection);
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public long getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;
	}

	public void setQUERY_TYPE_ID(long QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public String getQUERY_TYPE_VALUE() {
		return Utiles.esNulo(QUERY_TYPE_VALUE);
	}

	public void setQUERY_TYPE_VALUE(String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public String getQUERY_TYPE_SHOW() {
		return Utiles.esNulo(QUERY_TYPE_SHOW);
	}

	public void setQUERY_TYPE_SHOW(String QUERY_TYPE_SHOW) {
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
	}

	public String getQUERY_TYPE_DESC() {
		return Utiles.esNulo(QUERY_TYPE_DESC);
	}

	public void setQUERY_TYPE_DESC(String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			QUERY_TYPE_ID = r.getLong("QUERY_TYPE_ID");
			QUERY_TYPE_VALUE = r.getString("QUERY_TYPE_VALUE");
			QUERY_TYPE_SHOW = r.getString("QUERY_TYPE_SHOW");
			QUERY_TYPE_DESC = r.getString("QUERY_TYPE_DESC");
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
			if (jsonData.has("QUERY_TYPE_ID")) {
				QUERY_TYPE_ID = jsonData.getLong("QUERY_TYPE_ID");
			}

			if (jsonData.has("QUERY_TYPE_VALUE")) {
				QUERY_TYPE_VALUE = jsonData.getString("QUERY_TYPE_VALUE");
			}

			if (jsonData.has("QUERY_TYPE_SHOW")) {
				QUERY_TYPE_SHOW = jsonData.getString("QUERY_TYPE_SHOW");
			}

			if (jsonData.has("QUERY_TYPE_DESC")) {
				QUERY_TYPE_DESC = jsonData.getString("QUERY_TYPE_DESC");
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

		String[] var = { "QUERY_TYPE_ID" };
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
				+ " ( QUERY_TYPE_VALUE, QUERY_TYPE_SHOW, QUERY_TYPE_DESC ) Values ( :QUERY_TYPE_VALUE, :QUERY_TYPE_SHOW, :QUERY_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( QUERY_TYPE_ID, QUERY_TYPE_VALUE, QUERY_TYPE_SHOW, QUERY_TYPE_DESC ) Values ( :QUERY_TYPE_ID, :QUERY_TYPE_VALUE, :QUERY_TYPE_SHOW, :QUERY_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where QUERY_TYPE_ID=:QUERY_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".QUERY_TYPE_ID=:QUERY_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".QUERY_TYPE_ID=:QUERY_TYPE_ID," + ALIAS
				+ ".QUERY_TYPE_VALUE= :QUERY_TYPE_VALUE ," + ALIAS + ".QUERY_TYPE_SHOW= :QUERY_TYPE_SHOW ," + ALIAS
				+ ".QUERY_TYPE_DESC= :QUERY_TYPE_DESC " + " where " + ALIAS + ".QUERY_TYPE_ID=:QUERY_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return QueryTypesBean
	 */
	public QueryTypesBean toBean() throws RdhiDAOException {
		try {
			QueryTypesBean obj = new QueryTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
