// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.IntDestSystemsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class IntDestSystemsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INT_DEST_SYSTEMS";
	public static final String ALIAS = "int_dest_systems";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INT_DEST_SYSTEM_ID;
	private String INT_MC_SYSTEM_PATH;
	private String INT_DEST_SYSTEM_DESC;

	public IntDestSystemsDAO() {
	}

	public IntDestSystemsDAO(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public IntDestSystemsDAO(int INT_DEST_SYSTEM_ID, String INT_MC_SYSTEM_PATH,
			String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public int getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;
	}

	public void setINT_DEST_SYSTEM_ID(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public String getINT_MC_SYSTEM_PATH() {
		return Utiles.esNulo(INT_MC_SYSTEM_PATH);
	}

	public void setINT_MC_SYSTEM_PATH(String INT_MC_SYSTEM_PATH) {
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
	}

	public String getINT_DEST_SYSTEM_DESC() {
		return Utiles.esNulo(INT_DEST_SYSTEM_DESC);
	}

	public void setINT_DEST_SYSTEM_DESC(String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INT_DEST_SYSTEM_ID = r.getInt("INT_DEST_SYSTEM_ID");
			INT_MC_SYSTEM_PATH = r.getString("INT_MC_SYSTEM_PATH");
			INT_DEST_SYSTEM_DESC = r.getString("INT_DEST_SYSTEM_DESC");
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
				+ " ( INT_DEST_SYSTEM_ID, INT_MC_SYSTEM_PATH, INT_DEST_SYSTEM_DESC ) Values ( '"
				+ this.getINT_DEST_SYSTEM_ID() + "', '"
				+ escapeString(this.getINT_MC_SYSTEM_PATH()) + "', '"
				+ escapeString(this.getINT_DEST_SYSTEM_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INT_DEST_SYSTEM_ID='" + this.getINT_DEST_SYSTEM_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INT_DEST_SYSTEM_ID='"
				+ this.getINT_DEST_SYSTEM_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INT_DEST_SYSTEM_ID='" + this.getINT_DEST_SYSTEM_ID() + "'," +

		ALIAS + ".INT_MC_SYSTEM_PATH='"
				+ escapeString(this.getINT_MC_SYSTEM_PATH()) + "', " +

				ALIAS + ".INT_DEST_SYSTEM_DESC='"
				+ escapeString(this.getINT_DEST_SYSTEM_DESC()) + "' " +

				" where " + ALIAS + ".INT_DEST_SYSTEM_ID='"
				+ this.getINT_DEST_SYSTEM_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INT_DEST_SYSTEM_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INT_MC_SYSTEM_PATH like '%" + filtro
				+ "%' or" + ALIAS + ".INT_DEST_SYSTEM_DESC like '%" + filtro
				+ "%' ";
	}

	public IntDestSystemsBean toBean() throws RdhiDAOException {
		try {
			IntDestSystemsBean obj = new IntDestSystemsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
