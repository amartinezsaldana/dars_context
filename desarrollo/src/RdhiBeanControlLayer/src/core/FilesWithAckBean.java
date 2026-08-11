// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class FilesWithAckBean {

	private long FILENAME_ID;
	private String FILENAME;

	public FilesWithAckBean() {
	}

	public FilesWithAckBean(long FILENAME_ID, String FILENAME) {
		this.FILENAME_ID = FILENAME_ID;
		this.FILENAME = FILENAME;
	}

	public long getFILENAME_ID() {
		return FILENAME_ID;

	}

	public void setFILENAME_ID(long FILENAME_ID) {
		this.FILENAME_ID = FILENAME_ID;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);

	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public boolean compare(FilesWithAckBean Object) throws Exception {
		if (this.getFILENAME_ID() != Object.getFILENAME_ID()) {
			return false;
		}
		if (!this.getFILENAME().equals(Object.getFILENAME())) {
			return false;
		}
		return true;
	}

}
