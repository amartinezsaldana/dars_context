// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.ReceptionMcSourcesBean;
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

public class ReceptionMcSourcesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "RECEPTION_MC_SOURCES";
	public static final String ALIAS = "reception_mc_sources";

	public static final String PRIMARY_KEY_COLUMN_NAME = "RECEPTION_MC_SOURCE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long RECEPTION_MC_SOURCE_ID;
	private long INT_DEST_SYSTEM_ID;
	private long INT_DEST_SYSTEM_PATH_CD;
	private long INT_DEST_SYSTEM_PATH_ILC;

	public ReceptionMcSourcesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public ReceptionMcSourcesDAO(String dbConnection) {
		super(dbConnection);
	}

	public ReceptionMcSourcesDAO(String dbConnection, long RECEPTION_MC_SOURCE_ID) {
		super(dbConnection);
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public ReceptionMcSourcesDAO(String dbConnection, long RECEPTION_MC_SOURCE_ID, long INT_DEST_SYSTEM_ID,
			long INT_DEST_SYSTEM_PATH_CD, long INT_DEST_SYSTEM_PATH_ILC) {
		super(dbConnection);
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public long getRECEPTION_MC_SOURCE_ID() {
		return RECEPTION_MC_SOURCE_ID;
	}

	public void setRECEPTION_MC_SOURCE_ID(long RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public long getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;
	}

	public void setINT_DEST_SYSTEM_ID(long INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public long getINT_DEST_SYSTEM_PATH_CD() {
		return INT_DEST_SYSTEM_PATH_CD;
	}

	public void setINT_DEST_SYSTEM_PATH_CD(long INT_DEST_SYSTEM_PATH_CD) {
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
	}

	public long getINT_DEST_SYSTEM_PATH_ILC() {
		return INT_DEST_SYSTEM_PATH_ILC;
	}

	public void setINT_DEST_SYSTEM_PATH_ILC(long INT_DEST_SYSTEM_PATH_ILC) {
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RECEPTION_MC_SOURCE_ID = r.getLong("RECEPTION_MC_SOURCE_ID");
			INT_DEST_SYSTEM_ID = r.getLong("INT_DEST_SYSTEM_ID");
			INT_DEST_SYSTEM_PATH_CD = r.getLong("INT_DEST_SYSTEM_PATH_CD");
			INT_DEST_SYSTEM_PATH_ILC = r.getLong("INT_DEST_SYSTEM_PATH_ILC");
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
			if (jsonData.has("RECEPTION_MC_SOURCE_ID")) {
				RECEPTION_MC_SOURCE_ID = jsonData.getLong("RECEPTION_MC_SOURCE_ID");
			}

			if (jsonData.has("INT_DEST_SYSTEM_ID")) {
				INT_DEST_SYSTEM_ID = jsonData.getLong("INT_DEST_SYSTEM_ID");
			}

			if (jsonData.has("INT_DEST_SYSTEM_PATH_CD")) {
				INT_DEST_SYSTEM_PATH_CD = jsonData.getLong("INT_DEST_SYSTEM_PATH_CD");
			}

			if (jsonData.has("INT_DEST_SYSTEM_PATH_ILC")) {
				INT_DEST_SYSTEM_PATH_ILC = jsonData.getLong("INT_DEST_SYSTEM_PATH_ILC");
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

		String[] var = { "RECEPTION_MC_SOURCE_ID" };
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
				+ " ( INT_DEST_SYSTEM_ID, INT_DEST_SYSTEM_PATH_CD, INT_DEST_SYSTEM_PATH_ILC ) Values ( :INT_DEST_SYSTEM_ID, :INT_DEST_SYSTEM_PATH_CD, :INT_DEST_SYSTEM_PATH_ILC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( RECEPTION_MC_SOURCE_ID, INT_DEST_SYSTEM_ID, INT_DEST_SYSTEM_PATH_CD, INT_DEST_SYSTEM_PATH_ILC ) Values ( :RECEPTION_MC_SOURCE_ID, :INT_DEST_SYSTEM_ID, :INT_DEST_SYSTEM_PATH_CD, :INT_DEST_SYSTEM_PATH_ILC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where RECEPTION_MC_SOURCE_ID=:RECEPTION_MC_SOURCE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RECEPTION_MC_SOURCE_ID=:RECEPTION_MC_SOURCE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".RECEPTION_MC_SOURCE_ID=:RECEPTION_MC_SOURCE_ID,"
				+ ALIAS + ".INT_DEST_SYSTEM_ID= :INT_DEST_SYSTEM_ID ," + ALIAS
				+ ".INT_DEST_SYSTEM_PATH_CD= :INT_DEST_SYSTEM_PATH_CD ," + ALIAS
				+ ".INT_DEST_SYSTEM_PATH_ILC= :INT_DEST_SYSTEM_PATH_ILC " + " where " + ALIAS
				+ ".RECEPTION_MC_SOURCE_ID=:RECEPTION_MC_SOURCE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return ReceptionMcSourcesBean
	 */
	public ReceptionMcSourcesBean toBean() throws RdhiDAOException {
		try {
			ReceptionMcSourcesBean obj = new ReceptionMcSourcesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
