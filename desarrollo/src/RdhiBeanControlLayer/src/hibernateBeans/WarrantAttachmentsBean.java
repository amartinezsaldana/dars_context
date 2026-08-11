// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WarrantAttachmentsBean {

	private int WARRANT_ATTACHMENT_ID;
	private String WARRANT_ATTACHMENT_PATH;
	private String WARRANT_FILENAME;

	public WarrantAttachmentsBean() {
	}

	public WarrantAttachmentsBean(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public WarrantAttachmentsBean(int WARRANT_ATTACHMENT_ID,
			String WARRANT_ATTACHMENT_PATH, String WARRANT_FILENAME) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getWARRANT_ATTACHMENT_PATH() {
		return Utiles.esNulo(WARRANT_ATTACHMENT_PATH);

	}

	public void setWARRANT_ATTACHMENT_PATH(String WARRANT_ATTACHMENT_PATH) {
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
	}

	public String getWARRANT_FILENAME() {
		return Utiles.esNulo(WARRANT_FILENAME);

	}

	public void setWARRANT_FILENAME(String WARRANT_FILENAME) {
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public boolean compare(WarrantAttachmentsBean Object) throws Exception {
		if (this.getWARRANT_ATTACHMENT_ID() != Object
				.getWARRANT_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getWARRANT_ATTACHMENT_PATH().equals(
				Object.getWARRANT_ATTACHMENT_PATH())) {
			return false;
		}
		if (!this.getWARRANT_FILENAME().equals(Object.getWARRANT_FILENAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WARRANT_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"WARRANT_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_ATTACHMENT_PATH = Utiles.getParameter(req,
					"WARRANT_ATTACHMENT_PATH" + Utiles.esNulo(sufix));
			WARRANT_FILENAME = Utiles.getParameter(req, "WARRANT_FILENAME"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
