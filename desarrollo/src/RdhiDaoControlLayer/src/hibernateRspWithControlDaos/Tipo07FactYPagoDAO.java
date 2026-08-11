// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo07FactYPagoBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo07FactYPagoDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_07_FACT_Y_PAGO";
	public static final String ALIAS = "tipo_07_fact_y_pago";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_07_ID;
	private String LINEA;
	private String FECHA_ALTA;
	private String FECHA_BAJA;
	private String TIPO_CONTRATO;
	private String MEDIO_PAGO_PREPAGO;
	private String MEDIO_PAGO_CONTRATO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo07FactYPagoDAO() {
	}

	public Tipo07FactYPagoDAO(int TIPO_07_ID, int RESPONSE_ID) {
		this.TIPO_07_ID = TIPO_07_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo07FactYPagoDAO(int TIPO_07_ID, String LINEA, String FECHA_ALTA,
			String FECHA_BAJA, String TIPO_CONTRATO, String MEDIO_PAGO_PREPAGO,
			String MEDIO_PAGO_CONTRATO, int RECORD_NUMBER,
			String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO,
			int RESPONSE_ID) {
		this.TIPO_07_ID = TIPO_07_ID;
		this.LINEA = LINEA;
		this.FECHA_ALTA = FECHA_ALTA;
		this.FECHA_BAJA = FECHA_BAJA;
		this.TIPO_CONTRATO = TIPO_CONTRATO;
		this.MEDIO_PAGO_PREPAGO = MEDIO_PAGO_PREPAGO;
		this.MEDIO_PAGO_CONTRATO = MEDIO_PAGO_CONTRATO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_07_ID() {
		return TIPO_07_ID;
	}

	public void setTIPO_07_ID(int TIPO_07_ID) {
		this.TIPO_07_ID = TIPO_07_ID;
	}

	public String getLINEA() {
		return Utiles.esNulo(LINEA);
	}

	public void setLINEA(String LINEA) {
		this.LINEA = LINEA;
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

	public String getTIPO_CONTRATO() {
		return Utiles.esNulo(TIPO_CONTRATO);
	}

	public void setTIPO_CONTRATO(String TIPO_CONTRATO) {
		this.TIPO_CONTRATO = TIPO_CONTRATO;
	}

	public String getMEDIO_PAGO_PREPAGO() {
		return Utiles.esNulo(MEDIO_PAGO_PREPAGO);
	}

	public void setMEDIO_PAGO_PREPAGO(String MEDIO_PAGO_PREPAGO) {
		this.MEDIO_PAGO_PREPAGO = MEDIO_PAGO_PREPAGO;
	}

	public String getMEDIO_PAGO_CONTRATO() {
		return Utiles.esNulo(MEDIO_PAGO_CONTRATO);
	}

	public void setMEDIO_PAGO_CONTRATO(String MEDIO_PAGO_CONTRATO) {
		this.MEDIO_PAGO_CONTRATO = MEDIO_PAGO_CONTRATO;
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
			TIPO_07_ID = r.getInt("TIPO_07_ID");
			LINEA = r.getString("LINEA");
			FECHA_ALTA = r.getString("FECHA_ALTA");
			FECHA_BAJA = r.getString("FECHA_BAJA");
			TIPO_CONTRATO = r.getString("TIPO_CONTRATO");
			MEDIO_PAGO_PREPAGO = r.getString("MEDIO_PAGO_PREPAGO");
			MEDIO_PAGO_CONTRATO = r.getString("MEDIO_PAGO_CONTRATO");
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
				+ " ( TIPO_07_ID, LINEA, FECHA_ALTA, FECHA_BAJA, TIPO_CONTRATO, MEDIO_PAGO_PREPAGO, MEDIO_PAGO_CONTRATO, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_07_ID() + "', '" + escapeString(this.getLINEA())
				+ "', '" + escapeString(this.getFECHA_ALTA()) + "', '"
				+ escapeString(this.getFECHA_BAJA()) + "', '"
				+ escapeString(this.getTIPO_CONTRATO()) + "', '"
				+ escapeString(this.getMEDIO_PAGO_PREPAGO()) + "', '"
				+ escapeString(this.getMEDIO_PAGO_CONTRATO()) + "', '"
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
				+ ".TIPO_07_ID='" + this.getTIPO_07_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_07_ID='" + this.getTIPO_07_ID()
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

		ALIAS + ".TIPO_07_ID='" + this.getTIPO_07_ID() + "'," +

		ALIAS + ".LINEA='" + escapeString(this.getLINEA()) + "', " +

		ALIAS + ".FECHA_ALTA='" + escapeString(this.getFECHA_ALTA()) + "', " +

		ALIAS + ".FECHA_BAJA='" + escapeString(this.getFECHA_BAJA()) + "', " +

		ALIAS + ".TIPO_CONTRATO='" + escapeString(this.getTIPO_CONTRATO())
				+ "', " +

				ALIAS + ".MEDIO_PAGO_PREPAGO='"
				+ escapeString(this.getMEDIO_PAGO_PREPAGO()) + "', " +

				ALIAS + ".MEDIO_PAGO_CONTRATO='"
				+ escapeString(this.getMEDIO_PAGO_CONTRATO()) + "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_07_ID='" + this.getTIPO_07_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_07_ID like '%" + filtro + "%' or"
				+ ALIAS + ".LINEA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_ALTA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_BAJA like '%" + filtro + "%' or" + ALIAS
				+ ".TIPO_CONTRATO like '%" + filtro + "%' or" + ALIAS
				+ ".MEDIO_PAGO_PREPAGO like '%" + filtro + "%' or" + ALIAS
				+ ".MEDIO_PAGO_CONTRATO like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo07FactYPagoBean toBean() throws RdhiDAOException {
		try {
			Tipo07FactYPagoBean obj = new Tipo07FactYPagoBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
