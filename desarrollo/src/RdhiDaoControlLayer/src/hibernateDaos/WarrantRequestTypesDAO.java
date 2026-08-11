// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.WarrantRequestTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WarrantRequestTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "WARRANT_REQUEST_TYPES";
	public static final String ALIAS = "warrant_request_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_REQUEST_TYPE_NAME;
	private String WARRANT_REQUEST_TYPE_DESC;

	public WarrantRequestTypesDAO() {
	}

	public WarrantRequestTypesDAO(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public WarrantRequestTypesDAO(int WARRANT_REQUEST_TYPE_ID,
			String WARRANT_REQUEST_TYPE_NAME, String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_NAME);
	}

	public void setWARRANT_REQUEST_TYPE_NAME(String WARRANT_REQUEST_TYPE_NAME) {
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
	}

	public String getWARRANT_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_DESC);
	}

	public void setWARRANT_REQUEST_TYPE_DESC(String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_REQUEST_TYPE_ID = r.getInt("WARRANT_REQUEST_TYPE_ID");
			WARRANT_REQUEST_TYPE_NAME = r
					.getString("WARRANT_REQUEST_TYPE_NAME");
			WARRANT_REQUEST_TYPE_DESC = r
					.getString("WARRANT_REQUEST_TYPE_DESC");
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
				+ " ( WARRANT_REQUEST_TYPE_ID, WARRANT_REQUEST_TYPE_NAME, WARRANT_REQUEST_TYPE_DESC ) Values ( '"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "', '"
				+ escapeString(this.getWARRANT_REQUEST_TYPE_NAME()) + "', '"
				+ escapeString(this.getWARRANT_REQUEST_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_REQUEST_TYPE_ID='"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".WARRANT_REQUEST_TYPE_ID='"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WARRANT_REQUEST_TYPE_ID='"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "'," +

				ALIAS + ".WARRANT_REQUEST_TYPE_NAME='"
				+ escapeString(this.getWARRANT_REQUEST_TYPE_NAME()) + "', " +

				ALIAS + ".WARRANT_REQUEST_TYPE_DESC='"
				+ escapeString(this.getWARRANT_REQUEST_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".WARRANT_REQUEST_TYPE_ID='"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WARRANT_REQUEST_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".WARRANT_REQUEST_TYPE_NAME like '%"
				+ filtro + "%' or" + ALIAS
				+ ".WARRANT_REQUEST_TYPE_DESC like '%" + filtro + "%' ";
	}

	public WarrantRequestTypesBean toBean() throws RdhiDAOException {
		try {
			WarrantRequestTypesBean obj = new WarrantRequestTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
