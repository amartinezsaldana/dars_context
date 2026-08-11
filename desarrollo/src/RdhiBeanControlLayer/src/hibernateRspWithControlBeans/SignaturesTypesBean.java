// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class SignaturesTypesBean {

	private int SIGNATURES_TYPES_ID;
	private String SIGNATURES_TYPES_NAME;
	private String SIGNATURES_TYPES_EXTENSION;

	public SignaturesTypesBean() {
	}

	public SignaturesTypesBean(int SIGNATURES_TYPES_ID,
			String SIGNATURES_TYPES_NAME, String SIGNATURES_TYPES_EXTENSION) {
		this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
		this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
		this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
	}

	public int getSIGNATURES_TYPES_ID() {
		return SIGNATURES_TYPES_ID;

	}

	public void setSIGNATURES_TYPES_ID(int SIGNATURES_TYPES_ID) {
		this.SIGNATURES_TYPES_ID = SIGNATURES_TYPES_ID;
	}

	public String getSIGNATURES_TYPES_NAME() {
		return Utiles.esNulo(SIGNATURES_TYPES_NAME);

	}

	public void setSIGNATURES_TYPES_NAME(String SIGNATURES_TYPES_NAME) {
		this.SIGNATURES_TYPES_NAME = SIGNATURES_TYPES_NAME;
	}

	public String getSIGNATURES_TYPES_EXTENSION() {
		return Utiles.esNulo(SIGNATURES_TYPES_EXTENSION);

	}

	public void setSIGNATURES_TYPES_EXTENSION(String SIGNATURES_TYPES_EXTENSION) {
		this.SIGNATURES_TYPES_EXTENSION = SIGNATURES_TYPES_EXTENSION;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SIGNATURES_TYPES_ID = Utiles.getParameterInt(req,
					"SIGNATURES_TYPES_ID" + Utiles.esNulo(sufix), 0);
			SIGNATURES_TYPES_NAME = Utiles.getParameter(req,
					"SIGNATURES_TYPES_NAME" + Utiles.esNulo(sufix));
			SIGNATURES_TYPES_EXTENSION = Utiles.getParameter(req,
					"SIGNATURES_TYPES_EXTENSION" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
