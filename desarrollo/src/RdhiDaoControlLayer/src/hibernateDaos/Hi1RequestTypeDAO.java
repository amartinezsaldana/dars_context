// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1RequestTypeBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

@SuppressWarnings("serial")
public class Hi1RequestTypeDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_REQUEST_TYPE";
	public static final String ALIAS = "hi1_request_type";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_REQUEST_TYPE_ID;
	private String HI1_REQUEST_TYPE_NAME;
	private int HI1_REQUEST_TYPE_ENABLE;

	public Hi1RequestTypeDAO() {
	}

	public Hi1RequestTypeDAO(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public Hi1RequestTypeDAO(int HI1_REQUEST_TYPE_ID,
			String HI1_REQUEST_TYPE_NAME, int HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public String getHI1_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(HI1_REQUEST_TYPE_NAME);
	}

	public void setHI1_REQUEST_TYPE_NAME(String HI1_REQUEST_TYPE_NAME) {
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
	}

	public int getHI1_REQUEST_TYPE_ENABLE() {
		return HI1_REQUEST_TYPE_ENABLE;
	}

	public void setHI1_REQUEST_TYPE_ENABLE(int HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_REQUEST_TYPE_ID = r.getInt("HI1_REQUEST_TYPE_ID");
			HI1_REQUEST_TYPE_NAME = r.getString("HI1_REQUEST_TYPE_NAME");
			HI1_REQUEST_TYPE_ENABLE = r.getInt("HI1_REQUEST_TYPE_ENABLE");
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
				+ " ( HI1_REQUEST_TYPE_ID, HI1_REQUEST_TYPE_NAME, HI1_REQUEST_TYPE_ENABLE ) Values ( '"
				+ this.getHI1_REQUEST_TYPE_ID() + "', '"
				+ escapeString(this.getHI1_REQUEST_TYPE_NAME()) + "', '"
				+ this.getHI1_REQUEST_TYPE_ENABLE() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_REQUEST_TYPE_ID='" + this.getHI1_REQUEST_TYPE_ID()
				+ "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_REQUEST_TYPE_ID='"
				+ this.getHI1_REQUEST_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_REQUEST_TYPE_ID='" + this.getHI1_REQUEST_TYPE_ID() + "',"
				+

				ALIAS + ".HI1_REQUEST_TYPE_NAME='"
				+ escapeString(this.getHI1_REQUEST_TYPE_NAME()) + "', " +

				ALIAS + ".HI1_REQUEST_TYPE_ENABLE='"
				+ this.getHI1_REQUEST_TYPE_ENABLE() + "'" +

				" where " + ALIAS + ".HI1_REQUEST_TYPE_ID='"
				+ this.getHI1_REQUEST_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_REQUEST_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_TYPE_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_TYPE_ENABLE like '%" + filtro
				+ "%' ";
	}

	public Hi1RequestTypeBean toBean() throws RdhiDAOException {
		try {
			Hi1RequestTypeBean obj = new Hi1RequestTypeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
