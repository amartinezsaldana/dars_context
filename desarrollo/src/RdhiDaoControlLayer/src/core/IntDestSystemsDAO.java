// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.IntDestSystemsBean;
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

public class IntDestSystemsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INT_DEST_SYSTEMS";
	public static final String ALIAS = "int_dest_systems";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INT_DEST_SYSTEM_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INT_DEST_SYSTEM_ID;
	private String INT_MC_SYSTEM_PATH;
	private String INT_DEST_SYSTEM_DESC;

	public IntDestSystemsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public IntDestSystemsDAO(String dbConnection) {
		super(dbConnection);
	}

	public IntDestSystemsDAO(String dbConnection, long INT_DEST_SYSTEM_ID) {
		super(dbConnection);
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public IntDestSystemsDAO(String dbConnection, long INT_DEST_SYSTEM_ID, String INT_MC_SYSTEM_PATH,
			String INT_DEST_SYSTEM_DESC) {
		super(dbConnection);
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public long getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;
	}

	public void setINT_DEST_SYSTEM_ID(long INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public String getINT_MC_SYSTEM_PATH() {
		return Utiles.esNulo(INT_MC_SYSTEM_PATH);
	}

	public void setINT_MC_SYSTEM_PATH(String INT_MC_SYSTEM_PATH) {
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
	}

	public String getINT_DEST_SYSTEM_DESC() {
		return Utiles.esNulo(INT_DEST_SYSTEM_DESC);
	}

	public void setINT_DEST_SYSTEM_DESC(String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INT_DEST_SYSTEM_ID = r.getLong("INT_DEST_SYSTEM_ID");
			INT_MC_SYSTEM_PATH = r.getString("INT_MC_SYSTEM_PATH");
			INT_DEST_SYSTEM_DESC = r.getString("INT_DEST_SYSTEM_DESC");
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
			if (jsonData.has("INT_DEST_SYSTEM_ID")) {
				INT_DEST_SYSTEM_ID = jsonData.getLong("INT_DEST_SYSTEM_ID");
			}

			if (jsonData.has("INT_MC_SYSTEM_PATH")) {
				INT_MC_SYSTEM_PATH = jsonData.getString("INT_MC_SYSTEM_PATH");
			}

			if (jsonData.has("INT_DEST_SYSTEM_DESC")) {
				INT_DEST_SYSTEM_DESC = jsonData.getString("INT_DEST_SYSTEM_DESC");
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

		String[] var = { "INT_DEST_SYSTEM_ID" };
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
				+ " ( INT_MC_SYSTEM_PATH, INT_DEST_SYSTEM_DESC ) Values ( :INT_MC_SYSTEM_PATH, :INT_DEST_SYSTEM_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INT_DEST_SYSTEM_ID, INT_MC_SYSTEM_PATH, INT_DEST_SYSTEM_DESC ) Values ( :INT_DEST_SYSTEM_ID, :INT_MC_SYSTEM_PATH, :INT_DEST_SYSTEM_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INT_DEST_SYSTEM_ID=:INT_DEST_SYSTEM_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INT_DEST_SYSTEM_ID=:INT_DEST_SYSTEM_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INT_DEST_SYSTEM_ID=:INT_DEST_SYSTEM_ID," + ALIAS
				+ ".INT_MC_SYSTEM_PATH= :INT_MC_SYSTEM_PATH ," + ALIAS + ".INT_DEST_SYSTEM_DESC= :INT_DEST_SYSTEM_DESC "
				+ " where " + ALIAS + ".INT_DEST_SYSTEM_ID=:INT_DEST_SYSTEM_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return IntDestSystemsBean
	 */
	public IntDestSystemsBean toBean() throws RdhiDAOException {
		try {
			IntDestSystemsBean obj = new IntDestSystemsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
