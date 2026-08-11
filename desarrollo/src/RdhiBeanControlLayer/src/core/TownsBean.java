// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class TownsBean {

	private long TOWN_ID;
	private String TOWN_NAME;
	private long HAS_COURT;
	private String TOWN_SHOW;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String TOWN_CODE_XML;

	public TownsBean() {
	}

	public TownsBean(long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW, String PROVINCE_CODE,
			String TOWN_CODE) {
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
	}

	public TownsBean(long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW, String PROVINCE_CODE,
			String TOWN_CODE, String TOWN_CODE_XML) {
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public long getTOWN_ID() {
		return TOWN_ID;

	}

	public void setTOWN_ID(long TOWN_ID) {
		this.TOWN_ID = TOWN_ID;
	}

	public String getTOWN_NAME() {
		return Utiles.esNulo(TOWN_NAME);

	}

	public void setTOWN_NAME(String TOWN_NAME) {
		this.TOWN_NAME = TOWN_NAME;
	}

	public long getHAS_COURT() {
		return HAS_COURT;

	}

	public void setHAS_COURT(long HAS_COURT) {
		this.HAS_COURT = HAS_COURT;
	}

	public String getTOWN_SHOW() {
		return Utiles.esNulo(TOWN_SHOW);

	}

	public void setTOWN_SHOW(String TOWN_SHOW) {
		this.TOWN_SHOW = TOWN_SHOW;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);

	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public String getTOWN_CODE() {
		return Utiles.esNulo(TOWN_CODE);

	}

	public void setTOWN_CODE(String TOWN_CODE) {
		this.TOWN_CODE = TOWN_CODE;
	}

	public String getTOWN_CODE_XML() {
		return Utiles.esNulo(TOWN_CODE_XML);

	}

	public void setTOWN_CODE_XML(String TOWN_CODE_XML) {
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public boolean compare(TownsBean Object) throws Exception {
		if (this.getTOWN_ID() != Object.getTOWN_ID()) {
			return false;
		}
		if (!this.getTOWN_NAME().equals(Object.getTOWN_NAME())) {
			return false;
		}
		if (this.getHAS_COURT() != Object.getHAS_COURT()) {
			return false;
		}
		if (!this.getTOWN_SHOW().equals(Object.getTOWN_SHOW())) {
			return false;
		}
		if (!this.getPROVINCE_CODE().equals(Object.getPROVINCE_CODE())) {
			return false;
		}
		if (!this.getTOWN_CODE().equals(Object.getTOWN_CODE())) {
			return false;
		}
		if (!this.getTOWN_CODE_XML().equals(Object.getTOWN_CODE_XML())) {
			return false;
		}
		return true;
	}

}
