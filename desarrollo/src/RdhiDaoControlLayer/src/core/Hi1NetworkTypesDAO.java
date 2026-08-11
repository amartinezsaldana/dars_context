// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1NetworkTypesBean;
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

public class Hi1NetworkTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_NETWORK_TYPES";
	public static final String ALIAS = "hi1_network_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "NETWORK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long NETWORK_ID;
	private String NETWORK_DESC;
	private String NETWORK_SHOW;

	public Hi1NetworkTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1NetworkTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1NetworkTypesDAO(String dbConnection, long NETWORK_ID) {
		super(dbConnection);
		this.NETWORK_ID = NETWORK_ID;
	}

	public Hi1NetworkTypesDAO(String dbConnection, long NETWORK_ID, String NETWORK_DESC, String NETWORK_SHOW) {
		super(dbConnection);
		this.NETWORK_ID = NETWORK_ID;
		this.NETWORK_DESC = NETWORK_DESC;
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public long getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public String getNETWORK_DESC() {
		return Utiles.esNulo(NETWORK_DESC);
	}

	public void setNETWORK_DESC(String NETWORK_DESC) {
		this.NETWORK_DESC = NETWORK_DESC;
	}

	public String getNETWORK_SHOW() {
		return Utiles.esNulo(NETWORK_SHOW);
	}

	public void setNETWORK_SHOW(String NETWORK_SHOW) {
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			NETWORK_ID = r.getLong("NETWORK_ID");
			NETWORK_DESC = r.getString("NETWORK_DESC");
			NETWORK_SHOW = r.getString("NETWORK_SHOW");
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
			if (jsonData.has("NETWORK_ID")) {
				NETWORK_ID = jsonData.getLong("NETWORK_ID");
			}

			if (jsonData.has("NETWORK_DESC")) {
				NETWORK_DESC = jsonData.getString("NETWORK_DESC");
			}

			if (jsonData.has("NETWORK_SHOW")) {
				NETWORK_SHOW = jsonData.getString("NETWORK_SHOW");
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

		String[] var = { "NETWORK_ID" };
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
		insert = "Insert into " + TABLA + " ( NETWORK_DESC, NETWORK_SHOW ) Values ( :NETWORK_DESC, :NETWORK_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( NETWORK_ID, NETWORK_DESC, NETWORK_SHOW ) Values ( :NETWORK_ID, :NETWORK_DESC, :NETWORK_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where NETWORK_ID=:NETWORK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".NETWORK_ID=:NETWORK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".NETWORK_ID=:NETWORK_ID," + ALIAS
				+ ".NETWORK_DESC= :NETWORK_DESC ," + ALIAS + ".NETWORK_SHOW= :NETWORK_SHOW " + " where " + ALIAS
				+ ".NETWORK_ID=:NETWORK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1NetworkTypesBean
	 */
	public Hi1NetworkTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1NetworkTypesBean obj = new Hi1NetworkTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
