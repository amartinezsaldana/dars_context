// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.IntegrationSourceSystemBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class IntegrationSourceSystemDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INTEGRATION_SOURCE_SYSTEM";
	public static final String ALIAS = "integration_source_system";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INTEGRATION_SOURCE_SYSTEM_ID;
	private String SOURCE_SYSTEM_SHOW;
	private String SOURCE_SYSTEM_DESC;
	private int LEA_MC_SYSTEM_ID;

	public IntegrationSourceSystemDAO() {
	}

	public IntegrationSourceSystemDAO(int INTEGRATION_SOURCE_SYSTEM_ID,
			String SOURCE_SYSTEM_SHOW) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public IntegrationSourceSystemDAO(int INTEGRATION_SOURCE_SYSTEM_ID,
			String SOURCE_SYSTEM_SHOW, String SOURCE_SYSTEM_DESC,
			int LEA_MC_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public int getINTEGRATION_SOURCE_SYSTEM_ID() {
		return INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public void setINTEGRATION_SOURCE_SYSTEM_ID(int INTEGRATION_SOURCE_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public String getSOURCE_SYSTEM_SHOW() {
		return Utiles.esNulo(SOURCE_SYSTEM_SHOW);
	}

	public void setSOURCE_SYSTEM_SHOW(String SOURCE_SYSTEM_SHOW) {
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public String getSOURCE_SYSTEM_DESC() {
		return Utiles.esNulo(SOURCE_SYSTEM_DESC);
	}

	public void setSOURCE_SYSTEM_DESC(String SOURCE_SYSTEM_DESC) {
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
	}

	public int getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;
	}

	public void setLEA_MC_SYSTEM_ID(int LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTEGRATION_SOURCE_SYSTEM_ID = r
					.getInt("INTEGRATION_SOURCE_SYSTEM_ID");
			SOURCE_SYSTEM_SHOW = r.getString("SOURCE_SYSTEM_SHOW");
			SOURCE_SYSTEM_DESC = r.getString("SOURCE_SYSTEM_DESC");
			LEA_MC_SYSTEM_ID = r.getInt("LEA_MC_SYSTEM_ID");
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
				+ " ( INTEGRATION_SOURCE_SYSTEM_ID, SOURCE_SYSTEM_SHOW, SOURCE_SYSTEM_DESC, LEA_MC_SYSTEM_ID ) Values ( '"
				+ this.getINTEGRATION_SOURCE_SYSTEM_ID() + "', '"
				+ escapeString(this.getSOURCE_SYSTEM_SHOW()) + "', '"
				+ escapeString(this.getSOURCE_SYSTEM_DESC()) + "', '"
				+ this.getLEA_MC_SYSTEM_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTEGRATION_SOURCE_SYSTEM_ID='"
				+ this.getINTEGRATION_SOURCE_SYSTEM_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INTEGRATION_SOURCE_SYSTEM_ID='"
				+ this.getINTEGRATION_SOURCE_SYSTEM_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INTEGRATION_SOURCE_SYSTEM_ID='"
				+ this.getINTEGRATION_SOURCE_SYSTEM_ID() + "'," +

				ALIAS + ".SOURCE_SYSTEM_SHOW='"
				+ escapeString(this.getSOURCE_SYSTEM_SHOW()) + "', " +

				ALIAS + ".SOURCE_SYSTEM_DESC='"
				+ escapeString(this.getSOURCE_SYSTEM_DESC()) + "', " +

				ALIAS + ".LEA_MC_SYSTEM_ID='" + this.getLEA_MC_SYSTEM_ID()
				+ "'" +

				" where " + ALIAS + ".INTEGRATION_SOURCE_SYSTEM_ID='"
				+ this.getINTEGRATION_SOURCE_SYSTEM_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INTEGRATION_SOURCE_SYSTEM_ID like '%"
				+ filtro + "%' or" + ALIAS + ".SOURCE_SYSTEM_SHOW like '%"
				+ filtro + "%' or" + ALIAS + ".SOURCE_SYSTEM_DESC like '%"
				+ filtro + "%' or" + ALIAS + ".LEA_MC_SYSTEM_ID like '%"
				+ filtro + "%' ";
	}

	public IntegrationSourceSystemBean toBean() throws RdhiDAOException {
		try {
			IntegrationSourceSystemBean obj = new IntegrationSourceSystemBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
