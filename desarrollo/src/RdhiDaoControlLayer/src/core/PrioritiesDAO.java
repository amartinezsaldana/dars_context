// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrioritiesBean;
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

public class PrioritiesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PRIORITIES";
	public static final String ALIAS = "priorities";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PRIORITY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PRIORITY_ID;
	private String PRIORITY_DESC;
	private String PRIORITY_CODE_XML;

	public PrioritiesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrioritiesDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrioritiesDAO(String dbConnection, long PRIORITY_ID, String PRIORITY_DESC, String PRIORITY_CODE_XML) {
		super(dbConnection);
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public String getPRIORITY_DESC() {
		return Utiles.esNulo(PRIORITY_DESC);
	}

	public void setPRIORITY_DESC(String PRIORITY_DESC) {
		this.PRIORITY_DESC = PRIORITY_DESC;
	}

	public String getPRIORITY_CODE_XML() {
		return Utiles.esNulo(PRIORITY_CODE_XML);
	}

	public void setPRIORITY_CODE_XML(String PRIORITY_CODE_XML) {
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PRIORITY_ID = r.getLong("PRIORITY_ID");
			PRIORITY_DESC = r.getString("PRIORITY_DESC");
			PRIORITY_CODE_XML = r.getString("PRIORITY_CODE_XML");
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
			if (jsonData.has("PRIORITY_ID")) {
				PRIORITY_ID = jsonData.getLong("PRIORITY_ID");
			}

			if (jsonData.has("PRIORITY_DESC")) {
				PRIORITY_DESC = jsonData.getString("PRIORITY_DESC");
			}

			if (jsonData.has("PRIORITY_CODE_XML")) {
				PRIORITY_CODE_XML = jsonData.getString("PRIORITY_CODE_XML");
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

		String[] var = { "PRIORITY_ID" };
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
				+ " ( PRIORITY_DESC, PRIORITY_CODE_XML ) Values ( :PRIORITY_DESC, :PRIORITY_CODE_XML )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PRIORITY_ID, PRIORITY_DESC, PRIORITY_CODE_XML ) Values ( :PRIORITY_ID, :PRIORITY_DESC, :PRIORITY_CODE_XML )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PRIORITY_ID=:PRIORITY_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PRIORITY_ID=:PRIORITY_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PRIORITY_ID=:PRIORITY_ID," + ALIAS
				+ ".PRIORITY_DESC= :PRIORITY_DESC ," + ALIAS + ".PRIORITY_CODE_XML= :PRIORITY_CODE_XML " + " where "
				+ ALIAS + ".PRIORITY_ID=:PRIORITY_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrioritiesBean
	 */
	public PrioritiesBean toBean() throws RdhiDAOException {
		try {
			PrioritiesBean obj = new PrioritiesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
