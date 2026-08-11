package utilities.constants;

public class InputFieldsConstants {

	/* CONSTANTES PARA LOS TIPOS DE INPUT_FIELD_BEAN */
	public static final int GENERIC_BEAN = 1;
	public static final int NAME_BEAN = 2;
	public static final int ADDRESS_BEAN = 3;
	public static final int COORDINATES_BEAN = 4;
	public static final int IP_PORT_BEAN = 5;
	public static final int SERIAL_NUMBER_BEAN = 6;
	public static final int AUTHENTICATION_BEAN = 7;
	public static final int PAYMENT_BEAN = 8;
	
	/* CONSTANTES PARA LOS TIPOS DE IP */
	public static final int RDHI_IPV4_TYPE = 0;
	public static final int RDHI_IPV6_TYPE = 1;
	public static final int RDHI_IP_TEXT_ADDR_TYPE = 2;
	
	/*CONSTANTES PARA LOS TIPOS DE IDENTIFICACION*/
	public static final String RDHI_TYPEID_DNI = "-DNI";
	public static final String RDHI_TYPEID_PASSPORT = "-PASAPORTE";
	public static final String RDHI_TYPEID_NIE = "-NIE";
	public static final String RDHI_TYPEID_CIF = "-CIF";
	
	/* CONSTANTES PARA LOS ALIAS DADOS A LOS INPUT FIELDS EN LA QUERY PARA EL GRID */
	public static final String RDHI_ALIAS_FIELD_GENERIC = "INPUT_FIELD_VALUE";
	public static final String RDHI_ALIAS_FIELD_ADDRESS = "IFADDR";
	public static final String RDHI_ALIAS_FIELD_COORDINATES = "IFCOORD";
	public static final String RDHI_ALIAS_FIELD_DEVICETYPE = "IFDT";
	public static final String RDHI_ALIAS_FIELD_IPV4 = "IFIP4";
	public static final String RDHI_ALIAS_FIELD_IPV6 = "IFIP6";
	public static final String RDHI_ALIAS_FIELD_IPTEXT = "IFIPTEXT";
	public static final String RDHI_ALIAS_FIELD_NAME = "IFNAME";
	public static final String RDHI_ALIAS_FIELD_AUTH = "IFAUTH";
    public static final String RDHI_ALIAS_FIELD_PAYMENTS = "IFPAYM";
    public static final String RHDI_ALIAS_FIELD_TELEPHONY = "IFPHONE";
    
	/* CONSTANTES PARA LOS TIPOS DE INPUT FIELDS */
    public static final int INPUT_FIELD_TYPE_TELEPHONY = 1;
    public static final int INPUT_FIELD_TYPE_MSISDN = 2;
    public static final int INPUT_FIELD_TYPE_DNI = 6;
    public static final int INPUT_FIELD_TYPE_CIF = 7;
    public static final int INPUT_FIELD_TYPE_PASSPORT = 8;
    public static final int INPUT_FIELD_TYPE_NIE = 9;
    public static final int INPUT_FIELD_TYPE_NAME = 10;
    public static final int INPUT_FIELD_TYPE_INST_ADDRESS = 11;    
    public static final int INPUT_FIELD_TYPE_FACT_ADDRESS = 13;
    public static final int INPUT_FIELD_TYPE_COORDINATES = 15;
    public static final int INPUT_FIELD_TYPE_SERIAL_NUMBER = 16;
    public static final int INPUT_FIELD_TYPE_IP_PORT = 18;
    public static final int INPUT_FIELD_TYPE_CREDIT_CARD = 21;
    public static final int INPUT_FIELD_TYPE_BANK_ACCOUNT = 22;
	
	/* CONSTANTES PARA LOS TIPOS DE DEVICE DEL InputFieldNumSerieBean*/
	public static final String RDHI_DEVICETYPE_UNKNOWN="unknown";
	public static final String RDHI_DEVICETYPE_IMEI="imei";
	public static final String RDHI_DEVICETYPE_MAC="macAddress";
	
	/* CONSTANTES PARA LOS TIPOS DE DEVICE QUE SE RECIBEN DE LA BBDD */
	public static final String RDHI_DEVICETYPE_RAW_MAC="MAC";
	public static final String RDHI_DEVICETYPE_RAW_IMEI="IMEI";
	public static final String RDHI_DEVICETYPE_RAW_UNKNOWN="Desconocido";
	
	/*CONSTANTES PARA LOS TIPOS DE COORDENADAS*/
	public static final String RDHI_MAP_DATUM_GLOBAL = "WGS84";
	public static final String RDHI_MAP_DATUM_SPAIN = "ETRS89";

}
