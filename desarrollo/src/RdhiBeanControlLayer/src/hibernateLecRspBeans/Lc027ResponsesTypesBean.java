// Generated 29-may-2019 9:01:35 by Hibernate Tools 3.5.0.Final
package hibernateLecRspBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc027ResponsesTypesBean {

	private long LC027_ID;
	private String LC027_DESC;
	private long LC027_MODULE_ID;
	private String LC027_SUFFIX_EXTENSION;

	public Lc027ResponsesTypesBean() {
	}

	public Lc027ResponsesTypesBean(long LC027_ID) {
		this.LC027_ID = LC027_ID;
	}

	public Lc027ResponsesTypesBean(long LC027_ID, String LC027_DESC, long LC027_MODULE_ID,
			String LC027_SUFFIX_EXTENSION) {
		this.LC027_ID = LC027_ID;
		this.LC027_DESC = LC027_DESC;
		this.LC027_MODULE_ID = LC027_MODULE_ID;
		this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
	}

	public long getLC027_ID() {
		return LC027_ID;

	}

	public void setLC027_ID(long LC027_ID) {
		this.LC027_ID = LC027_ID;
	}

	public String getLC027_DESC() {
		return Utiles.esNulo(LC027_DESC);

	}

	public void setLC027_DESC(String LC027_DESC) {
		this.LC027_DESC = LC027_DESC;
	}

	public long getLC027_MODULE_ID() {
		return LC027_MODULE_ID;

	}

	public void setLC027_MODULE_ID(long LC027_MODULE_ID) {
		this.LC027_MODULE_ID = LC027_MODULE_ID;
	}

	public String getLC027_SUFFIX_EXTENSION() {
		return Utiles.esNulo(LC027_SUFFIX_EXTENSION);

	}

	public void setLC027_SUFFIX_EXTENSION(String LC027_SUFFIX_EXTENSION) {
		this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
	}

	public boolean compare(Lc027ResponsesTypesBean Object) throws Exception {
		if (this.getLC027_ID() != Object.getLC027_ID()) {
			return false;
		}
		if (!this.getLC027_DESC().equals(Object.getLC027_DESC())) {
			return false;
		}
		if (this.getLC027_MODULE_ID() != Object.getLC027_MODULE_ID()) {
			return false;
		}
		if (!this.getLC027_SUFFIX_EXTENSION().equals(Object.getLC027_SUFFIX_EXTENSION())) {
			return false;
		}
		return true;
	}

}
