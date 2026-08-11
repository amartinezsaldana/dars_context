// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1FileTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1FileTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_FILE_TYPES";
	public static final String ALIAS = "hi1_file_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;

	public Hi1FileTypesDAO() {
	}

	public Hi1FileTypesDAO(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public Hi1FileTypesDAO(int HI1_FILE_TYPE_ID, String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public String getHI1_FILE_TYPE_DESC() {
		return Utiles.esNulo(HI1_FILE_TYPE_DESC);
	}

	public void setHI1_FILE_TYPE_DESC(String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_FILE_TYPE_ID = r.getInt("HI1_FILE_TYPE_ID");
			HI1_FILE_TYPE_DESC = r.getString("HI1_FILE_TYPE_DESC");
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
				+ " ( HI1_FILE_TYPE_ID, HI1_FILE_TYPE_DESC ) Values ( '"
				+ this.getHI1_FILE_TYPE_ID() + "', '"
				+ escapeString(this.getHI1_FILE_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_FILE_TYPE_ID='" + this.getHI1_FILE_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_FILE_TYPE_ID='"
				+ this.getHI1_FILE_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_FILE_TYPE_ID='" + this.getHI1_FILE_TYPE_ID() + "'," +

		ALIAS + ".HI1_FILE_TYPE_DESC='"
				+ escapeString(this.getHI1_FILE_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".HI1_FILE_TYPE_ID='"
				+ this.getHI1_FILE_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_FILE_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_FILE_TYPE_DESC like '%" + filtro
				+ "%' ";
	}

	public Hi1FileTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1FileTypesBean obj = new Hi1FileTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
