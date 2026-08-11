// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.SignaturesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class SignaturesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "SIGNATURES";
	public static final String ALIAS = "signatures";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int SIGNATURE_ID;
	private int RESPONSE_ID;
	private String SIGNATURE_PATH;
	private String SIGNATURE_FILENAME;
	private String SIGNATURE_DATE;
	private int SIGNATURE_TYPE_ID;

	public SignaturesDAO() {
	}

	public SignaturesDAO(int SIGNATURE_ID, int RESPONSE_ID,
			String SIGNATURE_PATH, String SIGNATURE_FILENAME,
			String SIGNATURE_DATE, int SIGNATURE_TYPE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
		this.SIGNATURE_PATH = SIGNATURE_PATH;
		this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
		this.SIGNATURE_DATE = SIGNATURE_DATE;
		this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
	}

	public int getSIGNATURE_ID() {
		return SIGNATURE_ID;
	}

	public void setSIGNATURE_ID(int SIGNATURE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getSIGNATURE_PATH() {
		return Utiles.esNulo(SIGNATURE_PATH);
	}

	public void setSIGNATURE_PATH(String SIGNATURE_PATH) {
		this.SIGNATURE_PATH = SIGNATURE_PATH;
	}

	public String getSIGNATURE_FILENAME() {
		return Utiles.esNulo(SIGNATURE_FILENAME);
	}

	public void setSIGNATURE_FILENAME(String SIGNATURE_FILENAME) {
		this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
	}

	public String getSIGNATURE_DATE() {
		return Utiles.esNulo(SIGNATURE_DATE);
	}

	public void setSIGNATURE_DATE(String SIGNATURE_DATE) {
		this.SIGNATURE_DATE = SIGNATURE_DATE;
	}

	public int getSIGNATURE_TYPE_ID() {
		return SIGNATURE_TYPE_ID;
	}

	public void setSIGNATURE_TYPE_ID(int SIGNATURE_TYPE_ID) {
		this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SIGNATURE_ID = r.getInt("SIGNATURE_ID");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
			SIGNATURE_PATH = r.getString("SIGNATURE_PATH");
			SIGNATURE_FILENAME = r.getString("SIGNATURE_FILENAME");
			SIGNATURE_DATE = r.getString("SIGNATURE_DATE");
			SIGNATURE_TYPE_ID = r.getInt("SIGNATURE_TYPE_ID");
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
				+ " ( SIGNATURE_ID, RESPONSE_ID, SIGNATURE_PATH, SIGNATURE_FILENAME, SIGNATURE_DATE, SIGNATURE_TYPE_ID ) Values ( '"
				+ this.getSIGNATURE_ID() + "', '" + this.getRESPONSE_ID()
				+ "', '" + escapeString(this.getSIGNATURE_PATH()) + "', '"
				+ escapeString(this.getSIGNATURE_FILENAME()) + "', '"
				+ escapeString(this.getSIGNATURE_DATE()) + "', '"
				+ this.getSIGNATURE_TYPE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SIGNATURE_ID='" + this.getSIGNATURE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SIGNATURE_ID='"
				+ this.getSIGNATURE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SIGNATURE_ID='" + this.getSIGNATURE_ID() + "'," +

		ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'," +

		ALIAS + ".SIGNATURE_PATH='" + escapeString(this.getSIGNATURE_PATH())
				+ "', " +

				ALIAS + ".SIGNATURE_FILENAME='"
				+ escapeString(this.getSIGNATURE_FILENAME()) + "', " +

				ALIAS + ".SIGNATURE_DATE='"
				+ escapeString(this.getSIGNATURE_DATE()) + "', " +

				ALIAS + ".SIGNATURE_TYPE_ID='" + this.getSIGNATURE_TYPE_ID()
				+ "'" +

				" where " + ALIAS + ".SIGNATURE_ID='" + this.getSIGNATURE_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SIGNATURE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".RESPONSE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SIGNATURE_PATH like '%" + filtro + "%' or" + ALIAS
				+ ".SIGNATURE_FILENAME like '%" + filtro + "%' or" + ALIAS
				+ ".SIGNATURE_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".SIGNATURE_TYPE_ID like '%" + filtro + "%' ";
	}

	public SignaturesBean toBean() throws RdhiDAOException {
		try {
			SignaturesBean obj = new SignaturesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
