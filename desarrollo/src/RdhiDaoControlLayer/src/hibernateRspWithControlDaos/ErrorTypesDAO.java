// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ErrorTypesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ErrorTypesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "ERROR_TYPES";
	public static final String ALIAS = "error_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ERROR_TYPE_ID;
	private String ERROR_CODE;
	private String ERROR_DESC;

	public ErrorTypesDAO() {
	}

	public ErrorTypesDAO(int ERROR_TYPE_ID, String ERROR_CODE, String ERROR_DESC) {
		this.ERROR_TYPE_ID = ERROR_TYPE_ID;
		this.ERROR_CODE = ERROR_CODE;
		this.ERROR_DESC = ERROR_DESC;
	}

	public int getERROR_TYPE_ID() {
		return ERROR_TYPE_ID;
	}

	public void setERROR_TYPE_ID(int ERROR_TYPE_ID) {
		this.ERROR_TYPE_ID = ERROR_TYPE_ID;
	}

	public String getERROR_CODE() {
		return Utiles.esNulo(ERROR_CODE);
	}

	public void setERROR_CODE(String ERROR_CODE) {
		this.ERROR_CODE = ERROR_CODE;
	}

	public String getERROR_DESC() {
		return Utiles.esNulo(ERROR_DESC);
	}

	public void setERROR_DESC(String ERROR_DESC) {
		this.ERROR_DESC = ERROR_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ERROR_TYPE_ID = r.getInt("ERROR_TYPE_ID");
			ERROR_CODE = r.getString("ERROR_CODE");
			ERROR_DESC = r.getString("ERROR_DESC");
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
				+ " ( ERROR_TYPE_ID, ERROR_CODE, ERROR_DESC ) Values ( '"
				+ this.getERROR_TYPE_ID() + "', '"
				+ escapeString(this.getERROR_CODE()) + "', '"
				+ escapeString(this.getERROR_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ERROR_TYPE_ID='" + this.getERROR_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ERROR_TYPE_ID='"
				+ this.getERROR_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ERROR_TYPE_ID='" + this.getERROR_TYPE_ID() + "'," +

		ALIAS + ".ERROR_CODE='" + escapeString(this.getERROR_CODE()) + "', " +

		ALIAS + ".ERROR_DESC='" + escapeString(this.getERROR_DESC()) + "' " +

		" where " + ALIAS + ".ERROR_TYPE_ID='" + this.getERROR_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ERROR_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".ERROR_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".ERROR_DESC like '%" + filtro + "%' ";
	}

	public ErrorTypesBean toBean() throws RdhiDAOException {
		try {
			ErrorTypesBean obj = new ErrorTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
