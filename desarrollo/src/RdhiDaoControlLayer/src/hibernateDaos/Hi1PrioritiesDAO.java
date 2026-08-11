// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1PrioritiesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1PrioritiesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_PRIORITIES";
	public static final String ALIAS = "hi1_priorities";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;

	public Hi1PrioritiesDAO() {
	}

	public Hi1PrioritiesDAO(int HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public Hi1PrioritiesDAO(int HI1_PRIORITY_ID, String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public int getHI1_PRIORITY_ID() {
		return HI1_PRIORITY_ID;
	}

	public void setHI1_PRIORITY_ID(int HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public String getHI1_PRIORITY_DESC() {
		return Utiles.esNulo(HI1_PRIORITY_DESC);
	}

	public void setHI1_PRIORITY_DESC(String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_PRIORITY_ID = r.getInt("HI1_PRIORITY_ID");
			HI1_PRIORITY_DESC = r.getString("HI1_PRIORITY_DESC");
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
				+ " ( HI1_PRIORITY_ID, HI1_PRIORITY_DESC ) Values ( '"
				+ this.getHI1_PRIORITY_ID() + "', '"
				+ escapeString(this.getHI1_PRIORITY_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_PRIORITY_ID='" + this.getHI1_PRIORITY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_PRIORITY_ID='"
				+ this.getHI1_PRIORITY_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_PRIORITY_ID='" + this.getHI1_PRIORITY_ID() + "'," +

		ALIAS + ".HI1_PRIORITY_DESC='"
				+ escapeString(this.getHI1_PRIORITY_DESC()) + "' " +

				" where " + ALIAS + ".HI1_PRIORITY_ID='"
				+ this.getHI1_PRIORITY_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_PRIORITY_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_PRIORITY_DESC like '%" + filtro
				+ "%' ";
	}

	public Hi1PrioritiesBean toBean() throws RdhiDAOException {
		try {
			Hi1PrioritiesBean obj = new Hi1PrioritiesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
