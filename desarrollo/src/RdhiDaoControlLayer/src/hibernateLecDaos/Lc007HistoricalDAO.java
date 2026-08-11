// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import java.sql.Timestamp;

import hibernateLecBeans.Lc007HistoricalBean;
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

public class Lc007HistoricalDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC007_HISTORICAL";
	public static final String ALIAS = "lc007_historical";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC007_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC007_ID;
	private long LC007_LC003_ID;
	private String LC007_USER_ID;
	private Timestamp LC007_ACTION_DATE;
	private String LC007_ADDITIONAL_INFO;
	private long LC007_LC008_ID;

	public Lc007HistoricalDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc007HistoricalDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc007HistoricalDAO(String dbConnection, long LC007_ID, long LC007_LC003_ID, long LC007_LC008_ID) {
		super(dbConnection);
		this.LC007_ID = LC007_ID;
		this.LC007_LC003_ID = LC007_LC003_ID;
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public Lc007HistoricalDAO(String dbConnection, long LC007_ID, long LC007_LC003_ID, String LC007_USER_ID,
			Timestamp LC007_ACTION_DATE, String LC007_ADDITIONAL_INFO, long LC007_LC008_ID) {
		super(dbConnection);
		this.LC007_ID = LC007_ID;
		this.LC007_LC003_ID = LC007_LC003_ID;
		this.LC007_USER_ID = LC007_USER_ID;
		this.LC007_ACTION_DATE = LC007_ACTION_DATE;
		this.LC007_ADDITIONAL_INFO = LC007_ADDITIONAL_INFO;
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public long getLC007_ID() {
		return LC007_ID;
	}

	public void setLC007_ID(long LC007_ID) {
		this.LC007_ID = LC007_ID;
	}

	public long getLC007_LC003_ID() {
		return LC007_LC003_ID;
	}

	public void setLC007_LC003_ID(long LC007_LC003_ID) {
		this.LC007_LC003_ID = LC007_LC003_ID;
	}

	public String getLC007_USER_ID() {
		return Utiles.esNulo(LC007_USER_ID);
	}

	public void setLC007_USER_ID(String LC007_USER_ID) {
		this.LC007_USER_ID = LC007_USER_ID;
	}

	public Timestamp getLC007_ACTION_DATE() {
		return LC007_ACTION_DATE;
	}

	public void setLC007_ACTION_DATE(Timestamp LC007_ACTION_DATE) {
		this.LC007_ACTION_DATE = LC007_ACTION_DATE;
	}

	public String getLC007_ADDITIONAL_INFO() {
		return Utiles.esNulo(LC007_ADDITIONAL_INFO);
	}

	public void setLC007_ADDITIONAL_INFO(String LC007_ADDITIONAL_INFO) {
		this.LC007_ADDITIONAL_INFO = LC007_ADDITIONAL_INFO;
	}

	public long getLC007_LC008_ID() {
		return LC007_LC008_ID;
	}

	public void setLC007_LC008_ID(long LC007_LC008_ID) {
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC007_ID = r.getLong("LC007_ID");
			LC007_LC003_ID = r.getLong("LC007_LC003_ID");
			LC007_USER_ID = r.getString("LC007_USER_ID");
			LC007_ACTION_DATE = r.getTimestamp("LC007_ACTION_DATE");
			LC007_ADDITIONAL_INFO = r.getString("LC007_ADDITIONAL_INFO");
			LC007_LC008_ID = r.getLong("LC007_LC008_ID");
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
			if (jsonData.has("LC007_ID")) {
				LC007_ID = jsonData.getLong("LC007_ID");
			}

			if (jsonData.has("LC007_LC003_ID")) {
				LC007_LC003_ID = jsonData.getLong("LC007_LC003_ID");
			}

			if (jsonData.has("LC007_USER_ID")) {
				LC007_USER_ID = jsonData.getString("LC007_USER_ID");
			}

			if (jsonData.has("LC007_ACTION_DATE")) {
				LC007_ACTION_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC007_ACTION_DATE"));
			}

			if (jsonData.has("LC007_ADDITIONAL_INFO")) {
				LC007_ADDITIONAL_INFO = jsonData.getString("LC007_ADDITIONAL_INFO");
			}

			if (jsonData.has("LC007_LC008_ID")) {
				LC007_LC008_ID = jsonData.getLong("LC007_LC008_ID");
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

		String[] var = { "LC007_ID" };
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
				+ " ( LC007_LC003_ID, LC007_USER_ID, LC007_ACTION_DATE, LC007_ADDITIONAL_INFO, LC007_LC008_ID ) Values ( :LC007_LC003_ID, :LC007_USER_ID, :LC007_ACTION_DATE, :LC007_ADDITIONAL_INFO, :LC007_LC008_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC007_ID, LC007_LC003_ID, LC007_USER_ID, LC007_ACTION_DATE, LC007_ADDITIONAL_INFO, LC007_LC008_ID ) Values ( :LC007_ID, :LC007_LC003_ID, :LC007_USER_ID, :LC007_ACTION_DATE, :LC007_ADDITIONAL_INFO, :LC007_LC008_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC007_ID=:LC007_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC007_ID=:LC007_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC007_ID=:LC007_ID," + ALIAS
				+ ".LC007_LC003_ID= :LC007_LC003_ID ," + ALIAS + ".LC007_USER_ID= :LC007_USER_ID ," + ALIAS
				+ ".LC007_ACTION_DATE= :LC007_ACTION_DATE ," + ALIAS
				+ ".LC007_ADDITIONAL_INFO= :LC007_ADDITIONAL_INFO ," + ALIAS + ".LC007_LC008_ID= :LC007_LC008_ID "
				+ " where " + ALIAS + ".LC007_ID=:LC007_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc007HistoricalBean
	 */
	public Lc007HistoricalBean toBean() throws RdhiDAOException {
		try {
			Lc007HistoricalBean obj = new Lc007HistoricalBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
