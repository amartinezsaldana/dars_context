// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ReceivedErrorsBean {

	private int RECEIVED_ERROR_ID;
	private String RECEIVED_ERROR_FILENAME;
	private String RECEIVED_ERROR_ERROR_DATE;
	private String RECEIVED_ERROR_INFORMATION;
	private String RECEIVED_ERROR_CONTACT_INFO;
	private int RECEIVED_ERROR_TYPE_ID;
	private int RESPONSE_ID;

	public ReceivedErrorsBean() {
	}

	public ReceivedErrorsBean(int RECEIVED_ERROR_ID,
			String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE,
			String RECEIVED_ERROR_INFORMATION, int RECEIVED_ERROR_TYPE_ID,
			int RESPONSE_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public ReceivedErrorsBean(int RECEIVED_ERROR_ID,
			String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE,
			String RECEIVED_ERROR_INFORMATION,
			String RECEIVED_ERROR_CONTACT_INFO, int RECEIVED_ERROR_TYPE_ID,
			int RESPONSE_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
		this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getRECEIVED_ERROR_ID() {
		return RECEIVED_ERROR_ID;

	}

	public void setRECEIVED_ERROR_ID(int RECEIVED_ERROR_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
	}

	public String getRECEIVED_ERROR_FILENAME() {
		return Utiles.esNulo(RECEIVED_ERROR_FILENAME);

	}

	public void setRECEIVED_ERROR_FILENAME(String RECEIVED_ERROR_FILENAME) {
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
	}

	public String getRECEIVED_ERROR_ERROR_DATE() {
		return Utiles.esNulo(RECEIVED_ERROR_ERROR_DATE);

	}

	public void setRECEIVED_ERROR_ERROR_DATE(String RECEIVED_ERROR_ERROR_DATE) {
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
	}

	public String getRECEIVED_ERROR_INFORMATION() {
		return Utiles.esNulo(RECEIVED_ERROR_INFORMATION);

	}

	public void setRECEIVED_ERROR_INFORMATION(String RECEIVED_ERROR_INFORMATION) {
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
	}

	public String getRECEIVED_ERROR_CONTACT_INFO() {
		return Utiles.esNulo(RECEIVED_ERROR_CONTACT_INFO);

	}

	public void setRECEIVED_ERROR_CONTACT_INFO(
			String RECEIVED_ERROR_CONTACT_INFO) {
		this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
	}

	public int getRECEIVED_ERROR_TYPE_ID() {
		return RECEIVED_ERROR_TYPE_ID;

	}

	public void setRECEIVED_ERROR_TYPE_ID(int RECEIVED_ERROR_TYPE_ID) {
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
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
			RECEIVED_ERROR_ID = Utiles.getParameterInt(req, "RECEIVED_ERROR_ID"
					+ Utiles.esNulo(sufix), 0);
			RECEIVED_ERROR_FILENAME = Utiles.getParameter(req,
					"RECEIVED_ERROR_FILENAME" + Utiles.esNulo(sufix));
			RECEIVED_ERROR_ERROR_DATE = Utiles.getParameter(req,
					"RECEIVED_ERROR_ERROR_DATE" + Utiles.esNulo(sufix));
			RECEIVED_ERROR_INFORMATION = Utiles.getParameter(req,
					"RECEIVED_ERROR_INFORMATION" + Utiles.esNulo(sufix));
			RECEIVED_ERROR_CONTACT_INFO = Utiles.getParameter(req,
					"RECEIVED_ERROR_CONTACT_INFO" + Utiles.esNulo(sufix));
			RECEIVED_ERROR_TYPE_ID = Utiles.getParameterInt(req,
					"RECEIVED_ERROR_TYPE_ID" + Utiles.esNulo(sufix), 0);
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
