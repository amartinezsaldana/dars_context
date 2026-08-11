// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CspImplementsCspCasesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CspImplementsCspCasesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "CSP_IMPLEMENTS_CSP_CASES";
	public static final String ALIAS = "csp_implements_csp_cases";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CSP_IMP_CSP_CASES_PK_ID;
	private int CSP_ROOT_ID;
	private int CSP_RELATED_ID;
	private int CATALOG_REQ_ID;
	private int MODULE_ID;

	public CspImplementsCspCasesDAO() {
	}

	public CspImplementsCspCasesDAO(int CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public CspImplementsCspCasesDAO(int CSP_IMP_CSP_CASES_PK_ID,
			int CSP_ROOT_ID, int CSP_RELATED_ID, int CATALOG_REQ_ID,
			int MODULE_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
		this.CSP_ROOT_ID = CSP_ROOT_ID;
		this.CSP_RELATED_ID = CSP_RELATED_ID;
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public int getCSP_IMP_CSP_CASES_PK_ID() {
		return CSP_IMP_CSP_CASES_PK_ID;
	}

	public void setCSP_IMP_CSP_CASES_PK_ID(int CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public int getCSP_ROOT_ID() {
		return CSP_ROOT_ID;
	}

	public void setCSP_ROOT_ID(int CSP_ROOT_ID) {
		this.CSP_ROOT_ID = CSP_ROOT_ID;
	}

	public int getCSP_RELATED_ID() {
		return CSP_RELATED_ID;
	}

	public void setCSP_RELATED_ID(int CSP_RELATED_ID) {
		this.CSP_RELATED_ID = CSP_RELATED_ID;
	}

	public int getCATALOG_REQ_ID() {
		return CATALOG_REQ_ID;
	}

	public void setCATALOG_REQ_ID(int CATALOG_REQ_ID) {
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMP_CSP_CASES_PK_ID = r.getInt("CSP_IMP_CSP_CASES_PK_ID");
			CSP_ROOT_ID = r.getInt("CSP_ROOT_ID");
			CSP_RELATED_ID = r.getInt("CSP_RELATED_ID");
			CATALOG_REQ_ID = r.getInt("CATALOG_REQ_ID");
			MODULE_ID = r.getInt("MODULE_ID");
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
				+ " ( CSP_IMP_CSP_CASES_PK_ID, CSP_ROOT_ID, CSP_RELATED_ID, CATALOG_REQ_ID, MODULE_ID ) Values ( '"
				+ this.getCSP_IMP_CSP_CASES_PK_ID() + "', '"
				+ this.getCSP_ROOT_ID() + "', '" + this.getCSP_RELATED_ID()
				+ "', '" + this.getCATALOG_REQ_ID() + "', '"
				+ this.getMODULE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMP_CSP_CASES_PK_ID='"
				+ this.getCSP_IMP_CSP_CASES_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CSP_IMP_CSP_CASES_PK_ID='"
				+ this.getCSP_IMP_CSP_CASES_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_IMP_CSP_CASES_PK_ID='"
				+ this.getCSP_IMP_CSP_CASES_PK_ID() + "'," +

				ALIAS + ".CSP_ROOT_ID='" + this.getCSP_ROOT_ID() + "'," +

				ALIAS + ".CSP_RELATED_ID='" + this.getCSP_RELATED_ID() + "'," +

				ALIAS + ".CATALOG_REQ_ID='" + this.getCATALOG_REQ_ID() + "'," +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'" +

				" where " + ALIAS + ".CSP_IMP_CSP_CASES_PK_ID='"
				+ this.getCSP_IMP_CSP_CASES_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_IMP_CSP_CASES_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CSP_ROOT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CSP_RELATED_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CATALOG_REQ_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_ID like '%" + filtro + "%' ";
	}

	public CspImplementsCspCasesBean toBean() throws RdhiDAOException {
		try {
			CspImplementsCspCasesBean obj = new CspImplementsCspCasesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
