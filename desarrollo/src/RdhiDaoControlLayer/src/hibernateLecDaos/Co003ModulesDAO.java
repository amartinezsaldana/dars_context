// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Co003ModulesBean;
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

public class Co003ModulesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CO003_MODULES";
	public static final String ALIAS = "co003_modules";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CO003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CO003_ID;
	private long CO003_CO002_ID;
	private String CO003_NAME;

	public Co003ModulesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Co003ModulesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Co003ModulesDAO(String dbConnection, long CO003_ID, long CO003_CO002_ID, String CO003_NAME) {
		super(dbConnection);
		this.CO003_ID = CO003_ID;
		this.CO003_CO002_ID = CO003_CO002_ID;
		this.CO003_NAME = CO003_NAME;
	}

	public long getCO003_ID() {
		return CO003_ID;
	}

	public void setCO003_ID(long CO003_ID) {
		this.CO003_ID = CO003_ID;
	}

	public long getCO003_CO002_ID() {
		return CO003_CO002_ID;
	}

	public void setCO003_CO002_ID(long CO003_CO002_ID) {
		this.CO003_CO002_ID = CO003_CO002_ID;
	}

	public String getCO003_NAME() {
		return Utiles.esNulo(CO003_NAME);
	}

	public void setCO003_NAME(String CO003_NAME) {
		this.CO003_NAME = CO003_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CO003_ID = r.getLong("CO003_ID");
			CO003_CO002_ID = r.getLong("CO003_CO002_ID");
			CO003_NAME = r.getString("CO003_NAME");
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
			if (jsonData.has("CO003_ID")) {
				CO003_ID = jsonData.getLong("CO003_ID");
			}

			if (jsonData.has("CO003_CO002_ID")) {
				CO003_CO002_ID = jsonData.getLong("CO003_CO002_ID");
			}

			if (jsonData.has("CO003_NAME")) {
				CO003_NAME = jsonData.getString("CO003_NAME");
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

		String[] var = { "CO003_ID" };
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
		insert = "Insert into " + TABLA + " ( CO003_CO002_ID, CO003_NAME ) Values ( :CO003_CO002_ID, :CO003_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CO003_ID, CO003_CO002_ID, CO003_NAME ) Values ( :CO003_ID, :CO003_CO002_ID, :CO003_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CO003_ID=:CO003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CO003_ID=:CO003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CO003_ID=:CO003_ID," + ALIAS
				+ ".CO003_CO002_ID= :CO003_CO002_ID ," + ALIAS + ".CO003_NAME= :CO003_NAME " + " where " + ALIAS
				+ ".CO003_ID=:CO003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Co003ModulesBean
	 */
	public Co003ModulesBean toBean() throws RdhiDAOException {
		try {
			Co003ModulesBean obj = new Co003ModulesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
