// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc004RequestFilesBean;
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

public class Lc004RequestFilesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC004_REQUEST_FILES";
	public static final String ALIAS = "lc004_request_files";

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

	private Lc004RequestFilesDAOID id;
	private String LC004_FILE_NAME;
	private String LC004_FILE_PATH;
	private long LC004_FC001_ID;
	private long LC004_CO001_ID;

	public Lc004RequestFilesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc004RequestFilesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc004RequestFilesDAO(String dbConnection, Lc004RequestFilesDAOID id, long LC004_FC001_ID,
			long LC004_CO001_ID) {
		super(dbConnection);
		this.id = id;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public Lc004RequestFilesDAO(String dbConnection, Lc004RequestFilesDAOID id, String LC004_FILE_NAME,
			String LC004_FILE_PATH, long LC004_FC001_ID, long LC004_CO001_ID) {
		super(dbConnection);
		this.id = id;
		this.LC004_FILE_NAME = LC004_FILE_NAME;
		this.LC004_FILE_PATH = LC004_FILE_PATH;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public Lc004RequestFilesDAOID getId() {
		return id;
	}

	public void setId(Lc004RequestFilesDAOID id) {
		this.id = id;
	}

	public String getLC004_FILE_NAME() {
		return Utiles.esNulo(LC004_FILE_NAME);
	}

	public void setLC004_FILE_NAME(String LC004_FILE_NAME) {
		this.LC004_FILE_NAME = LC004_FILE_NAME;
	}

	public String getLC004_FILE_PATH() {
		return Utiles.esNulo(LC004_FILE_PATH);
	}

	public void setLC004_FILE_PATH(String LC004_FILE_PATH) {
		this.LC004_FILE_PATH = LC004_FILE_PATH;
	}

	public long getLC004_FC001_ID() {
		return LC004_FC001_ID;
	}

	public void setLC004_FC001_ID(long LC004_FC001_ID) {
		this.LC004_FC001_ID = LC004_FC001_ID;
	}

	public long getLC004_CO001_ID() {
		return LC004_CO001_ID;
	}

	public void setLC004_CO001_ID(long LC004_CO001_ID) {
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			id.load(r);
			LC004_FILE_NAME = r.getString("LC004_FILE_NAME");
			LC004_FILE_PATH = r.getString("LC004_FILE_PATH");
			LC004_FC001_ID = r.getLong("LC004_FC001_ID");
			LC004_CO001_ID = r.getLong("LC004_CO001_ID");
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

			if (jsonData.has("LC004_FILE_NAME")) {
				LC004_FILE_NAME = jsonData.getString("LC004_FILE_NAME");
			}

			if (jsonData.has("LC004_FILE_PATH")) {
				LC004_FILE_PATH = jsonData.getString("LC004_FILE_PATH");
			}

			if (jsonData.has("LC004_FC001_ID")) {
				LC004_FC001_ID = jsonData.getLong("LC004_FC001_ID");
			}

			if (jsonData.has("LC004_CO001_ID")) {
				LC004_CO001_ID = jsonData.getLong("LC004_CO001_ID");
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
		namedParameters.addValue("LC004_FILE_NAME", getLC004_FILE_NAME());
		namedParameters.addValue("LC004_FILE_PATH", getLC004_FILE_PATH());
		namedParameters.addValue("LC004_FC001_ID", getLC004_FC001_ID());
		namedParameters.addValue("LC004_CO001_ID", getLC004_CO001_ID());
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
				+ " ( LC004_FILE_NAME, LC004_FILE_PATH, LC004_FC001_ID, LC004_CO001_ID ) Values ( :LC004_FILE_NAME, :LC004_FILE_PATH, :LC004_FC001_ID, :LC004_CO001_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( " + id.getCompositeIdParamsList()
				+ ", LC004_FILE_NAME, LC004_FILE_PATH, LC004_FC001_ID, LC004_CO001_ID ) Values ( "
				+ id.getCompositeIdBindParamsList()
				+ ", :LC004_FILE_NAME, :LC004_FILE_PATH, :LC004_FC001_ID, :LC004_CO001_ID )";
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
				+ ".LC004_FILE_NAME= :LC004_FILE_NAME ," + ALIAS + ".LC004_FILE_PATH= :LC004_FILE_PATH ," + ALIAS
				+ ".LC004_FC001_ID= :LC004_FC001_ID ," + ALIAS + ".LC004_CO001_ID= :LC004_CO001_ID " + " where "
				+ id.getCompositeIdWhereWithAlias() + " ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc004RequestFilesBean
	 */
	public Lc004RequestFilesBean toBean() throws RdhiDAOException {
		try {
			Lc004RequestFilesBean obj = new Lc004RequestFilesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
