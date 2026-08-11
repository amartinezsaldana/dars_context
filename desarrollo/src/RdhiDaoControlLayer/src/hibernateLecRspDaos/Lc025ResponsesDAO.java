// Generated 29-may-2019 9:02:57 by Hibernate Tools 3.5.0.Final
package hibernateLecRspDaos;

import java.sql.Timestamp;
import java.util.Date;

import hibernateLecRspBeans.Lc025ResponsesBean;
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

public class Lc025ResponsesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC025_RESPONSES";
	public static final String ALIAS = "lc025_responses";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC025_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC025_ID;
	private long LC025_LC003_ID;
	private Timestamp LC025_RECEPTION_DATE;
	private Date LC025_CREATION_DATE;
	private long LC025_RSP_STATUS_ID;
	private long LC025_RSP_PROC_STATE_ID;
	private long LC025_DATA_TYPE;
	private String LC025_ADDITIONAL_OTHER_INFO;
	private String LC025_ADDITIONAL_CONTACT_INFO;
	private String LC025_FILENAME;
	private String LC025_FILEPATH;
	private long LC025_LC027_ID;
	private long LC025_ETSI_TYPE;

	public Lc025ResponsesDAO() {
		super(DBConstants.DB_CONNECTION_LEC_RSP);
	}

	public Lc025ResponsesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc025ResponsesDAO(String dbConnection, long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE,
			Date LC025_CREATION_DATE, long LC025_DATA_TYPE, String LC025_FILENAME, long LC025_LC027_ID) {
		super(dbConnection);
		this.LC025_ID = LC025_ID;
		this.LC025_LC003_ID = LC025_LC003_ID;
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
		this.LC025_FILENAME = LC025_FILENAME;
		this.LC025_LC027_ID = LC025_LC027_ID;
	}

	public Lc025ResponsesDAO(String dbConnection, long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE,
			Date LC025_CREATION_DATE, long LC025_RSP_STATUS_ID, long LC025_RSP_PROC_STATE_ID, long LC025_DATA_TYPE,
			String LC025_ADDITIONAL_OTHER_INFO, String LC025_ADDITIONAL_CONTACT_INFO, String LC025_FILENAME,
			String LC025_FILEPATH, long LC025_LC027_ID, long LC025_ETSI_TYPE) {
		super(dbConnection);
		this.LC025_ID = LC025_ID;
		this.LC025_LC003_ID = LC025_LC003_ID;
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
		this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
		this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
		this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
		this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
		this.LC025_FILENAME = LC025_FILENAME;
		this.LC025_FILEPATH = LC025_FILEPATH;
		this.LC025_LC027_ID = LC025_LC027_ID;
		this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
	}

	public long getLC025_ID() {
		return LC025_ID;
	}

	public void setLC025_ID(long LC025_ID) {
		this.LC025_ID = LC025_ID;
	}

	public long getLC025_LC003_ID() {
		return LC025_LC003_ID;
	}

	public void setLC025_LC003_ID(long LC025_LC003_ID) {
		this.LC025_LC003_ID = LC025_LC003_ID;
	}

	public Timestamp getLC025_RECEPTION_DATE() {
		return LC025_RECEPTION_DATE;
	}

	public void setLC025_RECEPTION_DATE(Timestamp LC025_RECEPTION_DATE) {
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
	}

	public Date getLC025_CREATION_DATE() {
		return LC025_CREATION_DATE;
	}

	public void setLC025_CREATION_DATE(Date LC025_CREATION_DATE) {
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
	}

	public long getLC025_RSP_STATUS_ID() {
		return LC025_RSP_STATUS_ID;
	}

	public void setLC025_RSP_STATUS_ID(long LC025_RSP_STATUS_ID) {
		this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
	}

	public long getLC025_RSP_PROC_STATE_ID() {
		return LC025_RSP_PROC_STATE_ID;
	}

	public void setLC025_RSP_PROC_STATE_ID(long LC025_RSP_PROC_STATE_ID) {
		this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
	}

	public long getLC025_DATA_TYPE() {
		return LC025_DATA_TYPE;
	}

	public void setLC025_DATA_TYPE(long LC025_DATA_TYPE) {
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
	}

	public String getLC025_ADDITIONAL_OTHER_INFO() {
		return Utiles.esNulo(LC025_ADDITIONAL_OTHER_INFO);
	}

	public void setLC025_ADDITIONAL_OTHER_INFO(String LC025_ADDITIONAL_OTHER_INFO) {
		this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
	}

	public String getLC025_ADDITIONAL_CONTACT_INFO() {
		return Utiles.esNulo(LC025_ADDITIONAL_CONTACT_INFO);
	}

	public void setLC025_ADDITIONAL_CONTACT_INFO(String LC025_ADDITIONAL_CONTACT_INFO) {
		this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
	}

	public String getLC025_FILENAME() {
		return Utiles.esNulo(LC025_FILENAME);
	}

	public void setLC025_FILENAME(String LC025_FILENAME) {
		this.LC025_FILENAME = LC025_FILENAME;
	}

	public String getLC025_FILEPATH() {
		return Utiles.esNulo(LC025_FILEPATH);
	}

	public void setLC025_FILEPATH(String LC025_FILEPATH) {
		this.LC025_FILEPATH = LC025_FILEPATH;
	}

	public long getLC025_LC027_ID() {
		return LC025_LC027_ID;
	}

	public void setLC025_LC027_ID(long LC025_LC027_ID) {
		this.LC025_LC027_ID = LC025_LC027_ID;
	}

	public long getLC025_ETSI_TYPE() {
		return LC025_ETSI_TYPE;
	}

	public void setLC025_ETSI_TYPE(long LC025_ETSI_TYPE) {
		this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC025_ID = r.getLong("LC025_ID");
			LC025_LC003_ID = r.getLong("LC025_LC003_ID");
			LC025_RECEPTION_DATE = r.getTimestamp("LC025_RECEPTION_DATE");
			LC025_CREATION_DATE = r.getDate("LC025_CREATION_DATE");
			LC025_RSP_STATUS_ID = r.getLong("LC025_RSP_STATUS_ID");
			LC025_RSP_PROC_STATE_ID = r.getLong("LC025_RSP_PROC_STATE_ID");
			LC025_DATA_TYPE = r.getLong("LC025_DATA_TYPE");
			LC025_ADDITIONAL_OTHER_INFO = r.getString("LC025_ADDITIONAL_OTHER_INFO");
			LC025_ADDITIONAL_CONTACT_INFO = r.getString("LC025_ADDITIONAL_CONTACT_INFO");
			LC025_FILENAME = r.getString("LC025_FILENAME");
			LC025_FILEPATH = r.getString("LC025_FILEPATH");
			LC025_LC027_ID = r.getLong("LC025_LC027_ID");
			LC025_ETSI_TYPE = r.getLong("LC025_ETSI_TYPE");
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
			if (jsonData.has("LC025_ID")) {
				LC025_ID = jsonData.getLong("LC025_ID");
			}

			if (jsonData.has("LC025_LC003_ID")) {
				LC025_LC003_ID = jsonData.getLong("LC025_LC003_ID");
			}

			if (jsonData.has("LC025_RECEPTION_DATE")) {
				LC025_RECEPTION_DATE = Utiles.parseJSONStringToTimestamp(jsonData.getString("LC025_RECEPTION_DATE"));
			}

			if (jsonData.has("LC025_CREATION_DATE")) {
				LC025_CREATION_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC025_CREATION_DATE"));
			}

			if (jsonData.has("LC025_RSP_STATUS_ID")) {
				LC025_RSP_STATUS_ID = jsonData.getLong("LC025_RSP_STATUS_ID");
			}

			if (jsonData.has("LC025_RSP_PROC_STATE_ID")) {
				LC025_RSP_PROC_STATE_ID = jsonData.getLong("LC025_RSP_PROC_STATE_ID");
			}

			if (jsonData.has("LC025_DATA_TYPE")) {
				LC025_DATA_TYPE = jsonData.getLong("LC025_DATA_TYPE");
			}

			if (jsonData.has("LC025_ADDITIONAL_OTHER_INFO")) {
				LC025_ADDITIONAL_OTHER_INFO = jsonData.getString("LC025_ADDITIONAL_OTHER_INFO");
			}

			if (jsonData.has("LC025_ADDITIONAL_CONTACT_INFO")) {
				LC025_ADDITIONAL_CONTACT_INFO = jsonData.getString("LC025_ADDITIONAL_CONTACT_INFO");
			}

			if (jsonData.has("LC025_FILENAME")) {
				LC025_FILENAME = jsonData.getString("LC025_FILENAME");
			}

			if (jsonData.has("LC025_FILEPATH")) {
				LC025_FILEPATH = jsonData.getString("LC025_FILEPATH");
			}

			if (jsonData.has("LC025_LC027_ID")) {
				LC025_LC027_ID = jsonData.getLong("LC025_LC027_ID");
			}

			if (jsonData.has("LC025_ETSI_TYPE")) {
				LC025_ETSI_TYPE = jsonData.getLong("LC025_ETSI_TYPE");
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

		String[] var = { "LC025_ID" };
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
				+ " ( LC025_LC003_ID, LC025_RECEPTION_DATE, LC025_CREATION_DATE, LC025_RSP_STATUS_ID, LC025_RSP_PROC_STATE_ID, LC025_DATA_TYPE, LC025_ADDITIONAL_OTHER_INFO, LC025_ADDITIONAL_CONTACT_INFO, LC025_FILENAME, LC025_FILEPATH, LC025_LC027_ID, LC025_ETSI_TYPE ) Values ( :LC025_LC003_ID, :LC025_RECEPTION_DATE, :LC025_CREATION_DATE, :LC025_RSP_STATUS_ID, :LC025_RSP_PROC_STATE_ID, :LC025_DATA_TYPE, :LC025_ADDITIONAL_OTHER_INFO, :LC025_ADDITIONAL_CONTACT_INFO, :LC025_FILENAME, :LC025_FILEPATH, :LC025_LC027_ID, :LC025_ETSI_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC025_ID, LC025_LC003_ID, LC025_RECEPTION_DATE, LC025_CREATION_DATE, LC025_RSP_STATUS_ID, LC025_RSP_PROC_STATE_ID, LC025_DATA_TYPE, LC025_ADDITIONAL_OTHER_INFO, LC025_ADDITIONAL_CONTACT_INFO, LC025_FILENAME, LC025_FILEPATH, LC025_LC027_ID, LC025_ETSI_TYPE ) Values ( :LC025_ID, :LC025_LC003_ID, :LC025_RECEPTION_DATE, :LC025_CREATION_DATE, :LC025_RSP_STATUS_ID, :LC025_RSP_PROC_STATE_ID, :LC025_DATA_TYPE, :LC025_ADDITIONAL_OTHER_INFO, :LC025_ADDITIONAL_CONTACT_INFO, :LC025_FILENAME, :LC025_FILEPATH, :LC025_LC027_ID, :LC025_ETSI_TYPE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC025_ID=:LC025_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC025_ID=:LC025_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC025_ID=:LC025_ID," + ALIAS
				+ ".LC025_LC003_ID= :LC025_LC003_ID ," + ALIAS + ".LC025_RECEPTION_DATE= :LC025_RECEPTION_DATE ,"
				+ ALIAS + ".LC025_CREATION_DATE= :LC025_CREATION_DATE ," + ALIAS
				+ ".LC025_RSP_STATUS_ID= :LC025_RSP_STATUS_ID ," + ALIAS
				+ ".LC025_RSP_PROC_STATE_ID= :LC025_RSP_PROC_STATE_ID ," + ALIAS
				+ ".LC025_DATA_TYPE= :LC025_DATA_TYPE ," + ALIAS
				+ ".LC025_ADDITIONAL_OTHER_INFO= :LC025_ADDITIONAL_OTHER_INFO ," + ALIAS
				+ ".LC025_ADDITIONAL_CONTACT_INFO= :LC025_ADDITIONAL_CONTACT_INFO ," + ALIAS
				+ ".LC025_FILENAME= :LC025_FILENAME ," + ALIAS + ".LC025_FILEPATH= :LC025_FILEPATH ," + ALIAS
				+ ".LC025_LC027_ID= :LC025_LC027_ID ," + ALIAS + ".LC025_ETSI_TYPE= :LC025_ETSI_TYPE " + " where "
				+ ALIAS + ".LC025_ID=:LC025_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc025ResponsesBean
	 */
	public Lc025ResponsesBean toBean() throws RdhiDAOException {
		try {
			Lc025ResponsesBean obj = new Lc025ResponsesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
