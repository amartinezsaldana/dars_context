// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrioritiesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrioritiesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PRIORITIES";
	public static final String ALIAS = "priorities";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PRIORITY_ID;
	private String PRIORITY_DESC;
	private String PRIORITY_CODE_XML;

	public PrioritiesDAO() {
	}

	public PrioritiesDAO(int PRIORITY_ID, String PRIORITY_DESC,
			String PRIORITY_CODE_XML) {
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public String getPRIORITY_DESC() {
		return Utiles.esNulo(PRIORITY_DESC);
	}

	public void setPRIORITY_DESC(String PRIORITY_DESC) {
		this.PRIORITY_DESC = PRIORITY_DESC;
	}

	public String getPRIORITY_CODE_XML() {
		return Utiles.esNulo(PRIORITY_CODE_XML);
	}

	public void setPRIORITY_CODE_XML(String PRIORITY_CODE_XML) {
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PRIORITY_ID = r.getInt("PRIORITY_ID");
			PRIORITY_DESC = r.getString("PRIORITY_DESC");
			PRIORITY_CODE_XML = r.getString("PRIORITY_CODE_XML");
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
				+ " ( PRIORITY_ID, PRIORITY_DESC, PRIORITY_CODE_XML ) Values ( '"
				+ this.getPRIORITY_ID() + "', '"
				+ escapeString(this.getPRIORITY_DESC()) + "', '"
				+ escapeString(this.getPRIORITY_CODE_XML()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PRIORITY_ID='" + this.getPRIORITY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PRIORITY_ID='" + this.getPRIORITY_ID()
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

		ALIAS + ".PRIORITY_ID='" + this.getPRIORITY_ID() + "'," +

		ALIAS + ".PRIORITY_DESC='" + escapeString(this.getPRIORITY_DESC())
				+ "', " +

				ALIAS + ".PRIORITY_CODE_XML='"
				+ escapeString(this.getPRIORITY_CODE_XML()) + "' " +

				" where " + ALIAS + ".PRIORITY_ID='" + this.getPRIORITY_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PRIORITY_ID like '%" + filtro + "%' or"
				+ ALIAS + ".PRIORITY_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".PRIORITY_CODE_XML like '%" + filtro + "%' ";
	}

	public PrioritiesBean toBean() throws RdhiDAOException {
		try {
			PrioritiesBean obj = new PrioritiesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
