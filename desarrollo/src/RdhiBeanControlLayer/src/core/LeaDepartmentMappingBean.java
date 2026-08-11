// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class LeaDepartmentMappingBean {

	private long LEA_DEPARTMENT_ID;
	private String USER_ORGANIZATION;
	private String GAITA_LEA_GROUP_NAME;

	public LeaDepartmentMappingBean() {
	}

	public LeaDepartmentMappingBean(long LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public LeaDepartmentMappingBean(long LEA_DEPARTMENT_ID, String USER_ORGANIZATION, String GAITA_LEA_GROUP_NAME) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
		this.USER_ORGANIZATION = USER_ORGANIZATION;
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public long getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;

	}

	public void setLEA_DEPARTMENT_ID(long LEA_DEPARTMENT_ID) {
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
		if (!this.getGAITA_LEA_GROUP_NAME().equals(Object.getGAITA_LEA_GROUP_NAME())) {
			return false;
		}
		return true;
	}

}
