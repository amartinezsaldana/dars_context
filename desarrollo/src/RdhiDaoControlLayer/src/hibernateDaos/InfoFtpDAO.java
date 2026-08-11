// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InfoFtpBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InfoFtpDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INFO_FTP";
	public static final String ALIAS = "info_ftp";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INFO_FTP_ID;
	private String URL_DATA;
	private String PORT_NUMBER;
	private String PROTOCOL;
	private String USER_FTP;
	private String PASS_FTP;
	private String FTP_DESCRIPTION;

	public InfoFtpDAO() {
	}

	public InfoFtpDAO(int INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public InfoFtpDAO(int INFO_FTP_ID, String URL_DATA, String PORT_NUMBER,
			String PROTOCOL, String USER_FTP, String PASS_FTP,
			String FTP_DESCRIPTION) {
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.URL_DATA = URL_DATA;
		this.PORT_NUMBER = PORT_NUMBER;
		this.PROTOCOL = PROTOCOL;
		this.USER_FTP = USER_FTP;
		this.PASS_FTP = PASS_FTP;
		this.FTP_DESCRIPTION = FTP_DESCRIPTION;
	}

	public int getINFO_FTP_ID() {
		return INFO_FTP_ID;
	}

	public void setINFO_FTP_ID(int INFO_FTP_ID) {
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
			INFO_FTP_ID = r.getInt("INFO_FTP_ID");
			URL_DATA = r.getString("URL_DATA");
			PORT_NUMBER = r.getString("PORT_NUMBER");
			PROTOCOL = r.getString("PROTOCOL");
			USER_FTP = r.getString("USER_FTP");
			PASS_FTP = r.getString("PASS_FTP");
			FTP_DESCRIPTION = r.getString("FTP_DESCRIPTION");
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
				+ " ( INFO_FTP_ID, URL_DATA, PORT_NUMBER, PROTOCOL, USER_FTP, PASS_FTP, FTP_DESCRIPTION ) Values ( '"
				+ this.getINFO_FTP_ID() + "', '"
				+ escapeString(this.getURL_DATA()) + "', '"
				+ escapeString(this.getPORT_NUMBER()) + "', '"
				+ escapeString(this.getPROTOCOL()) + "', '"
				+ escapeString(this.getUSER_FTP()) + "', '"
				+ escapeString(this.getPASS_FTP()) + "', '"
				+ escapeString(this.getFTP_DESCRIPTION()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INFO_FTP_ID='" + this.getINFO_FTP_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INFO_FTP_ID='" + this.getINFO_FTP_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INFO_FTP_ID='" + this.getINFO_FTP_ID() + "'," +

		ALIAS + ".URL_DATA='" + escapeString(this.getURL_DATA()) + "', " +

		ALIAS + ".PORT_NUMBER='" + escapeString(this.getPORT_NUMBER()) + "', " +

		ALIAS + ".PROTOCOL='" + escapeString(this.getPROTOCOL()) + "', " +

		ALIAS + ".USER_FTP='" + escapeString(this.getUSER_FTP()) + "', " +

		ALIAS + ".PASS_FTP='" + escapeString(this.getPASS_FTP()) + "', " +

		ALIAS + ".FTP_DESCRIPTION='" + escapeString(this.getFTP_DESCRIPTION())
				+ "' " +

				" where " + ALIAS + ".INFO_FTP_ID='" + this.getINFO_FTP_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INFO_FTP_ID like '%" + filtro + "%' or"
				+ ALIAS + ".URL_DATA like '%" + filtro + "%' or" + ALIAS
				+ ".PORT_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".PROTOCOL like '%" + filtro + "%' or" + ALIAS
				+ ".USER_FTP like '%" + filtro + "%' or" + ALIAS
				+ ".PASS_FTP like '%" + filtro + "%' or" + ALIAS
				+ ".FTP_DESCRIPTION like '%" + filtro + "%' ";
	}

	public InfoFtpBean toBean() throws RdhiDAOException {
		try {
			InfoFtpBean obj = new InfoFtpBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
