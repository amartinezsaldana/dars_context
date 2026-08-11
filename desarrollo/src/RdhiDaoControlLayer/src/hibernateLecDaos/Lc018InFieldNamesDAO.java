// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc018InFieldNamesBean;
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

public class Lc018InFieldNamesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC018_IN_FIELD_NAMES";
	public static final String ALIAS = "lc018_in_field_names";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC019_LC003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC019_LC003_ID;
	private String LC018_SALUTATION;
	private String LC018_FIRSTNAME;
	private String LC018_MIDDLE_NAMES;
	private String LC018_SURNAME;
	private String LC018_SURNAME_PREFIX;
	private String LC018_SURNAME_SUFIX;
	private String LC018_SECOND_SURNAME;
	private String LC018_SECOND_SURNAME_PREFIX;
	private String LC018_SECOND_SURNAME_SUFFIX;

	public Lc018InFieldNamesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc018InFieldNamesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc018InFieldNamesDAO(String dbConnection, long LC019_LC003_ID, String LC018_FIRSTNAME,
			String LC018_SURNAME) {
		super(dbConnection);
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
		this.LC018_SURNAME = LC018_SURNAME;
	}

	public Lc018InFieldNamesDAO(String dbConnection, long LC019_LC003_ID, String LC018_SALUTATION,
			String LC018_FIRSTNAME, String LC018_MIDDLE_NAMES, String LC018_SURNAME, String LC018_SURNAME_PREFIX,
			String LC018_SURNAME_SUFIX, String LC018_SECOND_SURNAME, String LC018_SECOND_SURNAME_PREFIX,
			String LC018_SECOND_SURNAME_SUFFIX) {
		super(dbConnection);
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC018_SALUTATION = LC018_SALUTATION;
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
		this.LC018_MIDDLE_NAMES = LC018_MIDDLE_NAMES;
		this.LC018_SURNAME = LC018_SURNAME;
		this.LC018_SURNAME_PREFIX = LC018_SURNAME_PREFIX;
		this.LC018_SURNAME_SUFIX = LC018_SURNAME_SUFIX;
		this.LC018_SECOND_SURNAME = LC018_SECOND_SURNAME;
		this.LC018_SECOND_SURNAME_PREFIX = LC018_SECOND_SURNAME_PREFIX;
		this.LC018_SECOND_SURNAME_SUFFIX = LC018_SECOND_SURNAME_SUFFIX;
	}

	public long getLC019_LC003_ID() {
		return LC019_LC003_ID;
	}

	public void setLC019_LC003_ID(long LC019_LC003_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
	}

	public String getLC018_SALUTATION() {
		return Utiles.esNulo(LC018_SALUTATION);
	}

	public void setLC018_SALUTATION(String LC018_SALUTATION) {
		this.LC018_SALUTATION = LC018_SALUTATION;
	}

	public String getLC018_FIRSTNAME() {
		return Utiles.esNulo(LC018_FIRSTNAME);
	}

	public void setLC018_FIRSTNAME(String LC018_FIRSTNAME) {
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
	}

	public String getLC018_MIDDLE_NAMES() {
		return Utiles.esNulo(LC018_MIDDLE_NAMES);
	}

	public void setLC018_MIDDLE_NAMES(String LC018_MIDDLE_NAMES) {
		this.LC018_MIDDLE_NAMES = LC018_MIDDLE_NAMES;
	}

	public String getLC018_SURNAME() {
		return Utiles.esNulo(LC018_SURNAME);
	}

	public void setLC018_SURNAME(String LC018_SURNAME) {
		this.LC018_SURNAME = LC018_SURNAME;
	}

	public String getLC018_SURNAME_PREFIX() {
		return Utiles.esNulo(LC018_SURNAME_PREFIX);
	}

	public void setLC018_SURNAME_PREFIX(String LC018_SURNAME_PREFIX) {
		this.LC018_SURNAME_PREFIX = LC018_SURNAME_PREFIX;
	}

	public String getLC018_SURNAME_SUFIX() {
		return Utiles.esNulo(LC018_SURNAME_SUFIX);
	}

	public void setLC018_SURNAME_SUFIX(String LC018_SURNAME_SUFIX) {
		this.LC018_SURNAME_SUFIX = LC018_SURNAME_SUFIX;
	}

	public String getLC018_SECOND_SURNAME() {
		return Utiles.esNulo(LC018_SECOND_SURNAME);
	}

	public void setLC018_SECOND_SURNAME(String LC018_SECOND_SURNAME) {
		this.LC018_SECOND_SURNAME = LC018_SECOND_SURNAME;
	}

	public String getLC018_SECOND_SURNAME_PREFIX() {
		return Utiles.esNulo(LC018_SECOND_SURNAME_PREFIX);
	}

	public void setLC018_SECOND_SURNAME_PREFIX(String LC018_SECOND_SURNAME_PREFIX) {
		this.LC018_SECOND_SURNAME_PREFIX = LC018_SECOND_SURNAME_PREFIX;
	}

	public String getLC018_SECOND_SURNAME_SUFFIX() {
		return Utiles.esNulo(LC018_SECOND_SURNAME_SUFFIX);
	}

	public void setLC018_SECOND_SURNAME_SUFFIX(String LC018_SECOND_SURNAME_SUFFIX) {
		this.LC018_SECOND_SURNAME_SUFFIX = LC018_SECOND_SURNAME_SUFFIX;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC019_LC003_ID = r.getLong("LC019_LC003_ID");
			LC018_SALUTATION = r.getString("LC018_SALUTATION");
			LC018_FIRSTNAME = r.getString("LC018_FIRSTNAME");
			LC018_MIDDLE_NAMES = r.getString("LC018_MIDDLE_NAMES");
			LC018_SURNAME = r.getString("LC018_SURNAME");
			LC018_SURNAME_PREFIX = r.getString("LC018_SURNAME_PREFIX");
			LC018_SURNAME_SUFIX = r.getString("LC018_SURNAME_SUFIX");
			LC018_SECOND_SURNAME = r.getString("LC018_SECOND_SURNAME");
			LC018_SECOND_SURNAME_PREFIX = r.getString("LC018_SECOND_SURNAME_PREFIX");
			LC018_SECOND_SURNAME_SUFFIX = r.getString("LC018_SECOND_SURNAME_SUFFIX");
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
			if (jsonData.has("LC019_LC003_ID")) {
				LC019_LC003_ID = jsonData.getLong("LC019_LC003_ID");
			}

			if (jsonData.has("LC018_SALUTATION")) {
				LC018_SALUTATION = jsonData.getString("LC018_SALUTATION");
			}

			if (jsonData.has("LC018_FIRSTNAME")) {
				LC018_FIRSTNAME = jsonData.getString("LC018_FIRSTNAME");
			}

			if (jsonData.has("LC018_MIDDLE_NAMES")) {
				LC018_MIDDLE_NAMES = jsonData.getString("LC018_MIDDLE_NAMES");
			}

			if (jsonData.has("LC018_SURNAME")) {
				LC018_SURNAME = jsonData.getString("LC018_SURNAME");
			}

			if (jsonData.has("LC018_SURNAME_PREFIX")) {
				LC018_SURNAME_PREFIX = jsonData.getString("LC018_SURNAME_PREFIX");
			}

			if (jsonData.has("LC018_SURNAME_SUFIX")) {
				LC018_SURNAME_SUFIX = jsonData.getString("LC018_SURNAME_SUFIX");
			}

			if (jsonData.has("LC018_SECOND_SURNAME")) {
				LC018_SECOND_SURNAME = jsonData.getString("LC018_SECOND_SURNAME");
			}

			if (jsonData.has("LC018_SECOND_SURNAME_PREFIX")) {
				LC018_SECOND_SURNAME_PREFIX = jsonData.getString("LC018_SECOND_SURNAME_PREFIX");
			}

			if (jsonData.has("LC018_SECOND_SURNAME_SUFFIX")) {
				LC018_SECOND_SURNAME_SUFFIX = jsonData.getString("LC018_SECOND_SURNAME_SUFFIX");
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

		String[] var = { "LC019_LC003_ID" };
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
				+ " ( LC018_SALUTATION, LC018_FIRSTNAME, LC018_MIDDLE_NAMES, LC018_SURNAME, LC018_SURNAME_PREFIX, LC018_SURNAME_SUFIX, LC018_SECOND_SURNAME, LC018_SECOND_SURNAME_PREFIX, LC018_SECOND_SURNAME_SUFFIX ) Values ( :LC018_SALUTATION, :LC018_FIRSTNAME, :LC018_MIDDLE_NAMES, :LC018_SURNAME, :LC018_SURNAME_PREFIX, :LC018_SURNAME_SUFIX, :LC018_SECOND_SURNAME, :LC018_SECOND_SURNAME_PREFIX, :LC018_SECOND_SURNAME_SUFFIX )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC019_LC003_ID, LC018_SALUTATION, LC018_FIRSTNAME, LC018_MIDDLE_NAMES, LC018_SURNAME, LC018_SURNAME_PREFIX, LC018_SURNAME_SUFIX, LC018_SECOND_SURNAME, LC018_SECOND_SURNAME_PREFIX, LC018_SECOND_SURNAME_SUFFIX ) Values ( :LC019_LC003_ID, :LC018_SALUTATION, :LC018_FIRSTNAME, :LC018_MIDDLE_NAMES, :LC018_SURNAME, :LC018_SURNAME_PREFIX, :LC018_SURNAME_SUFIX, :LC018_SECOND_SURNAME, :LC018_SECOND_SURNAME_PREFIX, :LC018_SECOND_SURNAME_SUFFIX )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC019_LC003_ID=:LC019_LC003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC019_LC003_ID=:LC019_LC003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC019_LC003_ID=:LC019_LC003_ID," + ALIAS
				+ ".LC018_SALUTATION= :LC018_SALUTATION ," + ALIAS + ".LC018_FIRSTNAME= :LC018_FIRSTNAME ," + ALIAS
				+ ".LC018_MIDDLE_NAMES= :LC018_MIDDLE_NAMES ," + ALIAS + ".LC018_SURNAME= :LC018_SURNAME ," + ALIAS
				+ ".LC018_SURNAME_PREFIX= :LC018_SURNAME_PREFIX ," + ALIAS
				+ ".LC018_SURNAME_SUFIX= :LC018_SURNAME_SUFIX ," + ALIAS
				+ ".LC018_SECOND_SURNAME= :LC018_SECOND_SURNAME ," + ALIAS
				+ ".LC018_SECOND_SURNAME_PREFIX= :LC018_SECOND_SURNAME_PREFIX ," + ALIAS
				+ ".LC018_SECOND_SURNAME_SUFFIX= :LC018_SECOND_SURNAME_SUFFIX " + " where " + ALIAS
				+ ".LC019_LC003_ID=:LC019_LC003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc018InFieldNamesBean
	 */
	public Lc018InFieldNamesBean toBean() throws RdhiDAOException {
		try {
			Lc018InFieldNamesBean obj = new Lc018InFieldNamesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
