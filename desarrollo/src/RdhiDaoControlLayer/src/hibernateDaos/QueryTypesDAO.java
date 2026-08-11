// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.QueryTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class QueryTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "QUERY_TYPES";
	public static final String ALIAS = "query_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int QUERY_TYPE_ID;
	private String QUERY_TYPE_VALUE;
	private String QUERY_TYPE_SHOW;
	private String QUERY_TYPE_DESC;

	public QueryTypesDAO() {
	}

	public QueryTypesDAO(int QUERY_TYPE_ID, String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public QueryTypesDAO(int QUERY_TYPE_ID, String QUERY_TYPE_VALUE,
			String QUERY_TYPE_SHOW, String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public int getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;
	}

	public void setQUERY_TYPE_ID(int QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public String getQUERY_TYPE_VALUE() {
		return Utiles.esNulo(QUERY_TYPE_VALUE);
	}

	public void setQUERY_TYPE_VALUE(String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public String getQUERY_TYPE_SHOW() {
		return Utiles.esNulo(QUERY_TYPE_SHOW);
	}

	public void setQUERY_TYPE_SHOW(String QUERY_TYPE_SHOW) {
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
	}

	public String getQUERY_TYPE_DESC() {
		return Utiles.esNulo(QUERY_TYPE_DESC);
	}

	public void setQUERY_TYPE_DESC(String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			QUERY_TYPE_ID = r.getInt("QUERY_TYPE_ID");
			QUERY_TYPE_VALUE = r.getString("QUERY_TYPE_VALUE");
			QUERY_TYPE_SHOW = r.getString("QUERY_TYPE_SHOW");
			QUERY_TYPE_DESC = r.getString("QUERY_TYPE_DESC");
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
				+ " ( QUERY_TYPE_ID, QUERY_TYPE_VALUE, QUERY_TYPE_SHOW, QUERY_TYPE_DESC ) Values ( '"
				+ this.getQUERY_TYPE_ID() + "', '"
				+ escapeString(this.getQUERY_TYPE_VALUE()) + "', '"
				+ escapeString(this.getQUERY_TYPE_SHOW()) + "', '"
				+ escapeString(this.getQUERY_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".QUERY_TYPE_ID='" + this.getQUERY_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".QUERY_TYPE_ID='"
				+ this.getQUERY_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".QUERY_TYPE_ID='" + this.getQUERY_TYPE_ID() + "'," +

		ALIAS + ".QUERY_TYPE_VALUE='"
				+ escapeString(this.getQUERY_TYPE_VALUE()) + "', " +

				ALIAS + ".QUERY_TYPE_SHOW='"
				+ escapeString(this.getQUERY_TYPE_SHOW()) + "', " +

				ALIAS + ".QUERY_TYPE_DESC='"
				+ escapeString(this.getQUERY_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".QUERY_TYPE_ID='"
				+ this.getQUERY_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".QUERY_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".QUERY_TYPE_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".QUERY_TYPE_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".QUERY_TYPE_DESC like '%" + filtro + "%' ";
	}

	public QueryTypesBean toBean() throws RdhiDAOException {
		try {
			QueryTypesBean obj = new QueryTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
