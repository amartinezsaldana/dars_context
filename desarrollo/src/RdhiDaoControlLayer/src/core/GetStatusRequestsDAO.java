// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.GetStatusRequestsBean;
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

public class GetStatusRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "GET_STATUS_REQUESTS";
	public static final String ALIAS = "get_status_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "GET_STATUS_REQUEST_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long GET_STATUS_REQUEST_ID;
	private String RD_HEADER_ID;
	private long DATA_HEADER_ID;
	private long SENT_REQUEST_ID;
	private long REQUEST_STATUS_ID;

	public GetStatusRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public GetStatusRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public GetStatusRequestsDAO(String dbConnection, long GET_STATUS_REQUEST_ID, String RD_HEADER_ID,
			long DATA_HEADER_ID, long SENT_REQUEST_ID) {
		super(dbConnection);
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public GetStatusRequestsDAO(String dbConnection, long GET_STATUS_REQUEST_ID, String RD_HEADER_ID,
			long DATA_HEADER_ID, long SENT_REQUEST_ID, long REQUEST_STATUS_ID) {
		super(dbConnection);
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public long getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;
	}

	public void setGET_STATUS_REQUEST_ID(long GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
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

	public long getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(long REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			GET_STATUS_REQUEST_ID = r.getLong("GET_STATUS_REQUEST_ID");
			RD_HEADER_ID = r.getString("RD_HEADER_ID");
			DATA_HEADER_ID = r.getLong("DATA_HEADER_ID");
			SENT_REQUEST_ID = r.getLong("SENT_REQUEST_ID");
			REQUEST_STATUS_ID = r.getLong("REQUEST_STATUS_ID");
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
			if (jsonData.has("GET_STATUS_REQUEST_ID")) {
				GET_STATUS_REQUEST_ID = jsonData.getLong("GET_STATUS_REQUEST_ID");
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

			if (jsonData.has("REQUEST_STATUS_ID")) {
				REQUEST_STATUS_ID = jsonData.getLong("REQUEST_STATUS_ID");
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

		String[] var = { "GET_STATUS_REQUEST_ID" };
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
				+ " ( RD_HEADER_ID, DATA_HEADER_ID, SENT_REQUEST_ID, REQUEST_STATUS_ID ) Values ( :RD_HEADER_ID, :DATA_HEADER_ID, :SENT_REQUEST_ID, :REQUEST_STATUS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( GET_STATUS_REQUEST_ID, RD_HEADER_ID, DATA_HEADER_ID, SENT_REQUEST_ID, REQUEST_STATUS_ID ) Values ( :GET_STATUS_REQUEST_ID, :RD_HEADER_ID, :DATA_HEADER_ID, :SENT_REQUEST_ID, :REQUEST_STATUS_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where GET_STATUS_REQUEST_ID=:GET_STATUS_REQUEST_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".GET_STATUS_REQUEST_ID=:GET_STATUS_REQUEST_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".GET_STATUS_REQUEST_ID=:GET_STATUS_REQUEST_ID,"
				+ ALIAS + ".RD_HEADER_ID= :RD_HEADER_ID ," + ALIAS + ".DATA_HEADER_ID= :DATA_HEADER_ID ," + ALIAS
				+ ".SENT_REQUEST_ID= :SENT_REQUEST_ID ," + ALIAS + ".REQUEST_STATUS_ID= :REQUEST_STATUS_ID " + " where "
				+ ALIAS + ".GET_STATUS_REQUEST_ID=:GET_STATUS_REQUEST_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return GetStatusRequestsBean
	 */
	public GetStatusRequestsBean toBean() throws RdhiDAOException {
		try {
			GetStatusRequestsBean obj = new GetStatusRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
