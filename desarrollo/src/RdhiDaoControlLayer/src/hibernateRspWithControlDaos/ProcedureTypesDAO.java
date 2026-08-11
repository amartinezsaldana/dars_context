// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ProcedureTypesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ProcedureTypesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "PROCEDURE_TYPES";
	public static final String ALIAS = "procedure_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_TYPE_DESC;
	private String PROCEDURE_TYPE_SHOW;

	public ProcedureTypesDAO() {
	}

	public ProcedureTypesDAO(int PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public ProcedureTypesDAO(int PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC,
			String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_TYPE_DESC() {
		return Utiles.esNulo(PROCEDURE_TYPE_DESC);
	}

	public void setPROCEDURE_TYPE_DESC(String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public String getPROCEDURE_TYPE_SHOW() {
		return Utiles.esNulo(PROCEDURE_TYPE_SHOW);
	}

	public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
			PROCEDURE_TYPE_DESC = r.getString("PROCEDURE_TYPE_DESC");
			PROCEDURE_TYPE_SHOW = r.getString("PROCEDURE_TYPE_SHOW");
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
				+ " ( PROCEDURE_TYPE_ID, PROCEDURE_TYPE_DESC, PROCEDURE_TYPE_SHOW ) Values ( '"
				+ this.getPROCEDURE_TYPE_ID() + "', '"
				+ escapeString(this.getPROCEDURE_TYPE_DESC()) + "', '"
				+ escapeString(this.getPROCEDURE_TYPE_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PROCEDURE_TYPE_ID='" + this.getPROCEDURE_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PROCEDURE_TYPE_ID='"
				+ this.getPROCEDURE_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PROCEDURE_TYPE_ID='" + this.getPROCEDURE_TYPE_ID() + "'," +

		ALIAS + ".PROCEDURE_TYPE_DESC='"
				+ escapeString(this.getPROCEDURE_TYPE_DESC()) + "', " +

				ALIAS + ".PROCEDURE_TYPE_SHOW='"
				+ escapeString(this.getPROCEDURE_TYPE_SHOW()) + "' " +

				" where " + ALIAS + ".PROCEDURE_TYPE_ID='"
				+ this.getPROCEDURE_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PROCEDURE_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".PROCEDURE_TYPE_DESC like '%" + filtro
				+ "%' or" + ALIAS + ".PROCEDURE_TYPE_SHOW like '%" + filtro
				+ "%' ";
	}

	public ProcedureTypesBean toBean() throws RdhiDAOException {
		try {
			ProcedureTypesBean obj = new ProcedureTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
