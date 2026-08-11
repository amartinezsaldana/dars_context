// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.HiStatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class HiStatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI_STATES";
	public static final String ALIAS = "hi_states";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String HI_STATE_DESC;
	private String HI1_STATE_SHOW;

	public HiStatesDAO() {
	}

	public HiStatesDAO(int HI_STATE_ID, String HI_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public HiStatesDAO(int HI_STATE_ID, String HI_STATE_SHOW,
			String HI_STATE_DESC, String HI1_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.HI_STATE_DESC = HI_STATE_DESC;
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public String getHI_STATE_SHOW() {
		return Utiles.esNulo(HI_STATE_SHOW);
	}

	public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public String getHI_STATE_DESC() {
		return Utiles.esNulo(HI_STATE_DESC);
	}

	public void setHI_STATE_DESC(String HI_STATE_DESC) {
		this.HI_STATE_DESC = HI_STATE_DESC;
	}

	public String getHI1_STATE_SHOW() {
		return Utiles.esNulo(HI1_STATE_SHOW);
	}

	public void setHI1_STATE_SHOW(String HI1_STATE_SHOW) {
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI_STATE_ID = r.getInt("HI_STATE_ID");
			HI_STATE_SHOW = r.getString("HI_STATE_SHOW");
			HI_STATE_DESC = r.getString("HI_STATE_DESC");
			HI1_STATE_SHOW = r.getString("HI1_STATE_SHOW");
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
				+ " ( HI_STATE_ID, HI_STATE_SHOW, HI_STATE_DESC, HI1_STATE_SHOW ) Values ( '"
				+ this.getHI_STATE_ID() + "', '"
				+ escapeString(this.getHI_STATE_SHOW()) + "', '"
				+ escapeString(this.getHI_STATE_DESC()) + "', '"
				+ escapeString(this.getHI1_STATE_SHOW()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI_STATE_ID='" + this.getHI_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI_STATE_ID='" + this.getHI_STATE_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI_STATE_ID='" + this.getHI_STATE_ID() + "'," +

		ALIAS + ".HI_STATE_SHOW='" + escapeString(this.getHI_STATE_SHOW())
				+ "', " +

				ALIAS + ".HI_STATE_DESC='"
				+ escapeString(this.getHI_STATE_DESC()) + "', " +

				ALIAS + ".HI1_STATE_SHOW='"
				+ escapeString(this.getHI1_STATE_SHOW()) + "' " +

				" where " + ALIAS + ".HI_STATE_ID='" + this.getHI_STATE_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI_STATE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".HI_STATE_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".HI_STATE_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".HI1_STATE_SHOW like '%" + filtro + "%' ";
	}

	public HiStatesBean toBean() throws RdhiDAOException {
		try {
			HiStatesBean obj = new HiStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
