// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrealtaStatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrealtaStatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PREALTA_STATES";
	public static final String ALIAS = "prealta_states";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PREALTA_STATE_ID;
	private String PREALTA_STATE_NAME;

	public PrealtaStatesDAO() {
	}

	public PrealtaStatesDAO(int PREALTA_STATE_ID, String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public int getPREALTA_STATE_ID() {
		return PREALTA_STATE_ID;
	}

	public void setPREALTA_STATE_ID(int PREALTA_STATE_ID) {
		this.PREALTA_STATE_ID = PREALTA_STATE_ID;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);
	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_STATE_ID = r.getInt("PREALTA_STATE_ID");
			PREALTA_STATE_NAME = r.getString("PREALTA_STATE_NAME");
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
				+ " ( PREALTA_STATE_ID, PREALTA_STATE_NAME ) Values ( '"
				+ this.getPREALTA_STATE_ID() + "', '"
				+ escapeString(this.getPREALTA_STATE_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_STATE_ID='" + this.getPREALTA_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PREALTA_STATE_ID='"
				+ this.getPREALTA_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PREALTA_STATE_ID='" + this.getPREALTA_STATE_ID() + "'," +

		ALIAS + ".PREALTA_STATE_NAME='"
				+ escapeString(this.getPREALTA_STATE_NAME()) + "' " +

				" where " + ALIAS + ".PREALTA_STATE_ID='"
				+ this.getPREALTA_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PREALTA_STATE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".PREALTA_STATE_NAME like '%" + filtro
				+ "%' ";
	}

	public PrealtaStatesBean toBean() throws RdhiDAOException {
		try {
			PrealtaStatesBean obj = new PrealtaStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
