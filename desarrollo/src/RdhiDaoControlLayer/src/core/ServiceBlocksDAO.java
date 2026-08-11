// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.ServiceBlocksBean;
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

public class ServiceBlocksDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "SERVICE_BLOCKS";
	public static final String ALIAS = "service_blocks";

	public static final String PRIMARY_KEY_COLUMN_NAME = "SB_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long SB_ID;
	private String SERVICE_BLOCK_ID;
	private String SERVICE_BLOCK_VALUE;
	private String SERVICE_BLOCK_SHOW;
	private String SERVICE_BLOCK_DESC;
	private long SERVICE_ID;

	public ServiceBlocksDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public ServiceBlocksDAO(String dbConnection) {
		super(dbConnection);
	}

	public ServiceBlocksDAO(String dbConnection, long SB_ID, String SERVICE_BLOCK_ID, String SERVICE_BLOCK_VALUE,
			String SERVICE_BLOCK_SHOW) {
		super(dbConnection);
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public ServiceBlocksDAO(String dbConnection, long SB_ID, String SERVICE_BLOCK_ID, String SERVICE_BLOCK_VALUE,
			String SERVICE_BLOCK_SHOW, String SERVICE_BLOCK_DESC, long SERVICE_ID) {
		super(dbConnection);
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
		this.SERVICE_ID = SERVICE_ID;
	}

	public long getSB_ID() {
		return SB_ID;
	}

	public void setSB_ID(long SB_ID) {
		this.SB_ID = SB_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);
	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public String getSERVICE_BLOCK_VALUE() {
		return Utiles.esNulo(SERVICE_BLOCK_VALUE);
	}

	public void setSERVICE_BLOCK_VALUE(String SERVICE_BLOCK_VALUE) {
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
	}

	public String getSERVICE_BLOCK_SHOW() {
		return Utiles.esNulo(SERVICE_BLOCK_SHOW);
	}

	public void setSERVICE_BLOCK_SHOW(String SERVICE_BLOCK_SHOW) {
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public String getSERVICE_BLOCK_DESC() {
		return Utiles.esNulo(SERVICE_BLOCK_DESC);
	}

	public void setSERVICE_BLOCK_DESC(String SERVICE_BLOCK_DESC) {
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SB_ID = r.getLong("SB_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			SERVICE_BLOCK_VALUE = r.getString("SERVICE_BLOCK_VALUE");
			SERVICE_BLOCK_SHOW = r.getString("SERVICE_BLOCK_SHOW");
			SERVICE_BLOCK_DESC = r.getString("SERVICE_BLOCK_DESC");
			SERVICE_ID = r.getLong("SERVICE_ID");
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
			if (jsonData.has("SB_ID")) {
				SB_ID = jsonData.getLong("SB_ID");
			}

			if (jsonData.has("SERVICE_BLOCK_ID")) {
				SERVICE_BLOCK_ID = jsonData.getString("SERVICE_BLOCK_ID");
			}

			if (jsonData.has("SERVICE_BLOCK_VALUE")) {
				SERVICE_BLOCK_VALUE = jsonData.getString("SERVICE_BLOCK_VALUE");
			}

			if (jsonData.has("SERVICE_BLOCK_SHOW")) {
				SERVICE_BLOCK_SHOW = jsonData.getString("SERVICE_BLOCK_SHOW");
			}

			if (jsonData.has("SERVICE_BLOCK_DESC")) {
				SERVICE_BLOCK_DESC = jsonData.getString("SERVICE_BLOCK_DESC");
			}

			if (jsonData.has("SERVICE_ID")) {
				SERVICE_ID = jsonData.getLong("SERVICE_ID");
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

		String[] var = { "SB_ID" };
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
				+ " ( SERVICE_BLOCK_ID, SERVICE_BLOCK_VALUE, SERVICE_BLOCK_SHOW, SERVICE_BLOCK_DESC, SERVICE_ID ) Values ( :SERVICE_BLOCK_ID, :SERVICE_BLOCK_VALUE, :SERVICE_BLOCK_SHOW, :SERVICE_BLOCK_DESC, :SERVICE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( SB_ID, SERVICE_BLOCK_ID, SERVICE_BLOCK_VALUE, SERVICE_BLOCK_SHOW, SERVICE_BLOCK_DESC, SERVICE_ID ) Values ( :SB_ID, :SERVICE_BLOCK_ID, :SERVICE_BLOCK_VALUE, :SERVICE_BLOCK_SHOW, :SERVICE_BLOCK_DESC, :SERVICE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where SB_ID=:SB_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".SB_ID=:SB_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".SB_ID=:SB_ID," + ALIAS
				+ ".SERVICE_BLOCK_ID= :SERVICE_BLOCK_ID ," + ALIAS + ".SERVICE_BLOCK_VALUE= :SERVICE_BLOCK_VALUE ,"
				+ ALIAS + ".SERVICE_BLOCK_SHOW= :SERVICE_BLOCK_SHOW ," + ALIAS
				+ ".SERVICE_BLOCK_DESC= :SERVICE_BLOCK_DESC ," + ALIAS + ".SERVICE_ID= :SERVICE_ID " + " where " + ALIAS
				+ ".SB_ID=:SB_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return ServiceBlocksBean
	 */
	public ServiceBlocksBean toBean() throws RdhiDAOException {
		try {
			ServiceBlocksBean obj = new ServiceBlocksBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
