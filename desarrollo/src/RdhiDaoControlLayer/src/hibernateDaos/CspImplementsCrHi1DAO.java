// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CspImplementsCrHi1Bean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CspImplementsCrHi1DAO extends AbstractRdhiDAO {

	public static final String TABLA = "CSP_IMPLEMENTS_CR_HI1";
	public static final String ALIAS = "csp_implements_cr_hi1";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CSP_IMPLEMENTS_CR_HI1_PK_ID;
	private int CSP_ID;
	private int HI1_CR_ID;
	private int HI1_CR_IMPL;

	public CspImplementsCrHi1DAO() {
	}

	public CspImplementsCrHi1DAO(int CSP_IMPLEMENTS_CR_HI1_PK_ID, int CSP_ID,
			int HI1_CR_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public CspImplementsCrHi1DAO(int CSP_IMPLEMENTS_CR_HI1_PK_ID, int CSP_ID,
			int HI1_CR_ID, int HI1_CR_IMPL) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
		this.CSP_ID = CSP_ID;
		this.HI1_CR_ID = HI1_CR_ID;
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public int getCSP_IMPLEMENTS_CR_HI1_PK_ID() {
		return CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public void setCSP_IMPLEMENTS_CR_HI1_PK_ID(int CSP_IMPLEMENTS_CR_HI1_PK_ID) {
		this.CSP_IMPLEMENTS_CR_HI1_PK_ID = CSP_IMPLEMENTS_CR_HI1_PK_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getHI1_CR_ID() {
		return HI1_CR_ID;
	}

	public void setHI1_CR_ID(int HI1_CR_ID) {
		this.HI1_CR_ID = HI1_CR_ID;
	}

	public int getHI1_CR_IMPL() {
		return HI1_CR_IMPL;
	}

	public void setHI1_CR_IMPL(int HI1_CR_IMPL) {
		this.HI1_CR_IMPL = HI1_CR_IMPL;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMPLEMENTS_CR_HI1_PK_ID = r
					.getInt("CSP_IMPLEMENTS_CR_HI1_PK_ID");
			CSP_ID = r.getInt("CSP_ID");
			HI1_CR_ID = r.getInt("HI1_CR_ID");
			HI1_CR_IMPL = r.getInt("HI1_CR_IMPL");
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
				+ " ( CSP_IMPLEMENTS_CR_HI1_PK_ID, CSP_ID, HI1_CR_ID, HI1_CR_IMPL ) Values ( '"
				+ this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() + "', '"
				+ this.getCSP_ID() + "', '" + this.getHI1_CR_ID() + "', '"
				+ this.getHI1_CR_IMPL() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMPLEMENTS_CR_HI1_PK_ID='"
				+ this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CSP_IMPLEMENTS_CR_HI1_PK_ID='"
				+ this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_IMPLEMENTS_CR_HI1_PK_ID='"
				+ this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() + "'," +

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".HI1_CR_ID='" + this.getHI1_CR_ID() + "'," +

				ALIAS + ".HI1_CR_IMPL='" + this.getHI1_CR_IMPL() + "'" +

				" where " + ALIAS + ".CSP_IMPLEMENTS_CR_HI1_PK_ID='"
				+ this.getCSP_IMPLEMENTS_CR_HI1_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_IMPLEMENTS_CR_HI1_PK_ID like '%"
				+ filtro + "%' or" + ALIAS + ".CSP_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_CR_ID like '%" + filtro + "%' or"
				+ ALIAS + ".HI1_CR_IMPL like '%" + filtro + "%' ";
	}

	public CspImplementsCrHi1Bean toBean() throws RdhiDAOException {
		try {
			CspImplementsCrHi1Bean obj = new CspImplementsCrHi1Bean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
