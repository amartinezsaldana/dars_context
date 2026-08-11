// Generated 29-may-2019 9:01:35 by Hibernate Tools 3.5.0.Final
package hibernateLecRspBeans;

import java.sql.Timestamp;
import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class Lc025ResponsesBean {

	private long LC025_ID;
	private long LC025_LC003_ID;
	private Timestamp LC025_RECEPTION_DATE;
	private Date LC025_CREATION_DATE;
	private long LC025_RSP_STATUS_ID;
	private long LC025_RSP_PROC_STATE_ID;
	private long LC025_DATA_TYPE;
	private String LC025_ADDITIONAL_OTHER_INFO;
	private String LC025_ADDITIONAL_CONTACT_INFO;
	private String LC025_FILENAME;
	private String LC025_FILEPATH;
	private long LC025_LC027_ID;
	private long LC025_ETSI_TYPE;

	public Lc025ResponsesBean() {
	}

	public Lc025ResponsesBean(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE,
			Date LC025_CREATION_DATE, long LC025_DATA_TYPE, String LC025_FILENAME, long LC025_LC027_ID) {
		this.LC025_ID = LC025_ID;
		this.LC025_LC003_ID = LC025_LC003_ID;
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
		this.LC025_FILENAME = LC025_FILENAME;
		this.LC025_LC027_ID = LC025_LC027_ID;
	}

	public Lc025ResponsesBean(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE,
			Date LC025_CREATION_DATE, long LC025_RSP_STATUS_ID, long LC025_RSP_PROC_STATE_ID, long LC025_DATA_TYPE,
			String LC025_ADDITIONAL_OTHER_INFO, String LC025_ADDITIONAL_CONTACT_INFO, String LC025_FILENAME,
			String LC025_FILEPATH, long LC025_LC027_ID, long LC025_ETSI_TYPE) {
		this.LC025_ID = LC025_ID;
		this.LC025_LC003_ID = LC025_LC003_ID;
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
		this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
		this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
		this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
		this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
		this.LC025_FILENAME = LC025_FILENAME;
		this.LC025_FILEPATH = LC025_FILEPATH;
		this.LC025_LC027_ID = LC025_LC027_ID;
		this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
	}

	public long getLC025_ID() {
		return LC025_ID;

	}

	public void setLC025_ID(long LC025_ID) {
		this.LC025_ID = LC025_ID;
	}

	public long getLC025_LC003_ID() {
		return LC025_LC003_ID;

	}

	public void setLC025_LC003_ID(long LC025_LC003_ID) {
		this.LC025_LC003_ID = LC025_LC003_ID;
	}

	public Timestamp getLC025_RECEPTION_DATE() {
		return LC025_RECEPTION_DATE;

	}

	public void setLC025_RECEPTION_DATE(Timestamp LC025_RECEPTION_DATE) {
		this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
	}

	public Date getLC025_CREATION_DATE() {
		return LC025_CREATION_DATE;

	}

	public void setLC025_CREATION_DATE(Date LC025_CREATION_DATE) {
		this.LC025_CREATION_DATE = LC025_CREATION_DATE;
	}

	public long getLC025_RSP_STATUS_ID() {
		return LC025_RSP_STATUS_ID;

	}

	public void setLC025_RSP_STATUS_ID(long LC025_RSP_STATUS_ID) {
		this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
	}

	public long getLC025_RSP_PROC_STATE_ID() {
		return LC025_RSP_PROC_STATE_ID;

	}

	public void setLC025_RSP_PROC_STATE_ID(long LC025_RSP_PROC_STATE_ID) {
		this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
	}

	public long getLC025_DATA_TYPE() {
		return LC025_DATA_TYPE;

	}

	public void setLC025_DATA_TYPE(long LC025_DATA_TYPE) {
		this.LC025_DATA_TYPE = LC025_DATA_TYPE;
	}

	public String getLC025_ADDITIONAL_OTHER_INFO() {
		return Utiles.esNulo(LC025_ADDITIONAL_OTHER_INFO);

	}

	public void setLC025_ADDITIONAL_OTHER_INFO(String LC025_ADDITIONAL_OTHER_INFO) {
		this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
	}

	public String getLC025_ADDITIONAL_CONTACT_INFO() {
		return Utiles.esNulo(LC025_ADDITIONAL_CONTACT_INFO);

	}

	public void setLC025_ADDITIONAL_CONTACT_INFO(String LC025_ADDITIONAL_CONTACT_INFO) {
		this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
	}

	public String getLC025_FILENAME() {
		return Utiles.esNulo(LC025_FILENAME);

	}

	public void setLC025_FILENAME(String LC025_FILENAME) {
		this.LC025_FILENAME = LC025_FILENAME;
	}

	public String getLC025_FILEPATH() {
		return Utiles.esNulo(LC025_FILEPATH);

	}

	public void setLC025_FILEPATH(String LC025_FILEPATH) {
		this.LC025_FILEPATH = LC025_FILEPATH;
	}

	public long getLC025_LC027_ID() {
		return LC025_LC027_ID;

	}

	public void setLC025_LC027_ID(long LC025_LC027_ID) {
		this.LC025_LC027_ID = LC025_LC027_ID;
	}

	public long getLC025_ETSI_TYPE() {
		return LC025_ETSI_TYPE;

	}

	public void setLC025_ETSI_TYPE(long LC025_ETSI_TYPE) {
		this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
	}

	public boolean compare(Lc025ResponsesBean Object) throws Exception {
		if (this.getLC025_ID() != Object.getLC025_ID()) {
			return false;
		}
		if (this.getLC025_LC003_ID() != Object.getLC025_LC003_ID()) {
			return false;
		}
		if (this.getLC025_RSP_STATUS_ID() != Object.getLC025_RSP_STATUS_ID()) {
			return false;
		}
		if (this.getLC025_RSP_PROC_STATE_ID() != Object.getLC025_RSP_PROC_STATE_ID()) {
			return false;
		}
		if (this.getLC025_DATA_TYPE() != Object.getLC025_DATA_TYPE()) {
			return false;
		}
		if (!this.getLC025_ADDITIONAL_OTHER_INFO().equals(Object.getLC025_ADDITIONAL_OTHER_INFO())) {
			return false;
		}
		if (!this.getLC025_ADDITIONAL_CONTACT_INFO().equals(Object.getLC025_ADDITIONAL_CONTACT_INFO())) {
			return false;
		}
		if (!this.getLC025_FILENAME().equals(Object.getLC025_FILENAME())) {
			return false;
		}
		if (!this.getLC025_FILEPATH().equals(Object.getLC025_FILEPATH())) {
			return false;
		}
		if (this.getLC025_LC027_ID() != Object.getLC025_LC027_ID()) {
			return false;
		}
		if (this.getLC025_ETSI_TYPE() != Object.getLC025_ETSI_TYPE()) {
			return false;
		}
		return true;
	}

}
