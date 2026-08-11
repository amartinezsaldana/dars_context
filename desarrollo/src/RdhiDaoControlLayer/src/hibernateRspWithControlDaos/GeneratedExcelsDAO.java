// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.GeneratedExcelsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class GeneratedExcelsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "GENERATED_EXCELS";
	public static final String ALIAS = "generated_excels";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int GENERATED_EXCEL_ID;
	private String GENERATED_EXCEL_DATE;
	private int RESPONSE_ID;
	private String GENERATED_EXCEL_SIZE;
	private String GENERATED_EXCEL_PATH;
	private String GENERATED_EXCEL_NAME;

	public GeneratedExcelsDAO() {
	}

	public GeneratedExcelsDAO(int GENERATED_EXCEL_ID,
			String GENERATED_EXCEL_DATE, int RESPONSE_ID) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public GeneratedExcelsDAO(int GENERATED_EXCEL_ID,
			String GENERATED_EXCEL_DATE, int RESPONSE_ID,
			String GENERATED_EXCEL_SIZE, String GENERATED_EXCEL_PATH,
			String GENERATED_EXCEL_NAME) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
		this.RESPONSE_ID = RESPONSE_ID;
		this.GENERATED_EXCEL_SIZE = GENERATED_EXCEL_SIZE;
		this.GENERATED_EXCEL_PATH = GENERATED_EXCEL_PATH;
		this.GENERATED_EXCEL_NAME = GENERATED_EXCEL_NAME;
	}

	public int getGENERATED_EXCEL_ID() {
		return GENERATED_EXCEL_ID;
	}

	public void setGENERATED_EXCEL_ID(int GENERATED_EXCEL_ID) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
	}

	public String getGENERATED_EXCEL_DATE() {
		return Utiles.esNulo(GENERATED_EXCEL_DATE);
	}

	public void setGENERATED_EXCEL_DATE(String GENERATED_EXCEL_DATE) {
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getGENERATED_EXCEL_SIZE() {
		return Utiles.esNulo(GENERATED_EXCEL_SIZE);
	}

	public void setGENERATED_EXCEL_SIZE(String GENERATED_EXCEL_SIZE) {
		this.GENERATED_EXCEL_SIZE = GENERATED_EXCEL_SIZE;
	}

	public String getGENERATED_EXCEL_PATH() {
		return Utiles.esNulo(GENERATED_EXCEL_PATH);
	}

	public void setGENERATED_EXCEL_PATH(String GENERATED_EXCEL_PATH) {
		this.GENERATED_EXCEL_PATH = GENERATED_EXCEL_PATH;
	}

	public String getGENERATED_EXCEL_NAME() {
		return Utiles.esNulo(GENERATED_EXCEL_NAME);
	}

	public void setGENERATED_EXCEL_NAME(String GENERATED_EXCEL_NAME) {
		this.GENERATED_EXCEL_NAME = GENERATED_EXCEL_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			GENERATED_EXCEL_ID = r.getInt("GENERATED_EXCEL_ID");
			GENERATED_EXCEL_DATE = r.getString("GENERATED_EXCEL_DATE");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
			GENERATED_EXCEL_SIZE = r.getString("GENERATED_EXCEL_SIZE");
			GENERATED_EXCEL_PATH = r.getString("GENERATED_EXCEL_PATH");
			GENERATED_EXCEL_NAME = r.getString("GENERATED_EXCEL_NAME");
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
				+ " ( GENERATED_EXCEL_ID, GENERATED_EXCEL_DATE, RESPONSE_ID, GENERATED_EXCEL_SIZE, GENERATED_EXCEL_PATH, GENERATED_EXCEL_NAME ) Values ( '"
				+ this.getGENERATED_EXCEL_ID() + "', '"
				+ escapeString(this.getGENERATED_EXCEL_DATE()) + "', '"
				+ this.getRESPONSE_ID() + "', '"
				+ escapeString(this.getGENERATED_EXCEL_SIZE()) + "', '"
				+ escapeString(this.getGENERATED_EXCEL_PATH()) + "', '"
				+ escapeString(this.getGENERATED_EXCEL_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".GENERATED_EXCEL_ID='" + this.getGENERATED_EXCEL_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".GENERATED_EXCEL_ID='"
				+ this.getGENERATED_EXCEL_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".GENERATED_EXCEL_ID='" + this.getGENERATED_EXCEL_ID() + "'," +

		ALIAS + ".GENERATED_EXCEL_DATE='"
				+ escapeString(this.getGENERATED_EXCEL_DATE()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'," +

				ALIAS + ".GENERATED_EXCEL_SIZE='"
				+ escapeString(this.getGENERATED_EXCEL_SIZE()) + "', " +

				ALIAS + ".GENERATED_EXCEL_PATH='"
				+ escapeString(this.getGENERATED_EXCEL_PATH()) + "', " +

				ALIAS + ".GENERATED_EXCEL_NAME='"
				+ escapeString(this.getGENERATED_EXCEL_NAME()) + "' " +

				" where " + ALIAS + ".GENERATED_EXCEL_ID='"
				+ this.getGENERATED_EXCEL_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".GENERATED_EXCEL_ID like '%" + filtro
				+ "%' or" + ALIAS + ".GENERATED_EXCEL_DATE like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".GENERATED_EXCEL_SIZE like '%" + filtro + "%' or"
				+ ALIAS + ".GENERATED_EXCEL_PATH like '%" + filtro + "%' or"
				+ ALIAS + ".GENERATED_EXCEL_NAME like '%" + filtro + "%' ";
	}

	public GeneratedExcelsBean toBean() throws RdhiDAOException {
		try {
			GeneratedExcelsBean obj = new GeneratedExcelsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
