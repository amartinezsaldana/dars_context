// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo17InfoIpYPuertosBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo17InfoIpYPuertosDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_17_INFO_IP_Y_PUERTOS";
	public static final String ALIAS = "tipo_17_info_ip_y_puertos";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_17_ID;
	private String FECHA_INICIO_ASIGN_IP;
	private String FECHA_FIN_ASIGN_IP;
	private String DURACION_ASIGN_IP;
	private String IPV4;
	private String IPV6;
	private String IPV6_CON_RANGO;
	private String RANGO_IPV6;
	private String PUERTO_ASIGNADO;
	private String FECHA_INICIO_ASIGN_PUERTO;
	private String FECHA_FIN_ASIGN_PUERTO;
	private String NUMERO_LINEA_GPRS;
	private String NUMERO_LINEA_ADSL;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo17InfoIpYPuertosDAO() {
	}

	public Tipo17InfoIpYPuertosDAO(int TIPO_17_ID, int RESPONSE_ID) {
		this.TIPO_17_ID = TIPO_17_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo17InfoIpYPuertosDAO(int TIPO_17_ID,
			String FECHA_INICIO_ASIGN_IP, String FECHA_FIN_ASIGN_IP,
			String DURACION_ASIGN_IP, String IPV4, String IPV6,
			String IPV6_CON_RANGO, String RANGO_IPV6, String PUERTO_ASIGNADO,
			String FECHA_INICIO_ASIGN_PUERTO, String FECHA_FIN_ASIGN_PUERTO,
			String NUMERO_LINEA_GPRS, String NUMERO_LINEA_ADSL,
			int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_17_ID = TIPO_17_ID;
		this.FECHA_INICIO_ASIGN_IP = FECHA_INICIO_ASIGN_IP;
		this.FECHA_FIN_ASIGN_IP = FECHA_FIN_ASIGN_IP;
		this.DURACION_ASIGN_IP = DURACION_ASIGN_IP;
		this.IPV4 = IPV4;
		this.IPV6 = IPV6;
		this.IPV6_CON_RANGO = IPV6_CON_RANGO;
		this.RANGO_IPV6 = RANGO_IPV6;
		this.PUERTO_ASIGNADO = PUERTO_ASIGNADO;
		this.FECHA_INICIO_ASIGN_PUERTO = FECHA_INICIO_ASIGN_PUERTO;
		this.FECHA_FIN_ASIGN_PUERTO = FECHA_FIN_ASIGN_PUERTO;
		this.NUMERO_LINEA_GPRS = NUMERO_LINEA_GPRS;
		this.NUMERO_LINEA_ADSL = NUMERO_LINEA_ADSL;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_17_ID() {
		return TIPO_17_ID;
	}

	public void setTIPO_17_ID(int TIPO_17_ID) {
		this.TIPO_17_ID = TIPO_17_ID;
	}

	public String getFECHA_INICIO_ASIGN_IP() {
		return Utiles.esNulo(FECHA_INICIO_ASIGN_IP);
	}

	public void setFECHA_INICIO_ASIGN_IP(String FECHA_INICIO_ASIGN_IP) {
		this.FECHA_INICIO_ASIGN_IP = FECHA_INICIO_ASIGN_IP;
	}

	public String getFECHA_FIN_ASIGN_IP() {
		return Utiles.esNulo(FECHA_FIN_ASIGN_IP);
	}

	public void setFECHA_FIN_ASIGN_IP(String FECHA_FIN_ASIGN_IP) {
		this.FECHA_FIN_ASIGN_IP = FECHA_FIN_ASIGN_IP;
	}

	public String getDURACION_ASIGN_IP() {
		return Utiles.esNulo(DURACION_ASIGN_IP);
	}

	public void setDURACION_ASIGN_IP(String DURACION_ASIGN_IP) {
		this.DURACION_ASIGN_IP = DURACION_ASIGN_IP;
	}

	public String getIPV4() {
		return Utiles.esNulo(IPV4);
	}

	public void setIPV4(String IPV4) {
		this.IPV4 = IPV4;
	}

	public String getIPV6() {
		return Utiles.esNulo(IPV6);
	}

	public void setIPV6(String IPV6) {
		this.IPV6 = IPV6;
	}

	public String getIPV6_CON_RANGO() {
		return Utiles.esNulo(IPV6_CON_RANGO);
	}

	public void setIPV6_CON_RANGO(String IPV6_CON_RANGO) {
		this.IPV6_CON_RANGO = IPV6_CON_RANGO;
	}

	public String getRANGO_IPV6() {
		return Utiles.esNulo(RANGO_IPV6);
	}

	public void setRANGO_IPV6(String RANGO_IPV6) {
		this.RANGO_IPV6 = RANGO_IPV6;
	}

	public String getPUERTO_ASIGNADO() {
		return Utiles.esNulo(PUERTO_ASIGNADO);
	}

	public void setPUERTO_ASIGNADO(String PUERTO_ASIGNADO) {
		this.PUERTO_ASIGNADO = PUERTO_ASIGNADO;
	}

	public String getFECHA_INICIO_ASIGN_PUERTO() {
		return Utiles.esNulo(FECHA_INICIO_ASIGN_PUERTO);
	}

	public void setFECHA_INICIO_ASIGN_PUERTO(String FECHA_INICIO_ASIGN_PUERTO) {
		this.FECHA_INICIO_ASIGN_PUERTO = FECHA_INICIO_ASIGN_PUERTO;
	}

	public String getFECHA_FIN_ASIGN_PUERTO() {
		return Utiles.esNulo(FECHA_FIN_ASIGN_PUERTO);
	}

	public void setFECHA_FIN_ASIGN_PUERTO(String FECHA_FIN_ASIGN_PUERTO) {
		this.FECHA_FIN_ASIGN_PUERTO = FECHA_FIN_ASIGN_PUERTO;
	}

	public String getNUMERO_LINEA_GPRS() {
		return Utiles.esNulo(NUMERO_LINEA_GPRS);
	}

	public void setNUMERO_LINEA_GPRS(String NUMERO_LINEA_GPRS) {
		this.NUMERO_LINEA_GPRS = NUMERO_LINEA_GPRS;
	}

	public String getNUMERO_LINEA_ADSL() {
		return Utiles.esNulo(NUMERO_LINEA_ADSL);
	}

	public void setNUMERO_LINEA_ADSL(String NUMERO_LINEA_ADSL) {
		this.NUMERO_LINEA_ADSL = NUMERO_LINEA_ADSL;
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
			TIPO_17_ID = r.getInt("TIPO_17_ID");
			FECHA_INICIO_ASIGN_IP = r.getString("FECHA_INICIO_ASIGN_IP");
			FECHA_FIN_ASIGN_IP = r.getString("FECHA_FIN_ASIGN_IP");
			DURACION_ASIGN_IP = r.getString("DURACION_ASIGN_IP");
			IPV4 = r.getString("IPV4");
			IPV6 = r.getString("IPV6");
			IPV6_CON_RANGO = r.getString("IPV6_CON_RANGO");
			RANGO_IPV6 = r.getString("RANGO_IPV6");
			PUERTO_ASIGNADO = r.getString("PUERTO_ASIGNADO");
			FECHA_INICIO_ASIGN_PUERTO = r
					.getString("FECHA_INICIO_ASIGN_PUERTO");
			FECHA_FIN_ASIGN_PUERTO = r.getString("FECHA_FIN_ASIGN_PUERTO");
			NUMERO_LINEA_GPRS = r.getString("NUMERO_LINEA_GPRS");
			NUMERO_LINEA_ADSL = r.getString("NUMERO_LINEA_ADSL");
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
				+ " ( TIPO_17_ID, FECHA_INICIO_ASIGN_IP, FECHA_FIN_ASIGN_IP, DURACION_ASIGN_IP, IPV4, IPV6, IPV6_CON_RANGO, RANGO_IPV6, PUERTO_ASIGNADO, FECHA_INICIO_ASIGN_PUERTO, FECHA_FIN_ASIGN_PUERTO, NUMERO_LINEA_GPRS, NUMERO_LINEA_ADSL, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_17_ID() + "', '"
				+ escapeString(this.getFECHA_INICIO_ASIGN_IP()) + "', '"
				+ escapeString(this.getFECHA_FIN_ASIGN_IP()) + "', '"
				+ escapeString(this.getDURACION_ASIGN_IP()) + "', '"
				+ escapeString(this.getIPV4()) + "', '"
				+ escapeString(this.getIPV6()) + "', '"
				+ escapeString(this.getIPV6_CON_RANGO()) + "', '"
				+ escapeString(this.getRANGO_IPV6()) + "', '"
				+ escapeString(this.getPUERTO_ASIGNADO()) + "', '"
				+ escapeString(this.getFECHA_INICIO_ASIGN_PUERTO()) + "', '"
				+ escapeString(this.getFECHA_FIN_ASIGN_PUERTO()) + "', '"
				+ escapeString(this.getNUMERO_LINEA_GPRS()) + "', '"
				+ escapeString(this.getNUMERO_LINEA_ADSL()) + "', '"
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
				+ ".TIPO_17_ID='" + this.getTIPO_17_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_17_ID='" + this.getTIPO_17_ID()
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

		ALIAS + ".TIPO_17_ID='" + this.getTIPO_17_ID() + "'," +

		ALIAS + ".FECHA_INICIO_ASIGN_IP='"
				+ escapeString(this.getFECHA_INICIO_ASIGN_IP()) + "', " +

				ALIAS + ".FECHA_FIN_ASIGN_IP='"
				+ escapeString(this.getFECHA_FIN_ASIGN_IP()) + "', " +

				ALIAS + ".DURACION_ASIGN_IP='"
				+ escapeString(this.getDURACION_ASIGN_IP()) + "', " +

				ALIAS + ".IPV4='" + escapeString(this.getIPV4()) + "', " +

				ALIAS + ".IPV6='" + escapeString(this.getIPV6()) + "', " +

				ALIAS + ".IPV6_CON_RANGO='"
				+ escapeString(this.getIPV6_CON_RANGO()) + "', " +

				ALIAS + ".RANGO_IPV6='" + escapeString(this.getRANGO_IPV6())
				+ "', " +

				ALIAS + ".PUERTO_ASIGNADO='"
				+ escapeString(this.getPUERTO_ASIGNADO()) + "', " +

				ALIAS + ".FECHA_INICIO_ASIGN_PUERTO='"
				+ escapeString(this.getFECHA_INICIO_ASIGN_PUERTO()) + "', " +

				ALIAS + ".FECHA_FIN_ASIGN_PUERTO='"
				+ escapeString(this.getFECHA_FIN_ASIGN_PUERTO()) + "', " +

				ALIAS + ".NUMERO_LINEA_GPRS='"
				+ escapeString(this.getNUMERO_LINEA_GPRS()) + "', " +

				ALIAS + ".NUMERO_LINEA_ADSL='"
				+ escapeString(this.getNUMERO_LINEA_ADSL()) + "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_17_ID='" + this.getTIPO_17_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_17_ID like '%" + filtro + "%' or"
				+ ALIAS + ".FECHA_INICIO_ASIGN_IP like '%" + filtro + "%' or"
				+ ALIAS + ".FECHA_FIN_ASIGN_IP like '%" + filtro + "%' or"
				+ ALIAS + ".DURACION_ASIGN_IP like '%" + filtro + "%' or"
				+ ALIAS + ".IPV4 like '%" + filtro + "%' or" + ALIAS
				+ ".IPV6 like '%" + filtro + "%' or" + ALIAS
				+ ".IPV6_CON_RANGO like '%" + filtro + "%' or" + ALIAS
				+ ".RANGO_IPV6 like '%" + filtro + "%' or" + ALIAS
				+ ".PUERTO_ASIGNADO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_INICIO_ASIGN_PUERTO like '%" + filtro + "%' or"
				+ ALIAS + ".FECHA_FIN_ASIGN_PUERTO like '%" + filtro + "%' or"
				+ ALIAS + ".NUMERO_LINEA_GPRS like '%" + filtro + "%' or"
				+ ALIAS + ".NUMERO_LINEA_ADSL like '%" + filtro + "%' or"
				+ ALIAS + ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo17InfoIpYPuertosBean toBean() throws RdhiDAOException {
		try {
			Tipo17InfoIpYPuertosBean obj = new Tipo17InfoIpYPuertosBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
