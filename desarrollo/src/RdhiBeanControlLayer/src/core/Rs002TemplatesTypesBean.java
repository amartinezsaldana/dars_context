// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Rs002TemplatesTypesBean {

	private long RS002_ID;
	private String RS002_NAME;
	private String RS002_SHOW_NAME;

	public Rs002TemplatesTypesBean() {
	}

	public Rs002TemplatesTypesBean(long RS002_ID) {
		this.RS002_ID = RS002_ID;
	}

	public Rs002TemplatesTypesBean(long RS002_ID, String RS002_NAME, String RS002_SHOW_NAME) {
		this.RS002_ID = RS002_ID;
		this.RS002_NAME = RS002_NAME;
		this.RS002_SHOW_NAME = RS002_SHOW_NAME;
	}

	public long getRS002_ID() {
		return RS002_ID;

	}

	public void setRS002_ID(long RS002_ID) {
		this.RS002_ID = RS002_ID;
	}

	public String getRS002_NAME() {
		return Utiles.esNulo(RS002_NAME);

	}

	public void setRS002_NAME(String RS002_NAME) {
		this.RS002_NAME = RS002_NAME;
	}

	public String getRS002_SHOW_NAME() {
		return Utiles.esNulo(RS002_SHOW_NAME);

	}

	public void setRS002_SHOW_NAME(String RS002_SHOW_NAME) {
		this.RS002_SHOW_NAME = RS002_SHOW_NAME;
	}

	public boolean compare(Rs002TemplatesTypesBean Object) throws Exception {
		if (this.getRS002_ID() != Object.getRS002_ID()) {
			return false;
		}
		if (!this.getRS002_NAME().equals(Object.getRS002_NAME())) {
			return false;
		}
		if (!this.getRS002_SHOW_NAME().equals(Object.getRS002_SHOW_NAME())) {
			return false;
		}
		return true;
	}

}
