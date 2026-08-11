// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PathTypesBean {

	private long PATH_TYPE_ID;
	private String DESCRIPTION;

	public PathTypesBean() {
	}

	public PathTypesBean(long PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public PathTypesBean(long PATH_TYPE_ID, String DESCRIPTION) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public long getPATH_TYPE_ID() {
		return PATH_TYPE_ID;

	}

	public void setPATH_TYPE_ID(long PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);

	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public boolean compare(PathTypesBean Object) throws Exception {
		if (this.getPATH_TYPE_ID() != Object.getPATH_TYPE_ID()) {
			return false;
		}
		if (!this.getDESCRIPTION().equals(Object.getDESCRIPTION())) {
			return false;
		}
		return true;
	}

}
