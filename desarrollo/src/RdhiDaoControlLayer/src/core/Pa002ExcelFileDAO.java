// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;

import core.Pa002ExcelFileBean;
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

public class Pa002ExcelFileDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PA002_EXCEL_FILE";
	public static final String ALIAS = "pa002_excel_file";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PA002_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PA002_ID;
	private long PA002_PREALTA_ID;
	private long PA002_RS001_ID;
	private String PA002_FILE_PATH;
	private String PA002_FILE_NAME;
	private long PA002_USER_ID;
	private long PA002_AD_NODE_ID;
	private Timestamp PA002_DATE;
	private long PA002_PA003_ID;

	public Pa002ExcelFileDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Pa002ExcelFileDAO(String dbConnection) {
		super(dbConnection);
	}

	public Pa002ExcelFileDAO(String dbConnection, long PA002_ID, long PA002_PREALTA_ID, long PA002_RS001_ID,
			String PA002_FILE_PATH, String PA002_FILE_NAME, long PA002_USER_ID, long PA002_AD_NODE_ID,
			Timestamp PA002_DATE) {
		super(dbConnection);
		this.PA002_ID = PA002_ID;
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
		this.PA002_RS001_ID = PA002_RS001_ID;
		this.PA002_FILE_PATH = PA002_FILE_PATH;
		this.PA002_FILE_NAME = PA002_FILE_NAME;
		this.PA002_USER_ID = PA002_USER_ID;
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
		this.PA002_DATE = PA002_DATE;
	}

	public Pa002ExcelFileDAO(String dbConnection, long PA002_ID, long PA002_PREALTA_ID, long PA002_RS001_ID,
			String PA002_FILE_PATH, String PA002_FILE_NAME, long PA002_USER_ID, long PA002_AD_NODE_ID,
			Timestamp PA002_DATE, long PA002_PA003_ID) {
		super(dbConnection);
		this.PA002_ID = PA002_ID;
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
		this.PA002_RS001_ID = PA002_RS001_ID;
		this.PA002_FILE_PATH = PA002_FILE_PATH;
		this.PA002_FILE_NAME = PA002_FILE_NAME;
		this.PA002_USER_ID = PA002_USER_ID;
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
		this.PA002_DATE = PA002_DATE;
		this.PA002_PA003_ID = PA002_PA003_ID;
	}

	public long getPA002_ID() {
		return PA002_ID;
	}

	public void setPA002_ID(long PA002_ID) {
		this.PA002_ID = PA002_ID;
	}

	public long getPA002_PREALTA_ID() {
		return PA002_PREALTA_ID;
	}

	public void setPA002_PREALTA_ID(long PA002_PREALTA_ID) {
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
	}

	public long getPA002_RS001_ID() {
		return PA002_RS001_ID;
	}

	public void setPA002_RS001_ID(long PA002_RS001_ID) {
		this.PA002_RS001_ID = PA002_RS001_ID;
	}

	public String getPA002_FILE_PATH() {
		return Utiles.esNulo(PA002_FILE_PATH);
	}

	public void setPA002_FILE_PATH(String PA002_FILE_PATH) {
		this.PA002_FILE_PATH = PA002_FILE_PATH;
	}

	public String getPA002_FILE_NAME() {
		return Utiles.esNulo(PA002_FILE_NAME);
	}

	public void setPA002_FILE_NAME(String PA002_FILE_NAME) {
		this.PA002_FILE_NAME = PA002_FILE_NAME;
	}

	public long getPA002_USER_ID() {
		return PA002_USER_ID;
	}

	public void setPA002_USER_ID(long PA002_USER_ID) {
		this.PA002_USER_ID = PA002_USER_ID;
	}

	public long getPA002_AD_NODE_ID() {
		return PA002_AD_NODE_ID;
	}

	public void setPA002_AD_NODE_ID(long PA002_AD_NODE_ID) {
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
	}

	public Timestamp getPA002_DATE() {
		return PA002_DATE;
	}

	public void setPA002_DATE(Timestamp PA002_DATE) {
		this.PA002_DATE = PA002_DATE;
	}

	public long getPA002_PA003_ID() {
		return PA002_PA003_ID;
	}

	public void setPA002_PA003_ID(long PA002_PA003_ID) {
		this.PA002_PA003_ID = PA002_PA003_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PA002_ID = r.getLong("PA002_ID");
			PA002_PREALTA_ID = r.getLong("PA002_PREALTA_ID");
			PA002_RS001_ID = r.getLong("PA002_RS001_ID");
			PA002_FILE_PATH = r.getString("PA002_FILE_PATH");
			PA002_FILE_NAME = r.getString("PA002_FILE_NAME");
			PA002_USER_ID = r.getLong("PA002_USER_ID");
			PA002_AD_NODE_ID = r.getLong("PA002_AD_NODE_ID");
			PA002_DATE = r.getTimestamp("PA002_DATE");
			PA002_PA003_ID = r.getLong("PA002_PA003_ID");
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
			if (jsonData.has("PA002_ID")) {
				PA002_ID = jsonData.getLong("PA002_ID");
			}

			if (jsonData.has("PA002_PREALTA_ID")) {
				PA002_PREALTA_ID = jsonData.getLong("PA002_PREALTA_ID");
			}

			if (jsonData.has("PA002_RS001_ID")) {
				PA002_RS001_ID = jsonData.getLong("PA002_RS001_ID");
			}

			if (jsonData.has("PA002_FILE_PATH")) {
				PA002_FILE_PATH = jsonData.getString("PA002_FILE_PATH");
			}

			if (jsonData.has("PA002_FILE_NAME")) {
				PA002_FILE_NAME = jsonData.getString("PA002_FILE_NAME");
			}

			if (jsonData.has("PA002_USER_ID")) {
				PA002_USER_ID = jsonData.getLong("PA002_USER_ID");
			}

			if (jsonData.has("PA002_AD_NODE_ID")) {
				PA002_AD_NODE_ID = jsonData.getLong("PA002_AD_NODE_ID");
			}

			if (jsonData.has("PA002_DATE")) {
				PA002_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("PA002_DATE"));
			}

			if (jsonData.has("PA002_PA003_ID")) {
				PA002_PA003_ID = jsonData.getLong("PA002_PA003_ID");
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

		String[] var = { "PA002_ID" };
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
				+ " ( PA002_PREALTA_ID, PA002_RS001_ID, PA002_FILE_PATH, PA002_FILE_NAME, PA002_USER_ID, PA002_AD_NODE_ID, PA002_DATE, PA002_PA003_ID ) Values ( :PA002_PREALTA_ID, :PA002_RS001_ID, :PA002_FILE_PATH, :PA002_FILE_NAME, :PA002_USER_ID, :PA002_AD_NODE_ID, :PA002_DATE, :PA002_PA003_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PA002_ID, PA002_PREALTA_ID, PA002_RS001_ID, PA002_FILE_PATH, PA002_FILE_NAME, PA002_USER_ID, PA002_AD_NODE_ID, PA002_DATE, PA002_PA003_ID ) Values ( :PA002_ID, :PA002_PREALTA_ID, :PA002_RS001_ID, :PA002_FILE_PATH, :PA002_FILE_NAME, :PA002_USER_ID, :PA002_AD_NODE_ID, :PA002_DATE, :PA002_PA003_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PA002_ID=:PA002_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".PA002_ID=:PA002_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PA002_ID=:PA002_ID," + ALIAS
				+ ".PA002_PREALTA_ID= :PA002_PREALTA_ID ," + ALIAS + ".PA002_RS001_ID= :PA002_RS001_ID ," + ALIAS
				+ ".PA002_FILE_PATH= :PA002_FILE_PATH ," + ALIAS + ".PA002_FILE_NAME= :PA002_FILE_NAME ," + ALIAS
				+ ".PA002_USER_ID= :PA002_USER_ID ," + ALIAS + ".PA002_AD_NODE_ID= :PA002_AD_NODE_ID ," + ALIAS
				+ ".PA002_DATE= :PA002_DATE ," + ALIAS + ".PA002_PA003_ID= :PA002_PA003_ID " + " where " + ALIAS
				+ ".PA002_ID=:PA002_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Pa002ExcelFileBean
	 */
	public Pa002ExcelFileBean toBean() throws RdhiDAOException {
		try {
			Pa002ExcelFileBean obj = new Pa002ExcelFileBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
