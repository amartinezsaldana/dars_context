// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AdHierarchyNodesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AdHierarchyNodesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "AD_HIERARCHY_NODES";
	public static final String ALIAS = "ad_hierarchy_nodes";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int AD_H_NODE_PK_ID;
	private String AD_H_NODE_STR;
	private String COD_H_NODE_STR;

	public AdHierarchyNodesDAO() {
	}

	public AdHierarchyNodesDAO(int AD_H_NODE_PK_ID, String AD_H_NODE_STR,
			String COD_H_NODE_STR) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
		this.AD_H_NODE_STR = AD_H_NODE_STR;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public int getAD_H_NODE_PK_ID() {
		return AD_H_NODE_PK_ID;
	}

	public void setAD_H_NODE_PK_ID(int AD_H_NODE_PK_ID) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
	}

	public String getAD_H_NODE_STR() {
		return Utiles.esNulo(AD_H_NODE_STR);
	}

	public void setAD_H_NODE_STR(String AD_H_NODE_STR) {
		this.AD_H_NODE_STR = AD_H_NODE_STR;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);
	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AD_H_NODE_PK_ID = r.getInt("AD_H_NODE_PK_ID");
			AD_H_NODE_STR = r.getString("AD_H_NODE_STR");
			COD_H_NODE_STR = r.getString("COD_H_NODE_STR");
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
				+ " ( AD_H_NODE_PK_ID, AD_H_NODE_STR, COD_H_NODE_STR ) Values ( '"
				+ this.getAD_H_NODE_PK_ID() + "', '"
				+ escapeString(this.getAD_H_NODE_STR()) + "', '"
				+ escapeString(this.getCOD_H_NODE_STR()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AD_H_NODE_PK_ID='" + this.getAD_H_NODE_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".AD_H_NODE_PK_ID='"
				+ this.getAD_H_NODE_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".AD_H_NODE_PK_ID='" + this.getAD_H_NODE_PK_ID() + "'," +

		ALIAS + ".AD_H_NODE_STR='" + escapeString(this.getAD_H_NODE_STR())
				+ "', " +

				ALIAS + ".COD_H_NODE_STR='"
				+ escapeString(this.getCOD_H_NODE_STR()) + "' " +

				" where " + ALIAS + ".AD_H_NODE_PK_ID='"
				+ this.getAD_H_NODE_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".AD_H_NODE_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".AD_H_NODE_STR like '%" + filtro + "%' or"
				+ ALIAS + ".COD_H_NODE_STR like '%" + filtro + "%' ";
	}

	public AdHierarchyNodesBean toBean() throws RdhiDAOException {
		try {
			AdHierarchyNodesBean obj = new AdHierarchyNodesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
