// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo11TraficoDatosBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo11TraficoDatosDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_11_TRAFICO_DATOS";
	public static final String ALIAS = "tipo_11_trafico_datos";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_11_ID;
	private String SENTIDO_ORIGEN;
	private String LINEA_ORIGEN;
	private String IMSI_ORIGEN;
	private String IMEI_ORIGEN;
	private String SENTIDO_DESTINO;
	private String LINEA_DESTINO;
	private String IMSI_DESTINO;
	private String IMEI_DESTINO;
	private String FECHA_INICIO;
	private String FECHA_FIN;
	private String DURACION;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo11TraficoDatosDAO() {
	}

	public Tipo11TraficoDatosDAO(int TIPO_11_ID, int RESPONSE_ID) {
		this.TIPO_11_ID = TIPO_11_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo11TraficoDatosDAO(int TIPO_11_ID, String SENTIDO_ORIGEN,
			String LINEA_ORIGEN, String IMSI_ORIGEN, String IMEI_ORIGEN,
			String SENTIDO_DESTINO, String LINEA_DESTINO, String IMSI_DESTINO,
			String IMEI_DESTINO, String FECHA_INICIO, String FECHA_FIN,
			String DURACION, int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_11_ID = TIPO_11_ID;
		this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
		this.LINEA_ORIGEN = LINEA_ORIGEN;
		this.IMSI_ORIGEN = IMSI_ORIGEN;
		this.IMEI_ORIGEN = IMEI_ORIGEN;
		this.SENTIDO_DESTINO = SENTIDO_DESTINO;
		this.LINEA_DESTINO = LINEA_DESTINO;
		this.IMSI_DESTINO = IMSI_DESTINO;
		this.IMEI_DESTINO = IMEI_DESTINO;
		this.FECHA_INICIO = FECHA_INICIO;
		this.FECHA_FIN = FECHA_FIN;
		this.DURACION = DURACION;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_11_ID() {
		return TIPO_11_ID;
	}

	public void setTIPO_11_ID(int TIPO_11_ID) {
		this.TIPO_11_ID = TIPO_11_ID;
	}

	public String getSENTIDO_ORIGEN() {
		return Utiles.esNulo(SENTIDO_ORIGEN);
	}

	public void setSENTIDO_ORIGEN(String SENTIDO_ORIGEN) {
		this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
	}

	public String getLINEA_ORIGEN() {
		return Utiles.esNulo(LINEA_ORIGEN);
	}

	public void setLINEA_ORIGEN(String LINEA_ORIGEN) {
		this.LINEA_ORIGEN = LINEA_ORIGEN;
	}

	public String getIMSI_ORIGEN() {
		return Utiles.esNulo(IMSI_ORIGEN);
	}

	public void setIMSI_ORIGEN(String IMSI_ORIGEN) {
		this.IMSI_ORIGEN = IMSI_ORIGEN;
	}

	public String getIMEI_ORIGEN() {
		return Utiles.esNulo(IMEI_ORIGEN);
	}

	public void setIMEI_ORIGEN(String IMEI_ORIGEN) {
		this.IMEI_ORIGEN = IMEI_ORIGEN;
	}

	public String getSENTIDO_DESTINO() {
		return Utiles.esNulo(SENTIDO_DESTINO);
	}

	public void setSENTIDO_DESTINO(String SENTIDO_DESTINO) {
		this.SENTIDO_DESTINO = SENTIDO_DESTINO;
	}

	public String getLINEA_DESTINO() {
		return Utiles.esNulo(LINEA_DESTINO);
	}

	public void setLINEA_DESTINO(String LINEA_DESTINO) {
		this.LINEA_DESTINO = LINEA_DESTINO;
	}

	public String getIMSI_DESTINO() {
		return Utiles.esNulo(IMSI_DESTINO);
	}

	public void setIMSI_DESTINO(String IMSI_DESTINO) {
		this.IMSI_DESTINO = IMSI_DESTINO;
	}

	public String getIMEI_DESTINO() {
		return Utiles.esNulo(IMEI_DESTINO);
	}

	public void setIMEI_DESTINO(String IMEI_DESTINO) {
		this.IMEI_DESTINO = IMEI_DESTINO;
	}

	public String getFECHA_INICIO() {
		return Utiles.esNulo(FECHA_INICIO);
	}

	public void setFECHA_INICIO(String FECHA_INICIO) {
		this.FECHA_INICIO = FECHA_INICIO;
	}

	public String getFECHA_FIN() {
		return Utiles.esNulo(FECHA_FIN);
	}

	public void setFECHA_FIN(String FECHA_FIN) {
		this.FECHA_FIN = FECHA_FIN;
	}

	public String getDURACION() {
		return Utiles.esNulo(DURACION);
	}

	public void setDURACION(String DURACION) {
		this.DURACION = DURACION;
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
			TIPO_11_ID = r.getInt("TIPO_11_ID");
			SENTIDO_ORIGEN = r.getString("SENTIDO_ORIGEN");
			LINEA_ORIGEN = r.getString("LINEA_ORIGEN");
			IMSI_ORIGEN = r.getString("IMSI_ORIGEN");
			IMEI_ORIGEN = r.getString("IMEI_ORIGEN");
			SENTIDO_DESTINO = r.getString("SENTIDO_DESTINO");
			LINEA_DESTINO = r.getString("LINEA_DESTINO");
			IMSI_DESTINO = r.getString("IMSI_DESTINO");
			IMEI_DESTINO = r.getString("IMEI_DESTINO");
			FECHA_INICIO = r.getString("FECHA_INICIO");
			FECHA_FIN = r.getString("FECHA_FIN");
			DURACION = r.getString("DURACION");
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
				+ " ( TIPO_11_ID, SENTIDO_ORIGEN, LINEA_ORIGEN, IMSI_ORIGEN, IMEI_ORIGEN, SENTIDO_DESTINO, LINEA_DESTINO, IMSI_DESTINO, IMEI_DESTINO, FECHA_INICIO, FECHA_FIN, DURACION, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_11_ID() + "', '"
				+ escapeString(this.getSENTIDO_ORIGEN()) + "', '"
				+ escapeString(this.getLINEA_ORIGEN()) + "', '"
				+ escapeString(this.getIMSI_ORIGEN()) + "', '"
				+ escapeString(this.getIMEI_ORIGEN()) + "', '"
				+ escapeString(this.getSENTIDO_DESTINO()) + "', '"
				+ escapeString(this.getLINEA_DESTINO()) + "', '"
				+ escapeString(this.getIMSI_DESTINO()) + "', '"
				+ escapeString(this.getIMEI_DESTINO()) + "', '"
				+ escapeString(this.getFECHA_INICIO()) + "', '"
				+ escapeString(this.getFECHA_FIN()) + "', '"
				+ escapeString(this.getDURACION()) + "', '"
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
				+ ".TIPO_11_ID='" + this.getTIPO_11_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_11_ID='" + this.getTIPO_11_ID()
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

		ALIAS + ".TIPO_11_ID='" + this.getTIPO_11_ID() + "'," +

		ALIAS + ".SENTIDO_ORIGEN='" + escapeString(this.getSENTIDO_ORIGEN())
				+ "', " +

				ALIAS + ".LINEA_ORIGEN='"
				+ escapeString(this.getLINEA_ORIGEN()) + "', " +

				ALIAS + ".IMSI_ORIGEN='" + escapeString(this.getIMSI_ORIGEN())
				+ "', " +

				ALIAS + ".IMEI_ORIGEN='" + escapeString(this.getIMEI_ORIGEN())
				+ "', " +

				ALIAS + ".SENTIDO_DESTINO='"
				+ escapeString(this.getSENTIDO_DESTINO()) + "', " +

				ALIAS + ".LINEA_DESTINO='"
				+ escapeString(this.getLINEA_DESTINO()) + "', " +

				ALIAS + ".IMSI_DESTINO='"
				+ escapeString(this.getIMSI_DESTINO()) + "', " +

				ALIAS + ".IMEI_DESTINO='"
				+ escapeString(this.getIMEI_DESTINO()) + "', " +

				ALIAS + ".FECHA_INICIO='"
				+ escapeString(this.getFECHA_INICIO()) + "', " +

				ALIAS + ".FECHA_FIN='" + escapeString(this.getFECHA_FIN())
				+ "', " +

				ALIAS + ".DURACION='" + escapeString(this.getDURACION())
				+ "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_11_ID='" + this.getTIPO_11_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_11_ID like '%" + filtro + "%' or"
				+ ALIAS + ".SENTIDO_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".LINEA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".IMSI_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".IMEI_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".SENTIDO_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".LINEA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".IMSI_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".IMEI_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_INICIO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_FIN like '%" + filtro + "%' or" + ALIAS
				+ ".DURACION like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo11TraficoDatosBean toBean() throws RdhiDAOException {
		try {
			Tipo11TraficoDatosBean obj = new Tipo11TraficoDatosBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
