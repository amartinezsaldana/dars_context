// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;
import org.json.JSONObject;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import exceptions.RdhiDAOException;
import utilities.Utiles;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class Pa003ExcelStateDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PA003_EXCEL_STATE";
	public static final String ALIAS = "pa003_excel_state";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PA003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PA003_ID;
	private String PA003_NAME;
	private String PA003_SHOW_NAME;

	public Pa003ExcelStateDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Pa003ExcelStateDAO(String dbConnection) {
		super(dbConnection);
	}

	public Pa003ExcelStateDAO(String dbConnection, long PA003_ID) {
		super(dbConnection);
		this.PA003_ID = PA003_ID;
	}

	public Pa003ExcelStateDAO(String dbConnection, long PA003_ID, String PA003_NAME, String PA003_SHOW_NAME) {
		super(dbConnection);
		this.PA003_ID = PA003_ID;
		this.PA003_NAME = PA003_NAME;
		this.PA003_SHOW_NAME = PA003_SHOW_NAME;
	}

	public long getPA003_ID() {
		return PA003_ID;
	}

	public void setPA003_ID(long PA003_ID) {
		this.PA003_ID = PA003_ID;
	}

	public String getPA003_NAME() {
		return Utiles.esNulo(PA003_NAME);
	}

	public void setPA003_NAME(String PA003_NAME) {
		this.PA003_NAME = PA003_NAME;
	}

	public String getPA003_SHOW_NAME() {
		return Utiles.esNulo(PA003_SHOW_NAME);
	}

	public void setPA003_SHOW_NAME(String PA003_SHOW_NAME) {
		this.PA003_SHOW_NAME = PA003_SHOW_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PA003_ID = r.getLong("PA003_ID");
			PA003_NAME = r.getString("PA003_NAME");
			PA003_SHOW_NAME = r.getString("PA003_SHOW_NAME");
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
			if (jsonData.has("PA003_ID")) {
				PA003_ID = jsonData.getLong("PA003_ID");
			}

			if (jsonData.has("PA003_NAME")) {
				PA003_NAME = jsonData.getString("PA003_NAME");
			}

			if (jsonData.has("PA003_SHOW_NAME")) {
				PA003_SHOW_NAME = jsonData.getString("PA003_SHOW_NAME");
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

		String[] var = { "PA003_ID" };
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
		insert = "Insert into " + TABLA + " ( PA003_NAME, PA003_SHOW_NAME ) Values ( :PA003_NAME, :PA003_SHOW_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PA003_ID, PA003_NAME, PA003_SHOW_NAME ) Values ( :PA003_ID, :PA003_NAME, :PA003_SHOW_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PA003_ID=:PA003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".PA003_ID=:PA003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PA003_ID=:PA003_ID," + ALIAS
				+ ".PA003_NAME= :PA003_NAME ," + ALIAS + ".PA003_SHOW_NAME= :PA003_SHOW_NAME " + " where " + ALIAS
				+ ".PA003_ID=:PA003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Pa003ExcelStateBean
	 */
	public Pa003ExcelStateBean toBean() throws RdhiDAOException {
		try {
			Pa003ExcelStateBean obj = new Pa003ExcelStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
