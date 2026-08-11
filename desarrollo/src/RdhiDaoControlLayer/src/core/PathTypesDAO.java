// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PathTypesBean;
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

public class PathTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PATH_TYPES";
	public static final String ALIAS = "path_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PATH_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PATH_TYPE_ID;
	private String DESCRIPTION;

	public PathTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PathTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public PathTypesDAO(String dbConnection, long PATH_TYPE_ID) {
		super(dbConnection);
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public PathTypesDAO(String dbConnection, long PATH_TYPE_ID, String DESCRIPTION) {
		super(dbConnection);
		this.PATH_TYPE_ID = PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public long getPATH_TYPE_ID() {
		return PATH_TYPE_ID;
	}

	public void setPATH_TYPE_ID(long PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);
	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PATH_TYPE_ID = r.getLong("PATH_TYPE_ID");
			DESCRIPTION = r.getString("DESCRIPTION");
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
			if (jsonData.has("PATH_TYPE_ID")) {
				PATH_TYPE_ID = jsonData.getLong("PATH_TYPE_ID");
			}

			if (jsonData.has("DESCRIPTION")) {
				DESCRIPTION = jsonData.getString("DESCRIPTION");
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

		String[] var = { "PATH_TYPE_ID" };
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
		insert = "Insert into " + TABLA + " ( DESCRIPTION ) Values ( :DESCRIPTION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( PATH_TYPE_ID, DESCRIPTION ) Values ( :PATH_TYPE_ID, :DESCRIPTION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PATH_TYPE_ID=:PATH_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PATH_TYPE_ID=:PATH_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PATH_TYPE_ID=:PATH_TYPE_ID," + ALIAS
				+ ".DESCRIPTION= :DESCRIPTION " + " where " + ALIAS + ".PATH_TYPE_ID=:PATH_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PathTypesBean
	 */
	public PathTypesBean toBean() throws RdhiDAOException {
		try {
			PathTypesBean obj = new PathTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
