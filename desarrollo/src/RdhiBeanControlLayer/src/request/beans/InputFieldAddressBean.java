package request.beans;

import java.io.Serializable;
import java.util.Date;

public class InputFieldAddressBean implements Serializable{
	private String streetname;
	private String buildingNumber;
	private String flatNumber;
	private String buildingName;
	private String poBox; //Numero de apartado de correos
	private String postalCode;
	private String city;
	private String province;
	private String countryCode;
	
	public InputFieldAddressBean() {
		super();
	}

	public InputFieldAddressBean(String streetname, String buildingNumber,
			String flatNumber, String buildingName, String poBox,
			String postalCode, String city, String province,
			String countryCode, String startTime, String endTime,
			int duration, Date startDate, Date endDate) {
		super();
		this.streetname = streetname;
		this.buildingNumber = buildingNumber;
		this.flatNumber = flatNumber;
		this.buildingName = buildingName;
		this.poBox = poBox;
		this.postalCode = postalCode;
		this.city = city;
		this.province = province;
		this.countryCode = countryCode;
	}

	public String getStreetname() {
		return streetname;
	}

	public void setStreetname(String streetname) {
		this.streetname = streetname;
	}

	public String getBuildingNumber() {
		return buildingNumber;
	}

	public void setBuildingNumber(String buildingNumber) {
		this.buildingNumber = buildingNumber;
	}

	public String getFlatNumber() {
		return flatNumber;
	}

	public void setFlatNumber(String flatNumber) {
		this.flatNumber = flatNumber;
	}

	public String getBuildingName() {
		return buildingName;
	}

	public void setBuildingName(String buildingName) {
		this.buildingName = buildingName;
	}

	public String getPoBox() {
		return poBox;
	}

	public void setPoBox(String poBox) {
		this.poBox = poBox;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

}
