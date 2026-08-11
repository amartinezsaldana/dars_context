// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.UserReqPermissionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class UserReqPermissionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "USER_REQ_PERMISSIONS";
	public static final String ALIAS = "user_req_permissions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int USER_REQ_PERM_ID;
	private String USER_NAME;
	private int HI_REQUEST_ID;
	private int MODULE_REQ_ID;
	private int VISIBILITY;

	public UserReqPermissionsDAO() {
	}

	public UserReqPermissionsDAO(int USER_REQ_PERM_ID, String USER_NAME,
			int HI_REQUEST_ID, int MODULE_REQ_ID, int VISIBILITY) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
		this.USER_NAME = USER_NAME;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_REQ_ID = MODULE_REQ_ID;
		this.VISIBILITY = VISIBILITY;
	}

	public int getUSER_REQ_PERM_ID() {
		return USER_REQ_PERM_ID;
	}

	public void setUSER_REQ_PERM_ID(int USER_REQ_PERM_ID) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public int getMODULE_REQ_ID() {
		return MODULE_REQ_ID;
	}

	public void setMODULE_REQ_ID(int MODULE_REQ_ID) {
		this.MODULE_REQ_ID = MODULE_REQ_ID;
	}

	public int getVISIBILITY() {
		return VISIBILITY;
	}

	public void setVISIBILITY(int VISIBILITY) {
		this.VISIBILITY = VISIBILITY;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			USER_REQ_PERM_ID = r.getInt("USER_REQ_PERM_ID");
			USER_NAME = r.getString("USER_NAME");
			HI_REQUEST_ID = r.getInt("HI_REQUEST_ID");
			MODULE_REQ_ID = r.getInt("MODULE_REQ_ID");
			VISIBILITY = r.getInt("VISIBILITY");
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
				+ " ( USER_REQ_PERM_ID, USER_NAME, HI_REQUEST_ID, MODULE_REQ_ID, VISIBILITY ) Values ( '"
				+ this.getUSER_REQ_PERM_ID() + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ this.getHI_REQUEST_ID() + "', '" + this.getMODULE_REQ_ID()
				+ "', '" + this.getVISIBILITY() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".USER_REQ_PERM_ID='" + this.getUSER_REQ_PERM_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".USER_REQ_PERM_ID='"
				+ this.getUSER_REQ_PERM_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".USER_REQ_PERM_ID='" + this.getUSER_REQ_PERM_ID() + "'," +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".HI_REQUEST_ID='" + this.getHI_REQUEST_ID() + "'," +

		ALIAS + ".MODULE_REQ_ID='" + this.getMODULE_REQ_ID() + "'," +

		ALIAS + ".VISIBILITY='" + this.getVISIBILITY() + "'" +

		" where " + ALIAS + ".USER_REQ_PERM_ID='" + this.getUSER_REQ_PERM_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".USER_REQ_PERM_ID like '%" + filtro
				+ "%' or" + ALIAS + ".USER_NAME like '%" + filtro + "%' or"
				+ ALIAS + ".HI_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_REQ_ID like '%" + filtro + "%' or" + ALIAS
				+ ".VISIBILITY like '%" + filtro + "%' ";
	}

	public UserReqPermissionsBean toBean() throws RdhiDAOException {
		try {
			UserReqPermissionsBean obj = new UserReqPermissionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
