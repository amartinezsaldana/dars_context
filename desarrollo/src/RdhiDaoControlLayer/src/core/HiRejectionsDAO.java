// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.HiRejectionsBean;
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

public class HiRejectionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI_REJECTIONS";
	public static final String ALIAS = "hi_rejections";

	public static final String PRIMARY_KEY_COLUMN_NAME = "REJECTION_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long REJECTION_ID;
	private String REJECTION_CAUSE;
	private long HI_REQUEST_ID;
	private String HI_USER_NAME;
	private String CREATION_DATE;
	private long MODULE_ID;

	public HiRejectionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public HiRejectionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public HiRejectionsDAO(String dbConnection, long REJECTION_ID, String REJECTION_CAUSE, long HI_REQUEST_ID) {
		super(dbConnection);
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public HiRejectionsDAO(String dbConnection, long REJECTION_ID, String REJECTION_CAUSE, long HI_REQUEST_ID,
			String HI_USER_NAME, String CREATION_DATE, long MODULE_ID) {
		super(dbConnection);
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.HI_USER_NAME = HI_USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODULE_ID = MODULE_ID;
	}

	public long getREJECTION_ID() {
		return REJECTION_ID;
	}

	public void setREJECTION_ID(long REJECTION_ID) {
		this.REJECTION_ID = REJECTION_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);
	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public String getHI_USER_NAME() {
		return Utiles.esNulo(HI_USER_NAME);
	}

	public void setHI_USER_NAME(String HI_USER_NAME) {
		this.HI_USER_NAME = HI_USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REJECTION_ID = r.getLong("REJECTION_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			HI_REQUEST_ID = r.getLong("HI_REQUEST_ID");
			HI_USER_NAME = r.getString("HI_USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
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
			if (jsonData.has("REJECTION_ID")) {
				REJECTION_ID = jsonData.getLong("REJECTION_ID");
			}

			if (jsonData.has("REJECTION_CAUSE")) {
				REJECTION_CAUSE = jsonData.getString("REJECTION_CAUSE");
			}

			if (jsonData.has("HI_REQUEST_ID")) {
				HI_REQUEST_ID = jsonData.getLong("HI_REQUEST_ID");
			}

			if (jsonData.has("HI_USER_NAME")) {
				HI_USER_NAME = jsonData.getString("HI_USER_NAME");
			}

			if (jsonData.has("CREATION_DATE")) {
				CREATION_DATE = jsonData.getString("CREATION_DATE");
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

		String[] var = { "REJECTION_ID" };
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
				+ " ( REJECTION_CAUSE, HI_REQUEST_ID, HI_USER_NAME, CREATION_DATE, MODULE_ID ) Values ( :REJECTION_CAUSE, :HI_REQUEST_ID, :HI_USER_NAME, :CREATION_DATE, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( REJECTION_ID, REJECTION_CAUSE, HI_REQUEST_ID, HI_USER_NAME, CREATION_DATE, MODULE_ID ) Values ( :REJECTION_ID, :REJECTION_CAUSE, :HI_REQUEST_ID, :HI_USER_NAME, :CREATION_DATE, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where REJECTION_ID=:REJECTION_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REJECTION_ID=:REJECTION_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".REJECTION_ID=:REJECTION_ID," + ALIAS
				+ ".REJECTION_CAUSE= :REJECTION_CAUSE ," + ALIAS + ".HI_REQUEST_ID= :HI_REQUEST_ID ," + ALIAS
				+ ".HI_USER_NAME= :HI_USER_NAME ," + ALIAS + ".CREATION_DATE= :CREATION_DATE ," + ALIAS
				+ ".MODULE_ID= :MODULE_ID " + " where " + ALIAS + ".REJECTION_ID=:REJECTION_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return HiRejectionsBean
	 */
	public HiRejectionsBean toBean() throws RdhiDAOException {
		try {
			HiRejectionsBean obj = new HiRejectionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
