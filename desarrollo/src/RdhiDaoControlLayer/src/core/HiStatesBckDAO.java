// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.HiStatesBckBean;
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

public class HiStatesBckDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI_STATES_BCK";
	public static final String ALIAS = "hi_states_bck";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI_STATES_BCK_TMP_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI_STATES_BCK_TMP_ID;
	private long PK_ID;
	private long HI_STATE_ID;
	private long MODULE_ID;

	public HiStatesBckDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public HiStatesBckDAO(String dbConnection) {
		super(dbConnection);
	}

	public HiStatesBckDAO(String dbConnection, long HI_STATES_BCK_TMP_ID, long PK_ID, long HI_STATE_ID,
			long MODULE_ID) {
		super(dbConnection);
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
		this.PK_ID = PK_ID;
		this.HI_STATE_ID = HI_STATE_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public long getHI_STATES_BCK_TMP_ID() {
		return HI_STATES_BCK_TMP_ID;
	}

	public void setHI_STATES_BCK_TMP_ID(long HI_STATES_BCK_TMP_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
	}

	public long getPK_ID() {
		return PK_ID;
	}

	public void setPK_ID(long PK_ID) {
		this.PK_ID = PK_ID;
	}

	public long getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(long HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI_STATES_BCK_TMP_ID = r.getLong("HI_STATES_BCK_TMP_ID");
			PK_ID = r.getLong("PK_ID");
			HI_STATE_ID = r.getLong("HI_STATE_ID");
			MODULE_ID = r.getLong("MODULE_ID");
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
			if (jsonData.has("HI_STATES_BCK_TMP_ID")) {
				HI_STATES_BCK_TMP_ID = jsonData.getLong("HI_STATES_BCK_TMP_ID");
			}

			if (jsonData.has("PK_ID")) {
				PK_ID = jsonData.getLong("PK_ID");
			}

			if (jsonData.has("HI_STATE_ID")) {
				HI_STATE_ID = jsonData.getLong("HI_STATE_ID");
			}

			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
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

		String[] var = { "HI_STATES_BCK_TMP_ID" };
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
				+ " ( PK_ID, HI_STATE_ID, MODULE_ID ) Values ( :PK_ID, :HI_STATE_ID, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI_STATES_BCK_TMP_ID, PK_ID, HI_STATE_ID, MODULE_ID ) Values ( :HI_STATES_BCK_TMP_ID, :PK_ID, :HI_STATE_ID, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI_STATES_BCK_TMP_ID=:HI_STATES_BCK_TMP_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI_STATES_BCK_TMP_ID=:HI_STATES_BCK_TMP_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".HI_STATES_BCK_TMP_ID=:HI_STATES_BCK_TMP_ID,"
				+ ALIAS + ".PK_ID= :PK_ID ," + ALIAS + ".HI_STATE_ID= :HI_STATE_ID ," + ALIAS
				+ ".MODULE_ID= :MODULE_ID " + " where " + ALIAS + ".HI_STATES_BCK_TMP_ID=:HI_STATES_BCK_TMP_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return HiStatesBckBean
	 */
	public HiStatesBckBean toBean() throws RdhiDAOException {
		try {
			HiStatesBckBean obj = new HiStatesBckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
