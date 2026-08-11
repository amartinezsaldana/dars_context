// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CatalogueRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CatalogueRequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "CATALOGUE_REQUESTS";
	public static final String ALIAS = "catalogue_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CR_ID;
	private int CATALOGUE_REQUEST_ID;
	private String CATALOGUE_REQUEST_VALUE;
	private String CATALOGUE_REQUEST_SHOW;
	private int IN_FIELD_TYPE_ID;
	private String CATALOGUE_REQUEST_DESC;
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private int DATA_CATEGORY_ID;
	private int QUERY_TYPE_ID;
	private int REQ_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String CR_PREALTA;

	public CatalogueRequestsDAO() {
	}

	public CatalogueRequestsDAO(int CR_ID, int CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE) {
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public CatalogueRequestsDAO(int CR_ID, int CATALOGUE_REQUEST_ID,
			String CATALOGUE_REQUEST_VALUE, String CATALOGUE_REQUEST_SHOW,
			int IN_FIELD_TYPE_ID, String CATALOGUE_REQUEST_DESC,
			int SERVICE_ID, String SERVICE_BLOCK_ID, int DATA_CATEGORY_ID,
			int QUERY_TYPE_ID, int REQ_FIELD_TYPE_ID, int REQ_RSP_DATA_TYPE_ID,
			String CR_PREALTA) {
		this.CR_ID = CR_ID;
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
		this.CR_PREALTA = CR_PREALTA;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;
	}

	public void setCATALOGUE_REQUEST_ID(int CATALOGUE_REQUEST_ID) {
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
	}

	public String getCATALOGUE_REQUEST_VALUE() {
		return Utiles.esNulo(CATALOGUE_REQUEST_VALUE);
	}

	public void setCATALOGUE_REQUEST_VALUE(String CATALOGUE_REQUEST_VALUE) {
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return Utiles.esNulo(CATALOGUE_REQUEST_SHOW);
	}

	public void setCATALOGUE_REQUEST_SHOW(String CATALOGUE_REQUEST_SHOW) {
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
	}

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getCATALOGUE_REQUEST_DESC() {
		return Utiles.esNulo(CATALOGUE_REQUEST_DESC);
	}

	public void setCATALOGUE_REQUEST_DESC(String CATALOGUE_REQUEST_DESC) {
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);
	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public int getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;
	}

	public void setDATA_CATEGORY_ID(int DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public int getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;
	}

	public void setQUERY_TYPE_ID(int QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public int getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;
	}

	public void setREQ_FIELD_TYPE_ID(int REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(int REQ_RSP_DATA_TYPE_ID) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
	}

	public String getCR_PREALTA() {
		return Utiles.esNulo(CR_PREALTA);
	}

	public void setCR_PREALTA(String CR_PREALTA) {
		this.CR_PREALTA = CR_PREALTA;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CR_ID = r.getInt("CR_ID");
			CATALOGUE_REQUEST_ID = r.getInt("CATALOGUE_REQUEST_ID");
			CATALOGUE_REQUEST_VALUE = r.getString("CATALOGUE_REQUEST_VALUE");
			CATALOGUE_REQUEST_SHOW = r.getString("CATALOGUE_REQUEST_SHOW");
			IN_FIELD_TYPE_ID = r.getInt("IN_FIELD_TYPE_ID");
			CATALOGUE_REQUEST_DESC = r.getString("CATALOGUE_REQUEST_DESC");
			SERVICE_ID = r.getInt("SERVICE_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			DATA_CATEGORY_ID = r.getInt("DATA_CATEGORY_ID");
			QUERY_TYPE_ID = r.getInt("QUERY_TYPE_ID");
			REQ_FIELD_TYPE_ID = r.getInt("REQ_FIELD_TYPE_ID");
			REQ_RSP_DATA_TYPE_ID = r.getInt("REQ_RSP_DATA_TYPE_ID");
			CR_PREALTA = r.getString("CR_PREALTA");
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
				+ " ( CR_ID, CATALOGUE_REQUEST_ID, CATALOGUE_REQUEST_VALUE, CATALOGUE_REQUEST_SHOW, IN_FIELD_TYPE_ID, CATALOGUE_REQUEST_DESC, SERVICE_ID, SERVICE_BLOCK_ID, DATA_CATEGORY_ID, QUERY_TYPE_ID, REQ_FIELD_TYPE_ID, REQ_RSP_DATA_TYPE_ID, CR_PREALTA ) Values ( '"
				+ this.getCR_ID() + "', '" + this.getCATALOGUE_REQUEST_ID()
				+ "', '" + escapeString(this.getCATALOGUE_REQUEST_VALUE())
				+ "', '" + escapeString(this.getCATALOGUE_REQUEST_SHOW())
				+ "', '" + this.getIN_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getCATALOGUE_REQUEST_DESC()) + "', '"
				+ this.getSERVICE_ID() + "', '"
				+ escapeString(this.getSERVICE_BLOCK_ID()) + "', '"
				+ this.getDATA_CATEGORY_ID() + "', '" + this.getQUERY_TYPE_ID()
				+ "', '" + this.getREQ_FIELD_TYPE_ID() + "', '"
				+ this.getREQ_RSP_DATA_TYPE_ID() + "', '"
				+ escapeString(this.getCR_PREALTA()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CR_ID='" + this.getCR_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CR_ID='" + this.getCR_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

		ALIAS + ".CATALOGUE_REQUEST_ID='" + this.getCATALOGUE_REQUEST_ID()
				+ "'," +

				ALIAS + ".CATALOGUE_REQUEST_VALUE='"
				+ escapeString(this.getCATALOGUE_REQUEST_VALUE()) + "', " +

				ALIAS + ".CATALOGUE_REQUEST_SHOW='"
				+ escapeString(this.getCATALOGUE_REQUEST_SHOW()) + "', " +

				ALIAS + ".IN_FIELD_TYPE_ID='" + this.getIN_FIELD_TYPE_ID()
				+ "'," +

				ALIAS + ".CATALOGUE_REQUEST_DESC='"
				+ escapeString(this.getCATALOGUE_REQUEST_DESC()) + "', " +

				ALIAS + ".SERVICE_ID='" + this.getSERVICE_ID() + "'," +

				ALIAS + ".SERVICE_BLOCK_ID='"
				+ escapeString(this.getSERVICE_BLOCK_ID()) + "', " +

				ALIAS + ".DATA_CATEGORY_ID='" + this.getDATA_CATEGORY_ID()
				+ "'," +

				ALIAS + ".QUERY_TYPE_ID='" + this.getQUERY_TYPE_ID() + "'," +

				ALIAS + ".REQ_FIELD_TYPE_ID='" + this.getREQ_FIELD_TYPE_ID()
				+ "'," +

				ALIAS + ".REQ_RSP_DATA_TYPE_ID='"
				+ this.getREQ_RSP_DATA_TYPE_ID() + "'," +

				ALIAS + ".CR_PREALTA='" + escapeString(this.getCR_PREALTA())
				+ "' " +

				" where " + ALIAS + ".CR_ID='" + this.getCR_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CR_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CATALOGUE_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CATALOGUE_REQUEST_VALUE like '%" + filtro + "%' or" + ALIAS
				+ ".CATALOGUE_REQUEST_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".IN_FIELD_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CATALOGUE_REQUEST_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_BLOCK_ID like '%" + filtro + "%' or" + ALIAS
				+ ".DATA_CATEGORY_ID like '%" + filtro + "%' or" + ALIAS
				+ ".QUERY_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REQ_FIELD_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REQ_RSP_DATA_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CR_PREALTA like '%" + filtro + "%' ";
	}

	public CatalogueRequestsBean toBean() throws RdhiDAOException {
		try {
			CatalogueRequestsBean obj = new CatalogueRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
