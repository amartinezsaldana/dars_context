// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CspImplementsCrHi1Bean;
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

public class CspImplementsCrHi1DAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CSP_IMPLEMENTS_CR_HI1";
	public static final String ALIAS = "csp_implements_cr_hi1";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_IMPLEMENTS_CR_HI1_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CSP_IMPLEMENTS_CR_HI1_PK_ID;
	private long CSP_ID;
	private long HI1_CR_ID;
	private long HI1_CR_IMPL;

	public CspImplementsCrHi1DAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CspImplementsCrHi1DAO(String dbConnection) {
		super(dbConnection);
	}

	public CspImplementsCrHi1DAO(String dbConnection, long CSP_IMPLEMENTS_CR_HI1_PK_ID, long CSP_ID, long HI1_CR_ID) {
		super(dbConnection);
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public CspImplementsCrHi1DAO(String dbConnection, long CSP_IMPLEMENTS_CR_HI1_PK_ID, long CSP_ID, long HI1_CR_ID,
			long HI1_CR_IMPL) {
		super(dbConnection);
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public long getCSP_IMPLEMENTS_CR_HI1_PK_ID() {
		return CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public void setCSP_IMPLEMENTS_CR_HI1_PK_ID(long CSP_IMPLEMENTS_CR_HI1_PK_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getHI1_CR_ID() {
		return HI1_CR_ID;
	}

	public void setHI1_CR_ID(long HI1_CR_ID) {
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public long getHI1_CR_IMPL() {
		return HI1_CR_IMPL;
	}

	public void setHI1_CR_IMPL(long HI1_CR_IMPL) {
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMPLEMENTS_CR_HI1_PK_ID = r.getLong("CSP_IMPLEMENTS_CR_HI1_PK_ID");
			CSP_ID = r.getLong("CSP_ID");
			HI1_CR_ID = r.getLong("HI1_CR_ID");
			HI1_CR_IMPL = r.getLong("HI1_CR_IMPL");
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
			if (jsonData.has("CSP_IMPLEMENTS_CR_HI1_PK_ID")) {
				CSP_IMPLEMENTS_CR_HI1_PK_ID = jsonData.getLong("CSP_IMPLEMENTS_CR_HI1_PK_ID");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("HI1_CR_ID")) {
				HI1_CR_ID = jsonData.getLong("HI1_CR_ID");
			}

			if (jsonData.has("HI1_CR_IMPL")) {
				HI1_CR_IMPL = jsonData.getLong("HI1_CR_IMPL");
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

		String[] var = { "CSP_IMPLEMENTS_CR_HI1_PK_ID" };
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
				+ " ( CSP_ID, HI1_CR_ID, HI1_CR_IMPL ) Values ( :CSP_ID, :HI1_CR_ID, :HI1_CR_IMPL )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CSP_IMPLEMENTS_CR_HI1_PK_ID, CSP_ID, HI1_CR_ID, HI1_CR_IMPL ) Values ( :CSP_IMPLEMENTS_CR_HI1_PK_ID, :CSP_ID, :HI1_CR_ID, :HI1_CR_IMPL )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CSP_IMPLEMENTS_CR_HI1_PK_ID=:CSP_IMPLEMENTS_CR_HI1_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_HI1_PK_ID=:CSP_IMPLEMENTS_CR_HI1_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_HI1_PK_ID=:CSP_IMPLEMENTS_CR_HI1_PK_ID," + ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS
				+ ".HI1_CR_ID= :HI1_CR_ID ," + ALIAS + ".HI1_CR_IMPL= :HI1_CR_IMPL " + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_HI1_PK_ID=:CSP_IMPLEMENTS_CR_HI1_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CspImplementsCrHi1Bean
	 */
	public CspImplementsCrHi1Bean toBean() throws RdhiDAOException {
		try {
			CspImplementsCrHi1Bean obj = new CspImplementsCrHi1Bean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
