// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc011InFieldBean;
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

public class Lc011InFieldDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC011_IN_FIELD";
	public static final String ALIAS = "lc011_in_field";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC011_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC011_LC019_ID;
	private String LC011_VALUE;

	public Lc011InFieldDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc011InFieldDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc011InFieldDAO(String dbConnection, long LC011_LC019_ID) {
		super(dbConnection);
		this.LC011_LC019_ID = LC011_LC019_ID;
	}

	public Lc011InFieldDAO(String dbConnection, long LC011_LC019_ID, String LC011_VALUE) {
		super(dbConnection);
		this.LC011_LC019_ID = LC011_LC019_ID;
		this.LC011_VALUE = LC011_VALUE;
	}

	public long getLC011_LC019_ID() {
		return LC011_LC019_ID;
	}

	public void setLC011_LC019_ID(long LC011_LC019_ID) {
		this.LC011_LC019_ID = LC011_LC019_ID;
	}

	public String getLC011_VALUE() {
		return Utiles.esNulo(LC011_VALUE);
	}

	public void setLC011_VALUE(String LC011_VALUE) {
		this.LC011_VALUE = LC011_VALUE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC011_LC019_ID = r.getLong("LC011_LC019_ID");
			LC011_VALUE = r.getString("LC011_VALUE");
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
			if (jsonData.has("LC011_LC019_ID")) {
				LC011_LC019_ID = jsonData.getLong("LC011_LC019_ID");
			}

			if (jsonData.has("LC011_VALUE")) {
				LC011_VALUE = jsonData.getString("LC011_VALUE");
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

		String[] var = { "LC011_LC019_ID" };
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
		insert = "Insert into " + TABLA + " ( LC011_VALUE ) Values ( :LC011_VALUE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( LC011_LC019_ID, LC011_VALUE ) Values ( :LC011_LC019_ID, :LC011_VALUE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC011_LC019_ID=:LC011_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC011_LC019_ID=:LC011_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC011_LC019_ID=:LC011_LC019_ID," + ALIAS
				+ ".LC011_VALUE= :LC011_VALUE " + " where " + ALIAS + ".LC011_LC019_ID=:LC011_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc011InFieldBean
	 */
	public Lc011InFieldBean toBean() throws RdhiDAOException {
		try {
			Lc011InFieldBean obj = new Lc011InFieldBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
