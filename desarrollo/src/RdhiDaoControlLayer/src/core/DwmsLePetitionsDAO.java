// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.DwmsLePetitionsBean;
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

public class DwmsLePetitionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "DWMS_LE_PETITIONS";
	public static final String ALIAS = "dwms_le_petitions";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LEP_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LEP_ID;
	private long LEP_LE_PK_ID;
	private long LEP_SENT_REQUEST_PK_ID;

	public DwmsLePetitionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public DwmsLePetitionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public DwmsLePetitionsDAO(String dbConnection, long LEP_ID, long LEP_LE_PK_ID, long LEP_SENT_REQUEST_PK_ID) {
		super(dbConnection);
		this.LEP_ID = LEP_ID;
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public long getLEP_ID() {
		return LEP_ID;
	}

	public void setLEP_ID(long LEP_ID) {
		this.LEP_ID = LEP_ID;
	}

	public long getLEP_LE_PK_ID() {
		return LEP_LE_PK_ID;
	}

	public void setLEP_LE_PK_ID(long LEP_LE_PK_ID) {
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
	}

	public long getLEP_SENT_REQUEST_PK_ID() {
		return LEP_SENT_REQUEST_PK_ID;
	}

	public void setLEP_SENT_REQUEST_PK_ID(long LEP_SENT_REQUEST_PK_ID) {
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEP_ID = r.getLong("LEP_ID");
			LEP_LE_PK_ID = r.getLong("LEP_LE_PK_ID");
			LEP_SENT_REQUEST_PK_ID = r.getLong("LEP_SENT_REQUEST_PK_ID");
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
			if (jsonData.has("LEP_ID")) {
				LEP_ID = jsonData.getLong("LEP_ID");
			}

			if (jsonData.has("LEP_LE_PK_ID")) {
				LEP_LE_PK_ID = jsonData.getLong("LEP_LE_PK_ID");
			}

			if (jsonData.has("LEP_SENT_REQUEST_PK_ID")) {
				LEP_SENT_REQUEST_PK_ID = jsonData.getLong("LEP_SENT_REQUEST_PK_ID");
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

		String[] var = { "LEP_ID" };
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
				+ " ( LEP_LE_PK_ID, LEP_SENT_REQUEST_PK_ID ) Values ( :LEP_LE_PK_ID, :LEP_SENT_REQUEST_PK_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LEP_ID, LEP_LE_PK_ID, LEP_SENT_REQUEST_PK_ID ) Values ( :LEP_ID, :LEP_LE_PK_ID, :LEP_SENT_REQUEST_PK_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LEP_ID=:LEP_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LEP_ID=:LEP_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LEP_ID=:LEP_ID," + ALIAS
				+ ".LEP_LE_PK_ID= :LEP_LE_PK_ID ," + ALIAS + ".LEP_SENT_REQUEST_PK_ID= :LEP_SENT_REQUEST_PK_ID "
				+ " where " + ALIAS + ".LEP_ID=:LEP_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return DwmsLePetitionsBean
	 */
	public DwmsLePetitionsBean toBean() throws RdhiDAOException {
		try {
			DwmsLePetitionsBean obj = new DwmsLePetitionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
