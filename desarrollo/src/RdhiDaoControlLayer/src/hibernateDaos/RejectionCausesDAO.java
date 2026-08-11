// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.RejectionCausesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class RejectionCausesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "REJECTION_CAUSES";
	public static final String ALIAS = "rejection_causes";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int REJECTION_CAUSE_ID;
	private String REJECTION_CAUSE_NAME;
	private String REJECTION_CAUSE_CODE;

	public RejectionCausesDAO() {
	}

	public RejectionCausesDAO(int REJECTION_CAUSE_ID,
			String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public RejectionCausesDAO(int REJECTION_CAUSE_ID,
			String REJECTION_CAUSE_NAME, String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public int getREJECTION_CAUSE_ID() {
		return REJECTION_CAUSE_ID;
	}

	public void setREJECTION_CAUSE_ID(int REJECTION_CAUSE_ID) {
		this.REJECTION_CAUSE_ID = REJECTION_CAUSE_ID;
	}

	public String getREJECTION_CAUSE_NAME() {
		return Utiles.esNulo(REJECTION_CAUSE_NAME);
	}

	public void setREJECTION_CAUSE_NAME(String REJECTION_CAUSE_NAME) {
		this.REJECTION_CAUSE_NAME = REJECTION_CAUSE_NAME;
	}

	public String getREJECTION_CAUSE_CODE() {
		return Utiles.esNulo(REJECTION_CAUSE_CODE);
	}

	public void setREJECTION_CAUSE_CODE(String REJECTION_CAUSE_CODE) {
		this.REJECTION_CAUSE_CODE = REJECTION_CAUSE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REJECTION_CAUSE_ID = r.getInt("REJECTION_CAUSE_ID");
			REJECTION_CAUSE_NAME = r.getString("REJECTION_CAUSE_NAME");
			REJECTION_CAUSE_CODE = r.getString("REJECTION_CAUSE_CODE");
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
				+ " ( REJECTION_CAUSE_ID, REJECTION_CAUSE_NAME, REJECTION_CAUSE_CODE ) Values ( '"
				+ this.getREJECTION_CAUSE_ID() + "', '"
				+ escapeString(this.getREJECTION_CAUSE_NAME()) + "', '"
				+ escapeString(this.getREJECTION_CAUSE_CODE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REJECTION_CAUSE_ID='" + this.getREJECTION_CAUSE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".REJECTION_CAUSE_ID='"
				+ this.getREJECTION_CAUSE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".REJECTION_CAUSE_ID='" + this.getREJECTION_CAUSE_ID() + "'," +

		ALIAS + ".REJECTION_CAUSE_NAME='"
				+ escapeString(this.getREJECTION_CAUSE_NAME()) + "', " +

				ALIAS + ".REJECTION_CAUSE_CODE='"
				+ escapeString(this.getREJECTION_CAUSE_CODE()) + "' " +

				" where " + ALIAS + ".REJECTION_CAUSE_ID='"
				+ this.getREJECTION_CAUSE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".REJECTION_CAUSE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".REJECTION_CAUSE_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".REJECTION_CAUSE_CODE like '%" + filtro
				+ "%' ";
	}

	public RejectionCausesBean toBean() throws RdhiDAOException {
		try {
			RejectionCausesBean obj = new RejectionCausesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
