// Generated 29-may-2019 9:02:57 by Hibernate Tools 3.5.0.Final
package hibernateLecRspDaos;

import hibernateLecRspBeans.Lc027ResponsesTypesBean;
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

public class Lc027ResponsesTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC027_RESPONSES_TYPES";
	public static final String ALIAS = "lc027_responses_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC027_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC027_ID;
	private String LC027_DESC;
	private long LC027_MODULE_ID;
	private String LC027_SUFFIX_EXTENSION;

	public Lc027ResponsesTypesDAO() {
		super(DBConstants.DB_CONNECTION_LEC_RSP);
	}

	public Lc027ResponsesTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc027ResponsesTypesDAO(String dbConnection, long LC027_ID) {
		super(dbConnection);
		this.LC027_ID = LC027_ID;
	}

	public Lc027ResponsesTypesDAO(String dbConnection, long LC027_ID, String LC027_DESC, long LC027_MODULE_ID,
			String LC027_SUFFIX_EXTENSION) {
		super(dbConnection);
		this.LC027_ID = LC027_ID;
		this.LC027_DESC = LC027_DESC;
		this.LC027_MODULE_ID = LC027_MODULE_ID;
		this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
	}

	public long getLC027_ID() {
		return LC027_ID;
	}

	public void setLC027_ID(long LC027_ID) {
		this.LC027_ID = LC027_ID;
	}

	public String getLC027_DESC() {
		return Utiles.esNulo(LC027_DESC);
	}

	public void setLC027_DESC(String LC027_DESC) {
		this.LC027_DESC = LC027_DESC;
	}

	public long getLC027_MODULE_ID() {
		return LC027_MODULE_ID;
	}

	public void setLC027_MODULE_ID(long LC027_MODULE_ID) {
		this.LC027_MODULE_ID = LC027_MODULE_ID;
	}

	public String getLC027_SUFFIX_EXTENSION() {
		return Utiles.esNulo(LC027_SUFFIX_EXTENSION);
	}

	public void setLC027_SUFFIX_EXTENSION(String LC027_SUFFIX_EXTENSION) {
		this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC027_ID = r.getLong("LC027_ID");
			LC027_DESC = r.getString("LC027_DESC");
			LC027_MODULE_ID = r.getLong("LC027_MODULE_ID");
			LC027_SUFFIX_EXTENSION = r.getString("LC027_SUFFIX_EXTENSION");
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
			if (jsonData.has("LC027_ID")) {
				LC027_ID = jsonData.getLong("LC027_ID");
			}

			if (jsonData.has("LC027_DESC")) {
				LC027_DESC = jsonData.getString("LC027_DESC");
			}

			if (jsonData.has("LC027_MODULE_ID")) {
				LC027_MODULE_ID = jsonData.getLong("LC027_MODULE_ID");
			}

			if (jsonData.has("LC027_SUFFIX_EXTENSION")) {
				LC027_SUFFIX_EXTENSION = jsonData.getString("LC027_SUFFIX_EXTENSION");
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

		String[] var = { "LC027_ID" };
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
				+ " ( LC027_DESC, LC027_MODULE_ID, LC027_SUFFIX_EXTENSION ) Values ( :LC027_DESC, :LC027_MODULE_ID, :LC027_SUFFIX_EXTENSION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC027_ID, LC027_DESC, LC027_MODULE_ID, LC027_SUFFIX_EXTENSION ) Values ( :LC027_ID, :LC027_DESC, :LC027_MODULE_ID, :LC027_SUFFIX_EXTENSION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC027_ID=:LC027_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC027_ID=:LC027_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC027_ID=:LC027_ID," + ALIAS
				+ ".LC027_DESC= :LC027_DESC ," + ALIAS + ".LC027_MODULE_ID= :LC027_MODULE_ID ," + ALIAS
				+ ".LC027_SUFFIX_EXTENSION= :LC027_SUFFIX_EXTENSION " + " where " + ALIAS + ".LC027_ID=:LC027_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc027ResponsesTypesBean
	 */
	public Lc027ResponsesTypesBean toBean() throws RdhiDAOException {
		try {
			Lc027ResponsesTypesBean obj = new Lc027ResponsesTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
