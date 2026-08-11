// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc015InFieldAuthInfBean;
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

public class Lc015InFieldAuthInfDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC015_IN_FIELD_AUTH_INF";
	public static final String ALIAS = "lc015_in_field_auth_inf";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC015_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC015_LC019_ID;
	private String LC015_AUTH_INF_DOCUMENT;
	private String LC015_AUTH_INF_TYPE;

	public Lc015InFieldAuthInfDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc015InFieldAuthInfDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc015InFieldAuthInfDAO(String dbConnection, long LC015_LC019_ID, String LC015_AUTH_INF_DOCUMENT,
			String LC015_AUTH_INF_TYPE) {
		super(dbConnection);
		this.LC015_LC019_ID = LC015_LC019_ID;
		this.LC015_AUTH_INF_DOCUMENT = LC015_AUTH_INF_DOCUMENT;
		this.LC015_AUTH_INF_TYPE = LC015_AUTH_INF_TYPE;
	}

	public long getLC015_LC019_ID() {
		return LC015_LC019_ID;
	}

	public void setLC015_LC019_ID(long LC015_LC019_ID) {
		this.LC015_LC019_ID = LC015_LC019_ID;
	}

	public String getLC015_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(LC015_AUTH_INF_DOCUMENT);
	}

	public void setLC015_AUTH_INF_DOCUMENT(String LC015_AUTH_INF_DOCUMENT) {
		this.LC015_AUTH_INF_DOCUMENT = LC015_AUTH_INF_DOCUMENT;
	}

	public String getLC015_AUTH_INF_TYPE() {
		return Utiles.esNulo(LC015_AUTH_INF_TYPE);
	}

	public void setLC015_AUTH_INF_TYPE(String LC015_AUTH_INF_TYPE) {
		this.LC015_AUTH_INF_TYPE = LC015_AUTH_INF_TYPE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC015_LC019_ID = r.getLong("LC015_LC019_ID");
			LC015_AUTH_INF_DOCUMENT = r.getString("LC015_AUTH_INF_DOCUMENT");
			LC015_AUTH_INF_TYPE = r.getString("LC015_AUTH_INF_TYPE");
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
			if (jsonData.has("LC015_LC019_ID")) {
				LC015_LC019_ID = jsonData.getLong("LC015_LC019_ID");
			}

			if (jsonData.has("LC015_AUTH_INF_DOCUMENT")) {
				LC015_AUTH_INF_DOCUMENT = jsonData.getString("LC015_AUTH_INF_DOCUMENT");
			}

			if (jsonData.has("LC015_AUTH_INF_TYPE")) {
				LC015_AUTH_INF_TYPE = jsonData.getString("LC015_AUTH_INF_TYPE");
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

		String[] var = { "LC015_LC019_ID" };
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
				+ " ( LC015_AUTH_INF_DOCUMENT, LC015_AUTH_INF_TYPE ) Values ( :LC015_AUTH_INF_DOCUMENT, :LC015_AUTH_INF_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC015_LC019_ID, LC015_AUTH_INF_DOCUMENT, LC015_AUTH_INF_TYPE ) Values ( :LC015_LC019_ID, :LC015_AUTH_INF_DOCUMENT, :LC015_AUTH_INF_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC015_LC019_ID=:LC015_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC015_LC019_ID=:LC015_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC015_LC019_ID=:LC015_LC019_ID," + ALIAS
				+ ".LC015_AUTH_INF_DOCUMENT= :LC015_AUTH_INF_DOCUMENT ," + ALIAS
				+ ".LC015_AUTH_INF_TYPE= :LC015_AUTH_INF_TYPE " + " where " + ALIAS
				+ ".LC015_LC019_ID=:LC015_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc015InFieldAuthInfBean
	 */
	public Lc015InFieldAuthInfBean toBean() throws RdhiDAOException {
		try {
			Lc015InFieldAuthInfBean obj = new Lc015InFieldAuthInfBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
