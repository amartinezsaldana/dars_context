// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncAttachmentsBean {

	private int ATTACH_PK_ID;
	private String ATTACH_PATH;
	private String ATTACH_FILE_NAME;
	private int INC_ID;
	private int ATTACH_TYPE_ID;
	private String ATTACH_USER_CODE;
	private String ATTACH_COD_GRUPO;

	public IncAttachmentsBean() {
	}

	public IncAttachmentsBean(int ATTACH_PK_ID, String ATTACH_PATH,
			String ATTACH_FILE_NAME, int INC_ID, int ATTACH_TYPE_ID,
			String ATTACH_USER_CODE, String ATTACH_COD_GRUPO) {
		this.ATTACH_PK_ID = ATTACH_PK_ID;
		this.ATTACH_PATH = ATTACH_PATH;
		this.ATTACH_FILE_NAME = ATTACH_FILE_NAME;
		this.INC_ID = INC_ID;
		this.ATTACH_TYPE_ID = ATTACH_TYPE_ID;
		this.ATTACH_USER_CODE = ATTACH_USER_CODE;
		this.ATTACH_COD_GRUPO = ATTACH_COD_GRUPO;
	}

	public int getATTACH_PK_ID() {
		return ATTACH_PK_ID;

	}

	public void setATTACH_PK_ID(int ATTACH_PK_ID) {
		this.ATTACH_PK_ID = ATTACH_PK_ID;
	}

	public String getATTACH_PATH() {
		return Utiles.esNulo(ATTACH_PATH);

	}

	public void setATTACH_PATH(String ATTACH_PATH) {
		this.ATTACH_PATH = ATTACH_PATH;
	}

	public String getATTACH_FILE_NAME() {
		return Utiles.esNulo(ATTACH_FILE_NAME);

	}

	public void setATTACH_FILE_NAME(String ATTACH_FILE_NAME) {
		this.ATTACH_FILE_NAME = ATTACH_FILE_NAME;
	}

	public int getINC_ID() {
		return INC_ID;

	}

	public void setINC_ID(int INC_ID) {
		this.INC_ID = INC_ID;
	}

	public int getATTACH_TYPE_ID() {
		return ATTACH_TYPE_ID;

	}

	public void setATTACH_TYPE_ID(int ATTACH_TYPE_ID) {
		this.ATTACH_TYPE_ID = ATTACH_TYPE_ID;
	}

	public String getATTACH_USER_CODE() {
		return Utiles.esNulo(ATTACH_USER_CODE);

	}

	public void setATTACH_USER_CODE(String ATTACH_USER_CODE) {
		this.ATTACH_USER_CODE = ATTACH_USER_CODE;
	}

	public String getATTACH_COD_GRUPO() {
		return Utiles.esNulo(ATTACH_COD_GRUPO);

	}

	public void setATTACH_COD_GRUPO(String ATTACH_COD_GRUPO) {
		this.ATTACH_COD_GRUPO = ATTACH_COD_GRUPO;
	}

	public boolean compare(IncAttachmentsBean Object) throws Exception {
		if (this.getATTACH_PK_ID() != Object.getATTACH_PK_ID()) {
			return false;
		}
		if (!this.getATTACH_PATH().equals(Object.getATTACH_PATH())) {
			return false;
		}
		if (!this.getATTACH_FILE_NAME().equals(Object.getATTACH_FILE_NAME())) {
			return false;
		}
		if (this.getINC_ID() != Object.getINC_ID()) {
			return false;
		}
		if (this.getATTACH_TYPE_ID() != Object.getATTACH_TYPE_ID()) {
			return false;
		}
		if (!this.getATTACH_USER_CODE().equals(Object.getATTACH_USER_CODE())) {
			return false;
		}
		if (!this.getATTACH_COD_GRUPO().equals(Object.getATTACH_COD_GRUPO())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ATTACH_PK_ID = Utiles.getParameterInt(req,
					"ATTACH_PK_ID" + Utiles.esNulo(sufix), 0);
			ATTACH_PATH = Utiles.getParameter(req,
					"ATTACH_PATH" + Utiles.esNulo(sufix));
			ATTACH_FILE_NAME = Utiles.getParameter(req, "ATTACH_FILE_NAME"
					+ Utiles.esNulo(sufix));
			INC_ID = Utiles.getParameterInt(req,
					"INC_ID" + Utiles.esNulo(sufix), 0);
			ATTACH_TYPE_ID = Utiles.getParameterInt(req, "ATTACH_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			ATTACH_USER_CODE = Utiles.getParameter(req, "ATTACH_USER_CODE"
					+ Utiles.esNulo(sufix));
			ATTACH_COD_GRUPO = Utiles.getParameter(req, "ATTACH_COD_GRUPO"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
