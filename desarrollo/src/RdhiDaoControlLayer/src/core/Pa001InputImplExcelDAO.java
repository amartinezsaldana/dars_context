// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Pa001InputImplExcelBean;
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

public class Pa001InputImplExcelDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PA001_INPUT_IMPL_EXCEL";
	public static final String ALIAS = "pa001_input_impl_excel";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PA001_INPUT_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PA001_INPUT_TYPE_ID;
	private long PA001_IMPLEMENTS;
	private long PA001_RS001_ID;

	public Pa001InputImplExcelDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Pa001InputImplExcelDAO(String dbConnection) {
		super(dbConnection);
	}

	public Pa001InputImplExcelDAO(String dbConnection, long PA001_INPUT_TYPE_ID, long PA001_RS001_ID) {
		super(dbConnection);
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public Pa001InputImplExcelDAO(String dbConnection, long PA001_INPUT_TYPE_ID, long PA001_IMPLEMENTS,
			long PA001_RS001_ID) {
		super(dbConnection);
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
		this.PA001_IMPLEMENTS = PA001_IMPLEMENTS;
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public long getPA001_INPUT_TYPE_ID() {
		return PA001_INPUT_TYPE_ID;
	}

	public void setPA001_INPUT_TYPE_ID(long PA001_INPUT_TYPE_ID) {
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
	}

	public long getPA001_IMPLEMENTS() {
		return PA001_IMPLEMENTS;
	}

	public void setPA001_IMPLEMENTS(long PA001_IMPLEMENTS) {
		this.PA001_IMPLEMENTS = PA001_IMPLEMENTS;
	}

	public long getPA001_RS001_ID() {
		return PA001_RS001_ID;
	}

	public void setPA001_RS001_ID(long PA001_RS001_ID) {
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PA001_INPUT_TYPE_ID = r.getLong("PA001_INPUT_TYPE_ID");
			PA001_IMPLEMENTS = r.getLong("PA001_IMPLEMENTS");
			PA001_RS001_ID = r.getLong("PA001_RS001_ID");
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
			if (jsonData.has("PA001_INPUT_TYPE_ID")) {
				PA001_INPUT_TYPE_ID = jsonData.getLong("PA001_INPUT_TYPE_ID");
			}

			if (jsonData.has("PA001_IMPLEMENTS")) {
				PA001_IMPLEMENTS = jsonData.getLong("PA001_IMPLEMENTS");
			}

			if (jsonData.has("PA001_RS001_ID")) {
				PA001_RS001_ID = jsonData.getLong("PA001_RS001_ID");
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

		String[] var = { "PA001_INPUT_TYPE_ID" };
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
				+ " ( PA001_IMPLEMENTS, PA001_RS001_ID ) Values ( :PA001_IMPLEMENTS, :PA001_RS001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PA001_INPUT_TYPE_ID, PA001_IMPLEMENTS, PA001_RS001_ID ) Values ( :PA001_INPUT_TYPE_ID, :PA001_IMPLEMENTS, :PA001_RS001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PA001_INPUT_TYPE_ID=:PA001_INPUT_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PA001_INPUT_TYPE_ID=:PA001_INPUT_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PA001_INPUT_TYPE_ID=:PA001_INPUT_TYPE_ID,"
				+ ALIAS + ".PA001_IMPLEMENTS= :PA001_IMPLEMENTS ," + ALIAS + ".PA001_RS001_ID= :PA001_RS001_ID "
				+ " where " + ALIAS + ".PA001_INPUT_TYPE_ID=:PA001_INPUT_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Pa001InputImplExcelBean
	 */
	public Pa001InputImplExcelBean toBean() throws RdhiDAOException {
		try {
			Pa001InputImplExcelBean obj = new Pa001InputImplExcelBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
