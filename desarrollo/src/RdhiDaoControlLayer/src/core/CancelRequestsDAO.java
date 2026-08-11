// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CancelRequestsBean;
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

public class CancelRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CANCEL_REQUESTS";
	public static final String ALIAS = "cancel_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CANCEL_REQUEST_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CANCEL_REQUEST_ID;
	private String RD_HEADER_ID;
	private long DATA_HEADER_ID;
	private long SENT_REQUEST_ID;

	public CancelRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CancelRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public CancelRequestsDAO(String dbConnection, long CANCEL_REQUEST_ID, long DATA_HEADER_ID, long SENT_REQUEST_ID) {
		super(dbConnection);
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public CancelRequestsDAO(String dbConnection, long CANCEL_REQUEST_ID, String RD_HEADER_ID, long DATA_HEADER_ID,
			long SENT_REQUEST_ID) {
		super(dbConnection);
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getCANCEL_REQUEST_ID() {
		return CANCEL_REQUEST_ID;
	}

	public void setCANCEL_REQUEST_ID(long CANCEL_REQUEST_ID) {
		this.CANCEL_REQUEST_ID = CANCEL_REQUEST_ID;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);
	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CANCEL_REQUEST_ID = r.getLong("CANCEL_REQUEST_ID");
			RD_HEADER_ID = r.getString("RD_HEADER_ID");
			DATA_HEADER_ID = r.getLong("DATA_HEADER_ID");
			SENT_REQUEST_ID = r.getLong("SENT_REQUEST_ID");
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
			if (jsonData.has("CANCEL_REQUEST_ID")) {
				CANCEL_REQUEST_ID = jsonData.getLong("CANCEL_REQUEST_ID");
			}

			if (jsonData.has("RD_HEADER_ID")) {
				RD_HEADER_ID = jsonData.getString("RD_HEADER_ID");
			}

			if (jsonData.has("DATA_HEADER_ID")) {
				DATA_HEADER_ID = jsonData.getLong("DATA_HEADER_ID");
			}

			if (jsonData.has("SENT_REQUEST_ID")) {
				SENT_REQUEST_ID = jsonData.getLong("SENT_REQUEST_ID");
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

		String[] var = { "CANCEL_REQUEST_ID" };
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
				+ " ( RD_HEADER_ID, DATA_HEADER_ID, SENT_REQUEST_ID ) Values ( :RD_HEADER_ID, :DATA_HEADER_ID, :SENT_REQUEST_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CANCEL_REQUEST_ID, RD_HEADER_ID, DATA_HEADER_ID, SENT_REQUEST_ID ) Values ( :CANCEL_REQUEST_ID, :RD_HEADER_ID, :DATA_HEADER_ID, :SENT_REQUEST_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CANCEL_REQUEST_ID=:CANCEL_REQUEST_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CANCEL_REQUEST_ID=:CANCEL_REQUEST_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CANCEL_REQUEST_ID=:CANCEL_REQUEST_ID," + ALIAS
				+ ".RD_HEADER_ID= :RD_HEADER_ID ," + ALIAS + ".DATA_HEADER_ID= :DATA_HEADER_ID ," + ALIAS
				+ ".SENT_REQUEST_ID= :SENT_REQUEST_ID " + " where " + ALIAS + ".CANCEL_REQUEST_ID=:CANCEL_REQUEST_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CancelRequestsBean
	 */
	public CancelRequestsBean toBean() throws RdhiDAOException {
		try {
			CancelRequestsBean obj = new CancelRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
