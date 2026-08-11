// Generated 12-nov-2019 16:41:11 by Hibernate Tools 4.0.1.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;
import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateLecBeans.Lc034RequestTypesBean;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Lc034RequestTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC034_REQUEST_TYPES";
	public static final String ALIAS = "lc034_request_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC034_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC034_ID;
	private String LC034_REQUEST_TYPE_NAME;
	private String LC034_REQUEST_TYPE_DESC;

	public Lc034RequestTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Lc034RequestTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc034RequestTypesDAO(String dbConnection, long LC034_ID) {
		super(dbConnection);
		this.LC034_ID = LC034_ID;
	}

	public Lc034RequestTypesDAO(String dbConnection, long LC034_ID, String LC034_REQUEST_TYPE_NAME,
			String LC034_REQUEST_TYPE_DESC) {
		super(dbConnection);
		this.LC034_ID = LC034_ID;
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
		this.LC034_REQUEST_TYPE_DESC = LC034_REQUEST_TYPE_DESC;
	}

	public long getLC034_ID() {
		return LC034_ID;
	}

	public void setLC034_ID(long LC034_ID) {
		this.LC034_ID = LC034_ID;
	}

	public String getLC034_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_NAME);
	}

	public void setLC034_REQUEST_TYPE_NAME(String LC034_REQUEST_TYPE_NAME) {
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
	}

	public String getLC034_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_DESC);
	}

	public void setLC034_REQUEST_TYPE_DESC(String LC034_REQUEST_TYPE_DESC) {
		this.LC034_REQUEST_TYPE_DESC = LC034_REQUEST_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC034_ID = r.getLong("LC034_ID");
			LC034_REQUEST_TYPE_NAME = r.getString("LC034_REQUEST_TYPE_NAME");
			LC034_REQUEST_TYPE_DESC = r.getString("LC034_REQUEST_TYPE_DESC");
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
			if (jsonData.has("LC034_ID")) {
				LC034_ID = jsonData.getLong("LC034_ID");
			}

			if (jsonData.has("LC034_REQUEST_TYPE_NAME")) {
				LC034_REQUEST_TYPE_NAME = jsonData.getString("LC034_REQUEST_TYPE_NAME");
			}

			if (jsonData.has("LC034_REQUEST_TYPE_DESC")) {
				LC034_REQUEST_TYPE_DESC = jsonData.getString("LC034_REQUEST_TYPE_DESC");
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

		String[] var = { "LC034_ID" };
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
				+ " ( LC034_REQUEST_TYPE_NAME, LC034_REQUEST_TYPE_DESC ) Values ( :LC034_REQUEST_TYPE_NAME, :LC034_REQUEST_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC034_ID, LC034_REQUEST_TYPE_NAME, LC034_REQUEST_TYPE_DESC ) Values ( :LC034_ID, :LC034_REQUEST_TYPE_NAME, :LC034_REQUEST_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC034_ID=:LC034_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC034_ID=:LC034_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC034_ID=:LC034_ID," + ALIAS
				+ ".LC034_REQUEST_TYPE_NAME= :LC034_REQUEST_TYPE_NAME ," + ALIAS
				+ ".LC034_REQUEST_TYPE_DESC= :LC034_REQUEST_TYPE_DESC " + " where " + ALIAS + ".LC034_ID=:LC034_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc034RequestTypesBean
	 */
	public Lc034RequestTypesBean toBean() throws RdhiDAOException {
		try {
			Lc034RequestTypesBean obj = new Lc034RequestTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
