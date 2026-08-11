// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CatalogueRequestsBean;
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

public class CatalogueRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CATALOGUE_REQUESTS";
	public static final String ALIAS = "catalogue_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CR_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CR_ID;
	private long CATALOGUE_REQUEST_ID;
	private String CATALOGUE_REQUEST_VALUE;
	private String CATALOGUE_REQUEST_SHOW;
	private long IN_FIELD_TYPE_ID;
	private String CATALOGUE_REQUEST_DESC;
	private long SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private long DATA_CATEGORY_ID;
	private long QUERY_TYPE_ID;
	private long REQ_FIELD_TYPE_ID;
	private long REQ_RSP_DATA_TYPE_ID;
	private String CR_PREALTA;

	public CatalogueRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CatalogueRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public CatalogueRequestsDAO(String dbConnection, long CR_ID, long CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE) {
		super(dbConnection);
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public CatalogueRequestsDAO(String dbConnection, long CR_ID, long CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE, String CATALOGUE_REQUEST_SHOW, long IN_FIELD_TYPE_ID,
			String CATALOGUE_REQUEST_DESC, long SERVICE_ID, String SERVICE_BLOCK_ID, long DATA_CATEGORY_ID,
			long QUERY_TYPE_ID, long REQ_FIELD_TYPE_ID, long REQ_RSP_DATA_TYPE_ID, String CR_PREALTA) {
		super(dbConnection);
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
		this.CR_PREALTA = CR_PREALTA;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;
	}

	public void setCATALOGUE_REQUEST_ID(long CATALOGUE_REQUEST_ID) {
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
	}

	public String getCATALOGUE_REQUEST_VALUE() {
		return Utiles.esNulo(CATALOGUE_REQUEST_VALUE);
	}

	public void setCATALOGUE_REQUEST_VALUE(String CATALOGUE_REQUEST_VALUE) {
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return Utiles.esNulo(CATALOGUE_REQUEST_SHOW);
	}

	public void setCATALOGUE_REQUEST_SHOW(String CATALOGUE_REQUEST_SHOW) {
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
	}

	public long getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(long IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getCATALOGUE_REQUEST_DESC() {
		return Utiles.esNulo(CATALOGUE_REQUEST_DESC);
	}

	public void setCATALOGUE_REQUEST_DESC(String CATALOGUE_REQUEST_DESC) {
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);
	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public long getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;
	}

	public void setDATA_CATEGORY_ID(long DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public long getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;
	}

	public void setQUERY_TYPE_ID(long QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public long getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;
	}

	public void setREQ_FIELD_TYPE_ID(long REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public long getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(long REQ_RSP_DATA_TYPE_ID) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
	}

	public String getCR_PREALTA() {
		return Utiles.esNulo(CR_PREALTA);
	}

	public void setCR_PREALTA(String CR_PREALTA) {
		this.CR_PREALTA = CR_PREALTA;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CR_ID = r.getLong("CR_ID");
			CATALOGUE_REQUEST_ID = r.getLong("CATALOGUE_REQUEST_ID");
			CATALOGUE_REQUEST_VALUE = r.getString("CATALOGUE_REQUEST_VALUE");
			CATALOGUE_REQUEST_SHOW = r.getString("CATALOGUE_REQUEST_SHOW");
			IN_FIELD_TYPE_ID = r.getLong("IN_FIELD_TYPE_ID");
			CATALOGUE_REQUEST_DESC = r.getString("CATALOGUE_REQUEST_DESC");
			SERVICE_ID = r.getLong("SERVICE_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			DATA_CATEGORY_ID = r.getLong("DATA_CATEGORY_ID");
			QUERY_TYPE_ID = r.getLong("QUERY_TYPE_ID");
			REQ_FIELD_TYPE_ID = r.getLong("REQ_FIELD_TYPE_ID");
			REQ_RSP_DATA_TYPE_ID = r.getLong("REQ_RSP_DATA_TYPE_ID");
			CR_PREALTA = r.getString("CR_PREALTA");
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
			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("CATALOGUE_REQUEST_ID")) {
				CATALOGUE_REQUEST_ID = jsonData.getLong("CATALOGUE_REQUEST_ID");
			}

			if (jsonData.has("CATALOGUE_REQUEST_VALUE")) {
				CATALOGUE_REQUEST_VALUE = jsonData.getString("CATALOGUE_REQUEST_VALUE");
			}

			if (jsonData.has("CATALOGUE_REQUEST_SHOW")) {
				CATALOGUE_REQUEST_SHOW = jsonData.getString("CATALOGUE_REQUEST_SHOW");
			}

			if (jsonData.has("IN_FIELD_TYPE_ID")) {
				IN_FIELD_TYPE_ID = jsonData.getLong("IN_FIELD_TYPE_ID");
			}

			if (jsonData.has("CATALOGUE_REQUEST_DESC")) {
				CATALOGUE_REQUEST_DESC = jsonData.getString("CATALOGUE_REQUEST_DESC");
			}

			if (jsonData.has("SERVICE_ID")) {
				SERVICE_ID = jsonData.getLong("SERVICE_ID");
			}

			if (jsonData.has("SERVICE_BLOCK_ID")) {
				SERVICE_BLOCK_ID = jsonData.getString("SERVICE_BLOCK_ID");
			}

			if (jsonData.has("DATA_CATEGORY_ID")) {
				DATA_CATEGORY_ID = jsonData.getLong("DATA_CATEGORY_ID");
			}

			if (jsonData.has("QUERY_TYPE_ID")) {
				QUERY_TYPE_ID = jsonData.getLong("QUERY_TYPE_ID");
			}

			if (jsonData.has("REQ_FIELD_TYPE_ID")) {
				REQ_FIELD_TYPE_ID = jsonData.getLong("REQ_FIELD_TYPE_ID");
			}

			if (jsonData.has("REQ_RSP_DATA_TYPE_ID")) {
				REQ_RSP_DATA_TYPE_ID = jsonData.getLong("REQ_RSP_DATA_TYPE_ID");
			}

			if (jsonData.has("CR_PREALTA")) {
				CR_PREALTA = jsonData.getString("CR_PREALTA");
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

		String[] var = { "CR_ID" };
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
				+ " ( CATALOGUE_REQUEST_ID, CATALOGUE_REQUEST_VALUE, CATALOGUE_REQUEST_SHOW, IN_FIELD_TYPE_ID, CATALOGUE_REQUEST_DESC, SERVICE_ID, SERVICE_BLOCK_ID, DATA_CATEGORY_ID, QUERY_TYPE_ID, REQ_FIELD_TYPE_ID, REQ_RSP_DATA_TYPE_ID, CR_PREALTA ) Values ( :CATALOGUE_REQUEST_ID, :CATALOGUE_REQUEST_VALUE, :CATALOGUE_REQUEST_SHOW, :IN_FIELD_TYPE_ID, :CATALOGUE_REQUEST_DESC, :SERVICE_ID, :SERVICE_BLOCK_ID, :DATA_CATEGORY_ID, :QUERY_TYPE_ID, :REQ_FIELD_TYPE_ID, :REQ_RSP_DATA_TYPE_ID, :CR_PREALTA )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CR_ID, CATALOGUE_REQUEST_ID, CATALOGUE_REQUEST_VALUE, CATALOGUE_REQUEST_SHOW, IN_FIELD_TYPE_ID, CATALOGUE_REQUEST_DESC, SERVICE_ID, SERVICE_BLOCK_ID, DATA_CATEGORY_ID, QUERY_TYPE_ID, REQ_FIELD_TYPE_ID, REQ_RSP_DATA_TYPE_ID, CR_PREALTA ) Values ( :CR_ID, :CATALOGUE_REQUEST_ID, :CATALOGUE_REQUEST_VALUE, :CATALOGUE_REQUEST_SHOW, :IN_FIELD_TYPE_ID, :CATALOGUE_REQUEST_DESC, :SERVICE_ID, :SERVICE_BLOCK_ID, :DATA_CATEGORY_ID, :QUERY_TYPE_ID, :REQ_FIELD_TYPE_ID, :REQ_RSP_DATA_TYPE_ID, :CR_PREALTA )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CR_ID=:CR_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CR_ID=:CR_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CR_ID=:CR_ID," + ALIAS
				+ ".CATALOGUE_REQUEST_ID= :CATALOGUE_REQUEST_ID ," + ALIAS
				+ ".CATALOGUE_REQUEST_VALUE= :CATALOGUE_REQUEST_VALUE ," + ALIAS
				+ ".CATALOGUE_REQUEST_SHOW= :CATALOGUE_REQUEST_SHOW ," + ALIAS
				+ ".IN_FIELD_TYPE_ID= :IN_FIELD_TYPE_ID ," + ALIAS
				+ ".CATALOGUE_REQUEST_DESC= :CATALOGUE_REQUEST_DESC ," + ALIAS + ".SERVICE_ID= :SERVICE_ID ," + ALIAS
				+ ".SERVICE_BLOCK_ID= :SERVICE_BLOCK_ID ," + ALIAS + ".DATA_CATEGORY_ID= :DATA_CATEGORY_ID ," + ALIAS
				+ ".QUERY_TYPE_ID= :QUERY_TYPE_ID ," + ALIAS + ".REQ_FIELD_TYPE_ID= :REQ_FIELD_TYPE_ID ," + ALIAS
				+ ".REQ_RSP_DATA_TYPE_ID= :REQ_RSP_DATA_TYPE_ID ," + ALIAS + ".CR_PREALTA= :CR_PREALTA " + " where "
				+ ALIAS + ".CR_ID=:CR_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CatalogueRequestsBean
	 */
	public CatalogueRequestsBean toBean() throws RdhiDAOException {
		try {
			CatalogueRequestsBean obj = new CatalogueRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
