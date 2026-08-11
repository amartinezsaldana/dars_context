package request.beans;

import java.io.Serializable;

public class InputFieldCoordinatesBean implements Serializable{

	private String longitude;
	private String latitude;
	private String azimuth;
	private String mapDatum;
	
	public InputFieldCoordinatesBean() {
		super();
	}

	public InputFieldCoordinatesBean(String longitude, String latitude , String mapDatum, String azimuth) {
		super();
		this.longitude = longitude;
		this.latitude  = latitude;
		this.azimuth = azimuth;
		this.mapDatum = mapDatum;
	}
	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	
	public String getAzimuth() {
		return azimuth;
	}

	public void setAzimuth(String azimuth) {
		this.azimuth = azimuth;
	}

	public String getMapDatum() {
		return mapDatum;
	}

	public void setMapDatum(String mapDatum) {
		this.mapDatum = mapDatum;
	}
}
