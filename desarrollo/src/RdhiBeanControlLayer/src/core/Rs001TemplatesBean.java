// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Rs001TemplatesBean {

	private long RS001_ID;
	private long RS001_INFO_PATH_ID;
	private String RS001_FILE_NAME;
	private long RS001_RS002_ID;

	public Rs001TemplatesBean() {
	}

	public Rs001TemplatesBean(long RS001_ID, long RS001_RS002_ID) {
		this.RS001_ID = RS001_ID;
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public Rs001TemplatesBean(long RS001_ID, long RS001_INFO_PATH_ID, String RS001_FILE_NAME, long RS001_RS002_ID) {
		this.RS001_ID = RS001_ID;
		this.RS001_INFO_PATH_ID = RS001_INFO_PATH_ID;
		this.RS001_FILE_NAME = RS001_FILE_NAME;
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public long getRS001_ID() {
		return RS001_ID;

	}

	public void setRS001_ID(long RS001_ID) {
		this.RS001_ID = RS001_ID;
	}

	public long getRS001_INFO_PATH_ID() {
		return RS001_INFO_PATH_ID;

	}

	public void setRS001_INFO_PATH_ID(long RS001_INFO_PATH_ID) {
		this.RS001_INFO_PATH_ID = RS001_INFO_PATH_ID;
	}

	public String getRS001_FILE_NAME() {
		return Utiles.esNulo(RS001_FILE_NAME);

	}

	public void setRS001_FILE_NAME(String RS001_FILE_NAME) {
		this.RS001_FILE_NAME = RS001_FILE_NAME;
	}

	public long getRS001_RS002_ID() {
		return RS001_RS002_ID;

	}

	public void setRS001_RS002_ID(long RS001_RS002_ID) {
		this.RS001_RS002_ID = RS001_RS002_ID;
	}

	public boolean compare(Rs001TemplatesBean Object) throws Exception {
		if (this.getRS001_ID() != Object.getRS001_ID()) {
			return false;
		}
		if (this.getRS001_INFO_PATH_ID() != Object.getRS001_INFO_PATH_ID()) {
			return false;
		}
		if (!this.getRS001_FILE_NAME().equals(Object.getRS001_FILE_NAME())) {
			return false;
		}
		if (this.getRS001_RS002_ID() != Object.getRS001_RS002_ID()) {
			return false;
		}
		return true;
	}

}
