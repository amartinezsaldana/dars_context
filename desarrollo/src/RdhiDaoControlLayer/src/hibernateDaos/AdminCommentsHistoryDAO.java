// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AdminCommentsHistoryBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AdminCommentsHistoryDAO extends AbstractRdhiDAO {

	public static final String TABLA = "ADMIN_COMMENTS_HISTORY";
	public static final String ALIAS = "admin_comments_history";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ADM_COMMENT_ID;
	private int SENT_REQUEST_PK_ID;
	private String USER_NAME;
	private String COMMENT_TEXT;
	private String CREATION_DATE;

	public AdminCommentsHistoryDAO() {
	}

	public AdminCommentsHistoryDAO(int ADM_COMMENT_ID, int SENT_REQUEST_PK_ID,
			String USER_NAME, String COMMENT_TEXT, String CREATION_DATE) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.USER_NAME = USER_NAME;
		this.COMMENT_TEXT = COMMENT_TEXT;
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getADM_COMMENT_ID() {
		return ADM_COMMENT_ID;
	}

	public void setADM_COMMENT_ID(int ADM_COMMENT_ID) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
	}

	public int getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;
	}

	public void setSENT_REQUEST_PK_ID(int SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCOMMENT_TEXT() {
		return Utiles.esNulo(COMMENT_TEXT);
	}

	public void setCOMMENT_TEXT(String COMMENT_TEXT) {
		this.COMMENT_TEXT = COMMENT_TEXT;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ADM_COMMENT_ID = r.getInt("ADM_COMMENT_ID");
			SENT_REQUEST_PK_ID = r.getInt("SENT_REQUEST_PK_ID");
			USER_NAME = r.getString("USER_NAME");
			COMMENT_TEXT = r.getString("COMMENT_TEXT");
			CREATION_DATE = r.getString("CREATION_DATE");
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
				+ " ( ADM_COMMENT_ID, SENT_REQUEST_PK_ID, USER_NAME, COMMENT_TEXT, CREATION_DATE ) Values ( '"
				+ this.getADM_COMMENT_ID() + "', '"
				+ this.getSENT_REQUEST_PK_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getCOMMENT_TEXT()) + "', '"
				+ escapeString(this.getCREATION_DATE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ADM_COMMENT_ID='" + this.getADM_COMMENT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ADM_COMMENT_ID='"
				+ this.getADM_COMMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ADM_COMMENT_ID='" + this.getADM_COMMENT_ID() + "'," +

		ALIAS + ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".COMMENT_TEXT='" + escapeString(this.getCOMMENT_TEXT())
				+ "', " +

				ALIAS + ".CREATION_DATE='"
				+ escapeString(this.getCREATION_DATE()) + "' " +

				" where " + ALIAS + ".ADM_COMMENT_ID='"
				+ this.getADM_COMMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ADM_COMMENT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".SENT_REQUEST_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENT_TEXT like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_DATE like '%" + filtro + "%' ";
	}

	public AdminCommentsHistoryBean toBean() throws RdhiDAOException {
		try {
			AdminCommentsHistoryBean obj = new AdminCommentsHistoryBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
