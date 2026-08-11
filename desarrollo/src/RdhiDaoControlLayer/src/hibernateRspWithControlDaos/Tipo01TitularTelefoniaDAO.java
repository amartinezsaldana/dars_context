// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo01TitularTelefoniaBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo01TitularTelefoniaDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_01_TITULAR_TELEFONIA";
	public static final String ALIAS = "tipo_01_titular_telefonia";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TIPO_01_ID;
	private String APELLIDO_CLIENTE;
	private String NOMBRE_CLIENTE;
	private String DOMICILIO;
	private String TIPO_DOCUMENTO;
	private String DOCUMENTO;
	private String LINEA;
	private String FECHA_ALTA;
	private String FECHA_BAJA;
	private String TIPO_CONTRATO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo01TitularTelefoniaDAO() {
	}

	public Tipo01TitularTelefoniaDAO(int TIPO_01_ID, int RESPONSE_ID) {
		this.TIPO_01_ID = TIPO_01_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo01TitularTelefoniaDAO(int TIPO_01_ID, String APELLIDO_CLIENTE,
			String NOMBRE_CLIENTE, String DOMICILIO, String TIPO_DOCUMENTO,
			String DOCUMENTO, String LINEA, String FECHA_ALTA,
			String FECHA_BAJA, String TIPO_CONTRATO, int RECORD_NUMBER,
			String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO,
			int RESPONSE_ID) {
		this.TIPO_01_ID = TIPO_01_ID;
		this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
		this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
		this.DOMICILIO = DOMICILIO;
		this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
		this.DOCUMENTO = DOCUMENTO;
		this.LINEA = LINEA;
		this.FECHA_ALTA = FECHA_ALTA;
		this.FECHA_BAJA = FECHA_BAJA;
		this.TIPO_CONTRATO = TIPO_CONTRATO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_01_ID() {
		return TIPO_01_ID;
	}

	public void setTIPO_01_ID(int TIPO_01_ID) {
		this.TIPO_01_ID = TIPO_01_ID;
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

	public String getDOMICILIO() {
		return Utiles.esNulo(DOMICILIO);
	}

	public void setDOMICILIO(String DOMICILIO) {
		this.DOMICILIO = DOMICILIO;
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
			TIPO_01_ID = r.getInt("TIPO_01_ID");
			APELLIDO_CLIENTE = r.getString("APELLIDO_CLIENTE");
			NOMBRE_CLIENTE = r.getString("NOMBRE_CLIENTE");
			DOMICILIO = r.getString("DOMICILIO");
			TIPO_DOCUMENTO = r.getString("TIPO_DOCUMENTO");
			DOCUMENTO = r.getString("DOCUMENTO");
			LINEA = r.getString("LINEA");
			FECHA_ALTA = r.getString("FECHA_ALTA");
			FECHA_BAJA = r.getString("FECHA_BAJA");
			TIPO_CONTRATO = r.getString("TIPO_CONTRATO");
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
				+ " ( TIPO_01_ID, APELLIDO_CLIENTE, NOMBRE_CLIENTE, DOMICILIO, TIPO_DOCUMENTO, DOCUMENTO, LINEA, FECHA_ALTA, FECHA_BAJA, TIPO_CONTRATO, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_01_ID() + "', '"
				+ escapeString(this.getAPELLIDO_CLIENTE()) + "', '"
				+ escapeString(this.getNOMBRE_CLIENTE()) + "', '"
				+ escapeString(this.getDOMICILIO()) + "', '"
				+ escapeString(this.getTIPO_DOCUMENTO()) + "', '"
				+ escapeString(this.getDOCUMENTO()) + "', '"
				+ escapeString(this.getLINEA()) + "', '"
				+ escapeString(this.getFECHA_ALTA()) + "', '"
				+ escapeString(this.getFECHA_BAJA()) + "', '"
				+ escapeString(this.getTIPO_CONTRATO()) + "', '"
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
				+ ".TIPO_01_ID='" + this.getTIPO_01_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_01_ID='" + this.getTIPO_01_ID()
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

		ALIAS + ".TIPO_01_ID='" + this.getTIPO_01_ID() + "'," +

		ALIAS + ".APELLIDO_CLIENTE='"
				+ escapeString(this.getAPELLIDO_CLIENTE()) + "', " +

				ALIAS + ".NOMBRE_CLIENTE='"
				+ escapeString(this.getNOMBRE_CLIENTE()) + "', " +

				ALIAS + ".DOMICILIO='" + escapeString(this.getDOMICILIO())
				+ "', " +

				ALIAS + ".TIPO_DOCUMENTO='"
				+ escapeString(this.getTIPO_DOCUMENTO()) + "', " +

				ALIAS + ".DOCUMENTO='" + escapeString(this.getDOCUMENTO())
				+ "', " +

				ALIAS + ".LINEA='" + escapeString(this.getLINEA()) + "', " +

				ALIAS + ".FECHA_ALTA='" + escapeString(this.getFECHA_ALTA())
				+ "', " +

				ALIAS + ".FECHA_BAJA='" + escapeString(this.getFECHA_BAJA())
				+ "', " +

				ALIAS + ".TIPO_CONTRATO='"
				+ escapeString(this.getTIPO_CONTRATO()) + "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_01_ID='" + this.getTIPO_01_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_01_ID like '%" + filtro + "%' or"
				+ ALIAS + ".APELLIDO_CLIENTE like '%" + filtro + "%' or"
				+ ALIAS + ".NOMBRE_CLIENTE like '%" + filtro + "%' or" + ALIAS
				+ ".DOMICILIO like '%" + filtro + "%' or" + ALIAS
				+ ".TIPO_DOCUMENTO like '%" + filtro + "%' or" + ALIAS
				+ ".DOCUMENTO like '%" + filtro + "%' or" + ALIAS
				+ ".LINEA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_ALTA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_BAJA like '%" + filtro + "%' or" + ALIAS
				+ ".TIPO_CONTRATO like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo01TitularTelefoniaBean toBean() throws RdhiDAOException {
		try {
			Tipo01TitularTelefoniaBean obj = new Tipo01TitularTelefoniaBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
