// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc020IpTypesBean;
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

public class Lc020IpTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC020_IP_TYPES";
	public static final String ALIAS = "lc020_ip_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC020_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC020_ID;
	private long LC020_TYPE_DESC;

	public Lc020IpTypesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc020IpTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc020IpTypesDAO(String dbConnection, long LC020_ID) {
		super(dbConnection);
		this.LC020_ID = LC020_ID;
	}

	public Lc020IpTypesDAO(String dbConnection, long LC020_ID, long LC020_TYPE_DESC) {
		super(dbConnection);
		this.LC020_ID = LC020_ID;
		this.LC020_TYPE_DESC = LC020_TYPE_DESC;
	}

	public long getLC020_ID() {
		return LC020_ID;
	}

	public void setLC020_ID(long LC020_ID) {
		this.LC020_ID = LC020_ID;
	}

	public long getLC020_TYPE_DESC() {
		return LC020_TYPE_DESC;
	}

	public void setLC020_TYPE_DESC(long LC020_TYPE_DESC) {
		this.LC020_TYPE_DESC = LC020_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC020_ID = r.getLong("LC020_ID");
			LC020_TYPE_DESC = r.getLong("LC020_TYPE_DESC");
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
			if (jsonData.has("LC020_ID")) {
				LC020_ID = jsonData.getLong("LC020_ID");
			}

			if (jsonData.has("LC020_TYPE_DESC")) {
				LC020_TYPE_DESC = jsonData.getLong("LC020_TYPE_DESC");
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

		String[] var = { "LC020_ID" };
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
		insert = "Insert into " + TABLA + " ( LC020_TYPE_DESC ) Values ( :LC020_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( LC020_ID, LC020_TYPE_DESC ) Values ( :LC020_ID, :LC020_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC020_ID=:LC020_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC020_ID=:LC020_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC020_ID=:LC020_ID," + ALIAS
				+ ".LC020_TYPE_DESC= :LC020_TYPE_DESC " + " where " + ALIAS + ".LC020_ID=:LC020_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc020IpTypesBean
	 */
	public Lc020IpTypesBean toBean() throws RdhiDAOException {
		try {
			Lc020IpTypesBean obj = new Lc020IpTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
