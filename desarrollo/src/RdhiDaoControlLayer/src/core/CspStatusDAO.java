// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CspStatusBean;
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

public class CspStatusDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CSP_STATUS";
	public static final String ALIAS = "csp_status";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_STATUS_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CSP_STATUS_ID;
	private String CSP_STATUS_VALUE;
	private String CSP_STATUS_SHOW;
	private String CSP_STATUS_DESC;

	public CspStatusDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CspStatusDAO(String dbConnection) {
		super(dbConnection);
	}

	public CspStatusDAO(String dbConnection, long CSP_STATUS_ID, String CSP_STATUS_VALUE, String CSP_STATUS_SHOW) {
		super(dbConnection);
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public CspStatusDAO(String dbConnection, long CSP_STATUS_ID, String CSP_STATUS_VALUE, String CSP_STATUS_SHOW,
			String CSP_STATUS_DESC) {
		super(dbConnection);
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public long getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(long CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_STATUS_VALUE() {
		return Utiles.esNulo(CSP_STATUS_VALUE);
	}

	public void setCSP_STATUS_VALUE(String CSP_STATUS_VALUE) {
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
	}

	public String getCSP_STATUS_SHOW() {
		return Utiles.esNulo(CSP_STATUS_SHOW);
	}

	public void setCSP_STATUS_SHOW(String CSP_STATUS_SHOW) {
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public String getCSP_STATUS_DESC() {
		return Utiles.esNulo(CSP_STATUS_DESC);
	}

	public void setCSP_STATUS_DESC(String CSP_STATUS_DESC) {
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_STATUS_ID = r.getLong("CSP_STATUS_ID");
			CSP_STATUS_VALUE = r.getString("CSP_STATUS_VALUE");
			CSP_STATUS_SHOW = r.getString("CSP_STATUS_SHOW");
			CSP_STATUS_DESC = r.getString("CSP_STATUS_DESC");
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
			if (jsonData.has("CSP_STATUS_ID")) {
				CSP_STATUS_ID = jsonData.getLong("CSP_STATUS_ID");
			}

			if (jsonData.has("CSP_STATUS_VALUE")) {
				CSP_STATUS_VALUE = jsonData.getString("CSP_STATUS_VALUE");
			}

			if (jsonData.has("CSP_STATUS_SHOW")) {
				CSP_STATUS_SHOW = jsonData.getString("CSP_STATUS_SHOW");
			}

			if (jsonData.has("CSP_STATUS_DESC")) {
				CSP_STATUS_DESC = jsonData.getString("CSP_STATUS_DESC");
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

		String[] var = { "CSP_STATUS_ID" };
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
				+ " ( CSP_STATUS_VALUE, CSP_STATUS_SHOW, CSP_STATUS_DESC ) Values ( :CSP_STATUS_VALUE, :CSP_STATUS_SHOW, :CSP_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CSP_STATUS_ID, CSP_STATUS_VALUE, CSP_STATUS_SHOW, CSP_STATUS_DESC ) Values ( :CSP_STATUS_ID, :CSP_STATUS_VALUE, :CSP_STATUS_SHOW, :CSP_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CSP_STATUS_ID=:CSP_STATUS_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_STATUS_ID=:CSP_STATUS_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CSP_STATUS_ID=:CSP_STATUS_ID," + ALIAS
				+ ".CSP_STATUS_VALUE= :CSP_STATUS_VALUE ," + ALIAS + ".CSP_STATUS_SHOW= :CSP_STATUS_SHOW ," + ALIAS
				+ ".CSP_STATUS_DESC= :CSP_STATUS_DESC " + " where " + ALIAS + ".CSP_STATUS_ID=:CSP_STATUS_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CspStatusBean
	 */
	public CspStatusBean toBean() throws RdhiDAOException {
		try {
			CspStatusBean obj = new CspStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
