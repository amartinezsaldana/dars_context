// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Tipo22TitularEmailBean {

	private int TIPO_22_ID;
	private String FECHA_ALTA;
	private String FECHA_BAJA;
	private String APELLIDO_CLIENTE;
	private String NOMBRE_CLIENTE;
	private String DIRECCION_CLIENTE;
	private String TIPO_DOCUMENTO;
	private String DOCUMENTO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo22TitularEmailBean() {
	}

	public Tipo22TitularEmailBean(int TIPO_22_ID, int RESPONSE_ID) {
		this.TIPO_22_ID = TIPO_22_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo22TitularEmailBean(int TIPO_22_ID, String FECHA_ALTA,
			String FECHA_BAJA, String APELLIDO_CLIENTE, String NOMBRE_CLIENTE,
			String DIRECCION_CLIENTE, String TIPO_DOCUMENTO, String DOCUMENTO,
			int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_22_ID = TIPO_22_ID;
		this.FECHA_ALTA = FECHA_ALTA;
		this.FECHA_BAJA = FECHA_BAJA;
		this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
		this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
		this.DIRECCION_CLIENTE = DIRECCION_CLIENTE;
		this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
		this.DOCUMENTO = DOCUMENTO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_22_ID() {
		return TIPO_22_ID;

	}

	public void setTIPO_22_ID(int TIPO_22_ID) {
		this.TIPO_22_ID = TIPO_22_ID;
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			TIPO_22_ID = Utiles.getParameterInt(req,
					"TIPO_22_ID" + Utiles.esNulo(sufix), 0);
			FECHA_ALTA = Utiles.getParameter(req,
					"FECHA_ALTA" + Utiles.esNulo(sufix));
			FECHA_BAJA = Utiles.getParameter(req,
					"FECHA_BAJA" + Utiles.esNulo(sufix));
			APELLIDO_CLIENTE = Utiles.getParameter(req, "APELLIDO_CLIENTE"
					+ Utiles.esNulo(sufix));
			NOMBRE_CLIENTE = Utiles.getParameter(req,
					"NOMBRE_CLIENTE" + Utiles.esNulo(sufix));
			DIRECCION_CLIENTE = Utiles.getParameter(req, "DIRECCION_CLIENTE"
					+ Utiles.esNulo(sufix));
			TIPO_DOCUMENTO = Utiles.getParameter(req,
					"TIPO_DOCUMENTO" + Utiles.esNulo(sufix));
			DOCUMENTO = Utiles.getParameter(req,
					"DOCUMENTO" + Utiles.esNulo(sufix));
			RECORD_NUMBER = Utiles.getParameterInt(req, "RECORD_NUMBER"
					+ Utiles.esNulo(sufix), 0);
			ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,
					"ADDITIONAL_OTHER_INFO" + Utiles.esNulo(sufix));
			ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,
					"ADDITIONAL_CONTACT_INFO" + Utiles.esNulo(sufix));
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
