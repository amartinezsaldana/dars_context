// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CourtTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CourtTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "COURT_TYPES";
	public static final String ALIAS = "court_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int COURT_TYPE_ID;
	private String COURT_TYPE_NAME;
	private String COURT_TYPE_CODE;
	private String COURT_INITIALS;

	public CourtTypesDAO() {
	}

	public CourtTypesDAO(int COURT_TYPE_ID, String COURT_TYPE_NAME) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public CourtTypesDAO(int COURT_TYPE_ID, String COURT_TYPE_NAME,
			String COURT_TYPE_CODE, String COURT_INITIALS) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public int getCOURT_TYPE_ID() {
		return COURT_TYPE_ID;
	}

	public void setCOURT_TYPE_ID(int COURT_TYPE_ID) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
	}

	public String getCOURT_TYPE_NAME() {
		return Utiles.esNulo(COURT_TYPE_NAME);
	}

	public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public String getCOURT_TYPE_CODE() {
		return Utiles.esNulo(COURT_TYPE_CODE);
	}

	public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
	}

	public String getCOURT_INITIALS() {
		return Utiles.esNulo(COURT_INITIALS);
	}

	public void setCOURT_INITIALS(String COURT_INITIALS) {
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COURT_TYPE_ID = r.getInt("COURT_TYPE_ID");
			COURT_TYPE_NAME = r.getString("COURT_TYPE_NAME");
			COURT_TYPE_CODE = r.getString("COURT_TYPE_CODE");
			COURT_INITIALS = r.getString("COURT_INITIALS");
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
				+ " ( COURT_TYPE_ID, COURT_TYPE_NAME, COURT_TYPE_CODE, COURT_INITIALS ) Values ( '"
				+ this.getCOURT_TYPE_ID() + "', '"
				+ escapeString(this.getCOURT_TYPE_NAME()) + "', '"
				+ escapeString(this.getCOURT_TYPE_CODE()) + "', '"
				+ escapeString(this.getCOURT_INITIALS()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COURT_TYPE_ID='" + this.getCOURT_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COURT_TYPE_ID='"
				+ this.getCOURT_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COURT_TYPE_ID='" + this.getCOURT_TYPE_ID() + "'," +

		ALIAS + ".COURT_TYPE_NAME='" + escapeString(this.getCOURT_TYPE_NAME())
				+ "', " +

				ALIAS + ".COURT_TYPE_CODE='"
				+ escapeString(this.getCOURT_TYPE_CODE()) + "', " +

				ALIAS + ".COURT_INITIALS='"
				+ escapeString(this.getCOURT_INITIALS()) + "' " +

				" where " + ALIAS + ".COURT_TYPE_ID='"
				+ this.getCOURT_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COURT_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COURT_TYPE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_TYPE_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_INITIALS like '%" + filtro + "%' ";
	}

	public CourtTypesBean toBean() throws RdhiDAOException {
		try {
			CourtTypesBean obj = new CourtTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
