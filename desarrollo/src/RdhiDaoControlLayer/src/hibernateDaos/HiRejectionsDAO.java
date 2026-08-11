// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.HiRejectionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class HiRejectionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI_REJECTIONS";
	public static final String ALIAS = "hi_rejections";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int REJECTION_ID;
	private String REJECTION_CAUSE;
	private int HI_REQUEST_ID;
	private String HI_USER_NAME;
	private String CREATION_DATE;
	private int MODULE_ID;

	public HiRejectionsDAO() {
	}

	public HiRejectionsDAO(int REJECTION_ID, String REJECTION_CAUSE,
			int HI_REQUEST_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public HiRejectionsDAO(int REJECTION_ID, String REJECTION_CAUSE,
			int HI_REQUEST_ID, String HI_USER_NAME, String CREATION_DATE,
			int MODULE_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.HI_USER_NAME = HI_USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODULE_ID = MODULE_ID;
	}

	public int getREJECTION_ID() {
		return REJECTION_ID;
	}

	public void setREJECTION_ID(int REJECTION_ID) {
		this.REJECTION_ID = REJECTION_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);
	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public String getHI_USER_NAME() {
		return Utiles.esNulo(HI_USER_NAME);
	}

	public void setHI_USER_NAME(String HI_USER_NAME) {
		this.HI_USER_NAME = HI_USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REJECTION_ID = r.getInt("REJECTION_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			HI_REQUEST_ID = r.getInt("HI_REQUEST_ID");
			HI_USER_NAME = r.getString("HI_USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
			MODULE_ID = r.getInt("MODULE_ID");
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
				+ " ( REJECTION_ID, REJECTION_CAUSE, HI_REQUEST_ID, HI_USER_NAME, CREATION_DATE, MODULE_ID ) Values ( '"
				+ this.getREJECTION_ID() + "', '"
				+ escapeString(this.getREJECTION_CAUSE()) + "', '"
				+ this.getHI_REQUEST_ID() + "', '"
				+ escapeString(this.getHI_USER_NAME()) + "', '"
				+ escapeString(this.getCREATION_DATE()) + "', '"
				+ this.getMODULE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REJECTION_ID='" + this.getREJECTION_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".REJECTION_ID='"
				+ this.getREJECTION_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".REJECTION_ID='" + this.getREJECTION_ID() + "'," +

		ALIAS + ".REJECTION_CAUSE='" + escapeString(this.getREJECTION_CAUSE())
				+ "', " +

				ALIAS + ".HI_REQUEST_ID='" + this.getHI_REQUEST_ID() + "'," +

				ALIAS + ".HI_USER_NAME='"
				+ escapeString(this.getHI_USER_NAME()) + "', " +

				ALIAS + ".CREATION_DATE='"
				+ escapeString(this.getCREATION_DATE()) + "', " +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'" +

				" where " + ALIAS + ".REJECTION_ID='" + this.getREJECTION_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".REJECTION_ID like '%" + filtro + "%' or"
				+ ALIAS + ".REJECTION_CAUSE like '%" + filtro + "%' or" + ALIAS
				+ ".HI_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".HI_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_ID like '%" + filtro + "%' ";
	}

	public HiRejectionsBean toBean() throws RdhiDAOException {
		try {
			HiRejectionsBean obj = new HiRejectionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
