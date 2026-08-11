// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc018InFieldNamesBean {

	private long LC019_LC003_ID;
	private String LC018_SALUTATION;
	private String LC018_FIRSTNAME;
	private String LC018_MIDDLE_NAMES;
	private String LC018_SURNAME;
	private String LC018_SURNAME_PREFIX;
	private String LC018_SURNAME_SUFIX;
	private String LC018_SECOND_SURNAME;
	private String LC018_SECOND_SURNAME_PREFIX;
	private String LC018_SECOND_SURNAME_SUFFIX;

	public Lc018InFieldNamesBean() {
	}

	public Lc018InFieldNamesBean(long LC019_LC003_ID, String LC018_FIRSTNAME, String LC018_SURNAME) {
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
		this.LC018_SURNAME = LC018_SURNAME;
	}

	public Lc018InFieldNamesBean(long LC019_LC003_ID, String LC018_SALUTATION, String LC018_FIRSTNAME,
			String LC018_MIDDLE_NAMES, String LC018_SURNAME, String LC018_SURNAME_PREFIX, String LC018_SURNAME_SUFIX,
			String LC018_SECOND_SURNAME, String LC018_SECOND_SURNAME_PREFIX, String LC018_SECOND_SURNAME_SUFFIX) {
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC018_SALUTATION = LC018_SALUTATION;
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
		this.LC018_MIDDLE_NAMES = LC018_MIDDLE_NAMES;
		this.LC018_SURNAME = LC018_SURNAME;
		this.LC018_SURNAME_PREFIX = LC018_SURNAME_PREFIX;
		this.LC018_SURNAME_SUFIX = LC018_SURNAME_SUFIX;
		this.LC018_SECOND_SURNAME = LC018_SECOND_SURNAME;
		this.LC018_SECOND_SURNAME_PREFIX = LC018_SECOND_SURNAME_PREFIX;
		this.LC018_SECOND_SURNAME_SUFFIX = LC018_SECOND_SURNAME_SUFFIX;
	}

	public long getLC019_LC003_ID() {
		return LC019_LC003_ID;

	}

	public void setLC019_LC003_ID(long LC019_LC003_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
	}

	public String getLC018_SALUTATION() {
		return Utiles.esNulo(LC018_SALUTATION);

	}

	public void setLC018_SALUTATION(String LC018_SALUTATION) {
		this.LC018_SALUTATION = LC018_SALUTATION;
	}

	public String getLC018_FIRSTNAME() {
		return Utiles.esNulo(LC018_FIRSTNAME);

	}

	public void setLC018_FIRSTNAME(String LC018_FIRSTNAME) {
		this.LC018_FIRSTNAME = LC018_FIRSTNAME;
	}

	public String getLC018_MIDDLE_NAMES() {
		return Utiles.esNulo(LC018_MIDDLE_NAMES);

	}

	public void setLC018_MIDDLE_NAMES(String LC018_MIDDLE_NAMES) {
		this.LC018_MIDDLE_NAMES = LC018_MIDDLE_NAMES;
	}

	public String getLC018_SURNAME() {
		return Utiles.esNulo(LC018_SURNAME);

	}

	public void setLC018_SURNAME(String LC018_SURNAME) {
		this.LC018_SURNAME = LC018_SURNAME;
	}

	public String getLC018_SURNAME_PREFIX() {
		return Utiles.esNulo(LC018_SURNAME_PREFIX);

	}

	public void setLC018_SURNAME_PREFIX(String LC018_SURNAME_PREFIX) {
		this.LC018_SURNAME_PREFIX = LC018_SURNAME_PREFIX;
	}

	public String getLC018_SURNAME_SUFIX() {
		return Utiles.esNulo(LC018_SURNAME_SUFIX);

	}

	public void setLC018_SURNAME_SUFIX(String LC018_SURNAME_SUFIX) {
		this.LC018_SURNAME_SUFIX = LC018_SURNAME_SUFIX;
	}

	public String getLC018_SECOND_SURNAME() {
		return Utiles.esNulo(LC018_SECOND_SURNAME);

	}

	public void setLC018_SECOND_SURNAME(String LC018_SECOND_SURNAME) {
		this.LC018_SECOND_SURNAME = LC018_SECOND_SURNAME;
	}

	public String getLC018_SECOND_SURNAME_PREFIX() {
		return Utiles.esNulo(LC018_SECOND_SURNAME_PREFIX);

	}

	public void setLC018_SECOND_SURNAME_PREFIX(String LC018_SECOND_SURNAME_PREFIX) {
		this.LC018_SECOND_SURNAME_PREFIX = LC018_SECOND_SURNAME_PREFIX;
	}

	public String getLC018_SECOND_SURNAME_SUFFIX() {
		return Utiles.esNulo(LC018_SECOND_SURNAME_SUFFIX);

	}

	public void setLC018_SECOND_SURNAME_SUFFIX(String LC018_SECOND_SURNAME_SUFFIX) {
		this.LC018_SECOND_SURNAME_SUFFIX = LC018_SECOND_SURNAME_SUFFIX;
	}

	public boolean compare(Lc018InFieldNamesBean Object) throws Exception {
		if (this.getLC019_LC003_ID() != Object.getLC019_LC003_ID()) {
			return false;
		}
		if (!this.getLC018_SALUTATION().equals(Object.getLC018_SALUTATION())) {
			return false;
		}
		if (!this.getLC018_FIRSTNAME().equals(Object.getLC018_FIRSTNAME())) {
			return false;
		}
		if (!this.getLC018_MIDDLE_NAMES().equals(Object.getLC018_MIDDLE_NAMES())) {
			return false;
		}
		if (!this.getLC018_SURNAME().equals(Object.getLC018_SURNAME())) {
			return false;
		}
		if (!this.getLC018_SURNAME_PREFIX().equals(Object.getLC018_SURNAME_PREFIX())) {
			return false;
		}
		if (!this.getLC018_SURNAME_SUFIX().equals(Object.getLC018_SURNAME_SUFIX())) {
			return false;
		}
		if (!this.getLC018_SECOND_SURNAME().equals(Object.getLC018_SECOND_SURNAME())) {
			return false;
		}
		if (!this.getLC018_SECOND_SURNAME_PREFIX().equals(Object.getLC018_SECOND_SURNAME_PREFIX())) {
			return false;
		}
		if (!this.getLC018_SECOND_SURNAME_SUFFIX().equals(Object.getLC018_SECOND_SURNAME_SUFFIX())) {
			return false;
		}
		return true;
	}

}
