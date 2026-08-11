// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;
import java.util.Date;

import core.Lc003RequestsBean;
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

public class Lc003RequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC003_REQUESTS";
	public static final String ALIAS = "lc003_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC003_ID;
	private String LC003_LEC_NUMBER;
	private long LC003_LC002_ID;
	private Timestamp LC003_CREATION_DATE;
	private Timestamp LC003_MODIFICATION_DATE;
	private Timestamp LC003_START_DATE;
	private Timestamp LC003_END_DATE;
	private long LC003_HI_STATE_ID;
	private long LC003_FLOW_STATE_ID;
	private long LC003_LC009_ID;
	private long LC003_AD_H_NODE_ID;
	private long LC003_CREATE_USER;
	private String LC003_EDITING_USER;
	private long LC003_IS_DELETED;
	private Date LC003_LC002_DATE;
	private long LC003_PRIORITY_ID;
	private long LC003_CO001_ID;

	public Lc003RequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Lc003RequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc003RequestsDAO(String dbConnection, long LC003_ID, long LC003_LC002_ID, long LC003_HI_STATE_ID,
			long LC003_FLOW_STATE_ID, long LC003_LC009_ID, long LC003_AD_H_NODE_ID, long LC003_CREATE_USER,
			Date LC003_LC002_DATE, long LC003_PRIORITY_ID, long LC003_CO001_ID) {
		super(dbConnection);
		this.LC003_ID = LC003_ID;
		this.LC003_LC002_ID = LC003_LC002_ID;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_LC009_ID = LC003_LC009_ID;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC003_CREATE_USER = LC003_CREATE_USER;
		this.LC003_LC002_DATE = LC003_LC002_DATE;
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public Lc003RequestsDAO(String dbConnection, long LC003_ID, String LC003_LEC_NUMBER, long LC003_LC002_ID,
			Timestamp LC003_CREATION_DATE, Timestamp LC003_MODIFICATION_DATE, Timestamp LC003_START_DATE,
			Timestamp LC003_END_DATE, long LC003_HI_STATE_ID, long LC003_FLOW_STATE_ID, long LC003_LC009_ID,
			long LC003_AD_H_NODE_ID, long LC003_CREATE_USER, String LC003_EDITING_USER, long LC003_IS_DELETED,
			Date LC003_LC002_DATE, long LC003_PRIORITY_ID, long LC003_CO001_ID) {
		super(dbConnection);
		this.LC003_ID = LC003_ID;
		this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
		this.LC003_LC002_ID = LC003_LC002_ID;
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
		this.LC003_MODIFICATION_DATE = LC003_MODIFICATION_DATE;
		this.LC003_START_DATE = LC003_START_DATE;
		this.LC003_END_DATE = LC003_END_DATE;
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
		this.LC003_LC009_ID = LC003_LC009_ID;
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
		this.LC003_CREATE_USER = LC003_CREATE_USER;
		this.LC003_EDITING_USER = LC003_EDITING_USER;
		this.LC003_IS_DELETED = LC003_IS_DELETED;
		this.LC003_LC002_DATE = LC003_LC002_DATE;
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public long getLC003_ID() {
		return LC003_ID;
	}

	public void setLC003_ID(long LC003_ID) {
		this.LC003_ID = LC003_ID;
	}

	public String getLC003_LEC_NUMBER() {
		return Utiles.esNulo(LC003_LEC_NUMBER);
	}

	public void setLC003_LEC_NUMBER(String LC003_LEC_NUMBER) {
		this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
	}

	public long getLC003_LC002_ID() {
		return LC003_LC002_ID;
	}

	public void setLC003_LC002_ID(long LC003_LC002_ID) {
		this.LC003_LC002_ID = LC003_LC002_ID;
	}

	public Timestamp getLC003_CREATION_DATE() {
		return LC003_CREATION_DATE;
	}

	public void setLC003_CREATION_DATE(Timestamp LC003_CREATION_DATE) {
		this.LC003_CREATION_DATE = LC003_CREATION_DATE;
	}

	public Timestamp getLC003_MODIFICATION_DATE() {
		return LC003_MODIFICATION_DATE;
	}

	public void setLC003_MODIFICATION_DATE(Timestamp LC003_MODIFICATION_DATE) {
		this.LC003_MODIFICATION_DATE = LC003_MODIFICATION_DATE;
	}

	public Timestamp getLC003_START_DATE() {
		return LC003_START_DATE;
	}

	public void setLC003_START_DATE(Timestamp LC003_START_DATE) {
		this.LC003_START_DATE = LC003_START_DATE;
	}

	public Timestamp getLC003_END_DATE() {
		return LC003_END_DATE;
	}

	public void setLC003_END_DATE(Timestamp LC003_END_DATE) {
		this.LC003_END_DATE = LC003_END_DATE;
	}

	public long getLC003_HI_STATE_ID() {
		return LC003_HI_STATE_ID;
	}

	public void setLC003_HI_STATE_ID(long LC003_HI_STATE_ID) {
		this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
	}

	public long getLC003_FLOW_STATE_ID() {
		return LC003_FLOW_STATE_ID;
	}

	public void setLC003_FLOW_STATE_ID(long LC003_FLOW_STATE_ID) {
		this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
	}

	public long getLC003_LC009_ID() {
		return LC003_LC009_ID;
	}

	public void setLC003_LC009_ID(long LC003_LC009_ID) {
		this.LC003_LC009_ID = LC003_LC009_ID;
	}

	public long getLC003_AD_H_NODE_ID() {
		return LC003_AD_H_NODE_ID;
	}

	public void setLC003_AD_H_NODE_ID(long LC003_AD_H_NODE_ID) {
		this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
	}

	public long getLC003_CREATE_USER() {
		return LC003_CREATE_USER;
	}

	public void setLC003_CREATE_USER(long LC003_CREATE_USER) {
		this.LC003_CREATE_USER = LC003_CREATE_USER;
	}

	public String getLC003_EDITING_USER() {
		return Utiles.esNulo(LC003_EDITING_USER);
	}

	public void setLC003_EDITING_USER(String LC003_EDITING_USER) {
		this.LC003_EDITING_USER = LC003_EDITING_USER;
	}

	public long getLC003_IS_DELETED() {
		return LC003_IS_DELETED;
	}

	public void setLC003_IS_DELETED(long LC003_IS_DELETED) {
		this.LC003_IS_DELETED = LC003_IS_DELETED;
	}

	public Date getLC003_LC002_DATE() {
		return LC003_LC002_DATE;
	}

	public void setLC003_LC002_DATE(Date LC003_LC002_DATE) {
		this.LC003_LC002_DATE = LC003_LC002_DATE;
	}

	public long getLC003_PRIORITY_ID() {
		return LC003_PRIORITY_ID;
	}

	public void setLC003_PRIORITY_ID(long LC003_PRIORITY_ID) {
		this.LC003_PRIORITY_ID = LC003_PRIORITY_ID;
	}

	public long getLC003_CO001_ID() {
		return LC003_CO001_ID;
	}

	public void setLC003_CO001_ID(long LC003_CO001_ID) {
		this.LC003_CO001_ID = LC003_CO001_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC003_ID = r.getLong("LC003_ID");
			LC003_LEC_NUMBER = r.getString("LC003_LEC_NUMBER");
			LC003_LC002_ID = r.getLong("LC003_LC002_ID");
			LC003_CREATION_DATE = r.getTimestamp("LC003_CREATION_DATE");
			LC003_MODIFICATION_DATE = r.getTimestamp("LC003_MODIFICATION_DATE");
			LC003_START_DATE = r.getTimestamp("LC003_START_DATE");
			LC003_END_DATE = r.getTimestamp("LC003_END_DATE");
			LC003_HI_STATE_ID = r.getLong("LC003_HI_STATE_ID");
			LC003_FLOW_STATE_ID = r.getLong("LC003_FLOW_STATE_ID");
			LC003_LC009_ID = r.getLong("LC003_LC009_ID");
			LC003_AD_H_NODE_ID = r.getLong("LC003_AD_H_NODE_ID");
			LC003_CREATE_USER = r.getLong("LC003_CREATE_USER");
			LC003_EDITING_USER = r.getString("LC003_EDITING_USER");
			LC003_IS_DELETED = r.getLong("LC003_IS_DELETED");
			LC003_LC002_DATE = r.getDate("LC003_LC002_DATE");
			LC003_PRIORITY_ID = r.getLong("LC003_PRIORITY_ID");
			LC003_CO001_ID = r.getLong("LC003_CO001_ID");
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
			if (jsonData.has("LC003_ID")) {
				LC003_ID = jsonData.getLong("LC003_ID");
			}

			if (jsonData.has("LC003_LEC_NUMBER")) {
				LC003_LEC_NUMBER = jsonData.getString("LC003_LEC_NUMBER");
			}

			if (jsonData.has("LC003_LC002_ID")) {
				LC003_LC002_ID = jsonData.getLong("LC003_LC002_ID");
			}

			if (jsonData.has("LC003_CREATION_DATE")) {
				LC003_CREATION_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC003_CREATION_DATE"));
			}

			if (jsonData.has("LC003_MODIFICATION_DATE")) {
				LC003_MODIFICATION_DATE = Utiles
						.parseJSONStringToTimestamp(jsonData.getString("LC003_MODIFICATION_DATE"));
			}

			if (jsonData.has("LC003_START_DATE")) {
				LC003_START_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC003_START_DATE"));
			}

			if (jsonData.has("LC003_END_DATE")) {
				LC003_END_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC003_END_DATE"));
			}

			if (jsonData.has("LC003_HI_STATE_ID")) {
				LC003_HI_STATE_ID = jsonData.getLong("LC003_HI_STATE_ID");
			}

			if (jsonData.has("LC003_FLOW_STATE_ID")) {
				LC003_FLOW_STATE_ID = jsonData.getLong("LC003_FLOW_STATE_ID");
			}

			if (jsonData.has("LC003_LC009_ID")) {
				LC003_LC009_ID = jsonData.getLong("LC003_LC009_ID");
			}

			if (jsonData.has("LC003_AD_H_NODE_ID")) {
				LC003_AD_H_NODE_ID = jsonData.getLong("LC003_AD_H_NODE_ID");
			}

			if (jsonData.has("LC003_CREATE_USER")) {
				LC003_CREATE_USER = jsonData.getLong("LC003_CREATE_USER");
			}

			if (jsonData.has("LC003_EDITING_USER")) {
				LC003_EDITING_USER = jsonData.getString("LC003_EDITING_USER");
			}

			if (jsonData.has("LC003_IS_DELETED")) {
				LC003_IS_DELETED = jsonData.getLong("LC003_IS_DELETED");
			}

			if (jsonData.has("LC003_LC002_DATE")) {
				LC003_LC002_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC003_LC002_DATE"));
			}

			if (jsonData.has("LC003_PRIORITY_ID")) {
				LC003_PRIORITY_ID = jsonData.getLong("LC003_PRIORITY_ID");
			}

			if (jsonData.has("LC003_CO001_ID")) {
				LC003_CO001_ID = jsonData.getLong("LC003_CO001_ID");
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

		String[] var = { "LC003_ID" };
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
				+ " ( LC003_LEC_NUMBER, LC003_LC002_ID, LC003_CREATION_DATE, LC003_MODIFICATION_DATE, LC003_START_DATE, LC003_END_DATE, LC003_HI_STATE_ID, LC003_FLOW_STATE_ID, LC003_LC009_ID, LC003_AD_H_NODE_ID, LC003_CREATE_USER, LC003_EDITING_USER, LC003_IS_DELETED, LC003_LC002_DATE, LC003_PRIORITY_ID, LC003_CO001_ID ) Values ( :LC003_LEC_NUMBER, :LC003_LC002_ID, :LC003_CREATION_DATE, :LC003_MODIFICATION_DATE, :LC003_START_DATE, :LC003_END_DATE, :LC003_HI_STATE_ID, :LC003_FLOW_STATE_ID, :LC003_LC009_ID, :LC003_AD_H_NODE_ID, :LC003_CREATE_USER, :LC003_EDITING_USER, :LC003_IS_DELETED, :LC003_LC002_DATE, :LC003_PRIORITY_ID, :LC003_CO001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC003_ID, LC003_LEC_NUMBER, LC003_LC002_ID, LC003_CREATION_DATE, LC003_MODIFICATION_DATE, LC003_START_DATE, LC003_END_DATE, LC003_HI_STATE_ID, LC003_FLOW_STATE_ID, LC003_LC009_ID, LC003_AD_H_NODE_ID, LC003_CREATE_USER, LC003_EDITING_USER, LC003_IS_DELETED, LC003_LC002_DATE, LC003_PRIORITY_ID, LC003_CO001_ID ) Values ( :LC003_ID, :LC003_LEC_NUMBER, :LC003_LC002_ID, :LC003_CREATION_DATE, :LC003_MODIFICATION_DATE, :LC003_START_DATE, :LC003_END_DATE, :LC003_HI_STATE_ID, :LC003_FLOW_STATE_ID, :LC003_LC009_ID, :LC003_AD_H_NODE_ID, :LC003_CREATE_USER, :LC003_EDITING_USER, :LC003_IS_DELETED, :LC003_LC002_DATE, :LC003_PRIORITY_ID, :LC003_CO001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC003_ID=:LC003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC003_ID=:LC003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC003_ID=:LC003_ID," + ALIAS
				+ ".LC003_LEC_NUMBER= :LC003_LEC_NUMBER ," + ALIAS + ".LC003_LC002_ID= :LC003_LC002_ID ," + ALIAS
				+ ".LC003_CREATION_DATE= :LC003_CREATION_DATE ," + ALIAS
				+ ".LC003_MODIFICATION_DATE= :LC003_MODIFICATION_DATE ," + ALIAS
				+ ".LC003_START_DATE= :LC003_START_DATE ," + ALIAS + ".LC003_END_DATE= :LC003_END_DATE ," + ALIAS
				+ ".LC003_HI_STATE_ID= :LC003_HI_STATE_ID ," + ALIAS + ".LC003_FLOW_STATE_ID= :LC003_FLOW_STATE_ID ,"
				+ ALIAS + ".LC003_LC009_ID= :LC003_LC009_ID ," + ALIAS + ".LC003_AD_H_NODE_ID= :LC003_AD_H_NODE_ID ,"
				+ ALIAS + ".LC003_CREATE_USER= :LC003_CREATE_USER ," + ALIAS
				+ ".LC003_EDITING_USER= :LC003_EDITING_USER ," + ALIAS + ".LC003_IS_DELETED= :LC003_IS_DELETED ,"
				+ ALIAS + ".LC003_LC002_DATE= :LC003_LC002_DATE ," + ALIAS + ".LC003_PRIORITY_ID= :LC003_PRIORITY_ID ,"
				+ ALIAS + ".LC003_CO001_ID= :LC003_CO001_ID " + " where " + ALIAS + ".LC003_ID=:LC003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc003RequestsBean
	 */
	public Lc003RequestsBean toBean() throws RdhiDAOException {
		try {
			Lc003RequestsBean obj = new Lc003RequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
