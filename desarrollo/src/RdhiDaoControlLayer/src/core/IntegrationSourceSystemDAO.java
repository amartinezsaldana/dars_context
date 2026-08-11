// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.IntegrationSourceSystemBean;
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

public class IntegrationSourceSystemDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INTEGRATION_SOURCE_SYSTEM";
	public static final String ALIAS = "integration_source_system";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INTEGRATION_SOURCE_SYSTEM_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INTEGRATION_SOURCE_SYSTEM_ID;
	private String SOURCE_SYSTEM_SHOW;
	private String SOURCE_SYSTEM_DESC;
	private long LEA_MC_SYSTEM_ID;

	public IntegrationSourceSystemDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public IntegrationSourceSystemDAO(String dbConnection) {
		super(dbConnection);
	}

	public IntegrationSourceSystemDAO(String dbConnection, long INTEGRATION_SOURCE_SYSTEM_ID,
			String SOURCE_SYSTEM_SHOW) {
		super(dbConnection);
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public IntegrationSourceSystemDAO(String dbConnection, long INTEGRATION_SOURCE_SYSTEM_ID, String SOURCE_SYSTEM_SHOW,
			String SOURCE_SYSTEM_DESC, long LEA_MC_SYSTEM_ID) {
		super(dbConnection);
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public long getINTEGRATION_SOURCE_SYSTEM_ID() {
		return INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public void setINTEGRATION_SOURCE_SYSTEM_ID(long INTEGRATION_SOURCE_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public String getSOURCE_SYSTEM_SHOW() {
		return Utiles.esNulo(SOURCE_SYSTEM_SHOW);
	}

	public void setSOURCE_SYSTEM_SHOW(String SOURCE_SYSTEM_SHOW) {
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public String getSOURCE_SYSTEM_DESC() {
		return Utiles.esNulo(SOURCE_SYSTEM_DESC);
	}

	public void setSOURCE_SYSTEM_DESC(String SOURCE_SYSTEM_DESC) {
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
	}

	public long getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;
	}

	public void setLEA_MC_SYSTEM_ID(long LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTEGRATION_SOURCE_SYSTEM_ID = r.getLong("INTEGRATION_SOURCE_SYSTEM_ID");
			SOURCE_SYSTEM_SHOW = r.getString("SOURCE_SYSTEM_SHOW");
			SOURCE_SYSTEM_DESC = r.getString("SOURCE_SYSTEM_DESC");
			LEA_MC_SYSTEM_ID = r.getLong("LEA_MC_SYSTEM_ID");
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
			if (jsonData.has("INTEGRATION_SOURCE_SYSTEM_ID")) {
				INTEGRATION_SOURCE_SYSTEM_ID = jsonData.getLong("INTEGRATION_SOURCE_SYSTEM_ID");
			}

			if (jsonData.has("SOURCE_SYSTEM_SHOW")) {
				SOURCE_SYSTEM_SHOW = jsonData.getString("SOURCE_SYSTEM_SHOW");
			}

			if (jsonData.has("SOURCE_SYSTEM_DESC")) {
				SOURCE_SYSTEM_DESC = jsonData.getString("SOURCE_SYSTEM_DESC");
			}

			if (jsonData.has("LEA_MC_SYSTEM_ID")) {
				LEA_MC_SYSTEM_ID = jsonData.getLong("LEA_MC_SYSTEM_ID");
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

		String[] var = { "INTEGRATION_SOURCE_SYSTEM_ID" };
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
				+ " ( SOURCE_SYSTEM_SHOW, SOURCE_SYSTEM_DESC, LEA_MC_SYSTEM_ID ) Values ( :SOURCE_SYSTEM_SHOW, :SOURCE_SYSTEM_DESC, :LEA_MC_SYSTEM_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INTEGRATION_SOURCE_SYSTEM_ID, SOURCE_SYSTEM_SHOW, SOURCE_SYSTEM_DESC, LEA_MC_SYSTEM_ID ) Values ( :INTEGRATION_SOURCE_SYSTEM_ID, :SOURCE_SYSTEM_SHOW, :SOURCE_SYSTEM_DESC, :LEA_MC_SYSTEM_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INTEGRATION_SOURCE_SYSTEM_ID=:INTEGRATION_SOURCE_SYSTEM_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTEGRATION_SOURCE_SYSTEM_ID=:INTEGRATION_SOURCE_SYSTEM_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INTEGRATION_SOURCE_SYSTEM_ID=:INTEGRATION_SOURCE_SYSTEM_ID," + ALIAS
				+ ".SOURCE_SYSTEM_SHOW= :SOURCE_SYSTEM_SHOW ," + ALIAS + ".SOURCE_SYSTEM_DESC= :SOURCE_SYSTEM_DESC ,"
				+ ALIAS + ".LEA_MC_SYSTEM_ID= :LEA_MC_SYSTEM_ID " + " where " + ALIAS
				+ ".INTEGRATION_SOURCE_SYSTEM_ID=:INTEGRATION_SOURCE_SYSTEM_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return IntegrationSourceSystemBean
	 */
	public IntegrationSourceSystemBean toBean() throws RdhiDAOException {
		try {
			IntegrationSourceSystemBean obj = new IntegrationSourceSystemBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
