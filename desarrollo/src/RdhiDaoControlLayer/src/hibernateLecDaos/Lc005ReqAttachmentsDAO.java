// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc005ReqAttachmentsBean;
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

public class Lc005ReqAttachmentsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC005_REQ_ATTACHMENTS";
	public static final String ALIAS = "lc005_req_attachments";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC005_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC005_ID;
	private String LC005_ATT_FILENAME;
	private String LC005_ATT_FILEPATH;
	private long LC005_LC003_ID;

	public Lc005ReqAttachmentsDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc005ReqAttachmentsDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc005ReqAttachmentsDAO(String dbConnection, long LC005_ID, long LC005_LC003_ID) {
		super(dbConnection);
		this.LC005_ID = LC005_ID;
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public Lc005ReqAttachmentsDAO(String dbConnection, long LC005_ID, String LC005_ATT_FILENAME,
			String LC005_ATT_FILEPATH, long LC005_LC003_ID) {
		super(dbConnection);
		this.LC005_ID = LC005_ID;
		this.LC005_ATT_FILENAME = LC005_ATT_FILENAME;
		this.LC005_ATT_FILEPATH = LC005_ATT_FILEPATH;
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public long getLC005_ID() {
		return LC005_ID;
	}

	public void setLC005_ID(long LC005_ID) {
		this.LC005_ID = LC005_ID;
	}

	public String getLC005_ATT_FILENAME() {
		return Utiles.esNulo(LC005_ATT_FILENAME);
	}

	public void setLC005_ATT_FILENAME(String LC005_ATT_FILENAME) {
		this.LC005_ATT_FILENAME = LC005_ATT_FILENAME;
	}

	public String getLC005_ATT_FILEPATH() {
		return Utiles.esNulo(LC005_ATT_FILEPATH);
	}

	public void setLC005_ATT_FILEPATH(String LC005_ATT_FILEPATH) {
		this.LC005_ATT_FILEPATH = LC005_ATT_FILEPATH;
	}

	public long getLC005_LC003_ID() {
		return LC005_LC003_ID;
	}

	public void setLC005_LC003_ID(long LC005_LC003_ID) {
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC005_ID = r.getLong("LC005_ID");
			LC005_ATT_FILENAME = r.getString("LC005_ATT_FILENAME");
			LC005_ATT_FILEPATH = r.getString("LC005_ATT_FILEPATH");
			LC005_LC003_ID = r.getLong("LC005_LC003_ID");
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
			if (jsonData.has("LC005_ID")) {
				LC005_ID = jsonData.getLong("LC005_ID");
			}

			if (jsonData.has("LC005_ATT_FILENAME")) {
				LC005_ATT_FILENAME = jsonData.getString("LC005_ATT_FILENAME");
			}

			if (jsonData.has("LC005_ATT_FILEPATH")) {
				LC005_ATT_FILEPATH = jsonData.getString("LC005_ATT_FILEPATH");
			}

			if (jsonData.has("LC005_LC003_ID")) {
				LC005_LC003_ID = jsonData.getLong("LC005_LC003_ID");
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

		String[] var = { "LC005_ID" };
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
				+ " ( LC005_ATT_FILENAME, LC005_ATT_FILEPATH, LC005_LC003_ID ) Values ( :LC005_ATT_FILENAME, :LC005_ATT_FILEPATH, :LC005_LC003_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC005_ID, LC005_ATT_FILENAME, LC005_ATT_FILEPATH, LC005_LC003_ID ) Values ( :LC005_ID, :LC005_ATT_FILENAME, :LC005_ATT_FILEPATH, :LC005_LC003_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC005_ID=:LC005_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC005_ID=:LC005_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC005_ID=:LC005_ID," + ALIAS
				+ ".LC005_ATT_FILENAME= :LC005_ATT_FILENAME ," + ALIAS + ".LC005_ATT_FILEPATH= :LC005_ATT_FILEPATH ,"
				+ ALIAS + ".LC005_LC003_ID= :LC005_LC003_ID " + " where " + ALIAS + ".LC005_ID=:LC005_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc005ReqAttachmentsBean
	 */
	public Lc005ReqAttachmentsBean toBean() throws RdhiDAOException {
		try {
			Lc005ReqAttachmentsBean obj = new Lc005ReqAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
