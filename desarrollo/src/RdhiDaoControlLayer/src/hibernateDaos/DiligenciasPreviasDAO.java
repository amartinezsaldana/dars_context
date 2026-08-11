// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.DiligenciasPreviasBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class DiligenciasPreviasDAO extends AbstractRdhiDAO {

	public static final String TABLA = "DILIGENCIAS_PREVIAS";
	public static final String ALIAS = "diligencias_previas";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int DILIG_PREV_ID;
	private String DILIG_PREV_NAME;
	private String COD_GRUPO;
	private int YEAR;
	private int AD_H_NODE_ID;

	public DiligenciasPreviasDAO() {
	}

	public DiligenciasPreviasDAO(int DILIG_PREV_ID, String DILIG_PREV_NAME) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public DiligenciasPreviasDAO(int DILIG_PREV_ID, String DILIG_PREV_NAME,
			String COD_GRUPO, int YEAR, int AD_H_NODE_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.YEAR = YEAR;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getDILIG_PREV_NAME() {
		return Utiles.esNulo(DILIG_PREV_NAME);
	}

	public void setDILIG_PREV_NAME(String DILIG_PREV_NAME) {
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public int getYEAR() {
		return YEAR;
	}

	public void setYEAR(int YEAR) {
		this.YEAR = YEAR;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			DILIG_PREV_ID = r.getInt("DILIG_PREV_ID");
			DILIG_PREV_NAME = r.getString("DILIG_PREV_NAME");
			COD_GRUPO = r.getString("COD_GRUPO");
			YEAR = r.getInt("YEAR");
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
				+ " ( DILIG_PREV_ID, DILIG_PREV_NAME, COD_GRUPO, YEAR, AD_H_NODE_ID ) Values ( '"
				+ this.getDILIG_PREV_ID() + "', '"
				+ escapeString(this.getDILIG_PREV_NAME()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '" + this.getYEAR()
				+ "', '" + this.getAD_H_NODE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".DILIG_PREV_ID='" + this.getDILIG_PREV_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".DILIG_PREV_ID='"
				+ this.getDILIG_PREV_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".DILIG_PREV_ID='" + this.getDILIG_PREV_ID() + "'," +

		ALIAS + ".DILIG_PREV_NAME='" + escapeString(this.getDILIG_PREV_NAME())
				+ "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".YEAR='" + this.getYEAR() + "'," +

				ALIAS + ".AD_H_NODE_ID='" + this.getAD_H_NODE_ID() + "'" +

				" where " + ALIAS + ".DILIG_PREV_ID='"
				+ this.getDILIG_PREV_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".DILIG_PREV_ID like '%" + filtro + "%' or"
				+ ALIAS + ".DILIG_PREV_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".YEAR like '%" + filtro + "%' or" + ALIAS
				+ ".AD_H_NODE_ID like '%" + filtro + "%' ";
	}

	public DiligenciasPreviasBean toBean() throws RdhiDAOException {
		try {
			DiligenciasPreviasBean obj = new DiligenciasPreviasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
