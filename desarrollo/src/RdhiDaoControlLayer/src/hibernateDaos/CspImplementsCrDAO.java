// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CspImplementsCrBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CspImplementsCrDAO extends AbstractRdhiDAO {

	public static final String TABLA = "CSP_IMPLEMENTS_CR";
	public static final String ALIAS = "csp_implements_cr";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CSP_IMPLEMENTS_CR_ID;
	private int CSP_ID;
	private int CR_ID;
	private int CR_IMPLEMENTED;

	public CspImplementsCrDAO() {
	}

	public CspImplementsCrDAO(int CSP_IMPLEMENTS_CR_ID, int CSP_ID, int CR_ID,
			int CR_IMPLEMENTED) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
		this.CSP_ID = CSP_ID;
		this.CR_ID = CR_ID;
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public int getCSP_IMPLEMENTS_CR_ID() {
		return CSP_IMPLEMENTS_CR_ID;
	}

	public void setCSP_IMPLEMENTS_CR_ID(int CSP_IMPLEMENTS_CR_ID) {
		this.CSP_IMPLEMENTS_CR_ID = CSP_IMPLEMENTS_CR_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getCR_IMPLEMENTED() {
		return CR_IMPLEMENTED;
	}

	public void setCR_IMPLEMENTED(int CR_IMPLEMENTED) {
		this.CR_IMPLEMENTED = CR_IMPLEMENTED;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMPLEMENTS_CR_ID = r.getInt("CSP_IMPLEMENTS_CR_ID");
			CSP_ID = r.getInt("CSP_ID");
			CR_ID = r.getInt("CR_ID");
			CR_IMPLEMENTED = r.getInt("CR_IMPLEMENTED");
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
				+ " ( CSP_IMPLEMENTS_CR_ID, CSP_ID, CR_ID, CR_IMPLEMENTED ) Values ( '"
				+ this.getCSP_IMPLEMENTS_CR_ID() + "', '" + this.getCSP_ID()
				+ "', '" + this.getCR_ID() + "', '" + this.getCR_IMPLEMENTED()
				+ "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_ID='" + this.getCSP_IMPLEMENTS_CR_ID()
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
				+ " where " + ALIAS + ".CSP_IMPLEMENTS_CR_ID='"
				+ this.getCSP_IMPLEMENTS_CR_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_IMPLEMENTS_CR_ID='" + this.getCSP_IMPLEMENTS_CR_ID()
				+ "'," +

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

				ALIAS + ".CR_IMPLEMENTED='" + this.getCR_IMPLEMENTED() + "'" +

				" where " + ALIAS + ".CSP_IMPLEMENTS_CR_ID='"
				+ this.getCSP_IMPLEMENTS_CR_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_IMPLEMENTS_CR_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CSP_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CR_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CR_IMPLEMENTED like '%" + filtro + "%' ";
	}

	public CspImplementsCrBean toBean() throws RdhiDAOException {
		try {
			CspImplementsCrBean obj = new CspImplementsCrBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
