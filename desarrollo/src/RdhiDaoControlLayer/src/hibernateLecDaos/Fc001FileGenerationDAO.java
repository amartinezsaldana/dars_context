// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Fc001FileGenerationBean;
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

public class Fc001FileGenerationDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FC001_FILE_GENERATION";
	public static final String ALIAS = "fc001_file_generation";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FC001_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long FC001_ID;
	private long FC001_MODULE_ID;
	private long FC001_CSP_ID;
	private long FC001_LEA_ID;
	private long FC001_CATALOG_ID;

	public Fc001FileGenerationDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Fc001FileGenerationDAO(String dbConnection) {
		super(dbConnection);
	}

	public Fc001FileGenerationDAO(String dbConnection, long FC001_ID) {
		super(dbConnection);
		this.FC001_ID = FC001_ID;
	}

	public Fc001FileGenerationDAO(String dbConnection, long FC001_ID, long FC001_MODULE_ID, long FC001_CSP_ID,
			long FC001_LEA_ID, long FC001_CATALOG_ID) {
		super(dbConnection);
		this.FC001_ID = FC001_ID;
		this.FC001_MODULE_ID = FC001_MODULE_ID;
		this.FC001_CSP_ID = FC001_CSP_ID;
		this.FC001_LEA_ID = FC001_LEA_ID;
		this.FC001_CATALOG_ID = FC001_CATALOG_ID;
	}

	public long getFC001_ID() {
		return FC001_ID;
	}

	public void setFC001_ID(long FC001_ID) {
		this.FC001_ID = FC001_ID;
	}

	public long getFC001_MODULE_ID() {
		return FC001_MODULE_ID;
	}

	public void setFC001_MODULE_ID(long FC001_MODULE_ID) {
		this.FC001_MODULE_ID = FC001_MODULE_ID;
	}

	public long getFC001_CSP_ID() {
		return FC001_CSP_ID;
	}

	public void setFC001_CSP_ID(long FC001_CSP_ID) {
		this.FC001_CSP_ID = FC001_CSP_ID;
	}

	public long getFC001_LEA_ID() {
		return FC001_LEA_ID;
	}

	public void setFC001_LEA_ID(long FC001_LEA_ID) {
		this.FC001_LEA_ID = FC001_LEA_ID;
	}

	public long getFC001_CATALOG_ID() {
		return FC001_CATALOG_ID;
	}

	public void setFC001_CATALOG_ID(long FC001_CATALOG_ID) {
		this.FC001_CATALOG_ID = FC001_CATALOG_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FC001_ID = r.getLong("FC001_ID");
			FC001_MODULE_ID = r.getLong("FC001_MODULE_ID");
			FC001_CSP_ID = r.getLong("FC001_CSP_ID");
			FC001_LEA_ID = r.getLong("FC001_LEA_ID");
			FC001_CATALOG_ID = r.getLong("FC001_CATALOG_ID");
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
			if (jsonData.has("FC001_ID")) {
				FC001_ID = jsonData.getLong("FC001_ID");
			}

			if (jsonData.has("FC001_MODULE_ID")) {
				FC001_MODULE_ID = jsonData.getLong("FC001_MODULE_ID");
			}

			if (jsonData.has("FC001_CSP_ID")) {
				FC001_CSP_ID = jsonData.getLong("FC001_CSP_ID");
			}

			if (jsonData.has("FC001_LEA_ID")) {
				FC001_LEA_ID = jsonData.getLong("FC001_LEA_ID");
			}

			if (jsonData.has("FC001_CATALOG_ID")) {
				FC001_CATALOG_ID = jsonData.getLong("FC001_CATALOG_ID");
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

		String[] var = { "FC001_ID" };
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
				+ " ( FC001_MODULE_ID, FC001_CSP_ID, FC001_LEA_ID, FC001_CATALOG_ID ) Values ( :FC001_MODULE_ID, :FC001_CSP_ID, :FC001_LEA_ID, :FC001_CATALOG_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( FC001_ID, FC001_MODULE_ID, FC001_CSP_ID, FC001_LEA_ID, FC001_CATALOG_ID ) Values ( :FC001_ID, :FC001_MODULE_ID, :FC001_CSP_ID, :FC001_LEA_ID, :FC001_CATALOG_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where FC001_ID=:FC001_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".FC001_ID=:FC001_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".FC001_ID=:FC001_ID," + ALIAS
				+ ".FC001_MODULE_ID= :FC001_MODULE_ID ," + ALIAS + ".FC001_CSP_ID= :FC001_CSP_ID ," + ALIAS
				+ ".FC001_LEA_ID= :FC001_LEA_ID ," + ALIAS + ".FC001_CATALOG_ID= :FC001_CATALOG_ID " + " where " + ALIAS
				+ ".FC001_ID=:FC001_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Fc001FileGenerationBean
	 */
	public Fc001FileGenerationBean toBean() throws RdhiDAOException {
		try {
			Fc001FileGenerationBean obj = new Fc001FileGenerationBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
