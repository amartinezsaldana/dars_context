// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PathTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PathTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PATH_TYPES";
	public static final String ALIAS = "path_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PATH_TYPE_ID;
	private String DESCRIPTION;

	public PathTypesDAO() {
	}

	public PathTypesDAO(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public PathTypesDAO(int PATH_TYPE_ID, String DESCRIPTION) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public int getPATH_TYPE_ID() {
		return PATH_TYPE_ID;
	}

	public void setPATH_TYPE_ID(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);
	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PATH_TYPE_ID = r.getInt("PATH_TYPE_ID");
			DESCRIPTION = r.getString("DESCRIPTION");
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
				+ " ( PATH_TYPE_ID, DESCRIPTION ) Values ( '"
				+ this.getPATH_TYPE_ID() + "', '"
				+ escapeString(this.getDESCRIPTION()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PATH_TYPE_ID='" + this.getPATH_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PATH_TYPE_ID='"
				+ this.getPATH_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PATH_TYPE_ID='" + this.getPATH_TYPE_ID() + "'," +

		ALIAS + ".DESCRIPTION='" + escapeString(this.getDESCRIPTION()) + "' " +

		" where " + ALIAS + ".PATH_TYPE_ID='" + this.getPATH_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PATH_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".DESCRIPTION like '%" + filtro + "%' ";
	}

	public PathTypesBean toBean() throws RdhiDAOException {
		try {
			PathTypesBean obj = new PathTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
