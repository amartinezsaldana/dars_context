// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrealtasBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrealtasDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PREALTAS";
	public static final String ALIAS = "prealtas";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PREALTA_PK_ID;
	private String PREALTA_ID;
	private String CREATION_DATE;
	private int CSP_ID;
	private String COD_GRUPO;
	private String PREALTA_STATE_NAME;
	private String EDITING_USER_NAME;
	private int AD_H_NODE_ID;

	public PrealtasDAO() {
	}

	public PrealtasDAO(int PREALTA_PK_ID, String PREALTA_ID,
			String CREATION_DATE) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
	}

	public PrealtasDAO(int PREALTA_PK_ID, String PREALTA_ID,
			String CREATION_DATE, int CSP_ID, String COD_GRUPO,
			String PREALTA_STATE_NAME, String EDITING_USER_NAME,
			int AD_H_NODE_ID) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.CSP_ID = CSP_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getPREALTA_PK_ID() {
		return PREALTA_PK_ID;
	}

	public void setPREALTA_PK_ID(int PREALTA_PK_ID) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
	}

	public String getPREALTA_ID() {
		return Utiles.esNulo(PREALTA_ID);
	}

	public void setPREALTA_ID(String PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);
	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}


	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_PK_ID = r.getInt("PREALTA_PK_ID");
			PREALTA_ID = r.getString("PREALTA_ID");
			CREATION_DATE = r.getString("CREATION_DATE");
			CSP_ID = r.getInt("CSP_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			PREALTA_STATE_NAME = r.getString("PREALTA_STATE_NAME");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			AD_H_NODE_ID = r.getInt("AD_H_NODE_ID");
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
				+ " ( PREALTA_PK_ID, PREALTA_ID, CREATION_DATE, CSP_ID, COD_GRUPO, PREALTA_STATE_NAME, EDITING_USER_NAME, AD_H_NODE_ID ) Values ( '"
				+ this.getPREALTA_PK_ID() + "', '"
				+ escapeString(this.getPREALTA_ID()) + "', '"
				+ escapeString(this.getCREATION_DATE()) + "', '"
				+ this.getCSP_ID() + "', '" + escapeString(this.getCOD_GRUPO())
				+ "', '" + escapeString(this.getPREALTA_STATE_NAME()) + "', '"
				+ escapeString(this.getEDITING_USER_NAME()) + "', '"
				+ this.getAD_H_NODE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_PK_ID='" + this.getPREALTA_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PREALTA_PK_ID='"
				+ this.getPREALTA_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PREALTA_PK_ID='" + this.getPREALTA_PK_ID() + "'," +

		ALIAS + ".PREALTA_ID='" + escapeString(this.getPREALTA_ID()) + "', " +

		ALIAS + ".CREATION_DATE='" + escapeString(this.getCREATION_DATE())
				+ "', " +

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".PREALTA_STATE_NAME='"
				+ escapeString(this.getPREALTA_STATE_NAME()) + "', " +

				ALIAS + ".EDITING_USER_NAME='"
				+ escapeString(this.getEDITING_USER_NAME()) + "', " +

				ALIAS + ".AD_H_NODE_ID='" + this.getAD_H_NODE_ID() + "'" +

				" where " + ALIAS + ".PREALTA_PK_ID='"
				+ this.getPREALTA_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PREALTA_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".PREALTA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".PREALTA_STATE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".EDITING_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".AD_H_NODE_ID like '%" + filtro + "%' ";
	}

	public PrealtasBean toBean() throws RdhiDAOException {
		try {
			PrealtasBean obj = new PrealtasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
