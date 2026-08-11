// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo13TraficoBtsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo13TraficoBtsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_13_TRAFICO_BTS";
	public static final String ALIAS = "tipo_13_trafico_bts";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_13_ID;
	private String SENTIDO_ORIGEN;
	private String NUMERO_ORIGEN;
	private String CGI_ORIGEN;
	private String LATITUD_CELDA_ORIGEN;
	private String LONGITUD_CELDA_ORIGEN;
	private String DIRECCION_CELDA_ORIGEN;
	private String PROVINCIA_CELDA_ORIGEN;
	private String LOCALIDAD_CELDA_ORIGEN;
	private String IMSI_ORIGEN;
	private String IMEI_ORIGEN;
	private String NOMBRE_CLIENTE_ORIGEN;
	private String APELLIDO_CLIENTE_ORIGEN;
	private String DIRECCION_CLIENTE_ORIGEN;
	private String TIPO_DOCUMENTO_ORIGEN;
	private String DOCUMENTO_ORIGEN;
	private String SENTIDO_DESTINO;
	private String NUMERO_DESTINO;
	private String CGI_DESTINO;
	private String LATITUD_CELDA_DESTINO;
	private String LONGITUD_CELDA_DESTINO;
	private String DIRECCION_CELDA_DESTINO;
	private String PROVINCIA_CELDA_DESTINO;
	private String LOCALIDAD_CELDA_DESTINO;
	private String IMSI_DESTINO;
	private String IMEI_DESTINO;
	private String NOMBRE_CLIENTE_DESTINO;
	private String APELLIDO_CLIENTE_DESTINO;
	private String DIRECCION_CLIENTE_DESTINO;
	private String TIPO_DOCUMENTO_DESTINO;
	private String DOCUMENTO_DESTINO;
	private String FECHA_INICIO;
	private String FECHA_FIN;
	private String DURACION;
	private String TIPO_COMUNICACION_EVENTO;
	private String TIPO_SERVICIO_EVENTO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo13TraficoBtsDAO() {
	}

	public Tipo13TraficoBtsDAO(int TIPO_13_ID, int RESPONSE_ID) {
		this.TIPO_13_ID = TIPO_13_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo13TraficoBtsDAO(int TIPO_13_ID, String SENTIDO_ORIGEN,
			String NUMERO_ORIGEN, String CGI_ORIGEN,
			String LATITUD_CELDA_ORIGEN, String LONGITUD_CELDA_ORIGEN,
			String DIRECCION_CELDA_ORIGEN, String PROVINCIA_CELDA_ORIGEN,
			String LOCALIDAD_CELDA_ORIGEN, String IMSI_ORIGEN,
			String IMEI_ORIGEN, String NOMBRE_CLIENTE_ORIGEN,
			String APELLIDO_CLIENTE_ORIGEN, String DIRECCION_CLIENTE_ORIGEN,
			String TIPO_DOCUMENTO_ORIGEN, String DOCUMENTO_ORIGEN,
			String SENTIDO_DESTINO, String NUMERO_DESTINO, String CGI_DESTINO,
			String LATITUD_CELDA_DESTINO, String LONGITUD_CELDA_DESTINO,
			String DIRECCION_CELDA_DESTINO, String PROVINCIA_CELDA_DESTINO,
			String LOCALIDAD_CELDA_DESTINO, String IMSI_DESTINO,
			String IMEI_DESTINO, String NOMBRE_CLIENTE_DESTINO,
			String APELLIDO_CLIENTE_DESTINO, String DIRECCION_CLIENTE_DESTINO,
			String TIPO_DOCUMENTO_DESTINO, String DOCUMENTO_DESTINO,
			String FECHA_INICIO, String FECHA_FIN, String DURACION,
			String TIPO_COMUNICACION_EVENTO, String TIPO_SERVICIO_EVENTO,
			int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_13_ID = TIPO_13_ID;
		this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
		this.NUMERO_ORIGEN = NUMERO_ORIGEN;
		this.CGI_ORIGEN = CGI_ORIGEN;
		this.LATITUD_CELDA_ORIGEN = LATITUD_CELDA_ORIGEN;
		this.LONGITUD_CELDA_ORIGEN = LONGITUD_CELDA_ORIGEN;
		this.DIRECCION_CELDA_ORIGEN = DIRECCION_CELDA_ORIGEN;
		this.PROVINCIA_CELDA_ORIGEN = PROVINCIA_CELDA_ORIGEN;
		this.LOCALIDAD_CELDA_ORIGEN = LOCALIDAD_CELDA_ORIGEN;
		this.IMSI_ORIGEN = IMSI_ORIGEN;
		this.IMEI_ORIGEN = IMEI_ORIGEN;
		this.NOMBRE_CLIENTE_ORIGEN = NOMBRE_CLIENTE_ORIGEN;
		this.APELLIDO_CLIENTE_ORIGEN = APELLIDO_CLIENTE_ORIGEN;
		this.DIRECCION_CLIENTE_ORIGEN = DIRECCION_CLIENTE_ORIGEN;
		this.TIPO_DOCUMENTO_ORIGEN = TIPO_DOCUMENTO_ORIGEN;
		this.DOCUMENTO_ORIGEN = DOCUMENTO_ORIGEN;
		this.SENTIDO_DESTINO = SENTIDO_DESTINO;
		this.NUMERO_DESTINO = NUMERO_DESTINO;
		this.CGI_DESTINO = CGI_DESTINO;
		this.LATITUD_CELDA_DESTINO = LATITUD_CELDA_DESTINO;
		this.LONGITUD_CELDA_DESTINO = LONGITUD_CELDA_DESTINO;
		this.DIRECCION_CELDA_DESTINO = DIRECCION_CELDA_DESTINO;
		this.PROVINCIA_CELDA_DESTINO = PROVINCIA_CELDA_DESTINO;
		this.LOCALIDAD_CELDA_DESTINO = LOCALIDAD_CELDA_DESTINO;
		this.IMSI_DESTINO = IMSI_DESTINO;
		this.IMEI_DESTINO = IMEI_DESTINO;
		this.NOMBRE_CLIENTE_DESTINO = NOMBRE_CLIENTE_DESTINO;
		this.APELLIDO_CLIENTE_DESTINO = APELLIDO_CLIENTE_DESTINO;
		this.DIRECCION_CLIENTE_DESTINO = DIRECCION_CLIENTE_DESTINO;
		this.TIPO_DOCUMENTO_DESTINO = TIPO_DOCUMENTO_DESTINO;
		this.DOCUMENTO_DESTINO = DOCUMENTO_DESTINO;
		this.FECHA_INICIO = FECHA_INICIO;
		this.FECHA_FIN = FECHA_FIN;
		this.DURACION = DURACION;
		this.TIPO_COMUNICACION_EVENTO = TIPO_COMUNICACION_EVENTO;
		this.TIPO_SERVICIO_EVENTO = TIPO_SERVICIO_EVENTO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_13_ID() {
		return TIPO_13_ID;
	}

	public void setTIPO_13_ID(int TIPO_13_ID) {
		this.TIPO_13_ID = TIPO_13_ID;
	}

	public String getSENTIDO_ORIGEN() {
		return Utiles.esNulo(SENTIDO_ORIGEN);
	}

	public void setSENTIDO_ORIGEN(String SENTIDO_ORIGEN) {
		this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
	}

	public String getNUMERO_ORIGEN() {
		return Utiles.esNulo(NUMERO_ORIGEN);
	}

	public void setNUMERO_ORIGEN(String NUMERO_ORIGEN) {
		this.NUMERO_ORIGEN = NUMERO_ORIGEN;
	}

	public String getCGI_ORIGEN() {
		return Utiles.esNulo(CGI_ORIGEN);
	}

	public void setCGI_ORIGEN(String CGI_ORIGEN) {
		this.CGI_ORIGEN = CGI_ORIGEN;
	}

	public String getLATITUD_CELDA_ORIGEN() {
		return Utiles.esNulo(LATITUD_CELDA_ORIGEN);
	}

	public void setLATITUD_CELDA_ORIGEN(String LATITUD_CELDA_ORIGEN) {
		this.LATITUD_CELDA_ORIGEN = LATITUD_CELDA_ORIGEN;
	}

	public String getLONGITUD_CELDA_ORIGEN() {
		return Utiles.esNulo(LONGITUD_CELDA_ORIGEN);
	}

	public void setLONGITUD_CELDA_ORIGEN(String LONGITUD_CELDA_ORIGEN) {
		this.LONGITUD_CELDA_ORIGEN = LONGITUD_CELDA_ORIGEN;
	}

	public String getDIRECCION_CELDA_ORIGEN() {
		return Utiles.esNulo(DIRECCION_CELDA_ORIGEN);
	}

	public void setDIRECCION_CELDA_ORIGEN(String DIRECCION_CELDA_ORIGEN) {
		this.DIRECCION_CELDA_ORIGEN = DIRECCION_CELDA_ORIGEN;
	}

	public String getPROVINCIA_CELDA_ORIGEN() {
		return Utiles.esNulo(PROVINCIA_CELDA_ORIGEN);
	}

	public void setPROVINCIA_CELDA_ORIGEN(String PROVINCIA_CELDA_ORIGEN) {
		this.PROVINCIA_CELDA_ORIGEN = PROVINCIA_CELDA_ORIGEN;
	}

	public String getLOCALIDAD_CELDA_ORIGEN() {
		return Utiles.esNulo(LOCALIDAD_CELDA_ORIGEN);
	}

	public void setLOCALIDAD_CELDA_ORIGEN(String LOCALIDAD_CELDA_ORIGEN) {
		this.LOCALIDAD_CELDA_ORIGEN = LOCALIDAD_CELDA_ORIGEN;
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

	public String getNOMBRE_CLIENTE_ORIGEN() {
		return Utiles.esNulo(NOMBRE_CLIENTE_ORIGEN);
	}

	public void setNOMBRE_CLIENTE_ORIGEN(String NOMBRE_CLIENTE_ORIGEN) {
		this.NOMBRE_CLIENTE_ORIGEN = NOMBRE_CLIENTE_ORIGEN;
	}

	public String getAPELLIDO_CLIENTE_ORIGEN() {
		return Utiles.esNulo(APELLIDO_CLIENTE_ORIGEN);
	}

	public void setAPELLIDO_CLIENTE_ORIGEN(String APELLIDO_CLIENTE_ORIGEN) {
		this.APELLIDO_CLIENTE_ORIGEN = APELLIDO_CLIENTE_ORIGEN;
	}

	public String getDIRECCION_CLIENTE_ORIGEN() {
		return Utiles.esNulo(DIRECCION_CLIENTE_ORIGEN);
	}

	public void setDIRECCION_CLIENTE_ORIGEN(String DIRECCION_CLIENTE_ORIGEN) {
		this.DIRECCION_CLIENTE_ORIGEN = DIRECCION_CLIENTE_ORIGEN;
	}

	public String getTIPO_DOCUMENTO_ORIGEN() {
		return Utiles.esNulo(TIPO_DOCUMENTO_ORIGEN);
	}

	public void setTIPO_DOCUMENTO_ORIGEN(String TIPO_DOCUMENTO_ORIGEN) {
		this.TIPO_DOCUMENTO_ORIGEN = TIPO_DOCUMENTO_ORIGEN;
	}

	public String getDOCUMENTO_ORIGEN() {
		return Utiles.esNulo(DOCUMENTO_ORIGEN);
	}

	public void setDOCUMENTO_ORIGEN(String DOCUMENTO_ORIGEN) {
		this.DOCUMENTO_ORIGEN = DOCUMENTO_ORIGEN;
	}

	public String getSENTIDO_DESTINO() {
		return Utiles.esNulo(SENTIDO_DESTINO);
	}

	public void setSENTIDO_DESTINO(String SENTIDO_DESTINO) {
		this.SENTIDO_DESTINO = SENTIDO_DESTINO;
	}

	public String getNUMERO_DESTINO() {
		return Utiles.esNulo(NUMERO_DESTINO);
	}

	public void setNUMERO_DESTINO(String NUMERO_DESTINO) {
		this.NUMERO_DESTINO = NUMERO_DESTINO;
	}

	public String getCGI_DESTINO() {
		return Utiles.esNulo(CGI_DESTINO);
	}

	public void setCGI_DESTINO(String CGI_DESTINO) {
		this.CGI_DESTINO = CGI_DESTINO;
	}

	public String getLATITUD_CELDA_DESTINO() {
		return Utiles.esNulo(LATITUD_CELDA_DESTINO);
	}

	public void setLATITUD_CELDA_DESTINO(String LATITUD_CELDA_DESTINO) {
		this.LATITUD_CELDA_DESTINO = LATITUD_CELDA_DESTINO;
	}

	public String getLONGITUD_CELDA_DESTINO() {
		return Utiles.esNulo(LONGITUD_CELDA_DESTINO);
	}

	public void setLONGITUD_CELDA_DESTINO(String LONGITUD_CELDA_DESTINO) {
		this.LONGITUD_CELDA_DESTINO = LONGITUD_CELDA_DESTINO;
	}

	public String getDIRECCION_CELDA_DESTINO() {
		return Utiles.esNulo(DIRECCION_CELDA_DESTINO);
	}

	public void setDIRECCION_CELDA_DESTINO(String DIRECCION_CELDA_DESTINO) {
		this.DIRECCION_CELDA_DESTINO = DIRECCION_CELDA_DESTINO;
	}

	public String getPROVINCIA_CELDA_DESTINO() {
		return Utiles.esNulo(PROVINCIA_CELDA_DESTINO);
	}

	public void setPROVINCIA_CELDA_DESTINO(String PROVINCIA_CELDA_DESTINO) {
		this.PROVINCIA_CELDA_DESTINO = PROVINCIA_CELDA_DESTINO;
	}

	public String getLOCALIDAD_CELDA_DESTINO() {
		return Utiles.esNulo(LOCALIDAD_CELDA_DESTINO);
	}

	public void setLOCALIDAD_CELDA_DESTINO(String LOCALIDAD_CELDA_DESTINO) {
		this.LOCALIDAD_CELDA_DESTINO = LOCALIDAD_CELDA_DESTINO;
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

	public String getNOMBRE_CLIENTE_DESTINO() {
		return Utiles.esNulo(NOMBRE_CLIENTE_DESTINO);
	}

	public void setNOMBRE_CLIENTE_DESTINO(String NOMBRE_CLIENTE_DESTINO) {
		this.NOMBRE_CLIENTE_DESTINO = NOMBRE_CLIENTE_DESTINO;
	}

	public String getAPELLIDO_CLIENTE_DESTINO() {
		return Utiles.esNulo(APELLIDO_CLIENTE_DESTINO);
	}

	public void setAPELLIDO_CLIENTE_DESTINO(String APELLIDO_CLIENTE_DESTINO) {
		this.APELLIDO_CLIENTE_DESTINO = APELLIDO_CLIENTE_DESTINO;
	}

	public String getDIRECCION_CLIENTE_DESTINO() {
		return Utiles.esNulo(DIRECCION_CLIENTE_DESTINO);
	}

	public void setDIRECCION_CLIENTE_DESTINO(String DIRECCION_CLIENTE_DESTINO) {
		this.DIRECCION_CLIENTE_DESTINO = DIRECCION_CLIENTE_DESTINO;
	}

	public String getTIPO_DOCUMENTO_DESTINO() {
		return Utiles.esNulo(TIPO_DOCUMENTO_DESTINO);
	}

	public void setTIPO_DOCUMENTO_DESTINO(String TIPO_DOCUMENTO_DESTINO) {
		this.TIPO_DOCUMENTO_DESTINO = TIPO_DOCUMENTO_DESTINO;
	}

	public String getDOCUMENTO_DESTINO() {
		return Utiles.esNulo(DOCUMENTO_DESTINO);
	}

	public void setDOCUMENTO_DESTINO(String DOCUMENTO_DESTINO) {
		this.DOCUMENTO_DESTINO = DOCUMENTO_DESTINO;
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

	public String getTIPO_COMUNICACION_EVENTO() {
		return Utiles.esNulo(TIPO_COMUNICACION_EVENTO);
	}

	public void setTIPO_COMUNICACION_EVENTO(String TIPO_COMUNICACION_EVENTO) {
		this.TIPO_COMUNICACION_EVENTO = TIPO_COMUNICACION_EVENTO;
	}

	public String getTIPO_SERVICIO_EVENTO() {
		return Utiles.esNulo(TIPO_SERVICIO_EVENTO);
	}

	public void setTIPO_SERVICIO_EVENTO(String TIPO_SERVICIO_EVENTO) {
		this.TIPO_SERVICIO_EVENTO = TIPO_SERVICIO_EVENTO;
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
			TIPO_13_ID = r.getInt("TIPO_13_ID");
			SENTIDO_ORIGEN = r.getString("SENTIDO_ORIGEN");
			NUMERO_ORIGEN = r.getString("NUMERO_ORIGEN");
			CGI_ORIGEN = r.getString("CGI_ORIGEN");
			LATITUD_CELDA_ORIGEN = r.getString("LATITUD_CELDA_ORIGEN");
			LONGITUD_CELDA_ORIGEN = r.getString("LONGITUD_CELDA_ORIGEN");
			DIRECCION_CELDA_ORIGEN = r.getString("DIRECCION_CELDA_ORIGEN");
			PROVINCIA_CELDA_ORIGEN = r.getString("PROVINCIA_CELDA_ORIGEN");
			LOCALIDAD_CELDA_ORIGEN = r.getString("LOCALIDAD_CELDA_ORIGEN");
			IMSI_ORIGEN = r.getString("IMSI_ORIGEN");
			IMEI_ORIGEN = r.getString("IMEI_ORIGEN");
			NOMBRE_CLIENTE_ORIGEN = r.getString("NOMBRE_CLIENTE_ORIGEN");
			APELLIDO_CLIENTE_ORIGEN = r.getString("APELLIDO_CLIENTE_ORIGEN");
			DIRECCION_CLIENTE_ORIGEN = r.getString("DIRECCION_CLIENTE_ORIGEN");
			TIPO_DOCUMENTO_ORIGEN = r.getString("TIPO_DOCUMENTO_ORIGEN");
			DOCUMENTO_ORIGEN = r.getString("DOCUMENTO_ORIGEN");
			SENTIDO_DESTINO = r.getString("SENTIDO_DESTINO");
			NUMERO_DESTINO = r.getString("NUMERO_DESTINO");
			CGI_DESTINO = r.getString("CGI_DESTINO");
			LATITUD_CELDA_DESTINO = r.getString("LATITUD_CELDA_DESTINO");
			LONGITUD_CELDA_DESTINO = r.getString("LONGITUD_CELDA_DESTINO");
			DIRECCION_CELDA_DESTINO = r.getString("DIRECCION_CELDA_DESTINO");
			PROVINCIA_CELDA_DESTINO = r.getString("PROVINCIA_CELDA_DESTINO");
			LOCALIDAD_CELDA_DESTINO = r.getString("LOCALIDAD_CELDA_DESTINO");
			IMSI_DESTINO = r.getString("IMSI_DESTINO");
			IMEI_DESTINO = r.getString("IMEI_DESTINO");
			NOMBRE_CLIENTE_DESTINO = r.getString("NOMBRE_CLIENTE_DESTINO");
			APELLIDO_CLIENTE_DESTINO = r.getString("APELLIDO_CLIENTE_DESTINO");
			DIRECCION_CLIENTE_DESTINO = r
					.getString("DIRECCION_CLIENTE_DESTINO");
			TIPO_DOCUMENTO_DESTINO = r.getString("TIPO_DOCUMENTO_DESTINO");
			DOCUMENTO_DESTINO = r.getString("DOCUMENTO_DESTINO");
			FECHA_INICIO = r.getString("FECHA_INICIO");
			FECHA_FIN = r.getString("FECHA_FIN");
			DURACION = r.getString("DURACION");
			TIPO_COMUNICACION_EVENTO = r.getString("TIPO_COMUNICACION_EVENTO");
			TIPO_SERVICIO_EVENTO = r.getString("TIPO_SERVICIO_EVENTO");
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
				+ " ( TIPO_13_ID, SENTIDO_ORIGEN, NUMERO_ORIGEN, CGI_ORIGEN, LATITUD_CELDA_ORIGEN, LONGITUD_CELDA_ORIGEN, DIRECCION_CELDA_ORIGEN, PROVINCIA_CELDA_ORIGEN, LOCALIDAD_CELDA_ORIGEN, IMSI_ORIGEN, IMEI_ORIGEN, NOMBRE_CLIENTE_ORIGEN, APELLIDO_CLIENTE_ORIGEN, DIRECCION_CLIENTE_ORIGEN, TIPO_DOCUMENTO_ORIGEN, DOCUMENTO_ORIGEN, SENTIDO_DESTINO, NUMERO_DESTINO, CGI_DESTINO, LATITUD_CELDA_DESTINO, LONGITUD_CELDA_DESTINO, DIRECCION_CELDA_DESTINO, PROVINCIA_CELDA_DESTINO, LOCALIDAD_CELDA_DESTINO, IMSI_DESTINO, IMEI_DESTINO, NOMBRE_CLIENTE_DESTINO, APELLIDO_CLIENTE_DESTINO, DIRECCION_CLIENTE_DESTINO, TIPO_DOCUMENTO_DESTINO, DOCUMENTO_DESTINO, FECHA_INICIO, FECHA_FIN, DURACION, TIPO_COMUNICACION_EVENTO, TIPO_SERVICIO_EVENTO, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_13_ID() + "', '"
				+ escapeString(this.getSENTIDO_ORIGEN()) + "', '"
				+ escapeString(this.getNUMERO_ORIGEN()) + "', '"
				+ escapeString(this.getCGI_ORIGEN()) + "', '"
				+ escapeString(this.getLATITUD_CELDA_ORIGEN()) + "', '"
				+ escapeString(this.getLONGITUD_CELDA_ORIGEN()) + "', '"
				+ escapeString(this.getDIRECCION_CELDA_ORIGEN()) + "', '"
				+ escapeString(this.getPROVINCIA_CELDA_ORIGEN()) + "', '"
				+ escapeString(this.getLOCALIDAD_CELDA_ORIGEN()) + "', '"
				+ escapeString(this.getIMSI_ORIGEN()) + "', '"
				+ escapeString(this.getIMEI_ORIGEN()) + "', '"
				+ escapeString(this.getNOMBRE_CLIENTE_ORIGEN()) + "', '"
				+ escapeString(this.getAPELLIDO_CLIENTE_ORIGEN()) + "', '"
				+ escapeString(this.getDIRECCION_CLIENTE_ORIGEN()) + "', '"
				+ escapeString(this.getTIPO_DOCUMENTO_ORIGEN()) + "', '"
				+ escapeString(this.getDOCUMENTO_ORIGEN()) + "', '"
				+ escapeString(this.getSENTIDO_DESTINO()) + "', '"
				+ escapeString(this.getNUMERO_DESTINO()) + "', '"
				+ escapeString(this.getCGI_DESTINO()) + "', '"
				+ escapeString(this.getLATITUD_CELDA_DESTINO()) + "', '"
				+ escapeString(this.getLONGITUD_CELDA_DESTINO()) + "', '"
				+ escapeString(this.getDIRECCION_CELDA_DESTINO()) + "', '"
				+ escapeString(this.getPROVINCIA_CELDA_DESTINO()) + "', '"
				+ escapeString(this.getLOCALIDAD_CELDA_DESTINO()) + "', '"
				+ escapeString(this.getIMSI_DESTINO()) + "', '"
				+ escapeString(this.getIMEI_DESTINO()) + "', '"
				+ escapeString(this.getNOMBRE_CLIENTE_DESTINO()) + "', '"
				+ escapeString(this.getAPELLIDO_CLIENTE_DESTINO()) + "', '"
				+ escapeString(this.getDIRECCION_CLIENTE_DESTINO()) + "', '"
				+ escapeString(this.getTIPO_DOCUMENTO_DESTINO()) + "', '"
				+ escapeString(this.getDOCUMENTO_DESTINO()) + "', '"
				+ escapeString(this.getFECHA_INICIO()) + "', '"
				+ escapeString(this.getFECHA_FIN()) + "', '"
				+ escapeString(this.getDURACION()) + "', '"
				+ escapeString(this.getTIPO_COMUNICACION_EVENTO()) + "', '"
				+ escapeString(this.getTIPO_SERVICIO_EVENTO()) + "', '"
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
				+ ".TIPO_13_ID='" + this.getTIPO_13_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_13_ID='" + this.getTIPO_13_ID()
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

		ALIAS + ".TIPO_13_ID='" + this.getTIPO_13_ID() + "'," +

		ALIAS + ".SENTIDO_ORIGEN='" + escapeString(this.getSENTIDO_ORIGEN())
				+ "', " +

				ALIAS + ".NUMERO_ORIGEN='"
				+ escapeString(this.getNUMERO_ORIGEN()) + "', " +

				ALIAS + ".CGI_ORIGEN='" + escapeString(this.getCGI_ORIGEN())
				+ "', " +

				ALIAS + ".LATITUD_CELDA_ORIGEN='"
				+ escapeString(this.getLATITUD_CELDA_ORIGEN()) + "', " +

				ALIAS + ".LONGITUD_CELDA_ORIGEN='"
				+ escapeString(this.getLONGITUD_CELDA_ORIGEN()) + "', " +

				ALIAS + ".DIRECCION_CELDA_ORIGEN='"
				+ escapeString(this.getDIRECCION_CELDA_ORIGEN()) + "', " +

				ALIAS + ".PROVINCIA_CELDA_ORIGEN='"
				+ escapeString(this.getPROVINCIA_CELDA_ORIGEN()) + "', " +

				ALIAS + ".LOCALIDAD_CELDA_ORIGEN='"
				+ escapeString(this.getLOCALIDAD_CELDA_ORIGEN()) + "', " +

				ALIAS + ".IMSI_ORIGEN='" + escapeString(this.getIMSI_ORIGEN())
				+ "', " +

				ALIAS + ".IMEI_ORIGEN='" + escapeString(this.getIMEI_ORIGEN())
				+ "', " +

				ALIAS + ".NOMBRE_CLIENTE_ORIGEN='"
				+ escapeString(this.getNOMBRE_CLIENTE_ORIGEN()) + "', " +

				ALIAS + ".APELLIDO_CLIENTE_ORIGEN='"
				+ escapeString(this.getAPELLIDO_CLIENTE_ORIGEN()) + "', " +

				ALIAS + ".DIRECCION_CLIENTE_ORIGEN='"
				+ escapeString(this.getDIRECCION_CLIENTE_ORIGEN()) + "', " +

				ALIAS + ".TIPO_DOCUMENTO_ORIGEN='"
				+ escapeString(this.getTIPO_DOCUMENTO_ORIGEN()) + "', " +

				ALIAS + ".DOCUMENTO_ORIGEN='"
				+ escapeString(this.getDOCUMENTO_ORIGEN()) + "', " +

				ALIAS + ".SENTIDO_DESTINO='"
				+ escapeString(this.getSENTIDO_DESTINO()) + "', " +

				ALIAS + ".NUMERO_DESTINO='"
				+ escapeString(this.getNUMERO_DESTINO()) + "', " +

				ALIAS + ".CGI_DESTINO='" + escapeString(this.getCGI_DESTINO())
				+ "', " +

				ALIAS + ".LATITUD_CELDA_DESTINO='"
				+ escapeString(this.getLATITUD_CELDA_DESTINO()) + "', " +

				ALIAS + ".LONGITUD_CELDA_DESTINO='"
				+ escapeString(this.getLONGITUD_CELDA_DESTINO()) + "', " +

				ALIAS + ".DIRECCION_CELDA_DESTINO='"
				+ escapeString(this.getDIRECCION_CELDA_DESTINO()) + "', " +

				ALIAS + ".PROVINCIA_CELDA_DESTINO='"
				+ escapeString(this.getPROVINCIA_CELDA_DESTINO()) + "', " +

				ALIAS + ".LOCALIDAD_CELDA_DESTINO='"
				+ escapeString(this.getLOCALIDAD_CELDA_DESTINO()) + "', " +

				ALIAS + ".IMSI_DESTINO='"
				+ escapeString(this.getIMSI_DESTINO()) + "', " +

				ALIAS + ".IMEI_DESTINO='"
				+ escapeString(this.getIMEI_DESTINO()) + "', " +

				ALIAS + ".NOMBRE_CLIENTE_DESTINO='"
				+ escapeString(this.getNOMBRE_CLIENTE_DESTINO()) + "', " +

				ALIAS + ".APELLIDO_CLIENTE_DESTINO='"
				+ escapeString(this.getAPELLIDO_CLIENTE_DESTINO()) + "', " +

				ALIAS + ".DIRECCION_CLIENTE_DESTINO='"
				+ escapeString(this.getDIRECCION_CLIENTE_DESTINO()) + "', " +

				ALIAS + ".TIPO_DOCUMENTO_DESTINO='"
				+ escapeString(this.getTIPO_DOCUMENTO_DESTINO()) + "', " +

				ALIAS + ".DOCUMENTO_DESTINO='"
				+ escapeString(this.getDOCUMENTO_DESTINO()) + "', " +

				ALIAS + ".FECHA_INICIO='"
				+ escapeString(this.getFECHA_INICIO()) + "', " +

				ALIAS + ".FECHA_FIN='" + escapeString(this.getFECHA_FIN())
				+ "', " +

				ALIAS + ".DURACION='" + escapeString(this.getDURACION())
				+ "', " +

				ALIAS + ".TIPO_COMUNICACION_EVENTO='"
				+ escapeString(this.getTIPO_COMUNICACION_EVENTO()) + "', " +

				ALIAS + ".TIPO_SERVICIO_EVENTO='"
				+ escapeString(this.getTIPO_SERVICIO_EVENTO()) + "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_13_ID='" + this.getTIPO_13_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_13_ID like '%" + filtro + "%' or"
				+ ALIAS + ".SENTIDO_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".NUMERO_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".CGI_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".LATITUD_CELDA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".LONGITUD_CELDA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".DIRECCION_CELDA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCIA_CELDA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".LOCALIDAD_CELDA_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".IMSI_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".IMEI_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".NOMBRE_CLIENTE_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".APELLIDO_CLIENTE_ORIGEN like '%" + filtro + "%' or" + ALIAS
				+ ".DIRECCION_CLIENTE_ORIGEN like '%" + filtro + "%' or"
				+ ALIAS + ".TIPO_DOCUMENTO_ORIGEN like '%" + filtro + "%' or"
				+ ALIAS + ".DOCUMENTO_ORIGEN like '%" + filtro + "%' or"
				+ ALIAS + ".SENTIDO_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".NUMERO_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".CGI_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".LATITUD_CELDA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".LONGITUD_CELDA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".DIRECCION_CELDA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCIA_CELDA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".LOCALIDAD_CELDA_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".IMSI_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".IMEI_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".NOMBRE_CLIENTE_DESTINO like '%" + filtro + "%' or" + ALIAS
				+ ".APELLIDO_CLIENTE_DESTINO like '%" + filtro + "%' or"
				+ ALIAS + ".DIRECCION_CLIENTE_DESTINO like '%" + filtro
				+ "%' or" + ALIAS + ".TIPO_DOCUMENTO_DESTINO like '%" + filtro
				+ "%' or" + ALIAS + ".DOCUMENTO_DESTINO like '%" + filtro
				+ "%' or" + ALIAS + ".FECHA_INICIO like '%" + filtro + "%' or"
				+ ALIAS + ".FECHA_FIN like '%" + filtro + "%' or" + ALIAS
				+ ".DURACION like '%" + filtro + "%' or" + ALIAS
				+ ".TIPO_COMUNICACION_EVENTO like '%" + filtro + "%' or"
				+ ALIAS + ".TIPO_SERVICIO_EVENTO like '%" + filtro + "%' or"
				+ ALIAS + ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo13TraficoBtsBean toBean() throws RdhiDAOException {
		try {
			Tipo13TraficoBtsBean obj = new Tipo13TraficoBtsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
