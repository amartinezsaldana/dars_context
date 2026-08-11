// Generated 21-oct-2019 17:17:37 by Hibernate Tools 4.0.1.Final
package hibernateDaos;

import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateBeans.Li500RequestFilesBean;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Li500RequestFilesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LI500_REQUEST_FILES";
	public static final String ALIAS = "li500_request_files";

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

	private Li500RequestFilesDAOID id;
	private String LI500_FILE_NAME;
	private String LI500_FILE_PATH;
	private long LI500_FC001_ID;
	private long LI500_CO001_ID;

	public Li500RequestFilesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Li500RequestFilesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Li500RequestFilesDAO(String dbConnection, Li500RequestFilesDAOID id, long LI500_FC001_ID,
			long LI500_CO001_ID) {
		super(dbConnection);
		this.id = id;
		this.LI500_FC001_ID = LI500_FC001_ID;
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public Li500RequestFilesDAO(String dbConnection, Li500RequestFilesDAOID id, String LI500_FILE_NAME,
			String LI500_FILE_PATH, long LI500_FC001_ID, long LI500_CO001_ID) {
		super(dbConnection);
		this.id = id;
		this.LI500_FILE_NAME = LI500_FILE_NAME;
		this.LI500_FILE_PATH = LI500_FILE_PATH;
		this.LI500_FC001_ID = LI500_FC001_ID;
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public Li500RequestFilesDAOID getId() {
		return id;
	}

	public void setId(Li500RequestFilesDAOID id) {
		this.id = id;
	}

	public String getLI500_FILE_NAME() {
		return Utiles.esNulo(LI500_FILE_NAME);
	}

	public void setLI500_FILE_NAME(String LI500_FILE_NAME) {
		this.LI500_FILE_NAME = LI500_FILE_NAME;
	}

	public String getLI500_FILE_PATH() {
		return Utiles.esNulo(LI500_FILE_PATH);
	}

	public void setLI500_FILE_PATH(String LI500_FILE_PATH) {
		this.LI500_FILE_PATH = LI500_FILE_PATH;
	}

	public long getLI500_FC001_ID() {
		return LI500_FC001_ID;
	}

	public void setLI500_FC001_ID(long LI500_FC001_ID) {
		this.LI500_FC001_ID = LI500_FC001_ID;
	}

	public long getLI500_CO001_ID() {
		return LI500_CO001_ID;
	}

	public void setLI500_CO001_ID(long LI500_CO001_ID) {
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			id.load(r);
			LI500_FILE_NAME = r.getString("LI500_FILE_NAME");
			LI500_FILE_PATH = r.getString("LI500_FILE_PATH");
			LI500_FC001_ID = r.getLong("LI500_FC001_ID");
			LI500_CO001_ID = r.getLong("LI500_CO001_ID");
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

			if (jsonData.has("LI500_FILE_NAME")) {
				LI500_FILE_NAME = jsonData.getString("LI500_FILE_NAME");
			}

			if (jsonData.has("LI500_FILE_PATH")) {
				LI500_FILE_PATH = jsonData.getString("LI500_FILE_PATH");
			}

			if (jsonData.has("LI500_FC001_ID")) {
				LI500_FC001_ID = jsonData.getLong("LI500_FC001_ID");
			}

			if (jsonData.has("LI500_CO001_ID")) {
				LI500_CO001_ID = jsonData.getLong("LI500_CO001_ID");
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
		namedParameters.addValue("LI500_FILE_NAME", getLI500_FILE_NAME());
		namedParameters.addValue("LI500_FILE_PATH", getLI500_FILE_PATH());
		namedParameters.addValue("LI500_FC001_ID", getLI500_FC001_ID());
		namedParameters.addValue("LI500_CO001_ID", getLI500_CO001_ID());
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
				+ " ( LI500_FILE_NAME, LI500_FILE_PATH, LI500_FC001_ID, LI500_CO001_ID ) Values ( :LI500_FILE_NAME, :LI500_FILE_PATH, :LI500_FC001_ID, :LI500_CO001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( " + id.getCompositeIdParamsList()
				+ ", LI500_FILE_NAME, LI500_FILE_PATH, LI500_FC001_ID, LI500_CO001_ID ) Values ( "
				+ id.getCompositeIdBindParamsList()
				+ ", :LI500_FILE_NAME, :LI500_FILE_PATH, :LI500_FC001_ID, :LI500_CO001_ID )";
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
				+ ".LI500_FILE_NAME= :LI500_FILE_NAME ," + ALIAS + ".LI500_FILE_PATH= :LI500_FILE_PATH ," + ALIAS
				+ ".LI500_FC001_ID= :LI500_FC001_ID ," + ALIAS + ".LI500_CO001_ID= :LI500_CO001_ID " + " where "
				+ id.getCompositeIdWhereWithAlias() + " ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Li500RequestFilesBean
	 */
	public Li500RequestFilesBean toBean() throws RdhiDAOException {
		try {
			Li500RequestFilesBean obj = new Li500RequestFilesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
