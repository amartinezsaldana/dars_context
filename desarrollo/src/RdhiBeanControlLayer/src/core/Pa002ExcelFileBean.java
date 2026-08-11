// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;

//import util.Utiles;
import utilities.Utiles;

public class Pa002ExcelFileBean {

	private long PA002_ID;
	private long PA002_PREALTA_ID;
	private long PA002_RS001_ID;
	private String PA002_FILE_PATH;
	private String PA002_FILE_NAME;
	private long PA002_USER_ID;
	private long PA002_AD_NODE_ID;
	private Timestamp PA002_DATE;
	private long PA002_PA003_ID;

	public Pa002ExcelFileBean() {
	}

	public Pa002ExcelFileBean(long PA002_ID, long PA002_PREALTA_ID, long PA002_RS001_ID, String PA002_FILE_PATH,
			String PA002_FILE_NAME, long PA002_USER_ID, long PA002_AD_NODE_ID, Timestamp PA002_DATE) {
		this.PA002_ID = PA002_ID;
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
		this.PA002_RS001_ID = PA002_RS001_ID;
		this.PA002_FILE_PATH = PA002_FILE_PATH;
		this.PA002_FILE_NAME = PA002_FILE_NAME;
		this.PA002_USER_ID = PA002_USER_ID;
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
		this.PA002_DATE = PA002_DATE;
	}

	public Pa002ExcelFileBean(long PA002_ID, long PA002_PREALTA_ID, long PA002_RS001_ID, String PA002_FILE_PATH,
			String PA002_FILE_NAME, long PA002_USER_ID, long PA002_AD_NODE_ID, Timestamp PA002_DATE,
			long PA002_PA003_ID) {
		this.PA002_ID = PA002_ID;
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
		this.PA002_RS001_ID = PA002_RS001_ID;
		this.PA002_FILE_PATH = PA002_FILE_PATH;
		this.PA002_FILE_NAME = PA002_FILE_NAME;
		this.PA002_USER_ID = PA002_USER_ID;
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
		this.PA002_DATE = PA002_DATE;
		this.PA002_PA003_ID = PA002_PA003_ID;
	}

	public long getPA002_ID() {
		return PA002_ID;

	}

	public void setPA002_ID(long PA002_ID) {
		this.PA002_ID = PA002_ID;
	}

	public long getPA002_PREALTA_ID() {
		return PA002_PREALTA_ID;

	}

	public void setPA002_PREALTA_ID(long PA002_PREALTA_ID) {
		this.PA002_PREALTA_ID = PA002_PREALTA_ID;
	}

	public long getPA002_RS001_ID() {
		return PA002_RS001_ID;

	}

	public void setPA002_RS001_ID(long PA002_RS001_ID) {
		this.PA002_RS001_ID = PA002_RS001_ID;
	}

	public String getPA002_FILE_PATH() {
		return Utiles.esNulo(PA002_FILE_PATH);

	}

	public void setPA002_FILE_PATH(String PA002_FILE_PATH) {
		this.PA002_FILE_PATH = PA002_FILE_PATH;
	}

	public String getPA002_FILE_NAME() {
		return Utiles.esNulo(PA002_FILE_NAME);

	}

	public void setPA002_FILE_NAME(String PA002_FILE_NAME) {
		this.PA002_FILE_NAME = PA002_FILE_NAME;
	}

	public long getPA002_USER_ID() {
		return PA002_USER_ID;

	}

	public void setPA002_USER_ID(long PA002_USER_ID) {
		this.PA002_USER_ID = PA002_USER_ID;
	}

	public long getPA002_AD_NODE_ID() {
		return PA002_AD_NODE_ID;

	}

	public void setPA002_AD_NODE_ID(long PA002_AD_NODE_ID) {
		this.PA002_AD_NODE_ID = PA002_AD_NODE_ID;
	}

	public Timestamp getPA002_DATE() {
		return PA002_DATE;

	}

	public void setPA002_DATE(Timestamp PA002_DATE) {
		this.PA002_DATE = PA002_DATE;
	}

	public long getPA002_PA003_ID() {
		return PA002_PA003_ID;

	}

	public void setPA002_PA003_ID(long PA002_PA003_ID) {
		this.PA002_PA003_ID = PA002_PA003_ID;
	}

	public boolean compare(Pa002ExcelFileBean Object) throws Exception {
		if (this.getPA002_ID() != Object.getPA002_ID()) {
			return false;
		}
		if (this.getPA002_PREALTA_ID() != Object.getPA002_PREALTA_ID()) {
			return false;
		}
		if (this.getPA002_RS001_ID() != Object.getPA002_RS001_ID()) {
			return false;
		}
		if (!this.getPA002_FILE_PATH().equals(Object.getPA002_FILE_PATH())) {
			return false;
		}
		if (!this.getPA002_FILE_NAME().equals(Object.getPA002_FILE_NAME())) {
			return false;
		}
		if (this.getPA002_USER_ID() != Object.getPA002_USER_ID()) {
			return false;
		}
		if (this.getPA002_AD_NODE_ID() != Object.getPA002_AD_NODE_ID()) {
			return false;
		}
		if (this.getPA002_PA003_ID() != Object.getPA002_PA003_ID()) {
			return false;
		}
		return true;
	}

}
