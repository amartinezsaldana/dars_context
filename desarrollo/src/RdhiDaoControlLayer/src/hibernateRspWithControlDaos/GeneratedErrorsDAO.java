// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.GeneratedErrorsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class GeneratedErrorsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "GENERATED_ERRORS";
	public static final String ALIAS = "generated_errors";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int GENERATED_ERROR_ID;
	private String GENERATED_ERROR_INFO;
	private String GENERATED_ERROR_CONTACT_INFO;
	private String GENERATED_ERROR_DATE;
	private int GENERATED_ERROR_TYPE_ID;
	private String GENERATED_ERROR_FILENAME;
	private int RESPONSE_ID;

	public GeneratedErrorsDAO() {
	}

	public GeneratedErrorsDAO(int GENERATED_ERROR_ID,
			String GENERATED_ERROR_INFO, String GENERATED_ERROR_DATE,
			int GENERATED_ERROR_TYPE_ID, String GENERATED_ERROR_FILENAME,
			int RESPONSE_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public GeneratedErrorsDAO(int GENERATED_ERROR_ID,
			String GENERATED_ERROR_INFO, String GENERATED_ERROR_CONTACT_INFO,
			String GENERATED_ERROR_DATE, int GENERATED_ERROR_TYPE_ID,
			String GENERATED_ERROR_FILENAME, int RESPONSE_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
		this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getGENERATED_ERROR_ID() {
		return GENERATED_ERROR_ID;
	}

	public void setGENERATED_ERROR_ID(int GENERATED_ERROR_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
	}

	public String getGENERATED_ERROR_INFO() {
		return Utiles.esNulo(GENERATED_ERROR_INFO);
	}

	public void setGENERATED_ERROR_INFO(String GENERATED_ERROR_INFO) {
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
	}

	public String getGENERATED_ERROR_CONTACT_INFO() {
		return Utiles.esNulo(GENERATED_ERROR_CONTACT_INFO);
	}

	public void setGENERATED_ERROR_CONTACT_INFO(
			String GENERATED_ERROR_CONTACT_INFO) {
		this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
	}

	public String getGENERATED_ERROR_DATE() {
		return Utiles.esNulo(GENERATED_ERROR_DATE);
	}

	public void setGENERATED_ERROR_DATE(String GENERATED_ERROR_DATE) {
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
	}

	public int getGENERATED_ERROR_TYPE_ID() {
		return GENERATED_ERROR_TYPE_ID;
	}

	public void setGENERATED_ERROR_TYPE_ID(int GENERATED_ERROR_TYPE_ID) {
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
	}

	public String getGENERATED_ERROR_FILENAME() {
		return Utiles.esNulo(GENERATED_ERROR_FILENAME);
	}

	public void setGENERATED_ERROR_FILENAME(String GENERATED_ERROR_FILENAME) {
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			GENERATED_ERROR_ID = r.getInt("GENERATED_ERROR_ID");
			GENERATED_ERROR_INFO = r.getString("GENERATED_ERROR_INFO");
			GENERATED_ERROR_CONTACT_INFO = r
					.getString("GENERATED_ERROR_CONTACT_INFO");
			GENERATED_ERROR_DATE = r.getString("GENERATED_ERROR_DATE");
			GENERATED_ERROR_TYPE_ID = r.getInt("GENERATED_ERROR_TYPE_ID");
			GENERATED_ERROR_FILENAME = r.getString("GENERATED_ERROR_FILENAME");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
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
				+ " ( GENERATED_ERROR_ID, GENERATED_ERROR_INFO, GENERATED_ERROR_CONTACT_INFO, GENERATED_ERROR_DATE, GENERATED_ERROR_TYPE_ID, GENERATED_ERROR_FILENAME, RESPONSE_ID ) Values ( '"
				+ this.getGENERATED_ERROR_ID() + "', '"
				+ escapeString(this.getGENERATED_ERROR_INFO()) + "', '"
				+ escapeString(this.getGENERATED_ERROR_CONTACT_INFO()) + "', '"
				+ escapeString(this.getGENERATED_ERROR_DATE()) + "', '"
				+ this.getGENERATED_ERROR_TYPE_ID() + "', '"
				+ escapeString(this.getGENERATED_ERROR_FILENAME()) + "', '"
				+ this.getRESPONSE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".GENERATED_ERROR_ID='" + this.getGENERATED_ERROR_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".GENERATED_ERROR_ID='"
				+ this.getGENERATED_ERROR_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".GENERATED_ERROR_ID='" + this.getGENERATED_ERROR_ID() + "'," +

		ALIAS + ".GENERATED_ERROR_INFO='"
				+ escapeString(this.getGENERATED_ERROR_INFO()) + "', " +

				ALIAS + ".GENERATED_ERROR_CONTACT_INFO='"
				+ escapeString(this.getGENERATED_ERROR_CONTACT_INFO()) + "', " +

				ALIAS + ".GENERATED_ERROR_DATE='"
				+ escapeString(this.getGENERATED_ERROR_DATE()) + "', " +

				ALIAS + ".GENERATED_ERROR_TYPE_ID='"
				+ this.getGENERATED_ERROR_TYPE_ID() + "'," +

				ALIAS + ".GENERATED_ERROR_FILENAME='"
				+ escapeString(this.getGENERATED_ERROR_FILENAME()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".GENERATED_ERROR_ID='"
				+ this.getGENERATED_ERROR_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".GENERATED_ERROR_ID like '%" + filtro
				+ "%' or" + ALIAS + ".GENERATED_ERROR_INFO like '%" + filtro
				+ "%' or" + ALIAS + ".GENERATED_ERROR_CONTACT_INFO like '%"
				+ filtro + "%' or" + ALIAS + ".GENERATED_ERROR_DATE like '%"
				+ filtro + "%' or" + ALIAS + ".GENERATED_ERROR_TYPE_ID like '%"
				+ filtro + "%' or" + ALIAS
				+ ".GENERATED_ERROR_FILENAME like '%" + filtro + "%' or"
				+ ALIAS + ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public GeneratedErrorsBean toBean() throws RdhiDAOException {
		try {
			GeneratedErrorsBean obj = new GeneratedErrorsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
