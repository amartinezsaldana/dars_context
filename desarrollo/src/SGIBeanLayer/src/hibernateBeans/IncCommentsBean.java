// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncCommentsBean {

	private int COMMENTS_PK_ID;
	private String COMMENT_DATA;
	private String COMMENT_DATE;
	private int INC_ID;
	private int COM_TYPE_ID;
	private String COM_USER_CODE;
	private String COM_COD_GRUPO;

	public IncCommentsBean() {
	}

	public IncCommentsBean(int COMMENTS_PK_ID, String COMMENT_DATA,
			String COMMENT_DATE, int INC_ID, int COM_TYPE_ID,
			String COM_USER_CODE, String COM_COD_GRUPO) {
		this.COMMENTS_PK_ID = COMMENTS_PK_ID;
		this.COMMENT_DATA = COMMENT_DATA;
		this.COMMENT_DATE = COMMENT_DATE;
		this.INC_ID = INC_ID;
		this.COM_TYPE_ID = COM_TYPE_ID;
		this.COM_USER_CODE = COM_USER_CODE;
		this.COM_COD_GRUPO = COM_COD_GRUPO;
	}

	public int getCOMMENTS_PK_ID() {
		return COMMENTS_PK_ID;

	}

	public void setCOMMENTS_PK_ID(int COMMENTS_PK_ID) {
		this.COMMENTS_PK_ID = COMMENTS_PK_ID;
	}

	public String getCOMMENT_DATA() {
		return Utiles.esNulo(COMMENT_DATA);

	}

	public void setCOMMENT_DATA(String COMMENT_DATA) {
		this.COMMENT_DATA = COMMENT_DATA;
	}

	public String getCOMMENT_DATE() {
		return Utiles.esNulo(COMMENT_DATE);

	}

	public void setCOMMENT_DATE(String COMMENT_DATE) {
		this.COMMENT_DATE = COMMENT_DATE;
	}

	public int getINC_ID() {
		return INC_ID;

	}

	public void setINC_ID(int INC_ID) {
		this.INC_ID = INC_ID;
	}

	public int getCOM_TYPE_ID() {
		return COM_TYPE_ID;

	}

	public void setCOM_TYPE_ID(int COM_TYPE_ID) {
		this.COM_TYPE_ID = COM_TYPE_ID;
	}

	public String getCOM_USER_CODE() {
		return Utiles.esNulo(COM_USER_CODE);

	}

	public void setCOM_USER_CODE(String COM_USER_CODE) {
		this.COM_USER_CODE = COM_USER_CODE;
	}

	public String getCOM_COD_GRUPO() {
		return Utiles.esNulo(COM_COD_GRUPO);

	}

	public void setCOM_COD_GRUPO(String COM_COD_GRUPO) {
		this.COM_COD_GRUPO = COM_COD_GRUPO;
	}

	public boolean compare(IncCommentsBean Object) throws Exception {
		if (this.getCOMMENTS_PK_ID() != Object.getCOMMENTS_PK_ID()) {
			return false;
		}
		if (!this.getCOMMENT_DATA().equals(Object.getCOMMENT_DATA())) {
			return false;
		}
		if (!this.getCOMMENT_DATE().equals(Object.getCOMMENT_DATE())) {
			return false;
		}
		if (this.getINC_ID() != Object.getINC_ID()) {
			return false;
		}
		if (this.getCOM_TYPE_ID() != Object.getCOM_TYPE_ID()) {
			return false;
		}
		if (!this.getCOM_USER_CODE().equals(Object.getCOM_USER_CODE())) {
			return false;
		}
		if (!this.getCOM_COD_GRUPO().equals(Object.getCOM_COD_GRUPO())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			COMMENTS_PK_ID = Utiles.getParameterInt(req, "COMMENTS_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			COMMENT_DATA = Utiles.getParameter(req,
					"COMMENT_DATA" + Utiles.esNulo(sufix));
			COMMENT_DATE = Utiles.getParameter(req,
					"COMMENT_DATE" + Utiles.esNulo(sufix));
			INC_ID = Utiles.getParameterInt(req,
					"INC_ID" + Utiles.esNulo(sufix), 0);
			COM_TYPE_ID = Utiles.getParameterInt(req,
					"COM_TYPE_ID" + Utiles.esNulo(sufix), 0);
			COM_USER_CODE = Utiles.getParameter(req,
					"COM_USER_CODE" + Utiles.esNulo(sufix));
			COM_COD_GRUPO = Utiles.getParameter(req,
					"COM_COD_GRUPO" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
