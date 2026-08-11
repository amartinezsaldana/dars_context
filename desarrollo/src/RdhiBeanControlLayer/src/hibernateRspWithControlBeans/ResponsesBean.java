// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ResponsesBean {

	private int RESPONSE_ID;
	private int SENT_REQUEST_PK_ID;
	private String RESPONSE_RECEPTION_DATE;
	private int RESPONSE_STATUS_ID;
	private int RESPONSE_TYPE;
	private String RESPONSE_FILENAME;
	private int DATA_HEADER_ID;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_PROCESS_STATE_ID;
	private String FILEPATH;

	public ResponsesBean() {
	}

	public ResponsesBean(int RESPONSE_ID, int SENT_REQUEST_PK_ID,
			String RESPONSE_RECEPTION_DATE, int RESPONSE_TYPE,
			String RESPONSE_FILENAME) {
		this.RESPONSE_ID = RESPONSE_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
		this.RESPONSE_TYPE = RESPONSE_TYPE;
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
	}

	public ResponsesBean(int RESPONSE_ID, int SENT_REQUEST_PK_ID,
			String RESPONSE_RECEPTION_DATE, int RESPONSE_STATUS_ID,
			int RESPONSE_TYPE, String RESPONSE_FILENAME, int DATA_HEADER_ID,
			String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO,
			int RESPONSE_PROCESS_STATE_ID, String FILEPATH) {
		this.RESPONSE_ID = RESPONSE_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
		this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
		this.RESPONSE_TYPE = RESPONSE_TYPE;
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
		this.FILEPATH = FILEPATH;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;

	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;

	}

	public void setSENT_REQUEST_PK_ID(int SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public String getRESPONSE_RECEPTION_DATE() {
		return Utiles.esNulo(RESPONSE_RECEPTION_DATE);

	}

	public void setRESPONSE_RECEPTION_DATE(String RESPONSE_RECEPTION_DATE) {
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
	}

	public int getRESPONSE_STATUS_ID() {
		return RESPONSE_STATUS_ID;

	}

	public void setRESPONSE_STATUS_ID(int RESPONSE_STATUS_ID) {
		this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
	}

	public int getRESPONSE_TYPE() {
		return RESPONSE_TYPE;

	}

	public void setRESPONSE_TYPE(int RESPONSE_TYPE) {
		this.RESPONSE_TYPE = RESPONSE_TYPE;
	}

	public String getRESPONSE_FILENAME() {
		return Utiles.esNulo(RESPONSE_FILENAME);

	}

	public void setRESPONSE_FILENAME(String RESPONSE_FILENAME) {
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(int DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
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

	public int getRESPONSE_PROCESS_STATE_ID() {
		return RESPONSE_PROCESS_STATE_ID;

	}

	public void setRESPONSE_PROCESS_STATE_ID(int RESPONSE_PROCESS_STATE_ID) {
		this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
	}

	public String getFILEPATH() {
		return Utiles.esNulo(FILEPATH);

	}

	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
			SENT_REQUEST_PK_ID = Utiles.getParameterInt(req,
					"SENT_REQUEST_PK_ID" + Utiles.esNulo(sufix), 0);
			RESPONSE_RECEPTION_DATE = Utiles.getParameter(req,
					"RESPONSE_RECEPTION_DATE" + Utiles.esNulo(sufix));
			RESPONSE_STATUS_ID = Utiles.getParameterInt(req,
					"RESPONSE_STATUS_ID" + Utiles.esNulo(sufix), 0);
			RESPONSE_TYPE = Utiles.getParameterInt(req, "RESPONSE_TYPE"
					+ Utiles.esNulo(sufix), 0);
			RESPONSE_FILENAME = Utiles.getParameter(req, "RESPONSE_FILENAME"
					+ Utiles.esNulo(sufix));
			DATA_HEADER_ID = Utiles.getParameterInt(req, "DATA_HEADER_ID"
					+ Utiles.esNulo(sufix), 0);
			ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,
					"ADDITIONAL_OTHER_INFO" + Utiles.esNulo(sufix));
			ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,
					"ADDITIONAL_CONTACT_INFO" + Utiles.esNulo(sufix));
			RESPONSE_PROCESS_STATE_ID = Utiles.getParameterInt(req,
					"RESPONSE_PROCESS_STATE_ID" + Utiles.esNulo(sufix), 0);
			FILEPATH = Utiles.getParameter(req,
					"FILEPATH" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
