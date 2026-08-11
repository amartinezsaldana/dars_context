// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.RequestStatusBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class RequestStatusDAO extends AbstractRdhiDAO {

	public static final String TABLA = "REQUEST_STATUS";
	public static final String ALIAS = "request_status";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int REQUEST_STATUS_ID;
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;

	public RequestStatusDAO() {
	}

	public RequestStatusDAO(int REQUEST_STATUS_ID, String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public RequestStatusDAO(int REQUEST_STATUS_ID, String REQUEST_STATUS_NAME,
			String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public int getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(int REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public String getREQUEST_STATUS_NAME() {
		return Utiles.esNulo(REQUEST_STATUS_NAME);
	}

	public void setREQUEST_STATUS_NAME(String REQUEST_STATUS_NAME) {
		this.REQUEST_STATUS_NAME = REQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_SHOW() {
		return Utiles.esNulo(REQUEST_STATUS_SHOW);
	}

	public void setREQUEST_STATUS_SHOW(String REQUEST_STATUS_SHOW) {
		this.REQUEST_STATUS_SHOW = REQUEST_STATUS_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REQUEST_STATUS_ID = r.getInt("REQUEST_STATUS_ID");
			REQUEST_STATUS_NAME = r.getString("REQUEST_STATUS_NAME");
			REQUEST_STATUS_SHOW = r.getString("REQUEST_STATUS_SHOW");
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
				+ " ( REQUEST_STATUS_ID, REQUEST_STATUS_NAME, REQUEST_STATUS_SHOW ) Values ( '"
				+ this.getREQUEST_STATUS_ID() + "', '"
				+ escapeString(this.getREQUEST_STATUS_NAME()) + "', '"
				+ escapeString(this.getREQUEST_STATUS_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REQUEST_STATUS_ID='" + this.getREQUEST_STATUS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".REQUEST_STATUS_ID='"
				+ this.getREQUEST_STATUS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".REQUEST_STATUS_ID='" + this.getREQUEST_STATUS_ID() + "'," +

		ALIAS + ".REQUEST_STATUS_NAME='"
				+ escapeString(this.getREQUEST_STATUS_NAME()) + "', " +

				ALIAS + ".REQUEST_STATUS_SHOW='"
				+ escapeString(this.getREQUEST_STATUS_SHOW()) + "' " +

				" where " + ALIAS + ".REQUEST_STATUS_ID='"
				+ this.getREQUEST_STATUS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".REQUEST_STATUS_ID like '%" + filtro
				+ "%' or" + ALIAS + ".REQUEST_STATUS_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".REQUEST_STATUS_SHOW like '%" + filtro
				+ "%' ";
	}

	public RequestStatusBean toBean() throws RdhiDAOException {
		try {
			RequestStatusBean obj = new RequestStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
