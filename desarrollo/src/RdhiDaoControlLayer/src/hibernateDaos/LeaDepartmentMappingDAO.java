// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.LeaDepartmentMappingBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class LeaDepartmentMappingDAO extends AbstractRdhiDAO {

	public static final String TABLA = "LEA_DEPARTMENT_MAPPING";
	public static final String ALIAS = "lea_department_mapping";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int LEA_DEPARTMENT_ID;
	private String USER_ORGANIZATION;
	private String GAITA_LEA_GROUP_NAME;

	public LeaDepartmentMappingDAO() {
	}

	public LeaDepartmentMappingDAO(int LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public LeaDepartmentMappingDAO(int LEA_DEPARTMENT_ID,
			String USER_ORGANIZATION, String GAITA_LEA_GROUP_NAME) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
		this.USER_ORGANIZATION = USER_ORGANIZATION;
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public int getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;
	}

	public void setLEA_DEPARTMENT_ID(int LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public String getUSER_ORGANIZATION() {
		return Utiles.esNulo(USER_ORGANIZATION);
	}

	public void setUSER_ORGANIZATION(String USER_ORGANIZATION) {
		this.USER_ORGANIZATION = USER_ORGANIZATION;
	}

	public String getGAITA_LEA_GROUP_NAME() {
		return Utiles.esNulo(GAITA_LEA_GROUP_NAME);
	}

	public void setGAITA_LEA_GROUP_NAME(String GAITA_LEA_GROUP_NAME) {
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEA_DEPARTMENT_ID = r.getInt("LEA_DEPARTMENT_ID");
			USER_ORGANIZATION = r.getString("USER_ORGANIZATION");
			GAITA_LEA_GROUP_NAME = r.getString("GAITA_LEA_GROUP_NAME");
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
				+ " ( LEA_DEPARTMENT_ID, USER_ORGANIZATION, GAITA_LEA_GROUP_NAME ) Values ( '"
				+ this.getLEA_DEPARTMENT_ID() + "', '"
				+ escapeString(this.getUSER_ORGANIZATION()) + "', '"
				+ escapeString(this.getGAITA_LEA_GROUP_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LEA_DEPARTMENT_ID='" + this.getLEA_DEPARTMENT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LEA_DEPARTMENT_ID='"
				+ this.getLEA_DEPARTMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".LEA_DEPARTMENT_ID='" + this.getLEA_DEPARTMENT_ID() + "'," +

		ALIAS + ".USER_ORGANIZATION='"
				+ escapeString(this.getUSER_ORGANIZATION()) + "', " +

				ALIAS + ".GAITA_LEA_GROUP_NAME='"
				+ escapeString(this.getGAITA_LEA_GROUP_NAME()) + "' " +

				" where " + ALIAS + ".LEA_DEPARTMENT_ID='"
				+ this.getLEA_DEPARTMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LEA_DEPARTMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".USER_ORGANIZATION like '%" + filtro
				+ "%' or" + ALIAS + ".GAITA_LEA_GROUP_NAME like '%" + filtro
				+ "%' ";
	}

	public LeaDepartmentMappingBean toBean() throws RdhiDAOException {
		try {
			LeaDepartmentMappingBean obj = new LeaDepartmentMappingBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
