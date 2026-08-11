// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrealtaDoctextDescBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrealtaDoctextDescDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PREALTA_DOCTEXT_DESC";
	public static final String ALIAS = "prealta_doctext_desc";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PREALTA_TEXT_ID;
	private int CR_ID;
	private String DOC_TEXT;

	public PrealtaDoctextDescDAO() {
	}

	public PrealtaDoctextDescDAO(int PREALTA_TEXT_ID, int CR_ID, String DOC_TEXT) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
		this.CR_ID = CR_ID;
		this.DOC_TEXT = DOC_TEXT;
	}

	public int getPREALTA_TEXT_ID() {
		return PREALTA_TEXT_ID;
	}

	public void setPREALTA_TEXT_ID(int PREALTA_TEXT_ID) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public String getDOC_TEXT() {
		return Utiles.esNulo(DOC_TEXT);
	}

	public void setDOC_TEXT(String DOC_TEXT) {
		this.DOC_TEXT = DOC_TEXT;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_TEXT_ID = r.getInt("PREALTA_TEXT_ID");
			CR_ID = r.getInt("CR_ID");
			DOC_TEXT = r.getString("DOC_TEXT");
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
		insert = "Insert into " + TABLA
				+ " ( PREALTA_TEXT_ID, CR_ID, DOC_TEXT ) Values ( '"
				+ this.getPREALTA_TEXT_ID() + "', '" + this.getCR_ID() + "', '"
				+ escapeString(this.getDOC_TEXT()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_TEXT_ID='" + this.getPREALTA_TEXT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PREALTA_TEXT_ID='"
				+ this.getPREALTA_TEXT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PREALTA_TEXT_ID='" + this.getPREALTA_TEXT_ID() + "'," +

		ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

		ALIAS + ".DOC_TEXT='" + escapeString(this.getDOC_TEXT()) + "' " +

		" where " + ALIAS + ".PREALTA_TEXT_ID='" + this.getPREALTA_TEXT_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PREALTA_TEXT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CR_ID like '%" + filtro + "%' or" + ALIAS
				+ ".DOC_TEXT like '%" + filtro + "%' ";
	}

	public PrealtaDoctextDescBean toBean() throws RdhiDAOException {
		try {
			PrealtaDoctextDescBean obj = new PrealtaDoctextDescBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
