// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdditionalAttachmentsBean {

	private int ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;

	public AdditionalAttachmentsBean() {
	}

	public AdditionalAttachmentsBean(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public AdditionalAttachmentsBean(int ADDITIONAL_ATTACHMENT_ID,
			String ADDITIONAL_ATTACHMENT_PATH,
			String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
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

	public boolean compare(AdditionalAttachmentsBean Object) throws Exception {
		if (this.getADDITIONAL_ATTACHMENT_ID() != Object
				.getADDITIONAL_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getADDITIONAL_ATTACHMENT_PATH().equals(
				Object.getADDITIONAL_ATTACHMENT_PATH())) {
			return false;
		}
		if (!this.getADDITIONAL_ATTACHMENT_FILENAME().equals(
				Object.getADDITIONAL_ATTACHMENT_FILENAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ADDITIONAL_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"ADDITIONAL_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			ADDITIONAL_ATTACHMENT_PATH = Utiles.getParameter(req,
					"ADDITIONAL_ATTACHMENT_PATH" + Utiles.esNulo(sufix));
			ADDITIONAL_ATTACHMENT_FILENAME = Utiles.getParameter(req,
					"ADDITIONAL_ATTACHMENT_FILENAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
