// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class ServicesBean {

	private long SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;

	public ServicesBean() {
	}

	public ServicesBean(long SERVICE_ID, String SERVICE_VALUE) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public ServicesBean(long SERVICE_ID, String SERVICE_VALUE, String SERVICE_SHOW, String SERVICE_DESC) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_VALUE() {
		return Utiles.esNulo(SERVICE_VALUE);

	}

	public void setSERVICE_VALUE(String SERVICE_VALUE) {
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public String getSERVICE_SHOW() {
		return Utiles.esNulo(SERVICE_SHOW);

	}

	public void setSERVICE_SHOW(String SERVICE_SHOW) {
		this.SERVICE_SHOW = SERVICE_SHOW;
	}

	public String getSERVICE_DESC() {
		return Utiles.esNulo(SERVICE_DESC);

	}

	public void setSERVICE_DESC(String SERVICE_DESC) {
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public boolean compare(ServicesBean Object) throws Exception {
		if (this.getSERVICE_ID() != Object.getSERVICE_ID()) {
			return false;
		}
		if (!this.getSERVICE_VALUE().equals(Object.getSERVICE_VALUE())) {
			return false;
		}
		if (!this.getSERVICE_SHOW().equals(Object.getSERVICE_SHOW())) {
			return false;
		}
		if (!this.getSERVICE_DESC().equals(Object.getSERVICE_DESC())) {
			return false;
		}
		return true;
	}

}
