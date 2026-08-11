// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc008HistActionTypesBean;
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

public class Lc008HistActionTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC008_HIST_ACTION_TYPES";
	public static final String ALIAS = "lc008_hist_action_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC008_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC008_ID;
	private String LC008_ACTION_DESC;

	public Lc008HistActionTypesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc008HistActionTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc008HistActionTypesDAO(String dbConnection, long LC008_ID) {
		super(dbConnection);
		this.LC008_ID = LC008_ID;
	}

	public Lc008HistActionTypesDAO(String dbConnection, long LC008_ID, String LC008_ACTION_DESC) {
		super(dbConnection);
		this.LC008_ID = LC008_ID;
		this.LC008_ACTION_DESC = LC008_ACTION_DESC;
	}

	public long getLC008_ID() {
		return LC008_ID;
	}

	public void setLC008_ID(long LC008_ID) {
		this.LC008_ID = LC008_ID;
	}

	public String getLC008_ACTION_DESC() {
		return Utiles.esNulo(LC008_ACTION_DESC);
	}

	public void setLC008_ACTION_DESC(String LC008_ACTION_DESC) {
		this.LC008_ACTION_DESC = LC008_ACTION_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC008_ID = r.getLong("LC008_ID");
			LC008_ACTION_DESC = r.getString("LC008_ACTION_DESC");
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
			if (jsonData.has("LC008_ID")) {
				LC008_ID = jsonData.getLong("LC008_ID");
			}

			if (jsonData.has("LC008_ACTION_DESC")) {
				LC008_ACTION_DESC = jsonData.getString("LC008_ACTION_DESC");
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

		String[] var = { "LC008_ID" };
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
		insert = "Insert into " + TABLA + " ( LC008_ACTION_DESC ) Values ( :LC008_ACTION_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( LC008_ID, LC008_ACTION_DESC ) Values ( :LC008_ID, :LC008_ACTION_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC008_ID=:LC008_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC008_ID=:LC008_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC008_ID=:LC008_ID," + ALIAS
				+ ".LC008_ACTION_DESC= :LC008_ACTION_DESC " + " where " + ALIAS + ".LC008_ID=:LC008_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc008HistActionTypesBean
	 */
	public Lc008HistActionTypesBean toBean() throws RdhiDAOException {
		try {
			Lc008HistActionTypesBean obj = new Lc008HistActionTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
