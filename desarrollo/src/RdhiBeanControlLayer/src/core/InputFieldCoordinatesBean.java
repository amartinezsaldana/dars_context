// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldCoordinatesBean {

	private long INPUT_FIELD_COORD_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String LATITUDE;
	private String LONGITUDE;
	private String MAP_DATUM;
	private String AZIMUTH;

	public InputFieldCoordinatesBean() {
	}

	public InputFieldCoordinatesBean(long INPUT_FIELD_COORD_ID, long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldCoordinatesBean(long INPUT_FIELD_COORD_ID, long INPUT_FIELD_TYPE_ID, String LATITUDE,
			String LONGITUDE, String MAP_DATUM, String AZIMUTH) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.LATITUDE = LATITUDE;
		this.LONGITUDE = LONGITUDE;
		this.MAP_DATUM = MAP_DATUM;
		this.AZIMUTH = AZIMUTH;
	}

	public long getINPUT_FIELD_COORD_ID() {
		return INPUT_FIELD_COORD_ID;

	}

	public void setINPUT_FIELD_COORD_ID(long INPUT_FIELD_COORD_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getLATITUDE() {
		return Utiles.esNulo(LATITUDE);

	}

	public void setLATITUDE(String LATITUDE) {
		this.LATITUDE = LATITUDE;
	}

	public String getLONGITUDE() {
		return Utiles.esNulo(LONGITUDE);

	}

	public void setLONGITUDE(String LONGITUDE) {
		this.LONGITUDE = LONGITUDE;
	}

	public String getMAP_DATUM() {
		return Utiles.esNulo(MAP_DATUM);

	}

	public void setMAP_DATUM(String MAP_DATUM) {
		this.MAP_DATUM = MAP_DATUM;
	}

	public String getAZIMUTH() {
		return Utiles.esNulo(AZIMUTH);

	}

	public void setAZIMUTH(String AZIMUTH) {
		this.AZIMUTH = AZIMUTH;
	}

	public boolean compare(InputFieldCoordinatesBean Object) throws Exception {
		if (this.getINPUT_FIELD_COORD_ID() != Object.getINPUT_FIELD_COORD_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getLATITUDE().equals(Object.getLATITUDE())) {
			return false;
		}
		if (!this.getLONGITUDE().equals(Object.getLONGITUDE())) {
			return false;
		}
		if (!this.getMAP_DATUM().equals(Object.getMAP_DATUM())) {
			return false;
		}
		if (!this.getAZIMUTH().equals(Object.getAZIMUTH())) {
			return false;
		}
		return true;
	}

}
