// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.WarrantStatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WarrantStatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "WARRANT_STATES";
	public static final String ALIAS = "warrant_states";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_STATE_ID;
	private String WARRANT_STATE_NAME;
	private String WARRANT_STATE_DESC;

	public WarrantStatesDAO() {
	}

	public WarrantStatesDAO(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public WarrantStatesDAO(int WARRANT_STATE_ID, String WARRANT_STATE_NAME,
			String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;
	}

	public void setWARRANT_STATE_ID(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public String getWARRANT_STATE_NAME() {
		return Utiles.esNulo(WARRANT_STATE_NAME);
	}

	public void setWARRANT_STATE_NAME(String WARRANT_STATE_NAME) {
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
	}

	public String getWARRANT_STATE_DESC() {
		return Utiles.esNulo(WARRANT_STATE_DESC);
	}

	public void setWARRANT_STATE_DESC(String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_STATE_ID = r.getInt("WARRANT_STATE_ID");
			WARRANT_STATE_NAME = r.getString("WARRANT_STATE_NAME");
			WARRANT_STATE_DESC = r.getString("WARRANT_STATE_DESC");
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
				+ " ( WARRANT_STATE_ID, WARRANT_STATE_NAME, WARRANT_STATE_DESC ) Values ( '"
				+ this.getWARRANT_STATE_ID() + "', '"
				+ escapeString(this.getWARRANT_STATE_NAME()) + "', '"
				+ escapeString(this.getWARRANT_STATE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_STATE_ID='" + this.getWARRANT_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".WARRANT_STATE_ID='"
				+ this.getWARRANT_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WARRANT_STATE_ID='" + this.getWARRANT_STATE_ID() + "'," +

		ALIAS + ".WARRANT_STATE_NAME='"
				+ escapeString(this.getWARRANT_STATE_NAME()) + "', " +

				ALIAS + ".WARRANT_STATE_DESC='"
				+ escapeString(this.getWARRANT_STATE_DESC()) + "' " +

				" where " + ALIAS + ".WARRANT_STATE_ID='"
				+ this.getWARRANT_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WARRANT_STATE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".WARRANT_STATE_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".WARRANT_STATE_DESC like '%" + filtro
				+ "%' ";
	}

	public WarrantStatesBean toBean() throws RdhiDAOException {
		try {
			WarrantStatesBean obj = new WarrantStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
