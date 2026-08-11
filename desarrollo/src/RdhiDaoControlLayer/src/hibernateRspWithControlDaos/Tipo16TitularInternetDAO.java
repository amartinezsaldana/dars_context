// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo16TitularInternetBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo16TitularInternetDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_16_TITULAR_INTERNET";
	public static final String ALIAS = "tipo_16_titular_internet";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_16_ID;
	private String APELLIDO_CLIENTE;
	private String NOMBRE_CLIENTE;
	private String DIRECCION_CLIENTE;
	private String TIPO_DOCUMENTO;
	private String DOCUMENTO;
	private String FECHA_INICIO;
	private String FECHA_FIN;
	private String DURACION;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo16TitularInternetDAO() {
	}

	public Tipo16TitularInternetDAO(int TIPO_16_ID, int RESPONSE_ID) {
		this.TIPO_16_ID = TIPO_16_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo16TitularInternetDAO(int TIPO_16_ID, String APELLIDO_CLIENTE,
			String NOMBRE_CLIENTE, String DIRECCION_CLIENTE,
			String TIPO_DOCUMENTO, String DOCUMENTO, String FECHA_INICIO,
			String FECHA_FIN, String DURACION, int RECORD_NUMBER,
			String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO,
			int RESPONSE_ID) {
		this.TIPO_16_ID = TIPO_16_ID;
		this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
		this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
		this.DIRECCION_CLIENTE = DIRECCION_CLIENTE;
		this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
		this.DOCUMENTO = DOCUMENTO;
		this.FECHA_INICIO = FECHA_INICIO;
		this.FECHA_FIN = FECHA_FIN;
		this.DURACION = DURACION;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_16_ID() {
		return TIPO_16_ID;
	}

	public void setTIPO_16_ID(int TIPO_16_ID) {
		this.TIPO_16_ID = TIPO_16_ID;
	}

	public String getAPELLIDO_CLIENTE() {
		return Utiles.esNulo(APELLIDO_CLIENTE);
	}

	public void setAPELLIDO_CLIENTE(String APELLIDO_CLIENTE) {
		this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
	}

	public String getNOMBRE_CLIENTE() {
		return Utiles.esNulo(NOMBRE_CLIENTE);
	}

	public void setNOMBRE_CLIENTE(String NOMBRE_CLIENTE) {
		this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
	}

	public String getDIRECCION_CLIENTE() {
		return Utiles.esNulo(DIRECCION_CLIENTE);
	}

	public void setDIRECCION_CLIENTE(String DIRECCION_CLIENTE) {
		this.DIRECCION_CLIENTE = DIRECCION_CLIENTE;
	}

	public String getTIPO_DOCUMENTO() {
		return Utiles.esNulo(TIPO_DOCUMENTO);
	}

	public void setTIPO_DOCUMENTO(String TIPO_DOCUMENTO) {
		this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
	}

	public String getDOCUMENTO() {
		return Utiles.esNulo(DOCUMENTO);
	}

	public void setDOCUMENTO(String DOCUMENTO) {
		this.DOCUMENTO = DOCUMENTO;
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
			TIPO_16_ID = r.getInt("TIPO_16_ID");
			APELLIDO_CLIENTE = r.getString("APELLIDO_CLIENTE");
			NOMBRE_CLIENTE = r.getString("NOMBRE_CLIENTE");
			DIRECCION_CLIENTE = r.getString("DIRECCION_CLIENTE");
			TIPO_DOCUMENTO = r.getString("TIPO_DOCUMENTO");
			DOCUMENTO = r.getString("DOCUMENTO");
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
				+ " ( TIPO_16_ID, APELLIDO_CLIENTE, NOMBRE_CLIENTE, DIRECCION_CLIENTE, TIPO_DOCUMENTO, DOCUMENTO, FECHA_INICIO, FECHA_FIN, DURACION, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_16_ID() + "', '"
				+ escapeString(this.getAPELLIDO_CLIENTE()) + "', '"
				+ escapeString(this.getNOMBRE_CLIENTE()) + "', '"
				+ escapeString(this.getDIRECCION_CLIENTE()) + "', '"
				+ escapeString(this.getTIPO_DOCUMENTO()) + "', '"
				+ escapeString(this.getDOCUMENTO()) + "', '"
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
				+ ".TIPO_16_ID='" + this.getTIPO_16_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_16_ID='" + this.getTIPO_16_ID()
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

		ALIAS + ".TIPO_16_ID='" + this.getTIPO_16_ID() + "'," +

		ALIAS + ".APELLIDO_CLIENTE='"
				+ escapeString(this.getAPELLIDO_CLIENTE()) + "', " +

				ALIAS + ".NOMBRE_CLIENTE='"
				+ escapeString(this.getNOMBRE_CLIENTE()) + "', " +

				ALIAS + ".DIRECCION_CLIENTE='"
				+ escapeString(this.getDIRECCION_CLIENTE()) + "', " +

				ALIAS + ".TIPO_DOCUMENTO='"
				+ escapeString(this.getTIPO_DOCUMENTO()) + "', " +

				ALIAS + ".DOCUMENTO='" + escapeString(this.getDOCUMENTO())
				+ "', " +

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

				" where " + ALIAS + ".TIPO_16_ID='" + this.getTIPO_16_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_16_ID like '%" + filtro + "%' or"
				+ ALIAS + ".APELLIDO_CLIENTE like '%" + filtro + "%' or"
				+ ALIAS + ".NOMBRE_CLIENTE like '%" + filtro + "%' or" + ALIAS
				+ ".DIRECCION_CLIENTE like '%" + filtro + "%' or" + ALIAS
				+ ".TIPO_DOCUMENTO like '%" + filtro + "%' or" + ALIAS
				+ ".DOCUMENTO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_INICIO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_FIN like '%" + filtro + "%' or" + ALIAS
				+ ".DURACION like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo16TitularInternetBean toBean() throws RdhiDAOException {
		try {
			Tipo16TitularInternetBean obj = new Tipo16TitularInternetBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
