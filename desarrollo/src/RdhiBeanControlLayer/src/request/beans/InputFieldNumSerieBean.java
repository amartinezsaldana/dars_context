package request.beans;

import java.io.Serializable;

public class InputFieldNumSerieBean implements Serializable{
	/**
	 * 
	 */
	private String deviceIdType;
	private String telephonyDeviceID;
	
	
	public InputFieldNumSerieBean() {
		super();
	}

	public InputFieldNumSerieBean(String deviceIdType, 
			String telephonyDeviceID) {
		super();
		this.deviceIdType=deviceIdType;
		this.telephonyDeviceID=telephonyDeviceID;
	}

	public String getDeviceIdType() {
		return deviceIdType;
	}

	public void setDeviceIdType(String deviceIdType) {
		this.deviceIdType = deviceIdType;
	}

	public String getTelephonyDeviceID() {
		return telephonyDeviceID;
	}

	public void setTelephonyDeviceID(String telephonyDeviceID) {
		this.telephonyDeviceID = telephonyDeviceID;
	}
}