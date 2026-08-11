// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.HiStatesBean;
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

public class HiStatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI_STATES";
	public static final String ALIAS = "hi_states";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI_STATE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String HI_STATE_DESC;
	private String HI1_STATE_SHOW;

	public HiStatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public HiStatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public HiStatesDAO(String dbConnection, long HI_STATE_ID, String HI_STATE_SHOW) {
		super(dbConnection);
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public HiStatesDAO(String dbConnection, long HI_STATE_ID, String HI_STATE_SHOW, String HI_STATE_DESC,
			String HI1_STATE_SHOW) {
		super(dbConnection);
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.HI_STATE_DESC = HI_STATE_DESC;
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public long getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(long HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public String getHI_STATE_SHOW() {
		return Utiles.esNulo(HI_STATE_SHOW);
	}

	public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public String getHI_STATE_DESC() {
		return Utiles.esNulo(HI_STATE_DESC);
	}

	public void setHI_STATE_DESC(String HI_STATE_DESC) {
		this.HI_STATE_DESC = HI_STATE_DESC;
	}

	public String getHI1_STATE_SHOW() {
		return Utiles.esNulo(HI1_STATE_SHOW);
	}

	public void setHI1_STATE_SHOW(String HI1_STATE_SHOW) {
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI_STATE_ID = r.getLong("HI_STATE_ID");
			HI_STATE_SHOW = r.getString("HI_STATE_SHOW");
			HI_STATE_DESC = r.getString("HI_STATE_DESC");
			HI1_STATE_SHOW = r.getString("HI1_STATE_SHOW");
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
			if (jsonData.has("HI_STATE_ID")) {
				HI_STATE_ID = jsonData.getLong("HI_STATE_ID");
			}

			if (jsonData.has("HI_STATE_SHOW")) {
				HI_STATE_SHOW = jsonData.getString("HI_STATE_SHOW");
			}

			if (jsonData.has("HI_STATE_DESC")) {
				HI_STATE_DESC = jsonData.getString("HI_STATE_DESC");
			}

			if (jsonData.has("HI1_STATE_SHOW")) {
				HI1_STATE_SHOW = jsonData.getString("HI1_STATE_SHOW");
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

		String[] var = { "HI_STATE_ID" };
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
				+ " ( HI_STATE_SHOW, HI_STATE_DESC, HI1_STATE_SHOW ) Values ( :HI_STATE_SHOW, :HI_STATE_DESC, :HI1_STATE_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI_STATE_ID, HI_STATE_SHOW, HI_STATE_DESC, HI1_STATE_SHOW ) Values ( :HI_STATE_ID, :HI_STATE_SHOW, :HI_STATE_DESC, :HI1_STATE_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI_STATE_ID=:HI_STATE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI_STATE_ID=:HI_STATE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".HI_STATE_ID=:HI_STATE_ID," + ALIAS
				+ ".HI_STATE_SHOW= :HI_STATE_SHOW ," + ALIAS + ".HI_STATE_DESC= :HI_STATE_DESC ," + ALIAS
				+ ".HI1_STATE_SHOW= :HI1_STATE_SHOW " + " where " + ALIAS + ".HI_STATE_ID=:HI_STATE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return HiStatesBean
	 */
	public HiStatesBean toBean() throws RdhiDAOException {
		try {
			HiStatesBean obj = new HiStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
