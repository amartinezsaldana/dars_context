// Generated 29-may-2019 9:02:57 by Hibernate Tools 3.5.0.Final
package hibernateLecRspDaos;

import hibernateLecRspBeans.Lc026ResponseAttachmentsBean;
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

public class Lc026ResponseAttachmentsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC026_RESPONSE_ATTACHMENTS";
	public static final String ALIAS = "lc026_response_attachments";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC026_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC026_ID;
	private long LC026_LC025_ID;
	private String LC026_ATTACHMENT_PATH;
	private String LC026_ATTACHMENT_FILE_NAME;

	public Lc026ResponseAttachmentsDAO() {
		super(DBConstants.DB_CONNECTION_LEC_RSP);
	}

	public Lc026ResponseAttachmentsDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc026ResponseAttachmentsDAO(String dbConnection, long LC026_ID, long LC026_LC025_ID) {
		super(dbConnection);
		this.LC026_ID = LC026_ID;
		this.LC026_LC025_ID = LC026_LC025_ID;
	}

	public Lc026ResponseAttachmentsDAO(String dbConnection, long LC026_ID, long LC026_LC025_ID,
			String LC026_ATTACHMENT_PATH, String LC026_ATTACHMENT_FILE_NAME) {
		super(dbConnection);
		this.LC026_ID = LC026_ID;
		this.LC026_LC025_ID = LC026_LC025_ID;
		this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
		this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
	}

	public long getLC026_ID() {
		return LC026_ID;
	}

	public void setLC026_ID(long LC026_ID) {
		this.LC026_ID = LC026_ID;
	}

	public long getLC026_LC025_ID() {
		return LC026_LC025_ID;
	}

	public void setLC026_LC025_ID(long LC026_LC025_ID) {
		this.LC026_LC025_ID = LC026_LC025_ID;
	}

	public String getLC026_ATTACHMENT_PATH() {
		return Utiles.esNulo(LC026_ATTACHMENT_PATH);
	}

	public void setLC026_ATTACHMENT_PATH(String LC026_ATTACHMENT_PATH) {
		this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
	}

	public String getLC026_ATTACHMENT_FILE_NAME() {
		return Utiles.esNulo(LC026_ATTACHMENT_FILE_NAME);
	}

	public void setLC026_ATTACHMENT_FILE_NAME(String LC026_ATTACHMENT_FILE_NAME) {
		this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC026_ID = r.getLong("LC026_ID");
			LC026_LC025_ID = r.getLong("LC026_LC025_ID");
			LC026_ATTACHMENT_PATH = r.getString("LC026_ATTACHMENT_PATH");
			LC026_ATTACHMENT_FILE_NAME = r.getString("LC026_ATTACHMENT_FILE_NAME");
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
			if (jsonData.has("LC026_ID")) {
				LC026_ID = jsonData.getLong("LC026_ID");
			}

			if (jsonData.has("LC026_LC025_ID")) {
				LC026_LC025_ID = jsonData.getLong("LC026_LC025_ID");
			}

			if (jsonData.has("LC026_ATTACHMENT_PATH")) {
				LC026_ATTACHMENT_PATH = jsonData.getString("LC026_ATTACHMENT_PATH");
			}

			if (jsonData.has("LC026_ATTACHMENT_FILE_NAME")) {
				LC026_ATTACHMENT_FILE_NAME = jsonData.getString("LC026_ATTACHMENT_FILE_NAME");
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

		String[] var = { "LC026_ID" };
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
				+ " ( LC026_LC025_ID, LC026_ATTACHMENT_PATH, LC026_ATTACHMENT_FILE_NAME ) Values ( :LC026_LC025_ID, :LC026_ATTACHMENT_PATH, :LC026_ATTACHMENT_FILE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC026_ID, LC026_LC025_ID, LC026_ATTACHMENT_PATH, LC026_ATTACHMENT_FILE_NAME ) Values ( :LC026_ID, :LC026_LC025_ID, :LC026_ATTACHMENT_PATH, :LC026_ATTACHMENT_FILE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC026_ID=:LC026_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC026_ID=:LC026_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC026_ID=:LC026_ID," + ALIAS
				+ ".LC026_LC025_ID= :LC026_LC025_ID ," + ALIAS + ".LC026_ATTACHMENT_PATH= :LC026_ATTACHMENT_PATH ,"
				+ ALIAS + ".LC026_ATTACHMENT_FILE_NAME= :LC026_ATTACHMENT_FILE_NAME " + " where " + ALIAS
				+ ".LC026_ID=:LC026_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc026ResponseAttachmentsBean
	 */
	public Lc026ResponseAttachmentsBean toBean() throws RdhiDAOException {
		try {
			Lc026ResponseAttachmentsBean obj = new Lc026ResponseAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
