// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdditionalAttachmentsBean {

	private int ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_SIZE;
	private int RESPONSE_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;
	private int SIGNATURE_ID;

	public AdditionalAttachmentsBean() {
	}

	public AdditionalAttachmentsBean(int ADDITIONAL_ATTACHMENT_ID,
			int RESPONSE_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public AdditionalAttachmentsBean(int ADDITIONAL_ATTACHMENT_ID,
			String ADDITIONAL_ATTACHMENT_SIZE, int RESPONSE_ID,
			String ADDITIONAL_ATTACHMENT_PATH,
			String ADDITIONAL_ATTACHMENT_FILENAME, int SIGNATURE_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_SIZE = ADDITIONAL_ATTACHMENT_SIZE;
		this.RESPONSE_ID = RESPONSE_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getADDITIONAL_ATTACHMENT_SIZE() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_SIZE);

	}

	public void setADDITIONAL_ATTACHMENT_SIZE(String ADDITIONAL_ATTACHMENT_SIZE) {
		this.ADDITIONAL_ATTACHMENT_SIZE = ADDITIONAL_ATTACHMENT_SIZE;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;

	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getADDITIONAL_ATTACHMENT_PATH() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_PATH);

	}

	public void setADDITIONAL_ATTACHMENT_PATH(String ADDITIONAL_ATTACHMENT_PATH) {
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
	}

	public String getADDITIONAL_ATTACHMENT_FILENAME() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_FILENAME);

	}

	public void setADDITIONAL_ATTACHMENT_FILENAME(
			String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public int getSIGNATURE_ID() {
		return SIGNATURE_ID;

	}

	public void setSIGNATURE_ID(int SIGNATURE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ADDITIONAL_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"ADDITIONAL_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			ADDITIONAL_ATTACHMENT_SIZE = Utiles.getParameter(req,
					"ADDITIONAL_ATTACHMENT_SIZE" + Utiles.esNulo(sufix));
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
			ADDITIONAL_ATTACHMENT_PATH = Utiles.getParameter(req,
					"ADDITIONAL_ATTACHMENT_PATH" + Utiles.esNulo(sufix));
			ADDITIONAL_ATTACHMENT_FILENAME = Utiles.getParameter(req,
					"ADDITIONAL_ATTACHMENT_FILENAME" + Utiles.esNulo(sufix));
			SIGNATURE_ID = Utiles.getParameterInt(req,
					"SIGNATURE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
