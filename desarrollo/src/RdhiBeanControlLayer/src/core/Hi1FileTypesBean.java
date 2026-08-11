// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1FileTypesBean {

	private long HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;

	public Hi1FileTypesBean() {
	}

	public Hi1FileTypesBean(long HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public Hi1FileTypesBean(long HI1_FILE_TYPE_ID, String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public long getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;

	}

	public void setHI1_FILE_TYPE_ID(long HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public String getHI1_FILE_TYPE_DESC() {
		return Utiles.esNulo(HI1_FILE_TYPE_DESC);

	}

	public void setHI1_FILE_TYPE_DESC(String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public boolean compare(Hi1FileTypesBean Object) throws Exception {
		if (this.getHI1_FILE_TYPE_ID() != Object.getHI1_FILE_TYPE_ID()) {
			return false;
		}
		if (!this.getHI1_FILE_TYPE_DESC().equals(Object.getHI1_FILE_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
