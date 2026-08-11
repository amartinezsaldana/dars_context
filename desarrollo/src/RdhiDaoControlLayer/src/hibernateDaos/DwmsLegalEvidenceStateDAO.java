// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.DwmsLegalEvidenceStateBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class DwmsLegalEvidenceStateDAO extends AbstractRdhiDAO {

	public static final String TABLA = "DWMS_LEGAL_EVIDENCE_STATE";
	public static final String ALIAS = "dwms_legal_evidence_state";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int LE_STATE_ID;
	private String LE_STATE_DESCRIPTION;

	public DwmsLegalEvidenceStateDAO() {
	}

	public DwmsLegalEvidenceStateDAO(int LE_STATE_ID,
			String LE_STATE_DESCRIPTION) {
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public int getLE_STATE_ID() {
		return LE_STATE_ID;
	}

	public void setLE_STATE_ID(int LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_STATE_DESCRIPTION() {
		return Utiles.esNulo(LE_STATE_DESCRIPTION);
	}

	public void setLE_STATE_DESCRIPTION(String LE_STATE_DESCRIPTION) {
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LE_STATE_ID = r.getInt("LE_STATE_ID");
			LE_STATE_DESCRIPTION = r.getString("LE_STATE_DESCRIPTION");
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
				+ " ( LE_STATE_ID, LE_STATE_DESCRIPTION ) Values ( '"
				+ this.getLE_STATE_ID() + "', '"
				+ escapeString(this.getLE_STATE_DESCRIPTION()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LE_STATE_ID='" + this.getLE_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LE_STATE_ID='" + this.getLE_STATE_ID()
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

		ALIAS + ".LE_STATE_ID='" + this.getLE_STATE_ID() + "'," +

		ALIAS + ".LE_STATE_DESCRIPTION='"
				+ escapeString(this.getLE_STATE_DESCRIPTION()) + "' " +

				" where " + ALIAS + ".LE_STATE_ID='" + this.getLE_STATE_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LE_STATE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".LE_STATE_DESCRIPTION like '%" + filtro + "%' ";
	}

	public DwmsLegalEvidenceStateBean toBean() throws RdhiDAOException {
		try {
			DwmsLegalEvidenceStateBean obj = new DwmsLegalEvidenceStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
