// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.McStatusBean;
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

public class McStatusDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "MC_STATUS";
	public static final String ALIAS = "mc_status";

	public static final String PRIMARY_KEY_COLUMN_NAME = "MC_STATUS_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long MC_STATUS_ID;
	private String MC_STATUS_VALUE;
	private String MC_STATUS_SHOW;
	private String MC_STATUS_DESC;

	public McStatusDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public McStatusDAO(String dbConnection) {
		super(dbConnection);
	}

	public McStatusDAO(String dbConnection, long MC_STATUS_ID, String MC_STATUS_VALUE, String MC_STATUS_SHOW) {
		super(dbConnection);
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public McStatusDAO(String dbConnection, long MC_STATUS_ID, String MC_STATUS_VALUE, String MC_STATUS_SHOW,
			String MC_STATUS_DESC) {
		super(dbConnection);
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public long getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(long MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_STATUS_VALUE() {
		return Utiles.esNulo(MC_STATUS_VALUE);
	}

	public void setMC_STATUS_VALUE(String MC_STATUS_VALUE) {
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
	}

	public String getMC_STATUS_SHOW() {
		return Utiles.esNulo(MC_STATUS_SHOW);
	}

	public void setMC_STATUS_SHOW(String MC_STATUS_SHOW) {
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public String getMC_STATUS_DESC() {
		return Utiles.esNulo(MC_STATUS_DESC);
	}

	public void setMC_STATUS_DESC(String MC_STATUS_DESC) {
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			MC_STATUS_ID = r.getLong("MC_STATUS_ID");
			MC_STATUS_VALUE = r.getString("MC_STATUS_VALUE");
			MC_STATUS_SHOW = r.getString("MC_STATUS_SHOW");
			MC_STATUS_DESC = r.getString("MC_STATUS_DESC");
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
			if (jsonData.has("MC_STATUS_ID")) {
				MC_STATUS_ID = jsonData.getLong("MC_STATUS_ID");
			}

			if (jsonData.has("MC_STATUS_VALUE")) {
				MC_STATUS_VALUE = jsonData.getString("MC_STATUS_VALUE");
			}

			if (jsonData.has("MC_STATUS_SHOW")) {
				MC_STATUS_SHOW = jsonData.getString("MC_STATUS_SHOW");
			}

			if (jsonData.has("MC_STATUS_DESC")) {
				MC_STATUS_DESC = jsonData.getString("MC_STATUS_DESC");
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

		String[] var = { "MC_STATUS_ID" };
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
				+ " ( MC_STATUS_VALUE, MC_STATUS_SHOW, MC_STATUS_DESC ) Values ( :MC_STATUS_VALUE, :MC_STATUS_SHOW, :MC_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( MC_STATUS_ID, MC_STATUS_VALUE, MC_STATUS_SHOW, MC_STATUS_DESC ) Values ( :MC_STATUS_ID, :MC_STATUS_VALUE, :MC_STATUS_SHOW, :MC_STATUS_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where MC_STATUS_ID=:MC_STATUS_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".MC_STATUS_ID=:MC_STATUS_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".MC_STATUS_ID=:MC_STATUS_ID," + ALIAS
				+ ".MC_STATUS_VALUE= :MC_STATUS_VALUE ," + ALIAS + ".MC_STATUS_SHOW= :MC_STATUS_SHOW ," + ALIAS
				+ ".MC_STATUS_DESC= :MC_STATUS_DESC " + " where " + ALIAS + ".MC_STATUS_ID=:MC_STATUS_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return McStatusBean
	 */
	public McStatusBean toBean() throws RdhiDAOException {
		try {
			McStatusBean obj = new McStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
