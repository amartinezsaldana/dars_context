// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc022OficioAttachmentBean;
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

public class Lc022OficioAttachmentDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC022_OFICIO_ATTACHMENT";
	public static final String ALIAS = "lc022_oficio_attachment";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC022_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC022_ID;
	private String LC022_ATT_FILENAME;
	private String LC022_ATT_FILEPATH;
	private long LC022_LC002_ID;

	public Lc022OficioAttachmentDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc022OficioAttachmentDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc022OficioAttachmentDAO(String dbConnection, long LC022_ID, long LC022_LC002_ID) {
		super(dbConnection);
		this.LC022_ID = LC022_ID;
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public Lc022OficioAttachmentDAO(String dbConnection, long LC022_ID, String LC022_ATT_FILENAME,
			String LC022_ATT_FILEPATH, long LC022_LC002_ID) {
		super(dbConnection);
		this.LC022_ID = LC022_ID;
		this.LC022_ATT_FILENAME = LC022_ATT_FILENAME;
		this.LC022_ATT_FILEPATH = LC022_ATT_FILEPATH;
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public long getLC022_ID() {
		return LC022_ID;
	}

	public void setLC022_ID(long LC022_ID) {
		this.LC022_ID = LC022_ID;
	}

	public String getLC022_ATT_FILENAME() {
		return Utiles.esNulo(LC022_ATT_FILENAME);
	}

	public void setLC022_ATT_FILENAME(String LC022_ATT_FILENAME) {
		this.LC022_ATT_FILENAME = LC022_ATT_FILENAME;
	}

	public String getLC022_ATT_FILEPATH() {
		return Utiles.esNulo(LC022_ATT_FILEPATH);
	}

	public void setLC022_ATT_FILEPATH(String LC022_ATT_FILEPATH) {
		this.LC022_ATT_FILEPATH = LC022_ATT_FILEPATH;
	}

	public long getLC022_LC002_ID() {
		return LC022_LC002_ID;
	}

	public void setLC022_LC002_ID(long LC022_LC002_ID) {
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC022_ID = r.getLong("LC022_ID");
			LC022_ATT_FILENAME = r.getString("LC022_ATT_FILENAME");
			LC022_ATT_FILEPATH = r.getString("LC022_ATT_FILEPATH");
			LC022_LC002_ID = r.getLong("LC022_LC002_ID");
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
			if (jsonData.has("LC022_ID")) {
				LC022_ID = jsonData.getLong("LC022_ID");
			}

			if (jsonData.has("LC022_ATT_FILENAME")) {
				LC022_ATT_FILENAME = jsonData.getString("LC022_ATT_FILENAME");
			}

			if (jsonData.has("LC022_ATT_FILEPATH")) {
				LC022_ATT_FILEPATH = jsonData.getString("LC022_ATT_FILEPATH");
			}

			if (jsonData.has("LC022_LC002_ID")) {
				LC022_LC002_ID = jsonData.getLong("LC022_LC002_ID");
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

		String[] var = { "LC022_ID" };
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
				+ " ( LC022_ATT_FILENAME, LC022_ATT_FILEPATH, LC022_LC002_ID ) Values ( :LC022_ATT_FILENAME, :LC022_ATT_FILEPATH, :LC022_LC002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC022_ID, LC022_ATT_FILENAME, LC022_ATT_FILEPATH, LC022_LC002_ID ) Values ( :LC022_ID, :LC022_ATT_FILENAME, :LC022_ATT_FILEPATH, :LC022_LC002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC022_ID=:LC022_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC022_ID=:LC022_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC022_ID=:LC022_ID," + ALIAS
				+ ".LC022_ATT_FILENAME= :LC022_ATT_FILENAME ," + ALIAS + ".LC022_ATT_FILEPATH= :LC022_ATT_FILEPATH ,"
				+ ALIAS + ".LC022_LC002_ID= :LC022_LC002_ID " + " where " + ALIAS + ".LC022_ID=:LC022_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc022OficioAttachmentBean
	 */
	public Lc022OficioAttachmentBean toBean() throws RdhiDAOException {
		try {
			Lc022OficioAttachmentBean obj = new Lc022OficioAttachmentBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
