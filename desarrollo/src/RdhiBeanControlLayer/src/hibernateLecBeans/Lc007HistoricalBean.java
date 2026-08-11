// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

import java.sql.Timestamp;

//import util.Utiles;
import utilities.Utiles;

public class Lc007HistoricalBean {

	private long LC007_ID;
	private long LC007_LC003_ID;
	private String LC007_USER_ID;
	private Timestamp LC007_ACTION_DATE;
	private String LC007_ADDITIONAL_INFO;
	private long LC007_LC008_ID;

	public Lc007HistoricalBean() {
	}

	public Lc007HistoricalBean(long LC007_ID, long LC007_LC003_ID, long LC007_LC008_ID) {
		this.LC007_ID = LC007_ID;
		this.LC007_LC003_ID = LC007_LC003_ID;
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public Lc007HistoricalBean(long LC007_ID, long LC007_LC003_ID, String LC007_USER_ID, Timestamp LC007_ACTION_DATE,
			String LC007_ADDITIONAL_INFO, long LC007_LC008_ID) {
		this.LC007_ID = LC007_ID;
		this.LC007_LC003_ID = LC007_LC003_ID;
		this.LC007_USER_ID = LC007_USER_ID;
		this.LC007_ACTION_DATE = LC007_ACTION_DATE;
		this.LC007_ADDITIONAL_INFO = LC007_ADDITIONAL_INFO;
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public long getLC007_ID() {
		return LC007_ID;

	}

	public void setLC007_ID(long LC007_ID) {
		this.LC007_ID = LC007_ID;
	}

	public long getLC007_LC003_ID() {
		return LC007_LC003_ID;

	}

	public void setLC007_LC003_ID(long LC007_LC003_ID) {
		this.LC007_LC003_ID = LC007_LC003_ID;
	}

	public String getLC007_USER_ID() {
		return Utiles.esNulo(LC007_USER_ID);

	}

	public void setLC007_USER_ID(String LC007_USER_ID) {
		this.LC007_USER_ID = LC007_USER_ID;
	}

	public Timestamp getLC007_ACTION_DATE() {
		return LC007_ACTION_DATE;

	}

	public void setLC007_ACTION_DATE(Timestamp LC007_ACTION_DATE) {
		this.LC007_ACTION_DATE = LC007_ACTION_DATE;
	}

	public String getLC007_ADDITIONAL_INFO() {
		return Utiles.esNulo(LC007_ADDITIONAL_INFO);

	}

	public void setLC007_ADDITIONAL_INFO(String LC007_ADDITIONAL_INFO) {
		this.LC007_ADDITIONAL_INFO = LC007_ADDITIONAL_INFO;
	}

	public long getLC007_LC008_ID() {
		return LC007_LC008_ID;

	}

	public void setLC007_LC008_ID(long LC007_LC008_ID) {
		this.LC007_LC008_ID = LC007_LC008_ID;
	}

	public boolean compare(Lc007HistoricalBean Object) throws Exception {
		if (this.getLC007_ID() != Object.getLC007_ID()) {
			return false;
		}
		if (this.getLC007_LC003_ID() != Object.getLC007_LC003_ID()) {
			return false;
		}
		if (!this.getLC007_USER_ID().equals(Object.getLC007_USER_ID())) {
			return false;
		}
		if (!this.getLC007_ADDITIONAL_INFO().equals(Object.getLC007_ADDITIONAL_INFO())) {
			return false;
		}
		if (this.getLC007_LC008_ID() != Object.getLC007_LC008_ID()) {
			return false;
		}
		return true;
	}

}
