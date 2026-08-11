// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1InterceptionModeTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1InterceptionModeTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INTERCEPTION_MODE_TYPES";
	public static final String ALIAS = "hi1_interception_mode_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INTERCEPTION_MODE_ID;
	private String INTERCEPTION_MODE_DESC;

	public Hi1InterceptionModeTypesDAO() {
	}

	public Hi1InterceptionModeTypesDAO(int INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public Hi1InterceptionModeTypesDAO(int INTERCEPTION_MODE_ID,
			String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(int INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public String getINTERCEPTION_MODE_DESC() {
		return Utiles.esNulo(INTERCEPTION_MODE_DESC);
	}

	public void setINTERCEPTION_MODE_DESC(String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERCEPTION_MODE_ID = r.getInt("INTERCEPTION_MODE_ID");
			INTERCEPTION_MODE_DESC = r.getString("INTERCEPTION_MODE_DESC");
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
				+ " ( INTERCEPTION_MODE_ID, INTERCEPTION_MODE_DESC ) Values ( '"
				+ this.getINTERCEPTION_MODE_ID() + "', '"
				+ escapeString(this.getINTERCEPTION_MODE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTERCEPTION_MODE_ID='" + this.getINTERCEPTION_MODE_ID()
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
				+ " where " + ALIAS + ".INTERCEPTION_MODE_ID='"
				+ this.getINTERCEPTION_MODE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INTERCEPTION_MODE_ID='" + this.getINTERCEPTION_MODE_ID()
				+ "'," +

				ALIAS + ".INTERCEPTION_MODE_DESC='"
				+ escapeString(this.getINTERCEPTION_MODE_DESC()) + "' " +

				" where " + ALIAS + ".INTERCEPTION_MODE_ID='"
				+ this.getINTERCEPTION_MODE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INTERCEPTION_MODE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INTERCEPTION_MODE_DESC like '%" + filtro
				+ "%' ";
	}

	public Hi1InterceptionModeTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1InterceptionModeTypesBean obj = new Hi1InterceptionModeTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
