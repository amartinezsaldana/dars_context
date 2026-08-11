// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1DeliveryAudioTypeBean;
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

public class Hi1DeliveryAudioTypeDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_DELIVERY_AUDIO_TYPE";
	public static final String ALIAS = "hi1_delivery_audio_type";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_DELIVERY_AUDIO_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI1_DELIVERY_AUDIO_TYPE_ID;
	private String HI1_DELIVERY_AUDIO_TYPE_SHOW;
	private String HI1_DELIVERY_AUDIO_TYPE_DESC;

	public Hi1DeliveryAudioTypeDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1DeliveryAudioTypeDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1DeliveryAudioTypeDAO(String dbConnection, long HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		super(dbConnection);
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public Hi1DeliveryAudioTypeDAO(String dbConnection, long HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW, String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		super(dbConnection);
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public long getHI1_DELIVERY_AUDIO_TYPE_ID() {
		return HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_ID(long HI1_DELIVERY_AUDIO_TYPE_ID) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_SHOW() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_SHOW);
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_SHOW(String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_DESC() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_DESC);
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_DESC(String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_DELIVERY_AUDIO_TYPE_ID = r.getLong("HI1_DELIVERY_AUDIO_TYPE_ID");
			HI1_DELIVERY_AUDIO_TYPE_SHOW = r.getString("HI1_DELIVERY_AUDIO_TYPE_SHOW");
			HI1_DELIVERY_AUDIO_TYPE_DESC = r.getString("HI1_DELIVERY_AUDIO_TYPE_DESC");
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
			if (jsonData.has("HI1_DELIVERY_AUDIO_TYPE_ID")) {
				HI1_DELIVERY_AUDIO_TYPE_ID = jsonData.getLong("HI1_DELIVERY_AUDIO_TYPE_ID");
			}

			if (jsonData.has("HI1_DELIVERY_AUDIO_TYPE_SHOW")) {
				HI1_DELIVERY_AUDIO_TYPE_SHOW = jsonData.getString("HI1_DELIVERY_AUDIO_TYPE_SHOW");
			}

			if (jsonData.has("HI1_DELIVERY_AUDIO_TYPE_DESC")) {
				HI1_DELIVERY_AUDIO_TYPE_DESC = jsonData.getString("HI1_DELIVERY_AUDIO_TYPE_DESC");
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

		String[] var = { "HI1_DELIVERY_AUDIO_TYPE_ID" };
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
				+ " ( HI1_DELIVERY_AUDIO_TYPE_SHOW, HI1_DELIVERY_AUDIO_TYPE_DESC ) Values ( :HI1_DELIVERY_AUDIO_TYPE_SHOW, :HI1_DELIVERY_AUDIO_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI1_DELIVERY_AUDIO_TYPE_ID, HI1_DELIVERY_AUDIO_TYPE_SHOW, HI1_DELIVERY_AUDIO_TYPE_DESC ) Values ( :HI1_DELIVERY_AUDIO_TYPE_ID, :HI1_DELIVERY_AUDIO_TYPE_SHOW, :HI1_DELIVERY_AUDIO_TYPE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI1_DELIVERY_AUDIO_TYPE_ID=:HI1_DELIVERY_AUDIO_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_ID=:HI1_DELIVERY_AUDIO_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_ID=:HI1_DELIVERY_AUDIO_TYPE_ID," + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_SHOW= :HI1_DELIVERY_AUDIO_TYPE_SHOW ," + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_DESC= :HI1_DELIVERY_AUDIO_TYPE_DESC " + " where " + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_ID=:HI1_DELIVERY_AUDIO_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1DeliveryAudioTypeBean
	 */
	public Hi1DeliveryAudioTypeBean toBean() throws RdhiDAOException {
		try {
			Hi1DeliveryAudioTypeBean obj = new Hi1DeliveryAudioTypeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
