// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class SignaturesBean {

	private int SIGNATURE_ID;
	private int RESPONSE_ID;
	private String SIGNATURE_PATH;
	private String SIGNATURE_FILENAME;
	private String SIGNATURE_DATE;
	private int SIGNATURE_TYPE_ID;

	public SignaturesBean() {
	}

	public SignaturesBean(int SIGNATURE_ID, int RESPONSE_ID,
			String SIGNATURE_PATH, String SIGNATURE_FILENAME,
			String SIGNATURE_DATE, int SIGNATURE_TYPE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
		this.SIGNATURE_PATH = SIGNATURE_PATH;
		this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
		this.SIGNATURE_DATE = SIGNATURE_DATE;
		this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
	}

	public int getSIGNATURE_ID() {
		return SIGNATURE_ID;

	}

	public void setSIGNATURE_ID(int SIGNATURE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;

	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getSIGNATURE_PATH() {
		return Utiles.esNulo(SIGNATURE_PATH);

	}

	public void setSIGNATURE_PATH(String SIGNATURE_PATH) {
		this.SIGNATURE_PATH = SIGNATURE_PATH;
	}

	public String getSIGNATURE_FILENAME() {
		return Utiles.esNulo(SIGNATURE_FILENAME);

	}

	public void setSIGNATURE_FILENAME(String SIGNATURE_FILENAME) {
		this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
	}

	public String getSIGNATURE_DATE() {
		return Utiles.esNulo(SIGNATURE_DATE);

	}

	public void setSIGNATURE_DATE(String SIGNATURE_DATE) {
		this.SIGNATURE_DATE = SIGNATURE_DATE;
	}

	public int getSIGNATURE_TYPE_ID() {
		return SIGNATURE_TYPE_ID;

	}

	public void setSIGNATURE_TYPE_ID(int SIGNATURE_TYPE_ID) {
		this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SIGNATURE_ID = Utiles.getParameterInt(req,
					"SIGNATURE_ID" + Utiles.esNulo(sufix), 0);
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
			SIGNATURE_PATH = Utiles.getParameter(req,
					"SIGNATURE_PATH" + Utiles.esNulo(sufix));
			SIGNATURE_FILENAME = Utiles.getParameter(req, "SIGNATURE_FILENAME"
					+ Utiles.esNulo(sufix));
			SIGNATURE_DATE = Utiles.getParameter(req,
					"SIGNATURE_DATE" + Utiles.esNulo(sufix));
			SIGNATURE_TYPE_ID = Utiles.getParameterInt(req, "SIGNATURE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
