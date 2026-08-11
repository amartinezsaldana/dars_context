// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Co004ModuleCspConfigBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Co004ModuleCspConfigDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CO004_MODULE_CSP_CONFIG";
	public static final String ALIAS = "co004_module_csp_config";

	public static final String PRIMARY_KEY_COLUMN_NAME = "Id";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private Co004ModuleCspConfigDAOID id;
	private long CO004_HIDDEN;
	private long CO004_CSP_HOST_ID;
	private long CO004_STANDARD;

	public Co004ModuleCspConfigDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Co004ModuleCspConfigDAO(String dbConnection) {
		super(dbConnection);
	}

	public Co004ModuleCspConfigDAO(String dbConnection, Co004ModuleCspConfigDAOID id, long CO004_HIDDEN,
			long CO004_STANDARD) {
		super(dbConnection);
		this.id = id;
		this.CO004_HIDDEN = CO004_HIDDEN;
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public Co004ModuleCspConfigDAO(String dbConnection, Co004ModuleCspConfigDAOID id, long CO004_HIDDEN,
			long CO004_CSP_HOST_ID, long CO004_STANDARD) {
		super(dbConnection);
		this.id = id;
		this.CO004_HIDDEN = CO004_HIDDEN;
		this.CO004_CSP_HOST_ID = CO004_CSP_HOST_ID;
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public Co004ModuleCspConfigDAOID getId() {
		return id;
	}

	public void setId(Co004ModuleCspConfigDAOID id) {
		this.id = id;
	}

	public long getCO004_HIDDEN() {
		return CO004_HIDDEN;
	}

	public void setCO004_HIDDEN(long CO004_HIDDEN) {
		this.CO004_HIDDEN = CO004_HIDDEN;
	}

	public long getCO004_CSP_HOST_ID() {
		return CO004_CSP_HOST_ID;
	}

	public void setCO004_CSP_HOST_ID(long CO004_CSP_HOST_ID) {
		this.CO004_CSP_HOST_ID = CO004_CSP_HOST_ID;
	}

	public long getCO004_STANDARD() {
		return CO004_STANDARD;
	}

	public void setCO004_STANDARD(long CO004_STANDARD) {
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			id.load(r);
			CO004_HIDDEN = r.getLong("CO004_HIDDEN");
			CO004_CSP_HOST_ID = r.getLong("CO004_CSP_HOST_ID");
			CO004_STANDARD = r.getLong("CO004_STANDARD");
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
			id.loadJson(jsonData);

			if (jsonData.has("CO004_HIDDEN")) {
				CO004_HIDDEN = jsonData.getLong("CO004_HIDDEN");
			}

			if (jsonData.has("CO004_CSP_HOST_ID")) {
				CO004_CSP_HOST_ID = jsonData.getLong("CO004_CSP_HOST_ID");
			}

			if (jsonData.has("CO004_STANDARD")) {
				CO004_STANDARD = jsonData.getLong("CO004_STANDARD");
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

		String[] var = id.getCompositePkColumnNames();
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		MapSqlParameterSource namedParameters = id.getCompositeSqlParameterSource();
		namedParameters.addValue("CO004_HIDDEN", getCO004_HIDDEN());
		namedParameters.addValue("CO004_CSP_HOST_ID", getCO004_CSP_HOST_ID());
		namedParameters.addValue("CO004_STANDARD", getCO004_STANDARD());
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
				+ " ( CO004_HIDDEN, CO004_CSP_HOST_ID, CO004_STANDARD ) Values ( :CO004_HIDDEN, :CO004_CSP_HOST_ID, :CO004_STANDARD )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( " + id.getCompositeIdParamsList()
				+ ", CO004_HIDDEN, CO004_CSP_HOST_ID, CO004_STANDARD ) Values ( " + id.getCompositeIdBindParamsList()
				+ ", :CO004_HIDDEN, :CO004_CSP_HOST_ID, :CO004_STANDARD )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where " + id.getCompositeIdWhereWithoutAlias() + " ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + id.getCompositeIdWhereWithAlias()
				+ " ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + id.getCompositeIdUpdateWithoutAlias() + "," + ALIAS
				+ ".CO004_HIDDEN= :CO004_HIDDEN ," + ALIAS + ".CO004_CSP_HOST_ID= :CO004_CSP_HOST_ID ," + ALIAS
				+ ".CO004_STANDARD= :CO004_STANDARD " + " where " + id.getCompositeIdWhereWithAlias() + " ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Co004ModuleCspConfigBean
	 */
	public Co004ModuleCspConfigBean toBean() throws RdhiDAOException {
		try {
			Co004ModuleCspConfigBean obj = new Co004ModuleCspConfigBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
