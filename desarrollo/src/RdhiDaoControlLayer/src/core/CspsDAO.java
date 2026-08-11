// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CspsBean;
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

public class CspsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CSPS";
	public static final String ALIAS = "csps";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CSP_ID;
	private String CSP_DESC;
	private String CSP_SHOW;
	private String CSP_ALIAS;
	private String CSP_HOST_ALIAS;
	private long CSP_HIDDEN;
	private long CSP_HIDDEN_HI1;
	private long CSP_STANDARD;
	private String CSP_ADDRESS;
	private long CSP_STANDARD_HI1;
	private String CSP_HOST_ALIAS_HI1;

	public CspsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CspsDAO(String dbConnection) {
		super(dbConnection);
	}

	public CspsDAO(String dbConnection, long CSP_ID, String CSP_DESC, long CSP_HIDDEN) {
		super(dbConnection);
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CspsDAO(String dbConnection, long CSP_ID, String CSP_DESC, String CSP_SHOW, String CSP_ALIAS,
			String CSP_HOST_ALIAS, long CSP_HIDDEN, long CSP_HIDDEN_HI1, long CSP_STANDARD, String CSP_ADDRESS,
			long CSP_STANDARD_HI1, String CSP_HOST_ALIAS_HI1) {
		super(dbConnection);
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
		this.CSP_STANDARD = CSP_STANDARD;
		this.CSP_ADDRESS = CSP_ADDRESS;
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCSP_DESC() {
		return Utiles.esNulo(CSP_DESC);
	}

	public void setCSP_DESC(String CSP_DESC) {
		this.CSP_DESC = CSP_DESC;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCSP_ALIAS() {
		return Utiles.esNulo(CSP_ALIAS);
	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}

	public String getCSP_HOST_ALIAS() {
		return Utiles.esNulo(CSP_HOST_ALIAS);
	}

	public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
	}

	public long getCSP_HIDDEN() {
		return CSP_HIDDEN;
	}

	public void setCSP_HIDDEN(long CSP_HIDDEN) {
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public long getCSP_HIDDEN_HI1() {
		return CSP_HIDDEN_HI1;
	}

	public void setCSP_HIDDEN_HI1(long CSP_HIDDEN_HI1) {
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
	}

	public long getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(long CSP_STANDARD) {
		this.CSP_STANDARD = CSP_STANDARD;
	}

	public String getCSP_ADDRESS() {
		return Utiles.esNulo(CSP_ADDRESS);
	}

	public void setCSP_ADDRESS(String CSP_ADDRESS) {
		this.CSP_ADDRESS = CSP_ADDRESS;
	}

	public long getCSP_STANDARD_HI1() {
		return CSP_STANDARD_HI1;
	}

	public void setCSP_STANDARD_HI1(long CSP_STANDARD_HI1) {
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
	}

	public String getCSP_HOST_ALIAS_HI1() {
		return Utiles.esNulo(CSP_HOST_ALIAS_HI1);
	}

	public void setCSP_HOST_ALIAS_HI1(String CSP_HOST_ALIAS_HI1) {
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_ID = r.getLong("CSP_ID");
			CSP_DESC = r.getString("CSP_DESC");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_HOST_ALIAS = r.getString("CSP_HOST_ALIAS");
			CSP_HIDDEN = r.getLong("CSP_HIDDEN");
			CSP_HIDDEN_HI1 = r.getLong("CSP_HIDDEN_HI1");
			CSP_STANDARD = r.getLong("CSP_STANDARD");
			CSP_ADDRESS = r.getString("CSP_ADDRESS");
			CSP_STANDARD_HI1 = r.getLong("CSP_STANDARD_HI1");
			CSP_HOST_ALIAS_HI1 = r.getString("CSP_HOST_ALIAS_HI1");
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
			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("CSP_DESC")) {
				CSP_DESC = jsonData.getString("CSP_DESC");
			}

			if (jsonData.has("CSP_SHOW")) {
				CSP_SHOW = jsonData.getString("CSP_SHOW");
			}

			if (jsonData.has("CSP_ALIAS")) {
				CSP_ALIAS = jsonData.getString("CSP_ALIAS");
			}

			if (jsonData.has("CSP_HOST_ALIAS")) {
				CSP_HOST_ALIAS = jsonData.getString("CSP_HOST_ALIAS");
			}

			if (jsonData.has("CSP_HIDDEN")) {
				CSP_HIDDEN = jsonData.getLong("CSP_HIDDEN");
			}

			if (jsonData.has("CSP_HIDDEN_HI1")) {
				CSP_HIDDEN_HI1 = jsonData.getLong("CSP_HIDDEN_HI1");
			}

			if (jsonData.has("CSP_STANDARD")) {
				CSP_STANDARD = jsonData.getLong("CSP_STANDARD");
			}

			if (jsonData.has("CSP_ADDRESS")) {
				CSP_ADDRESS = jsonData.getString("CSP_ADDRESS");
			}

			if (jsonData.has("CSP_STANDARD_HI1")) {
				CSP_STANDARD_HI1 = jsonData.getLong("CSP_STANDARD_HI1");
			}

			if (jsonData.has("CSP_HOST_ALIAS_HI1")) {
				CSP_HOST_ALIAS_HI1 = jsonData.getString("CSP_HOST_ALIAS_HI1");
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

		String[] var = { "CSP_ID" };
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
				+ " ( CSP_DESC, CSP_SHOW, CSP_ALIAS, CSP_HOST_ALIAS, CSP_HIDDEN, CSP_HIDDEN_HI1, CSP_STANDARD, CSP_ADDRESS, CSP_STANDARD_HI1, CSP_HOST_ALIAS_HI1 ) Values ( :CSP_DESC, :CSP_SHOW, :CSP_ALIAS, :CSP_HOST_ALIAS, :CSP_HIDDEN, :CSP_HIDDEN_HI1, :CSP_STANDARD, :CSP_ADDRESS, :CSP_STANDARD_HI1, :CSP_HOST_ALIAS_HI1 )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CSP_ID, CSP_DESC, CSP_SHOW, CSP_ALIAS, CSP_HOST_ALIAS, CSP_HIDDEN, CSP_HIDDEN_HI1, CSP_STANDARD, CSP_ADDRESS, CSP_STANDARD_HI1, CSP_HOST_ALIAS_HI1 ) Values ( :CSP_ID, :CSP_DESC, :CSP_SHOW, :CSP_ALIAS, :CSP_HOST_ALIAS, :CSP_HIDDEN, :CSP_HIDDEN_HI1, :CSP_STANDARD, :CSP_ADDRESS, :CSP_STANDARD_HI1, :CSP_HOST_ALIAS_HI1 )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CSP_ID=:CSP_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ID=:CSP_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".CSP_ID=:CSP_ID," + ALIAS
				+ ".CSP_DESC= :CSP_DESC ," + ALIAS + ".CSP_SHOW= :CSP_SHOW ," + ALIAS + ".CSP_ALIAS= :CSP_ALIAS ,"
				+ ALIAS + ".CSP_HOST_ALIAS= :CSP_HOST_ALIAS ," + ALIAS + ".CSP_HIDDEN= :CSP_HIDDEN ," + ALIAS
				+ ".CSP_HIDDEN_HI1= :CSP_HIDDEN_HI1 ," + ALIAS + ".CSP_STANDARD= :CSP_STANDARD ," + ALIAS
				+ ".CSP_ADDRESS= :CSP_ADDRESS ," + ALIAS + ".CSP_STANDARD_HI1= :CSP_STANDARD_HI1 ," + ALIAS
				+ ".CSP_HOST_ALIAS_HI1= :CSP_HOST_ALIAS_HI1 " + " where " + ALIAS + ".CSP_ID=:CSP_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CspsBean
	 */
	public CspsBean toBean() throws RdhiDAOException {
		try {
			CspsBean obj = new CspsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
