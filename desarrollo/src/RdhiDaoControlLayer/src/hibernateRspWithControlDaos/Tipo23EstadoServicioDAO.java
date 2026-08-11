// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo23EstadoServicioBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo23EstadoServicioDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_23_ESTADO_SERVICIO";
	public static final String ALIAS = "tipo_23_estado_servicio";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_23_ID;
	private String FECHA_ALTA;
	private String FECHA_BAJA;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo23EstadoServicioDAO() {
	}

	public Tipo23EstadoServicioDAO(int TIPO_23_ID, int RESPONSE_ID) {
		this.TIPO_23_ID = TIPO_23_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo23EstadoServicioDAO(int TIPO_23_ID, String FECHA_ALTA,
			String FECHA_BAJA, int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_23_ID = TIPO_23_ID;
		this.FECHA_ALTA = FECHA_ALTA;
		this.FECHA_BAJA = FECHA_BAJA;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_23_ID() {
		return TIPO_23_ID;
	}

	public void setTIPO_23_ID(int TIPO_23_ID) {
		this.TIPO_23_ID = TIPO_23_ID;
	}

	public String getFECHA_ALTA() {
		return Utiles.esNulo(FECHA_ALTA);
	}

	public void setFECHA_ALTA(String FECHA_ALTA) {
		this.FECHA_ALTA = FECHA_ALTA;
	}

	public String getFECHA_BAJA() {
		return Utiles.esNulo(FECHA_BAJA);
	}

	public void setFECHA_BAJA(String FECHA_BAJA) {
		this.FECHA_BAJA = FECHA_BAJA;
	}

	public int getRECORD_NUMBER() {
		return RECORD_NUMBER;
	}

	public void setRECORD_NUMBER(int RECORD_NUMBER) {
		this.RECORD_NUMBER = RECORD_NUMBER;
	}

	public String getADDITIONAL_OTHER_INFO() {
		return Utiles.esNulo(ADDITIONAL_OTHER_INFO);
	}

	public void setADDITIONAL_OTHER_INFO(String ADDITIONAL_OTHER_INFO) {
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	}

	public String getADDITIONAL_CONTACT_INFO() {
		return Utiles.esNulo(ADDITIONAL_CONTACT_INFO);
	}

	public void setADDITIONAL_CONTACT_INFO(String ADDITIONAL_CONTACT_INFO) {
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			TIPO_23_ID = r.getInt("TIPO_23_ID");
			FECHA_ALTA = r.getString("FECHA_ALTA");
			FECHA_BAJA = r.getString("FECHA_BAJA");
			RECORD_NUMBER = r.getInt("RECORD_NUMBER");
			ADDITIONAL_OTHER_INFO = r.getString("ADDITIONAL_OTHER_INFO");
			ADDITIONAL_CONTACT_INFO = r.getString("ADDITIONAL_CONTACT_INFO");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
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
				+ " ( TIPO_23_ID, FECHA_ALTA, FECHA_BAJA, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_23_ID() + "', '"
				+ escapeString(this.getFECHA_ALTA()) + "', '"
				+ escapeString(this.getFECHA_BAJA()) + "', '"
				+ this.getRECORD_NUMBER() + "', '"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', '"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', '"
				+ this.getRESPONSE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".TIPO_23_ID='" + this.getTIPO_23_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_23_ID='" + this.getTIPO_23_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".TIPO_23_ID='" + this.getTIPO_23_ID() + "'," +

		ALIAS + ".FECHA_ALTA='" + escapeString(this.getFECHA_ALTA()) + "', " +

		ALIAS + ".FECHA_BAJA='" + escapeString(this.getFECHA_BAJA()) + "', " +

		ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

		ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_23_ID='" + this.getTIPO_23_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_23_ID like '%" + filtro + "%' or"
				+ ALIAS + ".FECHA_ALTA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_BAJA like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo23EstadoServicioBean toBean() throws RdhiDAOException {
		try {
			Tipo23EstadoServicioBean obj = new Tipo23EstadoServicioBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
