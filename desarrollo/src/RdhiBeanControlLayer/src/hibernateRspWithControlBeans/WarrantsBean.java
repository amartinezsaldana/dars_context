// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WarrantsBean {

	private int WARRANT_PK_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int WARRANT_ATTACHMENT_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;

	public WarrantsBean() {
	}

	public WarrantsBean(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public WarrantsBean(int WARRANT_PK_ID, String WARRANT_ID_XML,
			String WARRANT_CREATION_DATE, int WARRANT_ATTACHMENT_ID,
			int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;

	}

	public void setWARRANT_PK_ID(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);

	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);

	}

	public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;

	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);

	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WARRANT_PK_ID = Utiles.getParameterInt(req, "WARRANT_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			WARRANT_ID_XML = Utiles.getParameter(req,
					"WARRANT_ID_XML" + Utiles.esNulo(sufix));
			WARRANT_CREATION_DATE = Utiles.getParameter(req,
					"WARRANT_CREATION_DATE" + Utiles.esNulo(sufix));
			WARRANT_ATTACHMENT_ID = Utiles.getParameterInt(req,
					"WARRANT_ATTACHMENT_ID" + Utiles.esNulo(sufix), 0);
			PROCEDURE_TYPE_ID = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			PROCEDURE_NUMBER = Utiles.getParameter(req, "PROCEDURE_NUMBER"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
