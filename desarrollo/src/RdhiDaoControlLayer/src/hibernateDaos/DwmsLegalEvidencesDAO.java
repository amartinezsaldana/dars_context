// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.DwmsLegalEvidencesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class DwmsLegalEvidencesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "DWMS_LEGAL_EVIDENCES";
	public static final String ALIAS = "dwms_legal_evidences";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int LE_PK_ID;
	private String LE_REFERENCE_NUMBER;
	private String LE_DATE;
	private int LE_STATE_ID;
	private String LE_USER_NAME;
	private String LE_FILE_PATH;
	private String LE_FILE_NAME;
	private String COD_GRUPO;
	private int AD_H_NODE_ID;

	public DwmsLegalEvidencesDAO() {
	}

	public DwmsLegalEvidencesDAO(int LE_PK_ID, String LE_REFERENCE_NUMBER,
			String LE_DATE, int LE_STATE_ID, String LE_USER_NAME) {
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public DwmsLegalEvidencesDAO(int LE_PK_ID, String LE_REFERENCE_NUMBER,
			String LE_DATE, int LE_STATE_ID, String LE_USER_NAME,
			String LE_FILE_PATH, String LE_FILE_NAME, String COD_GRUPO,
			int AD_H_NODE_ID) {
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
		this.LE_FILE_PATH = LE_FILE_PATH;
		this.LE_FILE_NAME = LE_FILE_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getLE_PK_ID() {
		return LE_PK_ID;
	}

	public void setLE_PK_ID(int LE_PK_ID) {
		this.LE_PK_ID = LE_PK_ID;
	}

	public String getLE_REFERENCE_NUMBER() {
		return Utiles.esNulo(LE_REFERENCE_NUMBER);
	}

	public void setLE_REFERENCE_NUMBER(String LE_REFERENCE_NUMBER) {
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
	}

	public String getLE_DATE() {
		return Utiles.esNulo(LE_DATE);
	}

	public void setLE_DATE(String LE_DATE) {
		this.LE_DATE = LE_DATE;
	}

	public int getLE_STATE_ID() {
		return LE_STATE_ID;
	}

	public void setLE_STATE_ID(int LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_USER_NAME() {
		return Utiles.esNulo(LE_USER_NAME);
	}

	public void setLE_USER_NAME(String LE_USER_NAME) {
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public String getLE_FILE_PATH() {
		return Utiles.esNulo(LE_FILE_PATH);
	}

	public void setLE_FILE_PATH(String LE_FILE_PATH) {
		this.LE_FILE_PATH = LE_FILE_PATH;
	}

	public String getLE_FILE_NAME() {
		return Utiles.esNulo(LE_FILE_NAME);
	}

	public void setLE_FILE_NAME(String LE_FILE_NAME) {
		this.LE_FILE_NAME = LE_FILE_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LE_PK_ID = r.getInt("LE_PK_ID");
			LE_REFERENCE_NUMBER = r.getString("LE_REFERENCE_NUMBER");
			LE_DATE = r.getString("LE_DATE");
			LE_STATE_ID = r.getInt("LE_STATE_ID");
			LE_USER_NAME = r.getString("LE_USER_NAME");
			LE_FILE_PATH = r.getString("LE_FILE_PATH");
			LE_FILE_NAME = r.getString("LE_FILE_NAME");
			COD_GRUPO = r.getString("COD_GRUPO");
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
				+ " ( LE_PK_ID, LE_REFERENCE_NUMBER, LE_DATE, LE_STATE_ID, LE_USER_NAME, LE_FILE_PATH, LE_FILE_NAME, COD_GRUPO, AD_H_NODE_ID ) Values ( '"
				+ this.getLE_PK_ID() + "', '"
				+ escapeString(this.getLE_REFERENCE_NUMBER()) + "', '"
				+ escapeString(this.getLE_DATE()) + "', '"
				+ this.getLE_STATE_ID() + "', '"
				+ escapeString(this.getLE_USER_NAME()) + "', '"
				+ escapeString(this.getLE_FILE_PATH()) + "', '"
				+ escapeString(this.getLE_FILE_NAME()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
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
				+ ".LE_PK_ID='" + this.getLE_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LE_PK_ID='" + this.getLE_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".LE_PK_ID='" + this.getLE_PK_ID() + "'," +

		ALIAS + ".LE_REFERENCE_NUMBER='"
				+ escapeString(this.getLE_REFERENCE_NUMBER()) + "', " +

				ALIAS + ".LE_DATE='" + escapeString(this.getLE_DATE()) + "', " +

				ALIAS + ".LE_STATE_ID='" + this.getLE_STATE_ID() + "'," +

				ALIAS + ".LE_USER_NAME='"
				+ escapeString(this.getLE_USER_NAME()) + "', " +

				ALIAS + ".LE_FILE_PATH='"
				+ escapeString(this.getLE_FILE_PATH()) + "', " +

				ALIAS + ".LE_FILE_NAME='"
				+ escapeString(this.getLE_FILE_NAME()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".AD_H_NODE_ID='" + this.getAD_H_NODE_ID() + "'" +

				" where " + ALIAS + ".LE_PK_ID='" + this.getLE_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LE_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".LE_REFERENCE_NUMBER like '%" + filtro + "%' or"
				+ ALIAS + ".LE_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".LE_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LE_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".LE_FILE_PATH like '%" + filtro + "%' or" + ALIAS
				+ ".LE_FILE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".AD_H_NODE_ID like '%" + filtro + "%' ";
	}

	public DwmsLegalEvidencesBean toBean() throws RdhiDAOException {
		try {
			DwmsLegalEvidencesBean obj = new DwmsLegalEvidencesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
