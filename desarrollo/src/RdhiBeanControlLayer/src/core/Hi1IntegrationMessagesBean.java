// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1IntegrationMessagesBean {

	private long HI1_INTEGRATION_MESSAGES_PK_ID;
	private long REQUEST_INTEGRATION_ID;
	private String CSP_MESSAGE;
	private String WMS_MESSAGE;
	private String MC_MESSAGE;

	public Hi1IntegrationMessagesBean() {
	}

	public Hi1IntegrationMessagesBean(long HI1_INTEGRATION_MESSAGES_PK_ID, long REQUEST_INTEGRATION_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public Hi1IntegrationMessagesBean(long HI1_INTEGRATION_MESSAGES_PK_ID, long REQUEST_INTEGRATION_ID,
			String CSP_MESSAGE, String WMS_MESSAGE, String MC_MESSAGE) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public long getHI1_INTEGRATION_MESSAGES_PK_ID() {
		return HI1_INTEGRATION_MESSAGES_PK_ID;

	}

	public void setHI1_INTEGRATION_MESSAGES_PK_ID(long HI1_INTEGRATION_MESSAGES_PK_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public long getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;

	}

	public void setREQUEST_INTEGRATION_ID(long REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);

	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);

	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);

	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public boolean compare(Hi1IntegrationMessagesBean Object) throws Exception {
		if (this.getHI1_INTEGRATION_MESSAGES_PK_ID() != Object.getHI1_INTEGRATION_MESSAGES_PK_ID()) {
			return false;
		}
		if (this.getREQUEST_INTEGRATION_ID() != Object.getREQUEST_INTEGRATION_ID()) {
			return false;
		}
		if (!this.getCSP_MESSAGE().equals(Object.getCSP_MESSAGE())) {
			return false;
		}
		if (!this.getWMS_MESSAGE().equals(Object.getWMS_MESSAGE())) {
			return false;
		}
		if (!this.getMC_MESSAGE().equals(Object.getMC_MESSAGE())) {
			return false;
		}
		return true;
	}

}
