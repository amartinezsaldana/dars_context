// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1InterceptionModeTypesBean;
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

public class Hi1InterceptionModeTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_INTERCEPTION_MODE_TYPES";
	public static final String ALIAS = "hi1_interception_mode_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INTERCEPTION_MODE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INTERCEPTION_MODE_ID;
	private String INTERCEPTION_MODE_DESC;

	public Hi1InterceptionModeTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1InterceptionModeTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1InterceptionModeTypesDAO(String dbConnection, long INTERCEPTION_MODE_ID) {
		super(dbConnection);
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public Hi1InterceptionModeTypesDAO(String dbConnection, long INTERCEPTION_MODE_ID, String INTERCEPTION_MODE_DESC) {
		super(dbConnection);
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public long getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(long INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public String getINTERCEPTION_MODE_DESC() {
		return Utiles.esNulo(INTERCEPTION_MODE_DESC);
	}

	public void setINTERCEPTION_MODE_DESC(String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERCEPTION_MODE_ID = r.getLong("INTERCEPTION_MODE_ID");
			INTERCEPTION_MODE_DESC = r.getString("INTERCEPTION_MODE_DESC");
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
			if (jsonData.has("INTERCEPTION_MODE_ID")) {
				INTERCEPTION_MODE_ID = jsonData.getLong("INTERCEPTION_MODE_ID");
			}

			if (jsonData.has("INTERCEPTION_MODE_DESC")) {
				INTERCEPTION_MODE_DESC = jsonData.getString("INTERCEPTION_MODE_DESC");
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

		String[] var = { "INTERCEPTION_MODE_ID" };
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
		insert = "Insert into " + TABLA + " ( INTERCEPTION_MODE_DESC ) Values ( :INTERCEPTION_MODE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INTERCEPTION_MODE_ID, INTERCEPTION_MODE_DESC ) Values ( :INTERCEPTION_MODE_ID, :INTERCEPTION_MODE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INTERCEPTION_MODE_ID=:INTERCEPTION_MODE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTERCEPTION_MODE_ID=:INTERCEPTION_MODE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INTERCEPTION_MODE_ID=:INTERCEPTION_MODE_ID,"
				+ ALIAS + ".INTERCEPTION_MODE_DESC= :INTERCEPTION_MODE_DESC " + " where " + ALIAS
				+ ".INTERCEPTION_MODE_ID=:INTERCEPTION_MODE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1InterceptionModeTypesBean
	 */
	public Hi1InterceptionModeTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1InterceptionModeTypesBean obj = new Hi1InterceptionModeTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
