// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.RejectionCausesBean;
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

public class RejectionCausesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "REJECTION_CAUSES";
	public static final String ALIAS = "rejection_causes";

	public static final String PRIMARY_KEY_COLUMN_NAME = "REJECTION_CAUSE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long REJECTION_CAUSE_ID;
	private String REJECTION_CAUSE_NAME;
	private String REJECTION_CAUSE_CODE;

	public RejectionCausesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public RejectionCausesDAO(String dbConnection) {
		super(dbConnection);
	}

	public RejectionCausesDAO(String dbConnection, long REJECTION_CAUSE_ID, String REJECTION_CAUSE_NAME) {
		super(dbConnection);
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public RejectionCausesDAO(String dbConnection, long REJECTION_CAUSE_ID, String REJECTION_CAUSE_NAME,
			String REJECTION_CAUSE_CODE) {
		super(dbConnection);
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public long getREJECTION_CAUSE_ID() {
		return REJECTION_CAUSE_ID;
	}

	public void setREJECTION_CAUSE_ID(long REJECTION_CAUSE_ID) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
	}

	public String getREJECTION_CAUSE_NAME() {
		return Utiles.esNulo(REJECTION_CAUSE_NAME);
	}

	public void setREJECTION_CAUSE_NAME(String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public String getREJECTION_CAUSE_CODE() {
		return Utiles.esNulo(REJECTION_CAUSE_CODE);
	}

	public void setREJECTION_CAUSE_CODE(String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REJECTION_CAUSE_ID = r.getLong("REJECTION_CAUSE_ID");
			REJECTION_CAUSE_NAME = r.getString("REJECTION_CAUSE_NAME");
			REJECTION_CAUSE_CODE = r.getString("REJECTION_CAUSE_CODE");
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
			if (jsonData.has("REJECTION_CAUSE_ID")) {
				REJECTION_CAUSE_ID = jsonData.getLong("REJECTION_CAUSE_ID");
			}

			if (jsonData.has("REJECTION_CAUSE_NAME")) {
				REJECTION_CAUSE_NAME = jsonData.getString("REJECTION_CAUSE_NAME");
			}

			if (jsonData.has("REJECTION_CAUSE_CODE")) {
				REJECTION_CAUSE_CODE = jsonData.getString("REJECTION_CAUSE_CODE");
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

		String[] var = { "REJECTION_CAUSE_ID" };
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
				+ " ( REJECTION_CAUSE_NAME, REJECTION_CAUSE_CODE ) Values ( :REJECTION_CAUSE_NAME, :REJECTION_CAUSE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( REJECTION_CAUSE_ID, REJECTION_CAUSE_NAME, REJECTION_CAUSE_CODE ) Values ( :REJECTION_CAUSE_ID, :REJECTION_CAUSE_NAME, :REJECTION_CAUSE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where REJECTION_CAUSE_ID=:REJECTION_CAUSE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REJECTION_CAUSE_ID=:REJECTION_CAUSE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".REJECTION_CAUSE_ID=:REJECTION_CAUSE_ID," + ALIAS
				+ ".REJECTION_CAUSE_NAME= :REJECTION_CAUSE_NAME ," + ALIAS
				+ ".REJECTION_CAUSE_CODE= :REJECTION_CAUSE_CODE " + " where " + ALIAS
				+ ".REJECTION_CAUSE_ID=:REJECTION_CAUSE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return RejectionCausesBean
	 */
	public RejectionCausesBean toBean() throws RdhiDAOException {
		try {
			RejectionCausesBean obj = new RejectionCausesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
