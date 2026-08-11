// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Fc002FileModesBean;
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

public class Fc002FileModesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FC002_FILE_MODES";
	public static final String ALIAS = "fc002_file_modes";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FC002_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long FC002_ID;
	private String FC002_F_MODES_DESC;
	private long FC002_INFO_PATH_ID;
	private String FC002_FILE_TYPE;
	private long FC002_INFO_PATH_BACKUP;

	public Fc002FileModesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Fc002FileModesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Fc002FileModesDAO(String dbConnection, long FC002_ID) {
		super(dbConnection);
		this.FC002_ID = FC002_ID;
	}

	public Fc002FileModesDAO(String dbConnection, long FC002_ID, String FC002_F_MODES_DESC, long FC002_INFO_PATH_ID,
			String FC002_FILE_TYPE, long FC002_INFO_PATH_BACKUP) {
		super(dbConnection);
		this.FC002_ID = FC002_ID;
		this.FC002_F_MODES_DESC = FC002_F_MODES_DESC;
		this.FC002_INFO_PATH_ID = FC002_INFO_PATH_ID;
		this.FC002_FILE_TYPE = FC002_FILE_TYPE;
		this.FC002_INFO_PATH_BACKUP = FC002_INFO_PATH_BACKUP;
	}

	public long getFC002_ID() {
		return FC002_ID;
	}

	public void setFC002_ID(long FC002_ID) {
		this.FC002_ID = FC002_ID;
	}

	public String getFC002_F_MODES_DESC() {
		return Utiles.esNulo(FC002_F_MODES_DESC);
	}

	public void setFC002_F_MODES_DESC(String FC002_F_MODES_DESC) {
		this.FC002_F_MODES_DESC = FC002_F_MODES_DESC;
	}

	public long getFC002_INFO_PATH_ID() {
		return FC002_INFO_PATH_ID;
	}

	public void setFC002_INFO_PATH_ID(long FC002_INFO_PATH_ID) {
		this.FC002_INFO_PATH_ID = FC002_INFO_PATH_ID;
	}

	public String getFC002_FILE_TYPE() {
		return Utiles.esNulo(FC002_FILE_TYPE);
	}

	public void setFC002_FILE_TYPE(String FC002_FILE_TYPE) {
		this.FC002_FILE_TYPE = FC002_FILE_TYPE;
	}

	public long getFC002_INFO_PATH_BACKUP() {
		return FC002_INFO_PATH_BACKUP;
	}

	public void setFC002_INFO_PATH_BACKUP(long FC002_INFO_PATH_BACKUP) {
		this.FC002_INFO_PATH_BACKUP = FC002_INFO_PATH_BACKUP;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FC002_ID = r.getLong("FC002_ID");
			FC002_F_MODES_DESC = r.getString("FC002_F_MODES_DESC");
			FC002_INFO_PATH_ID = r.getLong("FC002_INFO_PATH_ID");
			FC002_FILE_TYPE = r.getString("FC002_FILE_TYPE");
			FC002_INFO_PATH_BACKUP = r.getLong("FC002_INFO_PATH_BACKUP");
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
			if (jsonData.has("FC002_ID")) {
				FC002_ID = jsonData.getLong("FC002_ID");
			}

			if (jsonData.has("FC002_F_MODES_DESC")) {
				FC002_F_MODES_DESC = jsonData.getString("FC002_F_MODES_DESC");
			}

			if (jsonData.has("FC002_INFO_PATH_ID")) {
				FC002_INFO_PATH_ID = jsonData.getLong("FC002_INFO_PATH_ID");
			}

			if (jsonData.has("FC002_FILE_TYPE")) {
				FC002_FILE_TYPE = jsonData.getString("FC002_FILE_TYPE");
			}

			if (jsonData.has("FC002_INFO_PATH_BACKUP")) {
				FC002_INFO_PATH_BACKUP = jsonData.getLong("FC002_INFO_PATH_BACKUP");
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

		String[] var = { "FC002_ID" };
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
				+ " ( FC002_F_MODES_DESC, FC002_INFO_PATH_ID, FC002_FILE_TYPE, FC002_INFO_PATH_BACKUP ) Values ( :FC002_F_MODES_DESC, :FC002_INFO_PATH_ID, :FC002_FILE_TYPE, :FC002_INFO_PATH_BACKUP )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( FC002_ID, FC002_F_MODES_DESC, FC002_INFO_PATH_ID, FC002_FILE_TYPE, FC002_INFO_PATH_BACKUP ) Values ( :FC002_ID, :FC002_F_MODES_DESC, :FC002_INFO_PATH_ID, :FC002_FILE_TYPE, :FC002_INFO_PATH_BACKUP )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where FC002_ID=:FC002_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".FC002_ID=:FC002_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".FC002_ID=:FC002_ID," + ALIAS
				+ ".FC002_F_MODES_DESC= :FC002_F_MODES_DESC ," + ALIAS + ".FC002_INFO_PATH_ID= :FC002_INFO_PATH_ID ,"
				+ ALIAS + ".FC002_FILE_TYPE= :FC002_FILE_TYPE ," + ALIAS
				+ ".FC002_INFO_PATH_BACKUP= :FC002_INFO_PATH_BACKUP " + " where " + ALIAS + ".FC002_ID=:FC002_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Fc002FileModesBean
	 */
	public Fc002FileModesBean toBean() throws RdhiDAOException {
		try {
			Fc002FileModesBean obj = new Fc002FileModesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
