// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.WarrantsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WarrantsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "WARRANTS";
	public static final String ALIAS = "warrants";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_PK_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int WARRANT_ATTACHMENT_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;

	public WarrantsDAO() {
	}

	public WarrantsDAO(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public WarrantsDAO(int WARRANT_PK_ID, String WARRANT_ID_XML,
			String WARRANT_CREATION_DATE, int WARRANT_ATTACHMENT_ID,
			int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);
	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);
	}

	public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);
	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_PK_ID = r.getInt("WARRANT_PK_ID");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			WARRANT_CREATION_DATE = r.getString("WARRANT_CREATION_DATE");
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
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
				+ " ( WARRANT_PK_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE, WARRANT_ATTACHMENT_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER ) Values ( '"
				+ this.getWARRANT_PK_ID() + "', '"
				+ escapeString(this.getWARRANT_ID_XML()) + "', '"
				+ escapeString(this.getWARRANT_CREATION_DATE()) + "', '"
				+ this.getWARRANT_ATTACHMENT_ID() + "', '"
				+ this.getPROCEDURE_TYPE_ID() + "', '"
				+ escapeString(this.getPROCEDURE_NUMBER()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_PK_ID='" + this.getWARRANT_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".WARRANT_PK_ID='"
				+ this.getWARRANT_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WARRANT_PK_ID='" + this.getWARRANT_PK_ID() + "'," +

		ALIAS + ".WARRANT_ID_XML='" + escapeString(this.getWARRANT_ID_XML())
				+ "', " +

				ALIAS + ".WARRANT_CREATION_DATE='"
				+ escapeString(this.getWARRANT_CREATION_DATE()) + "', " +

				ALIAS + ".WARRANT_ATTACHMENT_ID='"
				+ this.getWARRANT_ATTACHMENT_ID() + "'," +

				ALIAS + ".PROCEDURE_TYPE_ID='" + this.getPROCEDURE_TYPE_ID()
				+ "'," +

				ALIAS + ".PROCEDURE_NUMBER='"
				+ escapeString(this.getPROCEDURE_NUMBER()) + "' " +

				" where " + ALIAS + ".WARRANT_PK_ID='"
				+ this.getWARRANT_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WARRANT_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".WARRANT_ID_XML like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ATTACHMENT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_NUMBER like '%" + filtro + "%' ";
	}

	public WarrantsBean toBean() throws RdhiDAOException {
		try {
			WarrantsBean obj = new WarrantsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
