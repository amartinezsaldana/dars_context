// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class LeaDepartmentMappingBean {

	private int LEA_DEPARTMENT_ID;
	private String USER_ORGANIZATION;
	private String GAITA_LEA_GROUP_NAME;

	public LeaDepartmentMappingBean() {
	}

	public LeaDepartmentMappingBean(int LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public LeaDepartmentMappingBean(int LEA_DEPARTMENT_ID,
			String USER_ORGANIZATION, String GAITA_LEA_GROUP_NAME) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
		this.USER_ORGANIZATION = USER_ORGANIZATION;
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public int getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;

	}

	public void setLEA_DEPARTMENT_ID(int LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public String getUSER_ORGANIZATION() {
		return Utiles.esNulo(USER_ORGANIZATION);

	}

	public void setUSER_ORGANIZATION(String USER_ORGANIZATION) {
		this.USER_ORGANIZATION = USER_ORGANIZATION;
	}

	public String getGAITA_LEA_GROUP_NAME() {
		return Utiles.esNulo(GAITA_LEA_GROUP_NAME);

	}

	public void setGAITA_LEA_GROUP_NAME(String GAITA_LEA_GROUP_NAME) {
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public boolean compare(LeaDepartmentMappingBean Object) throws Exception {
		if (this.getLEA_DEPARTMENT_ID() != Object.getLEA_DEPARTMENT_ID()) {
			return false;
		}
		if (!this.getUSER_ORGANIZATION().equals(Object.getUSER_ORGANIZATION())) {
			return false;
		}
		if (!this.getGAITA_LEA_GROUP_NAME().equals(
				Object.getGAITA_LEA_GROUP_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			LEA_DEPARTMENT_ID = Utiles.getParameterInt(req, "LEA_DEPARTMENT_ID"
					+ Utiles.esNulo(sufix), 0);
			USER_ORGANIZATION = Utiles.getParameter(req, "USER_ORGANIZATION"
					+ Utiles.esNulo(sufix));
			GAITA_LEA_GROUP_NAME = Utiles.getParameter(req,
					"GAITA_LEA_GROUP_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
