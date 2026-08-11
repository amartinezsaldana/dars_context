// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import java.util.Date;

import hibernateLecBeans.Lc001DiligenciasBean;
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

public class Lc001DiligenciasDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC001_DILIGENCIAS";
	public static final String ALIAS = "lc001_diligencias";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC001_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC001_ID;
	private String LC001_DIL_PREV_CODE;
	private long LC001_YEAR;
	private long LC001_AD_H_NODE_ID;
	private Date LC001_CREATION_DATE;
	private long LC001_LC024_ID;

	public Lc001DiligenciasDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc001DiligenciasDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc001DiligenciasDAO(String dbConnection, long LC001_ID, String LC001_DIL_PREV_CODE, long LC001_YEAR,
			long LC001_AD_H_NODE_ID, Date LC001_CREATION_DATE, long LC001_LC024_ID) {
		super(dbConnection);
		this.LC001_ID = LC001_ID;
		this.LC001_DIL_PREV_CODE = LC001_DIL_PREV_CODE;
		this.LC001_YEAR = LC001_YEAR;
		this.LC001_AD_H_NODE_ID = LC001_AD_H_NODE_ID;
		this.LC001_CREATION_DATE = LC001_CREATION_DATE;
		this.LC001_LC024_ID = LC001_LC024_ID;
	}

	public long getLC001_ID() {
		return LC001_ID;
	}

	public void setLC001_ID(long LC001_ID) {
		this.LC001_ID = LC001_ID;
	}

	public String getLC001_DIL_PREV_CODE() {
		return Utiles.esNulo(LC001_DIL_PREV_CODE);
	}

	public void setLC001_DIL_PREV_CODE(String LC001_DIL_PREV_CODE) {
		this.LC001_DIL_PREV_CODE = LC001_DIL_PREV_CODE;
	}

	public long getLC001_YEAR() {
		return LC001_YEAR;
	}

	public void setLC001_YEAR(long LC001_YEAR) {
		this.LC001_YEAR = LC001_YEAR;
	}

	public long getLC001_AD_H_NODE_ID() {
		return LC001_AD_H_NODE_ID;
	}

	public void setLC001_AD_H_NODE_ID(long LC001_AD_H_NODE_ID) {
		this.LC001_AD_H_NODE_ID = LC001_AD_H_NODE_ID;
	}

	public Date getLC001_CREATION_DATE() {
		return LC001_CREATION_DATE;
	}

	public void setLC001_CREATION_DATE(Date LC001_CREATION_DATE) {
		this.LC001_CREATION_DATE = LC001_CREATION_DATE;
	}

	public long getLC001_LC024_ID() {
		return LC001_LC024_ID;
	}

	public void setLC001_LC024_ID(long LC001_LC024_ID) {
		this.LC001_LC024_ID = LC001_LC024_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC001_ID = r.getLong("LC001_ID");
			LC001_DIL_PREV_CODE = r.getString("LC001_DIL_PREV_CODE");
			LC001_YEAR = r.getLong("LC001_YEAR");
			LC001_AD_H_NODE_ID = r.getLong("LC001_AD_H_NODE_ID");
			LC001_CREATION_DATE = r.getDate("LC001_CREATION_DATE");
			LC001_LC024_ID = r.getLong("LC001_LC024_ID");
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
			if (jsonData.has("LC001_ID")) {
				LC001_ID = jsonData.getLong("LC001_ID");
			}

			if (jsonData.has("LC001_DIL_PREV_CODE")) {
				LC001_DIL_PREV_CODE = jsonData.getString("LC001_DIL_PREV_CODE");
			}

			if (jsonData.has("LC001_YEAR")) {
				LC001_YEAR = jsonData.getLong("LC001_YEAR");
			}

			if (jsonData.has("LC001_AD_H_NODE_ID")) {
				LC001_AD_H_NODE_ID = jsonData.getLong("LC001_AD_H_NODE_ID");
			}

			if (jsonData.has("LC001_CREATION_DATE")) {
				LC001_CREATION_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC001_CREATION_DATE"));
			}

			if (jsonData.has("LC001_LC024_ID")) {
				LC001_LC024_ID = jsonData.getLong("LC001_LC024_ID");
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

		String[] var = { "LC001_ID" };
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
				+ " ( LC001_DIL_PREV_CODE, LC001_YEAR, LC001_AD_H_NODE_ID, LC001_CREATION_DATE, LC001_LC024_ID ) Values ( :LC001_DIL_PREV_CODE, :LC001_YEAR, :LC001_AD_H_NODE_ID, :LC001_CREATION_DATE, :LC001_LC024_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC001_ID, LC001_DIL_PREV_CODE, LC001_YEAR, LC001_AD_H_NODE_ID, LC001_CREATION_DATE, LC001_LC024_ID ) Values ( :LC001_ID, :LC001_DIL_PREV_CODE, :LC001_YEAR, :LC001_AD_H_NODE_ID, :LC001_CREATION_DATE, :LC001_LC024_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC001_ID=:LC001_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC001_ID=:LC001_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC001_ID=:LC001_ID," + ALIAS
				+ ".LC001_DIL_PREV_CODE= :LC001_DIL_PREV_CODE ," + ALIAS + ".LC001_YEAR= :LC001_YEAR ," + ALIAS
				+ ".LC001_AD_H_NODE_ID= :LC001_AD_H_NODE_ID ," + ALIAS + ".LC001_CREATION_DATE= :LC001_CREATION_DATE ,"
				+ ALIAS + ".LC001_LC024_ID= :LC001_LC024_ID " + " where " + ALIAS + ".LC001_ID=:LC001_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc001DiligenciasBean
	 */
	public Lc001DiligenciasBean toBean() throws RdhiDAOException {
		try {
			Lc001DiligenciasBean obj = new Lc001DiligenciasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
