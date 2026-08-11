// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class IntegrationSourceSystemBean {

	private long INTEGRATION_SOURCE_SYSTEM_ID;
	private String SOURCE_SYSTEM_SHOW;
	private String SOURCE_SYSTEM_DESC;
	private long LEA_MC_SYSTEM_ID;

	public IntegrationSourceSystemBean() {
	}

	public IntegrationSourceSystemBean(long INTEGRATION_SOURCE_SYSTEM_ID, String SOURCE_SYSTEM_SHOW) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public IntegrationSourceSystemBean(long INTEGRATION_SOURCE_SYSTEM_ID, String SOURCE_SYSTEM_SHOW,
			String SOURCE_SYSTEM_DESC, long LEA_MC_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public long getINTEGRATION_SOURCE_SYSTEM_ID() {
		return INTEGRATION_SOURCE_SYSTEM_ID;

	}

	public void setINTEGRATION_SOURCE_SYSTEM_ID(long INTEGRATION_SOURCE_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public String getSOURCE_SYSTEM_SHOW() {
		return Utiles.esNulo(SOURCE_SYSTEM_SHOW);

	}

	public void setSOURCE_SYSTEM_SHOW(String SOURCE_SYSTEM_SHOW) {
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public String getSOURCE_SYSTEM_DESC() {
		return Utiles.esNulo(SOURCE_SYSTEM_DESC);

	}

	public void setSOURCE_SYSTEM_DESC(String SOURCE_SYSTEM_DESC) {
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
	}

	public long getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;

	}

	public void setLEA_MC_SYSTEM_ID(long LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public boolean compare(IntegrationSourceSystemBean Object) throws Exception {
		if (this.getINTEGRATION_SOURCE_SYSTEM_ID() != Object.getINTEGRATION_SOURCE_SYSTEM_ID()) {
			return false;
		}
		if (!this.getSOURCE_SYSTEM_SHOW().equals(Object.getSOURCE_SYSTEM_SHOW())) {
			return false;
		}
		if (!this.getSOURCE_SYSTEM_DESC().equals(Object.getSOURCE_SYSTEM_DESC())) {
			return false;
		}
		if (this.getLEA_MC_SYSTEM_ID() != Object.getLEA_MC_SYSTEM_ID()) {
			return false;
		}
		return true;
	}

}
