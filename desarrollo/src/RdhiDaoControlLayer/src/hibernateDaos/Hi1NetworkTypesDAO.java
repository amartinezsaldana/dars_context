// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1NetworkTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1NetworkTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_NETWORK_TYPES";
	public static final String ALIAS = "hi1_network_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int NETWORK_ID;
	private String NETWORK_DESC;
	private String NETWORK_SHOW;

	public Hi1NetworkTypesDAO() {
	}

	public Hi1NetworkTypesDAO(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public Hi1NetworkTypesDAO(int NETWORK_ID, String NETWORK_DESC,
			String NETWORK_SHOW) {
		this.NETWORK_ID = NETWORK_ID;
		this.NETWORK_DESC = NETWORK_DESC;
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public String getNETWORK_DESC() {
		return Utiles.esNulo(NETWORK_DESC);
	}

	public void setNETWORK_DESC(String NETWORK_DESC) {
		this.NETWORK_DESC = NETWORK_DESC;
	}

	public String getNETWORK_SHOW() {
		return Utiles.esNulo(NETWORK_SHOW);
	}

	public void setNETWORK_SHOW(String NETWORK_SHOW) {
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			NETWORK_ID = r.getInt("NETWORK_ID");
			NETWORK_DESC = r.getString("NETWORK_DESC");
			NETWORK_SHOW = r.getString("NETWORK_SHOW");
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
				+ " ( NETWORK_ID, NETWORK_DESC, NETWORK_SHOW ) Values ( '"
				+ this.getNETWORK_ID() + "', '"
				+ escapeString(this.getNETWORK_DESC()) + "', '"
				+ escapeString(this.getNETWORK_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".NETWORK_ID='" + this.getNETWORK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".NETWORK_ID='" + this.getNETWORK_ID()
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

		ALIAS + ".NETWORK_ID='" + this.getNETWORK_ID() + "'," +

		ALIAS + ".NETWORK_DESC='" + escapeString(this.getNETWORK_DESC())
				+ "', " +

				ALIAS + ".NETWORK_SHOW='"
				+ escapeString(this.getNETWORK_SHOW()) + "' " +

				" where " + ALIAS + ".NETWORK_ID='" + this.getNETWORK_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".NETWORK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".NETWORK_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".NETWORK_SHOW like '%" + filtro + "%' ";
	}

	public Hi1NetworkTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1NetworkTypesBean obj = new Hi1NetworkTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
