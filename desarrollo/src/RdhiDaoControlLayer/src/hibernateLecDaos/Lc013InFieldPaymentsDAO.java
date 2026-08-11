// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import java.sql.Timestamp;

import hibernateLecBeans.Lc013InFieldPaymentsBean;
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

public class Lc013InFieldPaymentsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC013_IN_FIELD_PAYMENTS";
	public static final String ALIAS = "lc013_in_field_payments";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC013_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC013_LC019_ID;
	private String LC013_PAYMENT_METHOD_NUM;
	private String LC013_PAYMENT_AMOUNT;
	private Timestamp LC013_PAYMENT_DATE;

	public Lc013InFieldPaymentsDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc013InFieldPaymentsDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc013InFieldPaymentsDAO(String dbConnection, long LC013_LC019_ID) {
		super(dbConnection);
		this.LC013_LC019_ID = LC013_LC019_ID;
	}

	public Lc013InFieldPaymentsDAO(String dbConnection, long LC013_LC019_ID, String LC013_PAYMENT_METHOD_NUM,
			String LC013_PAYMENT_AMOUNT, Timestamp LC013_PAYMENT_DATE) {
		super(dbConnection);
		this.LC013_LC019_ID = LC013_LC019_ID;
		this.LC013_PAYMENT_METHOD_NUM = LC013_PAYMENT_METHOD_NUM;
		this.LC013_PAYMENT_AMOUNT = LC013_PAYMENT_AMOUNT;
		this.LC013_PAYMENT_DATE = LC013_PAYMENT_DATE;
	}

	public long getLC013_LC019_ID() {
		return LC013_LC019_ID;
	}

	public void setLC013_LC019_ID(long LC013_LC019_ID) {
		this.LC013_LC019_ID = LC013_LC019_ID;
	}

	public String getLC013_PAYMENT_METHOD_NUM() {
		return Utiles.esNulo(LC013_PAYMENT_METHOD_NUM);
	}

	public void setLC013_PAYMENT_METHOD_NUM(String LC013_PAYMENT_METHOD_NUM) {
		this.LC013_PAYMENT_METHOD_NUM = LC013_PAYMENT_METHOD_NUM;
	}

	public String getLC013_PAYMENT_AMOUNT() {
		return Utiles.esNulo(LC013_PAYMENT_AMOUNT);
	}

	public void setLC013_PAYMENT_AMOUNT(String LC013_PAYMENT_AMOUNT) {
		this.LC013_PAYMENT_AMOUNT = LC013_PAYMENT_AMOUNT;
	}

	public Timestamp getLC013_PAYMENT_DATE() {
		return LC013_PAYMENT_DATE;
	}

	public void setLC013_PAYMENT_DATE(Timestamp LC013_PAYMENT_DATE) {
		this.LC013_PAYMENT_DATE = LC013_PAYMENT_DATE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC013_LC019_ID = r.getLong("LC013_LC019_ID");
			LC013_PAYMENT_METHOD_NUM = r.getString("LC013_PAYMENT_METHOD_NUM");
			LC013_PAYMENT_AMOUNT = r.getString("LC013_PAYMENT_AMOUNT");
			LC013_PAYMENT_DATE = r.getTimestamp("LC013_PAYMENT_DATE");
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
			if (jsonData.has("LC013_LC019_ID")) {
				LC013_LC019_ID = jsonData.getLong("LC013_LC019_ID");
			}

			if (jsonData.has("LC013_PAYMENT_METHOD_NUM")) {
				LC013_PAYMENT_METHOD_NUM = jsonData.getString("LC013_PAYMENT_METHOD_NUM");
			}

			if (jsonData.has("LC013_PAYMENT_AMOUNT")) {
				LC013_PAYMENT_AMOUNT = jsonData.getString("LC013_PAYMENT_AMOUNT");
			}

			if (jsonData.has("LC013_PAYMENT_DATE")) {
				LC013_PAYMENT_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC013_PAYMENT_DATE"));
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

		String[] var = { "LC013_LC019_ID" };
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
				+ " ( LC013_PAYMENT_METHOD_NUM, LC013_PAYMENT_AMOUNT, LC013_PAYMENT_DATE ) Values ( :LC013_PAYMENT_METHOD_NUM, :LC013_PAYMENT_AMOUNT, :LC013_PAYMENT_DATE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC013_LC019_ID, LC013_PAYMENT_METHOD_NUM, LC013_PAYMENT_AMOUNT, LC013_PAYMENT_DATE ) Values ( :LC013_LC019_ID, :LC013_PAYMENT_METHOD_NUM, :LC013_PAYMENT_AMOUNT, :LC013_PAYMENT_DATE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC013_LC019_ID=:LC013_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC013_LC019_ID=:LC013_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC013_LC019_ID=:LC013_LC019_ID," + ALIAS
				+ ".LC013_PAYMENT_METHOD_NUM= :LC013_PAYMENT_METHOD_NUM ," + ALIAS
				+ ".LC013_PAYMENT_AMOUNT= :LC013_PAYMENT_AMOUNT ," + ALIAS + ".LC013_PAYMENT_DATE= :LC013_PAYMENT_DATE "
				+ " where " + ALIAS + ".LC013_LC019_ID=:LC013_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc013InFieldPaymentsBean
	 */
	public Lc013InFieldPaymentsBean toBean() throws RdhiDAOException {
		try {
			Lc013InFieldPaymentsBean obj = new Lc013InFieldPaymentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
