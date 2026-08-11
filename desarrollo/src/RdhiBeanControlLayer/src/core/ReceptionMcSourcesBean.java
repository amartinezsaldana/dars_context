// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class ReceptionMcSourcesBean {

	private long RECEPTION_MC_SOURCE_ID;
	private long INT_DEST_SYSTEM_ID;
	private long INT_DEST_SYSTEM_PATH_CD;
	private long INT_DEST_SYSTEM_PATH_ILC;

	public ReceptionMcSourcesBean() {
	}

	public ReceptionMcSourcesBean(long RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public ReceptionMcSourcesBean(long RECEPTION_MC_SOURCE_ID, long INT_DEST_SYSTEM_ID, long INT_DEST_SYSTEM_PATH_CD,
			long INT_DEST_SYSTEM_PATH_ILC) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public long getRECEPTION_MC_SOURCE_ID() {
		return RECEPTION_MC_SOURCE_ID;

	}

	public void setRECEPTION_MC_SOURCE_ID(long RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public long getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;

	}

	public void setINT_DEST_SYSTEM_ID(long INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public long getINT_DEST_SYSTEM_PATH_CD() {
		return INT_DEST_SYSTEM_PATH_CD;

	}

	public void setINT_DEST_SYSTEM_PATH_CD(long INT_DEST_SYSTEM_PATH_CD) {
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
	}

	public long getINT_DEST_SYSTEM_PATH_ILC() {
		return INT_DEST_SYSTEM_PATH_ILC;

	}

	public void setINT_DEST_SYSTEM_PATH_ILC(long INT_DEST_SYSTEM_PATH_ILC) {
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public boolean compare(ReceptionMcSourcesBean Object) throws Exception {
		if (this.getRECEPTION_MC_SOURCE_ID() != Object.getRECEPTION_MC_SOURCE_ID()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_ID() != Object.getINT_DEST_SYSTEM_ID()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_PATH_CD() != Object.getINT_DEST_SYSTEM_PATH_CD()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_PATH_ILC() != Object.getINT_DEST_SYSTEM_PATH_ILC()) {
			return false;
		}
		return true;
	}

}
