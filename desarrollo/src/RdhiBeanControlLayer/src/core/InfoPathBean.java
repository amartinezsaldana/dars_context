// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InfoPathBean {

	private long INFO_PATH_ID;
	private long INFO_FTP_ID;
	private String PATH_STRING;
	private long PATH_TYPE_ID;

	public InfoPathBean() {
	}

	public InfoPathBean(long INFO_PATH_ID, long PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public InfoPathBean(long INFO_PATH_ID, long INFO_FTP_ID, String PATH_STRING, long PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.PATH_STRING = PATH_STRING;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public long getINFO_PATH_ID() {
		return INFO_PATH_ID;

	}

	public void setINFO_PATH_ID(long INFO_PATH_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
	}

	public long getINFO_FTP_ID() {
		return INFO_FTP_ID;

	}

	public void setINFO_FTP_ID(long INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getPATH_STRING() {
		return Utiles.esNulo(PATH_STRING);

	}

	public void setPATH_STRING(String PATH_STRING) {
		this.PATH_STRING = PATH_STRING;
	}

	public long getPATH_TYPE_ID() {
		return PATH_TYPE_ID;

	}

	public void setPATH_TYPE_ID(long PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public boolean compare(InfoPathBean Object) throws Exception {
		if (this.getINFO_PATH_ID() != Object.getINFO_PATH_ID()) {
			return false;
		}
		if (this.getINFO_FTP_ID() != Object.getINFO_FTP_ID()) {
			return false;
		}
		if (!this.getPATH_STRING().equals(Object.getPATH_STRING())) {
			return false;
		}
		if (this.getPATH_TYPE_ID() != Object.getPATH_TYPE_ID()) {
			return false;
		}
		return true;
	}

}
