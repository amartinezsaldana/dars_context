// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import java.util.Date;

import hibernateBeans.AccessLogBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AccessLogDAO extends AbstractRdhiDAO {

	public static final String TABLA = "ACCESS_LOG";
	public static final String ALIAS = "access_log";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ACCESS_LOG_ID;
	private int SILC_USER_ID;
	private String ACCESS_IP;
	private Date ACCESS_DATE_TIME;

	public AccessLogDAO() {
	}

	public AccessLogDAO(int ACCESS_LOG_ID, int SILC_USER_ID,
			Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public AccessLogDAO(int ACCESS_LOG_ID, int SILC_USER_ID, String ACCESS_IP,
			Date ACCESS_DATE_TIME) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
		this.SILC_USER_ID = SILC_USER_ID;
		this.ACCESS_IP = ACCESS_IP;
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public int getACCESS_LOG_ID() {
		return ACCESS_LOG_ID;
	}

	public void setACCESS_LOG_ID(int ACCESS_LOG_ID) {
		this.ACCESS_LOG_ID = ACCESS_LOG_ID;
	}

	public int getSILC_USER_ID() {
		return SILC_USER_ID;
	}

	public void setSILC_USER_ID(int SILC_USER_ID) {
		this.SILC_USER_ID = SILC_USER_ID;
	}

	public String getACCESS_IP() {
		return Utiles.esNulo(ACCESS_IP);
	}

	public void setACCESS_IP(String ACCESS_IP) {
		this.ACCESS_IP = ACCESS_IP;
	}

	public Date getACCESS_DATE_TIME() {
		return ACCESS_DATE_TIME;
	}

	public void setACCESS_DATE_TIME(Date ACCESS_DATE_TIME) {
		this.ACCESS_DATE_TIME = ACCESS_DATE_TIME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ACCESS_LOG_ID = r.getInt("ACCESS_LOG_ID");
			SILC_USER_ID = r.getInt("SILC_USER_ID");
			ACCESS_IP = r.getString("ACCESS_IP");
			ACCESS_DATE_TIME = r.getDate("ACCESS_DATE_TIME");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( ACCESS_LOG_ID, SILC_USER_ID, ACCESS_IP, ACCESS_DATE_TIME ) Values ( '"
				+ this.getACCESS_LOG_ID() + "', '" + this.getSILC_USER_ID()
				+ "', '" + escapeString(this.getACCESS_IP()) + "', "
				+ Utiles.insertDateOracle(this.getACCESS_DATE_TIME()) + " )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ACCESS_LOG_ID='" + this.getACCESS_LOG_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ACCESS_LOG_ID='"
				+ this.getACCESS_LOG_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ACCESS_LOG_ID='" + this.getACCESS_LOG_ID() + "'," +

		ALIAS + ".SILC_USER_ID='" + this.getSILC_USER_ID() + "'," +

		ALIAS + ".ACCESS_IP='" + escapeString(this.getACCESS_IP()) + "', " +

		ALIAS + ".ACCESS_DATE_TIME='" + this.getACCESS_DATE_TIME() + "'" +

		" where " + ALIAS + ".ACCESS_LOG_ID='" + this.getACCESS_LOG_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ACCESS_LOG_ID like '%" + filtro + "%' or"
				+ ALIAS + ".SILC_USER_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ACCESS_IP like '%" + filtro + "%' or" + ALIAS
				+ ".ACCESS_DATE_TIME like '%" + filtro + "%' ";
	}

	public AccessLogBean toBean() throws RdhiDAOException {
		try {
			AccessLogBean obj = new AccessLogBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
