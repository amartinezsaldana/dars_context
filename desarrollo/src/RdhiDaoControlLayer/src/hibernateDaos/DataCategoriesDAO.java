// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.DataCategoriesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class DataCategoriesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "DATA_CATEGORIES";
	public static final String ALIAS = "data_categories";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int DATA_CATEGORY_ID;
	private String DATA_CATEGORY_VALUE;
	private String DATA_CATEGORY_SHOW;
	private String DATA_CATEGORY_DESC;

	public DataCategoriesDAO() {
	}

	public DataCategoriesDAO(int DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public DataCategoriesDAO(int DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW, String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public int getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;
	}

	public void setDATA_CATEGORY_ID(int DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public String getDATA_CATEGORY_VALUE() {
		return Utiles.esNulo(DATA_CATEGORY_VALUE);
	}

	public void setDATA_CATEGORY_VALUE(String DATA_CATEGORY_VALUE) {
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
	}

	public String getDATA_CATEGORY_SHOW() {
		return Utiles.esNulo(DATA_CATEGORY_SHOW);
	}

	public void setDATA_CATEGORY_SHOW(String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public String getDATA_CATEGORY_DESC() {
		return Utiles.esNulo(DATA_CATEGORY_DESC);
	}

	public void setDATA_CATEGORY_DESC(String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			DATA_CATEGORY_ID = r.getInt("DATA_CATEGORY_ID");
			DATA_CATEGORY_VALUE = r.getString("DATA_CATEGORY_VALUE");
			DATA_CATEGORY_SHOW = r.getString("DATA_CATEGORY_SHOW");
			DATA_CATEGORY_DESC = r.getString("DATA_CATEGORY_DESC");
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
				+ " ( DATA_CATEGORY_ID, DATA_CATEGORY_VALUE, DATA_CATEGORY_SHOW, DATA_CATEGORY_DESC ) Values ( '"
				+ this.getDATA_CATEGORY_ID() + "', '"
				+ escapeString(this.getDATA_CATEGORY_VALUE()) + "', '"
				+ escapeString(this.getDATA_CATEGORY_SHOW()) + "', '"
				+ escapeString(this.getDATA_CATEGORY_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".DATA_CATEGORY_ID='" + this.getDATA_CATEGORY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".DATA_CATEGORY_ID='"
				+ this.getDATA_CATEGORY_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".DATA_CATEGORY_ID='" + this.getDATA_CATEGORY_ID() + "'," +

		ALIAS + ".DATA_CATEGORY_VALUE='"
				+ escapeString(this.getDATA_CATEGORY_VALUE()) + "', " +

				ALIAS + ".DATA_CATEGORY_SHOW='"
				+ escapeString(this.getDATA_CATEGORY_SHOW()) + "', " +

				ALIAS + ".DATA_CATEGORY_DESC='"
				+ escapeString(this.getDATA_CATEGORY_DESC()) + "' " +

				" where " + ALIAS + ".DATA_CATEGORY_ID='"
				+ this.getDATA_CATEGORY_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".DATA_CATEGORY_ID like '%" + filtro
				+ "%' or" + ALIAS + ".DATA_CATEGORY_VALUE like '%" + filtro
				+ "%' or" + ALIAS + ".DATA_CATEGORY_SHOW like '%" + filtro
				+ "%' or" + ALIAS + ".DATA_CATEGORY_DESC like '%" + filtro
				+ "%' ";
	}

	public DataCategoriesBean toBean() throws RdhiDAOException {
		try {
			DataCategoriesBean obj = new DataCategoriesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
