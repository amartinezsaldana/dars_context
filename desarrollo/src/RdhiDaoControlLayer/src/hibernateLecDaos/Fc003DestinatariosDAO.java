// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Fc003DestinatariosBean;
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

public class Fc003DestinatariosDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FC003_DESTINATARIOS";
	public static final String ALIAS = "fc003_destinatarios";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FC003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long FC003_ID;
	private long FC003_CSP_ID;
	private long FC003_MC_ID;
	private long FC003_FC001_ID;
	private long FC003_INFO_PATH_ID;
	private long FC003_FC002_ID;

	public Fc003DestinatariosDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Fc003DestinatariosDAO(String dbConnection) {
		super(dbConnection);
	}

	public Fc003DestinatariosDAO(String dbConnection, long FC003_ID, long FC003_FC001_ID, long FC003_INFO_PATH_ID,
			long FC003_FC002_ID) {
		super(dbConnection);
		this.FC003_ID = FC003_ID;
		this.FC003_FC001_ID = FC003_FC001_ID;
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public Fc003DestinatariosDAO(String dbConnection, long FC003_ID, long FC003_CSP_ID, long FC003_MC_ID,
			long FC003_FC001_ID, long FC003_INFO_PATH_ID, long FC003_FC002_ID) {
		super(dbConnection);
		this.FC003_ID = FC003_ID;
		this.FC003_CSP_ID = FC003_CSP_ID;
		this.FC003_MC_ID = FC003_MC_ID;
		this.FC003_FC001_ID = FC003_FC001_ID;
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public long getFC003_ID() {
		return FC003_ID;
	}

	public void setFC003_ID(long FC003_ID) {
		this.FC003_ID = FC003_ID;
	}

	public long getFC003_CSP_ID() {
		return FC003_CSP_ID;
	}

	public void setFC003_CSP_ID(long FC003_CSP_ID) {
		this.FC003_CSP_ID = FC003_CSP_ID;
	}

	public long getFC003_MC_ID() {
		return FC003_MC_ID;
	}

	public void setFC003_MC_ID(long FC003_MC_ID) {
		this.FC003_MC_ID = FC003_MC_ID;
	}

	public long getFC003_FC001_ID() {
		return FC003_FC001_ID;
	}

	public void setFC003_FC001_ID(long FC003_FC001_ID) {
		this.FC003_FC001_ID = FC003_FC001_ID;
	}

	public long getFC003_INFO_PATH_ID() {
		return FC003_INFO_PATH_ID;
	}

	public void setFC003_INFO_PATH_ID(long FC003_INFO_PATH_ID) {
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
	}

	public long getFC003_FC002_ID() {
		return FC003_FC002_ID;
	}

	public void setFC003_FC002_ID(long FC003_FC002_ID) {
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FC003_ID = r.getLong("FC003_ID");
			FC003_CSP_ID = r.getLong("FC003_CSP_ID");
			FC003_MC_ID = r.getLong("FC003_MC_ID");
			FC003_FC001_ID = r.getLong("FC003_FC001_ID");
			FC003_INFO_PATH_ID = r.getLong("FC003_INFO_PATH_ID");
			FC003_FC002_ID = r.getLong("FC003_FC002_ID");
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
			if (jsonData.has("FC003_ID")) {
				FC003_ID = jsonData.getLong("FC003_ID");
			}

			if (jsonData.has("FC003_CSP_ID")) {
				FC003_CSP_ID = jsonData.getLong("FC003_CSP_ID");
			}

			if (jsonData.has("FC003_MC_ID")) {
				FC003_MC_ID = jsonData.getLong("FC003_MC_ID");
			}

			if (jsonData.has("FC003_FC001_ID")) {
				FC003_FC001_ID = jsonData.getLong("FC003_FC001_ID");
			}

			if (jsonData.has("FC003_INFO_PATH_ID")) {
				FC003_INFO_PATH_ID = jsonData.getLong("FC003_INFO_PATH_ID");
			}

			if (jsonData.has("FC003_FC002_ID")) {
				FC003_FC002_ID = jsonData.getLong("FC003_FC002_ID");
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

		String[] var = { "FC003_ID" };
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
				+ " ( FC003_CSP_ID, FC003_MC_ID, FC003_FC001_ID, FC003_INFO_PATH_ID, FC003_FC002_ID ) Values ( :FC003_CSP_ID, :FC003_MC_ID, :FC003_FC001_ID, :FC003_INFO_PATH_ID, :FC003_FC002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( FC003_ID, FC003_CSP_ID, FC003_MC_ID, FC003_FC001_ID, FC003_INFO_PATH_ID, FC003_FC002_ID ) Values ( :FC003_ID, :FC003_CSP_ID, :FC003_MC_ID, :FC003_FC001_ID, :FC003_INFO_PATH_ID, :FC003_FC002_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where FC003_ID=:FC003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".FC003_ID=:FC003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".FC003_ID=:FC003_ID," + ALIAS
				+ ".FC003_CSP_ID= :FC003_CSP_ID ," + ALIAS + ".FC003_MC_ID= :FC003_MC_ID ," + ALIAS
				+ ".FC003_FC001_ID= :FC003_FC001_ID ," + ALIAS + ".FC003_INFO_PATH_ID= :FC003_INFO_PATH_ID ," + ALIAS
				+ ".FC003_FC002_ID= :FC003_FC002_ID " + " where " + ALIAS + ".FC003_ID=:FC003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Fc003DestinatariosBean
	 */
	public Fc003DestinatariosBean toBean() throws RdhiDAOException {
		try {
			Fc003DestinatariosBean obj = new Fc003DestinatariosBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
