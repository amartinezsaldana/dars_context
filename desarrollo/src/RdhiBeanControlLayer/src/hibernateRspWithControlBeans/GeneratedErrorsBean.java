// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class GeneratedErrorsBean {

	private int GENERATED_ERROR_ID;
	private String GENERATED_ERROR_INFO;
	private String GENERATED_ERROR_CONTACT_INFO;
	private String GENERATED_ERROR_DATE;
	private int GENERATED_ERROR_TYPE_ID;
	private String GENERATED_ERROR_FILENAME;
	private int RESPONSE_ID;

	public GeneratedErrorsBean() {
	}

	public GeneratedErrorsBean(int GENERATED_ERROR_ID,
			String GENERATED_ERROR_INFO, String GENERATED_ERROR_DATE,
			int GENERATED_ERROR_TYPE_ID, String GENERATED_ERROR_FILENAME,
			int RESPONSE_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public GeneratedErrorsBean(int GENERATED_ERROR_ID,
			String GENERATED_ERROR_INFO, String GENERATED_ERROR_CONTACT_INFO,
			String GENERATED_ERROR_DATE, int GENERATED_ERROR_TYPE_ID,
			String GENERATED_ERROR_FILENAME, int RESPONSE_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
		this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getGENERATED_ERROR_ID() {
		return GENERATED_ERROR_ID;

	}

	public void setGENERATED_ERROR_ID(int GENERATED_ERROR_ID) {
		this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
	}

	public String getGENERATED_ERROR_INFO() {
		return Utiles.esNulo(GENERATED_ERROR_INFO);

	}

	public void setGENERATED_ERROR_INFO(String GENERATED_ERROR_INFO) {
		this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
	}

	public String getGENERATED_ERROR_CONTACT_INFO() {
		return Utiles.esNulo(GENERATED_ERROR_CONTACT_INFO);

	}

	public void setGENERATED_ERROR_CONTACT_INFO(
			String GENERATED_ERROR_CONTACT_INFO) {
		this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
	}

	public String getGENERATED_ERROR_DATE() {
		return Utiles.esNulo(GENERATED_ERROR_DATE);

	}

	public void setGENERATED_ERROR_DATE(String GENERATED_ERROR_DATE) {
		this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
	}

	public int getGENERATED_ERROR_TYPE_ID() {
		return GENERATED_ERROR_TYPE_ID;

	}

	public void setGENERATED_ERROR_TYPE_ID(int GENERATED_ERROR_TYPE_ID) {
		this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
	}

	public String getGENERATED_ERROR_FILENAME() {
		return Utiles.esNulo(GENERATED_ERROR_FILENAME);

	}

	public void setGENERATED_ERROR_FILENAME(String GENERATED_ERROR_FILENAME) {
		this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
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
			GENERATED_ERROR_ID = Utiles.getParameterInt(req,
					"GENERATED_ERROR_ID" + Utiles.esNulo(sufix), 0);
			GENERATED_ERROR_INFO = Utiles.getParameter(req,
					"GENERATED_ERROR_INFO" + Utiles.esNulo(sufix));
			GENERATED_ERROR_CONTACT_INFO = Utiles.getParameter(req,
					"GENERATED_ERROR_CONTACT_INFO" + Utiles.esNulo(sufix));
			GENERATED_ERROR_DATE = Utiles.getParameter(req,
					"GENERATED_ERROR_DATE" + Utiles.esNulo(sufix));
			GENERATED_ERROR_TYPE_ID = Utiles.getParameterInt(req,
					"GENERATED_ERROR_TYPE_ID" + Utiles.esNulo(sufix), 0);
			GENERATED_ERROR_FILENAME = Utiles.getParameter(req,
					"GENERATED_ERROR_FILENAME" + Utiles.esNulo(sufix));
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
