// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InfoFtpBean;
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

public class InfoFtpDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INFO_FTP";
	public static final String ALIAS = "info_ftp";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INFO_FTP_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INFO_FTP_ID;
	private String URL_DATA;
	private String PORT_NUMBER;
	private String PROTOCOL;
	private String USER_FTP;
	private String PASS_FTP;
	private String FTP_DESCRIPTION;

	public InfoFtpDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InfoFtpDAO(String dbConnection) {
		super(dbConnection);
	}

	public InfoFtpDAO(String dbConnection, long INFO_FTP_ID) {
		super(dbConnection);
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public InfoFtpDAO(String dbConnection, long INFO_FTP_ID, String URL_DATA, String PORT_NUMBER, String PROTOCOL,
			String USER_FTP, String PASS_FTP, String FTP_DESCRIPTION) {
		super(dbConnection);
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.URL_DATA = URL_DATA;
		this.PORT_NUMBER = PORT_NUMBER;
		this.PROTOCOL = PROTOCOL;
		this.USER_FTP = USER_FTP;
		this.PASS_FTP = PASS_FTP;
		this.FTP_DESCRIPTION = FTP_DESCRIPTION;
	}

	public long getINFO_FTP_ID() {
		return INFO_FTP_ID;
	}

	public void setINFO_FTP_ID(long INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getURL_DATA() {
		return Utiles.esNulo(URL_DATA);
	}

	public void setURL_DATA(String URL_DATA) {
		this.URL_DATA = URL_DATA;
	}

	public String getPORT_NUMBER() {
		return Utiles.esNulo(PORT_NUMBER);
	}

	public void setPORT_NUMBER(String PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public String getPROTOCOL() {
		return Utiles.esNulo(PROTOCOL);
	}

	public void setPROTOCOL(String PROTOCOL) {
		this.PROTOCOL = PROTOCOL;
	}

	public String getUSER_FTP() {
		return Utiles.esNulo(USER_FTP);
	}

	public void setUSER_FTP(String USER_FTP) {
		this.USER_FTP = USER_FTP;
	}

	public String getPASS_FTP() {
		return Utiles.esNulo(PASS_FTP);
	}

	public void setPASS_FTP(String PASS_FTP) {
		this.PASS_FTP = PASS_FTP;
	}

	public String getFTP_DESCRIPTION() {
		return Utiles.esNulo(FTP_DESCRIPTION);
	}

	public void setFTP_DESCRIPTION(String FTP_DESCRIPTION) {
		this.FTP_DESCRIPTION = FTP_DESCRIPTION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INFO_FTP_ID = r.getLong("INFO_FTP_ID");
			URL_DATA = r.getString("URL_DATA");
			PORT_NUMBER = r.getString("PORT_NUMBER");
			PROTOCOL = r.getString("PROTOCOL");
			USER_FTP = r.getString("USER_FTP");
			PASS_FTP = r.getString("PASS_FTP");
			FTP_DESCRIPTION = r.getString("FTP_DESCRIPTION");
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
			if (jsonData.has("INFO_FTP_ID")) {
				INFO_FTP_ID = jsonData.getLong("INFO_FTP_ID");
			}

			if (jsonData.has("URL_DATA")) {
				URL_DATA = jsonData.getString("URL_DATA");
			}

			if (jsonData.has("PORT_NUMBER")) {
				PORT_NUMBER = jsonData.getString("PORT_NUMBER");
			}

			if (jsonData.has("PROTOCOL")) {
				PROTOCOL = jsonData.getString("PROTOCOL");
			}

			if (jsonData.has("USER_FTP")) {
				USER_FTP = jsonData.getString("USER_FTP");
			}

			if (jsonData.has("PASS_FTP")) {
				PASS_FTP = jsonData.getString("PASS_FTP");
			}

			if (jsonData.has("FTP_DESCRIPTION")) {
				FTP_DESCRIPTION = jsonData.getString("FTP_DESCRIPTION");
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

		String[] var = { "INFO_FTP_ID" };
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
				+ " ( URL_DATA, PORT_NUMBER, PROTOCOL, USER_FTP, PASS_FTP, FTP_DESCRIPTION ) Values ( :URL_DATA, :PORT_NUMBER, :PROTOCOL, :USER_FTP, :PASS_FTP, :FTP_DESCRIPTION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INFO_FTP_ID, URL_DATA, PORT_NUMBER, PROTOCOL, USER_FTP, PASS_FTP, FTP_DESCRIPTION ) Values ( :INFO_FTP_ID, :URL_DATA, :PORT_NUMBER, :PROTOCOL, :USER_FTP, :PASS_FTP, :FTP_DESCRIPTION )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INFO_FTP_ID=:INFO_FTP_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INFO_FTP_ID=:INFO_FTP_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INFO_FTP_ID=:INFO_FTP_ID," + ALIAS
				+ ".URL_DATA= :URL_DATA ," + ALIAS + ".PORT_NUMBER= :PORT_NUMBER ," + ALIAS + ".PROTOCOL= :PROTOCOL ,"
				+ ALIAS + ".USER_FTP= :USER_FTP ," + ALIAS + ".PASS_FTP= :PASS_FTP ," + ALIAS
				+ ".FTP_DESCRIPTION= :FTP_DESCRIPTION " + " where " + ALIAS + ".INFO_FTP_ID=:INFO_FTP_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InfoFtpBean
	 */
	public InfoFtpBean toBean() throws RdhiDAOException {
		try {
			InfoFtpBean obj = new InfoFtpBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
