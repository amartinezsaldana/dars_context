package utilities.constants;

public class RegExpConstants {

	/* CONSTANTES PARA LAS EXPRESIONES REGULARES */
	public static final String RDHI_REGEX_GENERALIZEDTIME = "\\d{4}(0[1-9]|1[012])(0[1-9]|[12][0-9]|3[01])([01][0-9]|2[0-3])([0-5][0-9])([0-5][0-9])(.[0-9][0-9]*)?(Z|[\\+|\\-][0-9]{4})";
	public static final String RDHI_REGEX_CATALOGUE_REQUEST_ID = "^([1-9][a-zA-Z][0-9]{2})$";
	public static final String RDHI_REGEX_TELEPHONE = "^[0-9]{5,15}$";
	public static final String RDHI_REGEX_MSISDN = "^\\+?[0-9]{5,15}$";
	public static final String RDHI_REGEX_IMSI = "^[0-9]{14,20}$";
	public static final String RDHI_REGEX_IMEI = "^[0-9]{14,20}$";
	public static final String RDHI_REGEX_ICC = "^[0-9]{15,19}$";
	public static final String RDHI_REGEX_DNI = "^[0-9]{8}[\u00F1\u00D1a-zA-Z]$";
	public static final String RDHI_REGEX_CIF = "^([ABCDEFGHJKLMN\u00D1PQRSUVWabcdefghjklmn\u00F1pqrsuvw])(\\d{7})([0-9A-Ja-j])$";
	public static final String RDHI_REGEX_PASSPORT = "^[\u00F1\u00D10-9a-zA-Z]{9}$";
	public static final String RDHI_REGEX_NIE = "^[xyzXYZ][0-9]{7}[\u00F1\u00D1a-zA-Z]$";
	public static final String RDHI_REGEX_CABIN_SUPPORT = "^[0-9a-zA-Z]{19}$";
	public static final String RDHI_REGEX_CELL_ID = "^([0-9]|[;]){5,20}$";
	public static final String RDHI_REGEX_IPv4 = "^(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])$";
	public static final String RDHI_REGEX_IPv6 = "^([0-9A-Fa-f]{4}:){7}[0-9A-Fa-f]{4}$";
	public static final String RDHI_REGEX_IP_TEXT_ADDR = "^[\\W\\w\\d]{7,45}$";
	public static final String RDHI_REGEX_MAC = "^([0-9a-fA-F]{2}[:|-]){5}([0-9a-fA-F]{2})$";
	public static final String RDHI_REGEX_POSTAL_CODE = "^[0-9a-zA-Z]{3,8}$";
	public static final String RDHI_REGEX_COUNTRY_CODE = "^[a-zA-Z]{2}$";
	public static final String RDHI_REGEX_BANK_CARD = "^[0-9]{13,19}$";
	public static final String RDHI_REGEX_CCC = "^[0-9]{20}([0-9])*$";
	public static final String RDHI_REGEX_EMAIL = "[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)+[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?";
	public static final String RDHI_REGEX_IS_NUMBER="^[0-9]+";

}
