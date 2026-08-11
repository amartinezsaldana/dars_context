// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Pa003ExcelStateBean {

	private long PA003_ID;
	private String PA003_NAME;
	private String PA003_SHOW_NAME;

	public Pa003ExcelStateBean() {
	}

	public Pa003ExcelStateBean(long PA003_ID) {
		this.PA003_ID = PA003_ID;
	}

	public Pa003ExcelStateBean(long PA003_ID, String PA003_NAME, String PA003_SHOW_NAME) {
		this.PA003_ID = PA003_ID;
		this.PA003_NAME = PA003_NAME;
		this.PA003_SHOW_NAME = PA003_SHOW_NAME;
	}

	public long getPA003_ID() {
		return PA003_ID;

	}

	public void setPA003_ID(long PA003_ID) {
		this.PA003_ID = PA003_ID;
	}

	public String getPA003_NAME() {
		return Utiles.esNulo(PA003_NAME);

	}

	public void setPA003_NAME(String PA003_NAME) {
		this.PA003_NAME = PA003_NAME;
	}

	public String getPA003_SHOW_NAME() {
		return Utiles.esNulo(PA003_SHOW_NAME);

	}

	public void setPA003_SHOW_NAME(String PA003_SHOW_NAME) {
		this.PA003_SHOW_NAME = PA003_SHOW_NAME;
	}

	public boolean compare(Pa003ExcelStateBean Object) throws Exception {
		if (this.getPA003_ID() != Object.getPA003_ID()) {
			return false;
		}
		if (!this.getPA003_NAME().equals(Object.getPA003_NAME())) {
			return false;
		}
		if (!this.getPA003_SHOW_NAME().equals(Object.getPA003_SHOW_NAME())) {
			return false;
		}
		return true;
	}

}
