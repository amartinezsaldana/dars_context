// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc019InFieldCoreBean;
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

public class Lc019InFieldCoreDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC019_IN_FIELD_CORE";
	public static final String ALIAS = "lc019_in_field_core";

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
	private String LC019_IN_FIELD_VALUE;
	private String LC019_IN_FIELD_SHOW;
	private long LC019_IF_TYPE_PK_ID;

	public Lc019InFieldCoreDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc019InFieldCoreDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc019InFieldCoreDAO(String dbConnection, long LC019_LC003_ID, long LC019_IF_TYPE_PK_ID) {
		super(dbConnection);
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public Lc019InFieldCoreDAO(String dbConnection, long LC019_LC003_ID, String LC019_IN_FIELD_VALUE,
			String LC019_IN_FIELD_SHOW, long LC019_IF_TYPE_PK_ID) {
		super(dbConnection);
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public long getLC019_LC003_ID() {
		return LC019_LC003_ID;
	}

	public void setLC019_LC003_ID(long LC019_LC003_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
	}

	public String getLC019_IN_FIELD_VALUE() {
		return Utiles.esNulo(LC019_IN_FIELD_VALUE);
	}

	public void setLC019_IN_FIELD_VALUE(String LC019_IN_FIELD_VALUE) {
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
	}

	public String getLC019_IN_FIELD_SHOW() {
		return Utiles.esNulo(LC019_IN_FIELD_SHOW);
	}

	public void setLC019_IN_FIELD_SHOW(String LC019_IN_FIELD_SHOW) {
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
	}

	public long getLC019_IF_TYPE_PK_ID() {
		return LC019_IF_TYPE_PK_ID;
	}

	public void setLC019_IF_TYPE_PK_ID(long LC019_IF_TYPE_PK_ID) {
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC019_LC003_ID = r.getLong("LC019_LC003_ID");
			LC019_IN_FIELD_VALUE = r.getString("LC019_IN_FIELD_VALUE");
			LC019_IN_FIELD_SHOW = r.getString("LC019_IN_FIELD_SHOW");
			LC019_IF_TYPE_PK_ID = r.getLong("LC019_IF_TYPE_PK_ID");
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

			if (jsonData.has("LC019_IN_FIELD_VALUE")) {
				LC019_IN_FIELD_VALUE = jsonData.getString("LC019_IN_FIELD_VALUE");
			}

			if (jsonData.has("LC019_IN_FIELD_SHOW")) {
				LC019_IN_FIELD_SHOW = jsonData.getString("LC019_IN_FIELD_SHOW");
			}

			if (jsonData.has("LC019_IF_TYPE_PK_ID")) {
				LC019_IF_TYPE_PK_ID = jsonData.getLong("LC019_IF_TYPE_PK_ID");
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
				+ " ( LC019_IN_FIELD_VALUE, LC019_IN_FIELD_SHOW, LC019_IF_TYPE_PK_ID ) Values ( :LC019_IN_FIELD_VALUE, :LC019_IN_FIELD_SHOW, :LC019_IF_TYPE_PK_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC019_LC003_ID, LC019_IN_FIELD_VALUE, LC019_IN_FIELD_SHOW, LC019_IF_TYPE_PK_ID ) Values ( :LC019_LC003_ID, :LC019_IN_FIELD_VALUE, :LC019_IN_FIELD_SHOW, :LC019_IF_TYPE_PK_ID )";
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
				+ ".LC019_IN_FIELD_VALUE= :LC019_IN_FIELD_VALUE ," + ALIAS
				+ ".LC019_IN_FIELD_SHOW= :LC019_IN_FIELD_SHOW ," + ALIAS + ".LC019_IF_TYPE_PK_ID= :LC019_IF_TYPE_PK_ID "
				+ " where " + ALIAS + ".LC019_LC003_ID=:LC019_LC003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc019InFieldCoreBean
	 */
	public Lc019InFieldCoreBean toBean() throws RdhiDAOException {
		try {
			Lc019InFieldCoreBean obj = new Lc019InFieldCoreBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
