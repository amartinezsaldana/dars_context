// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateLecBeans.custom;

import utilities.Utiles;

public class CustomLecServicesBean {

	private int SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;

	public CustomLecServicesBean() {
	}
	
	public CustomLecServicesBean( int SERVICE_ID, String SERVICE_VALUE,
			String SERVICE_SHOW, String SERVICE_DESC) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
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
	
	public String getServicesByCsp() {
		return SERVICE_DESC;
	}
}
