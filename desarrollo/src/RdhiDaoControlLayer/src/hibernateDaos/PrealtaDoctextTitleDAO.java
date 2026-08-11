// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrealtaDoctextTitleBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrealtaDoctextTitleDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PREALTA_DOCTEXT_TITLE";
	public static final String ALIAS = "prealta_doctext_title";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PREALTA_TITLE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String DOC_TEXT_TITLE;

	public PrealtaDoctextTitleDAO() {
	}

	public PrealtaDoctextTitleDAO(int PREALTA_TITLE_ID,
			int INPUT_FIELD_TYPE_ID, String DOC_TEXT_TITLE) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public int getPREALTA_TITLE_ID() {
		return PREALTA_TITLE_ID;
	}

	public void setPREALTA_TITLE_ID(int PREALTA_TITLE_ID) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDOC_TEXT_TITLE() {
		return Utiles.esNulo(DOC_TEXT_TITLE);
	}

	public void setDOC_TEXT_TITLE(String DOC_TEXT_TITLE) {
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_TITLE_ID = r.getInt("PREALTA_TITLE_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			DOC_TEXT_TITLE = r.getString("DOC_TEXT_TITLE");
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
				+ " ( PREALTA_TITLE_ID, INPUT_FIELD_TYPE_ID, DOC_TEXT_TITLE ) Values ( '"
				+ this.getPREALTA_TITLE_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getDOC_TEXT_TITLE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_TITLE_ID='" + this.getPREALTA_TITLE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PREALTA_TITLE_ID='"
				+ this.getPREALTA_TITLE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PREALTA_TITLE_ID='" + this.getPREALTA_TITLE_ID() + "'," +

		ALIAS + ".INPUT_FIELD_TYPE_ID='" + this.getINPUT_FIELD_TYPE_ID() + "',"
				+

				ALIAS + ".DOC_TEXT_TITLE='"
				+ escapeString(this.getDOC_TEXT_TITLE()) + "' " +

				" where " + ALIAS + ".PREALTA_TITLE_ID='"
				+ this.getPREALTA_TITLE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PREALTA_TITLE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".DOC_TEXT_TITLE like '%" + filtro + "%' ";
	}

	public PrealtaDoctextTitleBean toBean() throws RdhiDAOException {
		try {
			PrealtaDoctextTitleBean obj = new PrealtaDoctextTitleBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
