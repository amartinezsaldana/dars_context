// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.IntercCriteriaNetworkRelsBean;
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

public class IntercCriteriaNetworkRelsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INTERC_CRITERIA_NETWORK_RELS";
	public static final String ALIAS = "interc_criteria_network_rels";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INTERC_CRIT_NET_RELS_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INTERC_CRIT_NET_RELS_ID;
	private long NETWORK_ID;
	private long INTERC_CRIT_ID;

	public IntercCriteriaNetworkRelsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public IntercCriteriaNetworkRelsDAO(String dbConnection) {
		super(dbConnection);
	}

	public IntercCriteriaNetworkRelsDAO(String dbConnection, long INTERC_CRIT_NET_RELS_ID, long NETWORK_ID,
			long INTERC_CRIT_ID) {
		super(dbConnection);
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
		this.NETWORK_ID = NETWORK_ID;
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public long getINTERC_CRIT_NET_RELS_ID() {
		return INTERC_CRIT_NET_RELS_ID;
	}

	public void setINTERC_CRIT_NET_RELS_ID(long INTERC_CRIT_NET_RELS_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
	}

	public long getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(long NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public long getINTERC_CRIT_ID() {
		return INTERC_CRIT_ID;
	}

	public void setINTERC_CRIT_ID(long INTERC_CRIT_ID) {
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERC_CRIT_NET_RELS_ID = r.getLong("INTERC_CRIT_NET_RELS_ID");
			NETWORK_ID = r.getLong("NETWORK_ID");
			INTERC_CRIT_ID = r.getLong("INTERC_CRIT_ID");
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
			if (jsonData.has("INTERC_CRIT_NET_RELS_ID")) {
				INTERC_CRIT_NET_RELS_ID = jsonData.getLong("INTERC_CRIT_NET_RELS_ID");
			}

			if (jsonData.has("NETWORK_ID")) {
				NETWORK_ID = jsonData.getLong("NETWORK_ID");
			}

			if (jsonData.has("INTERC_CRIT_ID")) {
				INTERC_CRIT_ID = jsonData.getLong("INTERC_CRIT_ID");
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

		String[] var = { "INTERC_CRIT_NET_RELS_ID" };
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
		insert = "Insert into " + TABLA + " ( NETWORK_ID, INTERC_CRIT_ID ) Values ( :NETWORK_ID, :INTERC_CRIT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INTERC_CRIT_NET_RELS_ID, NETWORK_ID, INTERC_CRIT_ID ) Values ( :INTERC_CRIT_NET_RELS_ID, :NETWORK_ID, :INTERC_CRIT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INTERC_CRIT_NET_RELS_ID=:INTERC_CRIT_NET_RELS_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTERC_CRIT_NET_RELS_ID=:INTERC_CRIT_NET_RELS_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INTERC_CRIT_NET_RELS_ID=:INTERC_CRIT_NET_RELS_ID," + ALIAS + ".NETWORK_ID= :NETWORK_ID ," + ALIAS
				+ ".INTERC_CRIT_ID= :INTERC_CRIT_ID " + " where " + ALIAS
				+ ".INTERC_CRIT_NET_RELS_ID=:INTERC_CRIT_NET_RELS_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return IntercCriteriaNetworkRelsBean
	 */
	public IntercCriteriaNetworkRelsBean toBean() throws RdhiDAOException {
		try {
			IntercCriteriaNetworkRelsBean obj = new IntercCriteriaNetworkRelsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
