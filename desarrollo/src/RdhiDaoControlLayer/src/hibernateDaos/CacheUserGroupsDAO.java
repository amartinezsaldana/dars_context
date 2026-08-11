// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import java.sql.Blob;

import hibernateBeans.CacheUserGroupsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CacheUserGroupsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "CACHE_USER_GROUPS";
	public static final String ALIAS = "cache_user_groups";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CACHE_USER_GROUPS_ID;
	private String CACHE_USER_NAME;
	private Blob CACHE_USER_GROUPS;

	public CacheUserGroupsDAO() {
	}

	public CacheUserGroupsDAO(int CACHE_USER_GROUPS_ID, String CACHE_USER_NAME,
			Blob CACHE_USER_GROUPS) {
		this.CACHE_USER_GROUPS_ID = CACHE_USER_GROUPS_ID;
		this.CACHE_USER_NAME = CACHE_USER_NAME;
		this.CACHE_USER_GROUPS = CACHE_USER_GROUPS;
	}

	public int getCACHE_USER_GROUPS_ID() {
		return CACHE_USER_GROUPS_ID;
	}

	public void setCACHE_USER_GROUPS_ID(int CACHE_USER_GROUPS_ID) {
		this.CACHE_USER_GROUPS_ID = CACHE_USER_GROUPS_ID;
	}

	public String getCACHE_USER_NAME() {
		return Utiles.esNulo(CACHE_USER_NAME);
	}

	public void setCACHE_USER_NAME(String CACHE_USER_NAME) {
		this.CACHE_USER_NAME = CACHE_USER_NAME;
	}

	public Blob getCACHE_USER_GROUPS() {
		return CACHE_USER_GROUPS;
	}

	public void setCACHE_USER_GROUPS(Blob CACHE_USER_GROUPS) {
		this.CACHE_USER_GROUPS = CACHE_USER_GROUPS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CACHE_USER_GROUPS_ID = r.getInt("CACHE_USER_GROUPS_ID");
			CACHE_USER_NAME = r.getString("CACHE_USER_NAME");
			CACHE_USER_GROUPS = r.getBlob("CACHE_USER_GROUPS");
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
				+ " ( CACHE_USER_GROUPS_ID, CACHE_USER_NAME, CACHE_USER_GROUPS ) Values ( '"
				+ this.getCACHE_USER_GROUPS_ID() + "', '"
				+ escapeString(this.getCACHE_USER_NAME()) + "', '"
				+ this.getCACHE_USER_GROUPS() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CACHE_USER_GROUPS_ID='" + this.getCACHE_USER_GROUPS_ID()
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
				+ " where " + ALIAS + ".CACHE_USER_GROUPS_ID='"
				+ this.getCACHE_USER_GROUPS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CACHE_USER_GROUPS_ID='" + this.getCACHE_USER_GROUPS_ID()
				+ "'," +

				ALIAS + ".CACHE_USER_NAME='"
				+ escapeString(this.getCACHE_USER_NAME()) + "', " +

				ALIAS + ".CACHE_USER_GROUPS='" + this.getCACHE_USER_GROUPS()
				+ "'" +

				" where " + ALIAS + ".CACHE_USER_GROUPS_ID='"
				+ this.getCACHE_USER_GROUPS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CACHE_USER_GROUPS_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CACHE_USER_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".CACHE_USER_GROUPS like '%" + filtro
				+ "%' ";
	}

	public CacheUserGroupsBean toBean() throws RdhiDAOException {
		try {
			CacheUserGroupsBean obj = new CacheUserGroupsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
