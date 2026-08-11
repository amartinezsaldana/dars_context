// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Fc005ExtraConfigBean;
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

public class Fc005ExtraConfigDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FC005_EXTRA_CONFIG";
	public static final String ALIAS = "fc005_extra_config";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FC005_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long FC005_ID;
	private String FC005_DESC;

	public Fc005ExtraConfigDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Fc005ExtraConfigDAO(String dbConnection) {
		super(dbConnection);
	}

	public Fc005ExtraConfigDAO(String dbConnection, long FC005_ID) {
		super(dbConnection);
		this.FC005_ID = FC005_ID;
	}

	public Fc005ExtraConfigDAO(String dbConnection, long FC005_ID, String FC005_DESC) {
		super(dbConnection);
		this.FC005_ID = FC005_ID;
		this.FC005_DESC = FC005_DESC;
	}

	public long getFC005_ID() {
		return FC005_ID;
	}

	public void setFC005_ID(long FC005_ID) {
		this.FC005_ID = FC005_ID;
	}

	public String getFC005_DESC() {
		return Utiles.esNulo(FC005_DESC);
	}

	public void setFC005_DESC(String FC005_DESC) {
		this.FC005_DESC = FC005_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FC005_ID = r.getLong("FC005_ID");
			FC005_DESC = r.getString("FC005_DESC");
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
			if (jsonData.has("FC005_ID")) {
				FC005_ID = jsonData.getLong("FC005_ID");
			}

			if (jsonData.has("FC005_DESC")) {
				FC005_DESC = jsonData.getString("FC005_DESC");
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

		String[] var = { "FC005_ID" };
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
		insert = "Insert into " + TABLA + " ( FC005_DESC ) Values ( :FC005_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( FC005_ID, FC005_DESC ) Values ( :FC005_ID, :FC005_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where FC005_ID=:FC005_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".FC005_ID=:FC005_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".FC005_ID=:FC005_ID," + ALIAS
				+ ".FC005_DESC= :FC005_DESC " + " where " + ALIAS + ".FC005_ID=:FC005_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Fc005ExtraConfigBean
	 */
	public Fc005ExtraConfigBean toBean() throws RdhiDAOException {
		try {
			Fc005ExtraConfigBean obj = new Fc005ExtraConfigBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
