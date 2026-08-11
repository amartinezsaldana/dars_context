// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.ServiceBlocksBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ServiceBlocksDAO extends AbstractRdhiDAO {

	public static final String TABLA = "SERVICE_BLOCKS";
	public static final String ALIAS = "service_blocks";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int SB_ID;
	private String SERVICE_BLOCK_ID;
	private String SERVICE_BLOCK_VALUE;
	private String SERVICE_BLOCK_SHOW;
	private String SERVICE_BLOCK_DESC;
	private int SERVICE_ID;

	public ServiceBlocksDAO() {
	}

	public ServiceBlocksDAO(int SB_ID, String SERVICE_BLOCK_ID,
			String SERVICE_BLOCK_VALUE, String SERVICE_BLOCK_SHOW) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public ServiceBlocksDAO(int SB_ID, String SERVICE_BLOCK_ID,
			String SERVICE_BLOCK_VALUE, String SERVICE_BLOCK_SHOW,
			String SERVICE_BLOCK_DESC, int SERVICE_ID) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
		this.SERVICE_ID = SERVICE_ID;
	}

	public int getSB_ID() {
		return SB_ID;
	}

	public void setSB_ID(int SB_ID) {
		this.SB_ID = SB_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);
	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public String getSERVICE_BLOCK_VALUE() {
		return Utiles.esNulo(SERVICE_BLOCK_VALUE);
	}

	public void setSERVICE_BLOCK_VALUE(String SERVICE_BLOCK_VALUE) {
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
	}

	public String getSERVICE_BLOCK_SHOW() {
		return Utiles.esNulo(SERVICE_BLOCK_SHOW);
	}

	public void setSERVICE_BLOCK_SHOW(String SERVICE_BLOCK_SHOW) {
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public String getSERVICE_BLOCK_DESC() {
		return Utiles.esNulo(SERVICE_BLOCK_DESC);
	}

	public void setSERVICE_BLOCK_DESC(String SERVICE_BLOCK_DESC) {
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SB_ID = r.getInt("SB_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			SERVICE_BLOCK_VALUE = r.getString("SERVICE_BLOCK_VALUE");
			SERVICE_BLOCK_SHOW = r.getString("SERVICE_BLOCK_SHOW");
			SERVICE_BLOCK_DESC = r.getString("SERVICE_BLOCK_DESC");
			SERVICE_ID = r.getInt("SERVICE_ID");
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
				+ " ( SB_ID, SERVICE_BLOCK_ID, SERVICE_BLOCK_VALUE, SERVICE_BLOCK_SHOW, SERVICE_BLOCK_DESC, SERVICE_ID ) Values ( '"
				+ this.getSB_ID() + "', '"
				+ escapeString(this.getSERVICE_BLOCK_ID()) + "', '"
				+ escapeString(this.getSERVICE_BLOCK_VALUE()) + "', '"
				+ escapeString(this.getSERVICE_BLOCK_SHOW()) + "', '"
				+ escapeString(this.getSERVICE_BLOCK_DESC()) + "', '"
				+ this.getSERVICE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SB_ID='" + this.getSB_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SB_ID='" + this.getSB_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SB_ID='" + this.getSB_ID() + "'," +

		ALIAS + ".SERVICE_BLOCK_ID='"
				+ escapeString(this.getSERVICE_BLOCK_ID()) + "', " +

				ALIAS + ".SERVICE_BLOCK_VALUE='"
				+ escapeString(this.getSERVICE_BLOCK_VALUE()) + "', " +

				ALIAS + ".SERVICE_BLOCK_SHOW='"
				+ escapeString(this.getSERVICE_BLOCK_SHOW()) + "', " +

				ALIAS + ".SERVICE_BLOCK_DESC='"
				+ escapeString(this.getSERVICE_BLOCK_DESC()) + "', " +

				ALIAS + ".SERVICE_ID='" + this.getSERVICE_ID() + "'" +

				" where " + ALIAS + ".SB_ID='" + this.getSB_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SB_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_BLOCK_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_BLOCK_VALUE like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_BLOCK_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_BLOCK_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_ID like '%" + filtro + "%' ";
	}

	public ServiceBlocksBean toBean() throws RdhiDAOException {
		try {
			ServiceBlocksBean obj = new ServiceBlocksBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
