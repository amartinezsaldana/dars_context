// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Tipo05MsisdnBean {

	private int TIPO_05_ID;
	private String MSISDN;
	private String FECHA_EVENTO;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo05MsisdnBean() {
	}

	public Tipo05MsisdnBean(int TIPO_05_ID, int RESPONSE_ID) {
		this.TIPO_05_ID = TIPO_05_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo05MsisdnBean(int TIPO_05_ID, String MSISDN, String FECHA_EVENTO,
			int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_05_ID = TIPO_05_ID;
		this.MSISDN = MSISDN;
		this.FECHA_EVENTO = FECHA_EVENTO;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_05_ID() {
		return TIPO_05_ID;

	}

	public void setTIPO_05_ID(int TIPO_05_ID) {
		this.TIPO_05_ID = TIPO_05_ID;
	}

	public String getMSISDN() {
		return Utiles.esNulo(MSISDN);

	}

	public void setMSISDN(String MSISDN) {
		this.MSISDN = MSISDN;
	}

	public String getFECHA_EVENTO() {
		return Utiles.esNulo(FECHA_EVENTO);

	}

	public void setFECHA_EVENTO(String FECHA_EVENTO) {
		this.FECHA_EVENTO = FECHA_EVENTO;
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
			TIPO_05_ID = Utiles.getParameterInt(req,
					"TIPO_05_ID" + Utiles.esNulo(sufix), 0);
			MSISDN = Utiles.getParameter(req, "MSISDN" + Utiles.esNulo(sufix));
			FECHA_EVENTO = Utiles.getParameter(req,
					"FECHA_EVENTO" + Utiles.esNulo(sufix));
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
