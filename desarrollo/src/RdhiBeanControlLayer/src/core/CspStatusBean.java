// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class CspStatusBean {

	private long CSP_STATUS_ID;
	private String CSP_STATUS_VALUE;
	private String CSP_STATUS_SHOW;
	private String CSP_STATUS_DESC;

	public CspStatusBean() {
	}

	public CspStatusBean(long CSP_STATUS_ID, String CSP_STATUS_VALUE, String CSP_STATUS_SHOW) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public CspStatusBean(long CSP_STATUS_ID, String CSP_STATUS_VALUE, String CSP_STATUS_SHOW, String CSP_STATUS_DESC) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public long getCSP_STATUS_ID() {
		return CSP_STATUS_ID;

	}

	public void setCSP_STATUS_ID(long CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_STATUS_VALUE() {
		return Utiles.esNulo(CSP_STATUS_VALUE);

	}

	public void setCSP_STATUS_VALUE(String CSP_STATUS_VALUE) {
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
	}

	public String getCSP_STATUS_SHOW() {
		return Utiles.esNulo(CSP_STATUS_SHOW);

	}

	public void setCSP_STATUS_SHOW(String CSP_STATUS_SHOW) {
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public String getCSP_STATUS_DESC() {
		return Utiles.esNulo(CSP_STATUS_DESC);

	}

	public void setCSP_STATUS_DESC(String CSP_STATUS_DESC) {
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public boolean compare(CspStatusBean Object) throws Exception {
		if (this.getCSP_STATUS_ID() != Object.getCSP_STATUS_ID()) {
			return false;
		}
		if (!this.getCSP_STATUS_VALUE().equals(Object.getCSP_STATUS_VALUE())) {
			return false;
		}
		if (!this.getCSP_STATUS_SHOW().equals(Object.getCSP_STATUS_SHOW())) {
			return false;
		}
		if (!this.getCSP_STATUS_DESC().equals(Object.getCSP_STATUS_DESC())) {
			return false;
		}
		return true;
	}

}
