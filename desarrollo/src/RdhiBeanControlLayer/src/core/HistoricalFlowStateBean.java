// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class HistoricalFlowStateBean {

	private long HISTORICAL_FLOW_STATE_ID;
	private long HI_REQUEST_ID;
	private long MODULE_ID;
	private String FILE_PATH;
	private String FILE_NAME;

	public HistoricalFlowStateBean() {
	}

	public HistoricalFlowStateBean(long HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public HistoricalFlowStateBean(long HISTORICAL_FLOW_STATE_ID, long HI_REQUEST_ID, long MODULE_ID, String FILE_PATH,
			String FILE_NAME) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_ID = MODULE_ID;
		this.FILE_PATH = FILE_PATH;
		this.FILE_NAME = FILE_NAME;
	}

	public long getHISTORICAL_FLOW_STATE_ID() {
		return HISTORICAL_FLOW_STATE_ID;

	}

	public void setHISTORICAL_FLOW_STATE_ID(long HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getFILE_PATH() {
		return Utiles.esNulo(FILE_PATH);

	}

	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	public String getFILE_NAME() {
		return Utiles.esNulo(FILE_NAME);

	}

	public void setFILE_NAME(String FILE_NAME) {
		this.FILE_NAME = FILE_NAME;
	}

	public boolean compare(HistoricalFlowStateBean Object) throws Exception {
		if (this.getHISTORICAL_FLOW_STATE_ID() != Object.getHISTORICAL_FLOW_STATE_ID()) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (!this.getFILE_PATH().equals(Object.getFILE_PATH())) {
			return false;
		}
		if (!this.getFILE_NAME().equals(Object.getFILE_NAME())) {
			return false;
		}
		return true;
	}

}
