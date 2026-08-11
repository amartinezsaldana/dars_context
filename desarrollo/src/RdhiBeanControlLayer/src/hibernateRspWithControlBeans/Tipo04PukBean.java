// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Tipo04PukBean {

	private int TIPO_04_ID;
	private String ICC;
	private String PUK1;
	private String PUK2;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo04PukBean() {
	}

	public Tipo04PukBean(int TIPO_04_ID, int RESPONSE_ID) {
		this.TIPO_04_ID = TIPO_04_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo04PukBean(int TIPO_04_ID, String ICC, String PUK1, String PUK2,
			int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_04_ID = TIPO_04_ID;
		this.ICC = ICC;
		this.PUK1 = PUK1;
		this.PUK2 = PUK2;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_04_ID() {
		return TIPO_04_ID;

	}

	public void setTIPO_04_ID(int TIPO_04_ID) {
		this.TIPO_04_ID = TIPO_04_ID;
	}

	public String getICC() {
		return Utiles.esNulo(ICC);

	}

	public void setICC(String ICC) {
		this.ICC = ICC;
	}

	public String getPUK1() {
		return Utiles.esNulo(PUK1);

	}

	public void setPUK1(String PUK1) {
		this.PUK1 = PUK1;
	}

	public String getPUK2() {
		return Utiles.esNulo(PUK2);

	}

	public void setPUK2(String PUK2) {
		this.PUK2 = PUK2;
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
			TIPO_04_ID = Utiles.getParameterInt(req,
					"TIPO_04_ID" + Utiles.esNulo(sufix), 0);
			ICC = Utiles.getParameter(req, "ICC" + Utiles.esNulo(sufix));
			PUK1 = Utiles.getParameter(req, "PUK1" + Utiles.esNulo(sufix));
			PUK2 = Utiles.getParameter(req, "PUK2" + Utiles.esNulo(sufix));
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
