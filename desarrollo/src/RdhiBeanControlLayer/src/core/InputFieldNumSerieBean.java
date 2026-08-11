// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class InputFieldNumSerieBean {

	private long INPUT_FIELD_NUM_SERIE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String DEVICE_ID_TYPE;
	private String TELEPHONY_DEVICE_ID;
	private String SUBSCRIBER_ID;
	private String NATIONAL_TELEPHONY_DEVICE;

	public InputFieldNumSerieBean() {
	}

	public InputFieldNumSerieBean(long INPUT_FIELD_NUM_SERIE_ID, long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldNumSerieBean(long INPUT_FIELD_NUM_SERIE_ID, long INPUT_FIELD_TYPE_ID, String DEVICE_ID_TYPE,
			String TELEPHONY_DEVICE_ID, String SUBSCRIBER_ID, String NATIONAL_TELEPHONY_DEVICE) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public long getINPUT_FIELD_NUM_SERIE_ID() {
		return INPUT_FIELD_NUM_SERIE_ID;

	}

	public void setINPUT_FIELD_NUM_SERIE_ID(long INPUT_FIELD_NUM_SERIE_ID) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDEVICE_ID_TYPE() {
		return Utiles.esNulo(DEVICE_ID_TYPE);

	}

	public void setDEVICE_ID_TYPE(String DEVICE_ID_TYPE) {
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
	}

	public String getTELEPHONY_DEVICE_ID() {
		return Utiles.esNulo(TELEPHONY_DEVICE_ID);

	}

	public void setTELEPHONY_DEVICE_ID(String TELEPHONY_DEVICE_ID) {
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
	}

	public String getSUBSCRIBER_ID() {
		return Utiles.esNulo(SUBSCRIBER_ID);

	}

	public void setSUBSCRIBER_ID(String SUBSCRIBER_ID) {
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
	}

	public String getNATIONAL_TELEPHONY_DEVICE() {
		return Utiles.esNulo(NATIONAL_TELEPHONY_DEVICE);

	}

	public void setNATIONAL_TELEPHONY_DEVICE(String NATIONAL_TELEPHONY_DEVICE) {
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public boolean compare(InputFieldNumSerieBean Object) throws Exception {
		if (this.getINPUT_FIELD_NUM_SERIE_ID() != Object.getINPUT_FIELD_NUM_SERIE_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getDEVICE_ID_TYPE().equals(Object.getDEVICE_ID_TYPE())) {
			return false;
		}
		if (!this.getTELEPHONY_DEVICE_ID().equals(Object.getTELEPHONY_DEVICE_ID())) {
			return false;
		}
		if (!this.getSUBSCRIBER_ID().equals(Object.getSUBSCRIBER_ID())) {
			return false;
		}
		if (!this.getNATIONAL_TELEPHONY_DEVICE().equals(Object.getNATIONAL_TELEPHONY_DEVICE())) {
			return false;
		}
		return true;
	}

}
