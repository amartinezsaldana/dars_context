// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.SignaturesTypesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class SignaturesTypesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "SIGNATURES_TYPES";
	public static final String ALIAS = "signatures_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int SIGNATURES_TYPES_ID;
	private String SIGNATURES_TYPES_NAME;
	private String SIGNATURES_TYPES_EXTENSION;

	public SignaturesTypesDAO() {
	}

	public SignaturesTypesDAO(int SIGNATURES_TYPES_ID,
			String SIGNATURES_TYPES_NAME, String SIGNATURES_TYPES_EXTENSION) {
		this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
		this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
		this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
	}

	public int getSIGNATURES_TYPES_ID() {
		return SIGNATURES_TYPES_ID;
	}

	public void setSIGNATURES_TYPES_ID(int SIGNATURES_TYPES_ID) {
		this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
	}

	public String getSIGNATURES_TYPES_NAME() {
		return Utiles.esNulo(SIGNATURES_TYPES_NAME);
	}

	public void setSIGNATURES_TYPES_NAME(String SIGNATURES_TYPES_NAME) {
		this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
	}

	public String getSIGNATURES_TYPES_EXTENSION() {
		return Utiles.esNulo(SIGNATURES_TYPES_EXTENSION);
	}

	public void setSIGNATURES_TYPES_EXTENSION(String SIGNATURES_TYPES_EXTENSION) {
		this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SIGNATURES_TYPES_ID = r.getInt("SIGNATURES_TYPES_ID");
			SIGNATURES_TYPES_NAME = r.getString("SIGNATURES_TYPES_NAME");
			SIGNATURES_TYPES_EXTENSION = r
					.getString("SIGNATURES_TYPES_EXTENSION");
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
				+ " ( SIGNATURES_TYPES_ID, SIGNATURES_TYPES_NAME, SIGNATURES_TYPES_EXTENSION ) Values ( '"
				+ this.getSIGNATURES_TYPES_ID() + "', '"
				+ escapeString(this.getSIGNATURES_TYPES_NAME()) + "', '"
				+ escapeString(this.getSIGNATURES_TYPES_EXTENSION()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SIGNATURES_TYPES_ID='" + this.getSIGNATURES_TYPES_ID()
				+ "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SIGNATURES_TYPES_ID='"
				+ this.getSIGNATURES_TYPES_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SIGNATURES_TYPES_ID='" + this.getSIGNATURES_TYPES_ID() + "',"
				+

				ALIAS + ".SIGNATURES_TYPES_NAME='"
				+ escapeString(this.getSIGNATURES_TYPES_NAME()) + "', " +

				ALIAS + ".SIGNATURES_TYPES_EXTENSION='"
				+ escapeString(this.getSIGNATURES_TYPES_EXTENSION()) + "' " +

				" where " + ALIAS + ".SIGNATURES_TYPES_ID='"
				+ this.getSIGNATURES_TYPES_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SIGNATURES_TYPES_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SIGNATURES_TYPES_NAME like '%" + filtro
				+ "%' or" + ALIAS + ".SIGNATURES_TYPES_EXTENSION like '%"
				+ filtro + "%' ";
	}

	public SignaturesTypesBean toBean() throws RdhiDAOException {
		try {
			SignaturesTypesBean obj = new SignaturesTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
