// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc002FileModesBean {

	private long FC002_ID;
	private String FC002_F_MODES_DESC;
	private long FC002_INFO_PATH_ID;
	private String FC002_FILE_TYPE;
	private long FC002_INFO_PATH_BACKUP;

	public Fc002FileModesBean() {
	}

	public Fc002FileModesBean(long FC002_ID) {
		this.FC002_ID = FC002_ID;
	}

	public Fc002FileModesBean(long FC002_ID, String FC002_F_MODES_DESC, long FC002_INFO_PATH_ID, String FC002_FILE_TYPE,
			long FC002_INFO_PATH_BACKUP) {
		this.FC002_ID = FC002_ID;
		this.FC002_F_MODES_DESC = FC002_F_MODES_DESC;
		this.FC002_INFO_PATH_ID = FC002_INFO_PATH_ID;
		this.FC002_FILE_TYPE = FC002_FILE_TYPE;
		this.FC002_INFO_PATH_BACKUP = FC002_INFO_PATH_BACKUP;
	}

	public long getFC002_ID() {
		return FC002_ID;

	}

	public void setFC002_ID(long FC002_ID) {
		this.FC002_ID = FC002_ID;
	}

	public String getFC002_F_MODES_DESC() {
		return Utiles.esNulo(FC002_F_MODES_DESC);

	}

	public void setFC002_F_MODES_DESC(String FC002_F_MODES_DESC) {
		this.FC002_F_MODES_DESC = FC002_F_MODES_DESC;
	}

	public long getFC002_INFO_PATH_ID() {
		return FC002_INFO_PATH_ID;

	}

	public void setFC002_INFO_PATH_ID(long FC002_INFO_PATH_ID) {
		this.FC002_INFO_PATH_ID = FC002_INFO_PATH_ID;
	}

	public String getFC002_FILE_TYPE() {
		return Utiles.esNulo(FC002_FILE_TYPE);

	}

	public void setFC002_FILE_TYPE(String FC002_FILE_TYPE) {
		this.FC002_FILE_TYPE = FC002_FILE_TYPE;
	}

	public long getFC002_INFO_PATH_BACKUP() {
		return FC002_INFO_PATH_BACKUP;

	}

	public void setFC002_INFO_PATH_BACKUP(long FC002_INFO_PATH_BACKUP) {
		this.FC002_INFO_PATH_BACKUP = FC002_INFO_PATH_BACKUP;
	}

	public boolean compare(Fc002FileModesBean Object) throws Exception {
		if (this.getFC002_ID() != Object.getFC002_ID()) {
			return false;
		}
		if (!this.getFC002_F_MODES_DESC().equals(Object.getFC002_F_MODES_DESC())) {
			return false;
		}
		if (this.getFC002_INFO_PATH_ID() != Object.getFC002_INFO_PATH_ID()) {
			return false;
		}
		if (!this.getFC002_FILE_TYPE().equals(Object.getFC002_FILE_TYPE())) {
			return false;
		}
		if (this.getFC002_INFO_PATH_BACKUP() != Object.getFC002_INFO_PATH_BACKUP()) {
			return false;
		}
		return true;
	}

}
