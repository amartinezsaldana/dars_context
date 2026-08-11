// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Tipo19TraficoEmailBean {

	private int TIPO_19_ID;
	private String FECHA_ENVIO;
	private String EMAIL_ORIGEN;
	private String EMAIL_DESTINO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo19TraficoEmailBean() {
	}

	public Tipo19TraficoEmailBean(int TIPO_19_ID, int RESPONSE_ID) {
		this.TIPO_19_ID = TIPO_19_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo19TraficoEmailBean(int TIPO_19_ID, String FECHA_ENVIO,
			String EMAIL_ORIGEN, String EMAIL_DESTINO, int RECORD_NUMBER,
			String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO,
			int RESPONSE_ID) {
		this.TIPO_19_ID = TIPO_19_ID;
		this.FECHA_ENVIO = FECHA_ENVIO;
		this.EMAIL_ORIGEN = EMAIL_ORIGEN;
		this.EMAIL_DESTINO = EMAIL_DESTINO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_19_ID() {
		return TIPO_19_ID;

	}

	public void setTIPO_19_ID(int TIPO_19_ID) {
		this.TIPO_19_ID = TIPO_19_ID;
	}

	public String getFECHA_ENVIO() {
		return Utiles.esNulo(FECHA_ENVIO);

	}

	public void setFECHA_ENVIO(String FECHA_ENVIO) {
		this.FECHA_ENVIO = FECHA_ENVIO;
	}

	public String getEMAIL_ORIGEN() {
		return Utiles.esNulo(EMAIL_ORIGEN);

	}

	public void setEMAIL_ORIGEN(String EMAIL_ORIGEN) {
		this.EMAIL_ORIGEN = EMAIL_ORIGEN;
	}

	public String getEMAIL_DESTINO() {
		return Utiles.esNulo(EMAIL_DESTINO);

	}

	public void setEMAIL_DESTINO(String EMAIL_DESTINO) {
		this.EMAIL_DESTINO = EMAIL_DESTINO;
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
			TIPO_19_ID = Utiles.getParameterInt(req,
					"TIPO_19_ID" + Utiles.esNulo(sufix), 0);
			FECHA_ENVIO = Utiles.getParameter(req,
					"FECHA_ENVIO" + Utiles.esNulo(sufix));
			EMAIL_ORIGEN = Utiles.getParameter(req,
					"EMAIL_ORIGEN" + Utiles.esNulo(sufix));
			EMAIL_DESTINO = Utiles.getParameter(req,
					"EMAIL_DESTINO" + Utiles.esNulo(sufix));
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
