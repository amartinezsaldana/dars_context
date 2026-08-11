// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class GeneratedExcelsBean {

	private int GENERATED_EXCEL_ID;
	private String GENERATED_EXCEL_DATE;
	private int RESPONSE_ID;
	private String GENERATED_EXCEL_SIZE;
	private String GENERATED_EXCEL_PATH;
	private String GENERATED_EXCEL_NAME;

	public GeneratedExcelsBean() {
	}

	public GeneratedExcelsBean(int GENERATED_EXCEL_ID,
			String GENERATED_EXCEL_DATE, int RESPONSE_ID) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public GeneratedExcelsBean(int GENERATED_EXCEL_ID,
			String GENERATED_EXCEL_DATE, int RESPONSE_ID,
			String GENERATED_EXCEL_SIZE, String GENERATED_EXCEL_PATH,
			String GENERATED_EXCEL_NAME) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
		this.RESPONSE_ID = RESPONSE_ID;
		this.GENERATED_EXCEL_SIZE = GENERATED_EXCEL_SIZE;
		this.GENERATED_EXCEL_PATH = GENERATED_EXCEL_PATH;
		this.GENERATED_EXCEL_NAME = GENERATED_EXCEL_NAME;
	}

	public int getGENERATED_EXCEL_ID() {
		return GENERATED_EXCEL_ID;

	}

	public void setGENERATED_EXCEL_ID(int GENERATED_EXCEL_ID) {
		this.GENERATED_EXCEL_ID = GENERATED_EXCEL_ID;
	}

	public String getGENERATED_EXCEL_DATE() {
		return Utiles.esNulo(GENERATED_EXCEL_DATE);

	}

	public void setGENERATED_EXCEL_DATE(String GENERATED_EXCEL_DATE) {
		this.GENERATED_EXCEL_DATE = GENERATED_EXCEL_DATE;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;

	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getGENERATED_EXCEL_SIZE() {
		return Utiles.esNulo(GENERATED_EXCEL_SIZE);

	}

	public void setGENERATED_EXCEL_SIZE(String GENERATED_EXCEL_SIZE) {
		this.GENERATED_EXCEL_SIZE = GENERATED_EXCEL_SIZE;
	}

	public String getGENERATED_EXCEL_PATH() {
		return Utiles.esNulo(GENERATED_EXCEL_PATH);

	}

	public void setGENERATED_EXCEL_PATH(String GENERATED_EXCEL_PATH) {
		this.GENERATED_EXCEL_PATH = GENERATED_EXCEL_PATH;
	}

	public String getGENERATED_EXCEL_NAME() {
		return Utiles.esNulo(GENERATED_EXCEL_NAME);

	}

	public void setGENERATED_EXCEL_NAME(String GENERATED_EXCEL_NAME) {
		this.GENERATED_EXCEL_NAME = GENERATED_EXCEL_NAME;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			GENERATED_EXCEL_ID = Utiles.getParameterInt(req,
					"GENERATED_EXCEL_ID" + Utiles.esNulo(sufix), 0);
			GENERATED_EXCEL_DATE = Utiles.getParameter(req,
					"GENERATED_EXCEL_DATE" + Utiles.esNulo(sufix));
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
			GENERATED_EXCEL_SIZE = Utiles.getParameter(req,
					"GENERATED_EXCEL_SIZE" + Utiles.esNulo(sufix));
			GENERATED_EXCEL_PATH = Utiles.getParameter(req,
					"GENERATED_EXCEL_PATH" + Utiles.esNulo(sufix));
			GENERATED_EXCEL_NAME = Utiles.getParameter(req,
					"GENERATED_EXCEL_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
