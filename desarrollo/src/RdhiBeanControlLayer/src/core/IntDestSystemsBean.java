// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class IntDestSystemsBean {

	private long INT_DEST_SYSTEM_ID;
	private String INT_MC_SYSTEM_PATH;
	private String INT_DEST_SYSTEM_DESC;

	public IntDestSystemsBean() {
	}

	public IntDestSystemsBean(long INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public IntDestSystemsBean(long INT_DEST_SYSTEM_ID, String INT_MC_SYSTEM_PATH, String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public long getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;

	}

	public void setINT_DEST_SYSTEM_ID(long INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public String getINT_MC_SYSTEM_PATH() {
		return Utiles.esNulo(INT_MC_SYSTEM_PATH);

	}

	public void setINT_MC_SYSTEM_PATH(String INT_MC_SYSTEM_PATH) {
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
	}

	public String getINT_DEST_SYSTEM_DESC() {
		return Utiles.esNulo(INT_DEST_SYSTEM_DESC);

	}

	public void setINT_DEST_SYSTEM_DESC(String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public boolean compare(IntDestSystemsBean Object) throws Exception {
		if (this.getINT_DEST_SYSTEM_ID() != Object.getINT_DEST_SYSTEM_ID()) {
			return false;
		}
		if (!this.getINT_MC_SYSTEM_PATH().equals(Object.getINT_MC_SYSTEM_PATH())) {
			return false;
		}
		if (!this.getINT_DEST_SYSTEM_DESC().equals(Object.getINT_DEST_SYSTEM_DESC())) {
			return false;
		}
		return true;
	}

}
