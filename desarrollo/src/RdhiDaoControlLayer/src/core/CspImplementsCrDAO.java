// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CspImplementsCrBean;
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

public class CspImplementsCrDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CSP_IMPLEMENTS_CR";
	public static final String ALIAS = "csp_implements_cr";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_IMPLEMENTS_CR_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CSP_IMPLEMENTS_CR_ID;
	private long CSP_ID;
	private long CR_ID;
	private long CR_IMPLEMENTED;

	public CspImplementsCrDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CspImplementsCrDAO(String dbConnection) {
		super(dbConnection);
	}

	public CspImplementsCrDAO(String dbConnection, long CSP_IMPLEMENTS_CR_ID, long CSP_ID, long CR_ID,
			long CR_IMPLEMENTED) {
		super(dbConnection);
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
		this.CSP_ID = CSP_ID;
		this.CR_ID = CR_ID;
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public long getCSP_IMPLEMENTS_CR_ID() {
		return CSP_IMPLEMENTS_CR_ID;
	}

	public void setCSP_IMPLEMENTS_CR_ID(long CSP_IMPLEMENTS_CR_ID) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getCR_IMPLEMENTED() {
		return CR_IMPLEMENTED;
	}

	public void setCR_IMPLEMENTED(long CR_IMPLEMENTED) {
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMPLEMENTS_CR_ID = r.getLong("CSP_IMPLEMENTS_CR_ID");
			CSP_ID = r.getLong("CSP_ID");
			CR_ID = r.getLong("CR_ID");
			CR_IMPLEMENTED = r.getLong("CR_IMPLEMENTED");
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
			if (jsonData.has("CSP_IMPLEMENTS_CR_ID")) {
				CSP_IMPLEMENTS_CR_ID = jsonData.getLong("CSP_IMPLEMENTS_CR_ID");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("CR_IMPLEMENTED")) {
				CR_IMPLEMENTED = jsonData.getLong("CR_IMPLEMENTED");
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

		String[] var = { "CSP_IMPLEMENTS_CR_ID" };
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
				+ " ( CSP_ID, CR_ID, CR_IMPLEMENTED ) Values ( :CSP_ID, :CR_ID, :CR_IMPLEMENTED )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CSP_IMPLEMENTS_CR_ID, CSP_ID, CR_ID, CR_IMPLEMENTED ) Values ( :CSP_IMPLEMENTS_CR_ID, :CSP_ID, :CR_ID, :CR_IMPLEMENTED )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CSP_IMPLEMENTS_CR_ID=:CSP_IMPLEMENTS_CR_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_ID=:CSP_IMPLEMENTS_CR_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CSP_IMPLEMENTS_CR_ID=:CSP_IMPLEMENTS_CR_ID,"
				+ ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS + ".CR_ID= :CR_ID ," + ALIAS
				+ ".CR_IMPLEMENTED= :CR_IMPLEMENTED " + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_ID=:CSP_IMPLEMENTS_CR_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CspImplementsCrBean
	 */
	public CspImplementsCrBean toBean() throws RdhiDAOException {
		try {
			CspImplementsCrBean obj = new CspImplementsCrBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
