// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc017InFieldCoordinatesBean {

	private long LC017_LC019_ID;
	private String LC017_LATITUDE;
	private String LC017_LONGITUDE;
	private String LC017_MAP_DATUM;
	private String LC017_AZIMUTH;

	public Lc017InFieldCoordinatesBean() {
	}

	public Lc017InFieldCoordinatesBean(long LC017_LC019_ID) {
		this.LC017_LC019_ID = LC017_LC019_ID;
	}

	public Lc017InFieldCoordinatesBean(long LC017_LC019_ID, String LC017_LATITUDE, String LC017_LONGITUDE,
			String LC017_MAP_DATUM, String LC017_AZIMUTH) {
		this.LC017_LC019_ID = LC017_LC019_ID;
		this.LC017_LATITUDE = LC017_LATITUDE;
		this.LC017_LONGITUDE = LC017_LONGITUDE;
		this.LC017_MAP_DATUM = LC017_MAP_DATUM;
		this.LC017_AZIMUTH = LC017_AZIMUTH;
	}

	public long getLC017_LC019_ID() {
		return LC017_LC019_ID;

	}

	public void setLC017_LC019_ID(long LC017_LC019_ID) {
		this.LC017_LC019_ID = LC017_LC019_ID;
	}

	public String getLC017_LATITUDE() {
		return Utiles.esNulo(LC017_LATITUDE);

	}

	public void setLC017_LATITUDE(String LC017_LATITUDE) {
		this.LC017_LATITUDE = LC017_LATITUDE;
	}

	public String getLC017_LONGITUDE() {
		return Utiles.esNulo(LC017_LONGITUDE);

	}

	public void setLC017_LONGITUDE(String LC017_LONGITUDE) {
		this.LC017_LONGITUDE = LC017_LONGITUDE;
	}

	public String getLC017_MAP_DATUM() {
		return Utiles.esNulo(LC017_MAP_DATUM);

	}

	public void setLC017_MAP_DATUM(String LC017_MAP_DATUM) {
		this.LC017_MAP_DATUM = LC017_MAP_DATUM;
	}

	public String getLC017_AZIMUTH() {
		return Utiles.esNulo(LC017_AZIMUTH);

	}

	public void setLC017_AZIMUTH(String LC017_AZIMUTH) {
		this.LC017_AZIMUTH = LC017_AZIMUTH;
	}

	public boolean compare(Lc017InFieldCoordinatesBean Object) throws Exception {
		if (this.getLC017_LC019_ID() != Object.getLC017_LC019_ID()) {
			return false;
		}
		if (!this.getLC017_LATITUDE().equals(Object.getLC017_LATITUDE())) {
			return false;
		}
		if (!this.getLC017_LONGITUDE().equals(Object.getLC017_LONGITUDE())) {
			return false;
		}
		if (!this.getLC017_MAP_DATUM().equals(Object.getLC017_MAP_DATUM())) {
			return false;
		}
		if (!this.getLC017_AZIMUTH().equals(Object.getLC017_AZIMUTH())) {
			return false;
		}
		return true;
	}

}
