// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ResponsesApiBean {

	private int RESPONSES_API_ID;
	private int HI_REQUEST_PK_ID;
	private String RESPONSE_RECEPTION_DATE;
	private String RESPONSE_FILENAME;
	private String REQUEST_ID;
	private String FILEPATH;
	private int PROCESS_STATE_ID;
	private int MODULE_ID;
	private int LEA_ID;
	private int SOURCE_SYSTEM_ID;

	public ResponsesApiBean() {
	}

	public ResponsesApiBean(int RESPONSES_API_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
	}

	public ResponsesApiBean(int RESPONSES_API_ID, int HI_REQUEST_PK_ID,
			String RESPONSE_RECEPTION_DATE, String RESPONSE_FILENAME,
			String REQUEST_ID, String FILEPATH, int PROCESS_STATE_ID,
			int MODULE_ID, int LEA_ID, int SOURCE_SYSTEM_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
		this.HI_REQUEST_PK_ID = HI_REQUEST_PK_ID;
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
		this.REQUEST_ID = REQUEST_ID;
		this.FILEPATH = FILEPATH;
		this.PROCESS_STATE_ID = PROCESS_STATE_ID;
		this.MODULE_ID = MODULE_ID;
		this.LEA_ID = LEA_ID;
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
	}

	public int getRESPONSES_API_ID() {
		return RESPONSES_API_ID;

	}

	public void setRESPONSES_API_ID(int RESPONSES_API_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
	}

	public int getHI_REQUEST_PK_ID() {
		return HI_REQUEST_PK_ID;

	}

	public void setHI_REQUEST_PK_ID(int HI_REQUEST_PK_ID) {
		this.HI_REQUEST_PK_ID = HI_REQUEST_PK_ID;
	}

	public String getRESPONSE_RECEPTION_DATE() {
		return Utiles.esNulo(RESPONSE_RECEPTION_DATE);

	}

	public void setRESPONSE_RECEPTION_DATE(String RESPONSE_RECEPTION_DATE) {
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
	}

	public String getRESPONSE_FILENAME() {
		return Utiles.esNulo(RESPONSE_FILENAME);

	}

	public void setRESPONSE_FILENAME(String RESPONSE_FILENAME) {
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
	}

	public String getREQUEST_ID() {
		return Utiles.esNulo(REQUEST_ID);

	}

	public void setREQUEST_ID(String REQUEST_ID) {
		this.REQUEST_ID = REQUEST_ID;
	}

	public String getFILEPATH() {
		return Utiles.esNulo(FILEPATH);

	}

	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
	}

	public int getPROCESS_STATE_ID() {
		return PROCESS_STATE_ID;

	}

	public void setPROCESS_STATE_ID(int PROCESS_STATE_ID) {
		this.PROCESS_STATE_ID = PROCESS_STATE_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;

	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;

	}

	public void setSOURCE_SYSTEM_ID(int SOURCE_SYSTEM_ID) {
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			RESPONSES_API_ID = Utiles.getParameterInt(req, "RESPONSES_API_ID"
					+ Utiles.esNulo(sufix), 0);
			HI_REQUEST_PK_ID = Utiles.getParameterInt(req, "HI_REQUEST_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			RESPONSE_RECEPTION_DATE = Utiles.getParameter(req,
					"RESPONSE_RECEPTION_DATE" + Utiles.esNulo(sufix));
			RESPONSE_FILENAME = Utiles.getParameter(req, "RESPONSE_FILENAME"
					+ Utiles.esNulo(sufix));
			REQUEST_ID = Utiles.getParameter(req,
					"REQUEST_ID" + Utiles.esNulo(sufix));
			FILEPATH = Utiles.getParameter(req,
					"FILEPATH" + Utiles.esNulo(sufix));
			PROCESS_STATE_ID = Utiles.getParameterInt(req, "PROCESS_STATE_ID"
					+ Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			LEA_ID = Utiles.getParameterInt(req,
					"LEA_ID" + Utiles.esNulo(sufix), 0);
			SOURCE_SYSTEM_ID = Utiles.getParameterInt(req, "SOURCE_SYSTEM_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
