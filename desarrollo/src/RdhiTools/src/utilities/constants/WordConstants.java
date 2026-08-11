package utilities.constants;

public class WordConstants {

	/*Lista de palabras reservadas para el dato aportado TELEFONO FIJO del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_1_RESERVED_WORDS = {"#DOC_INPUT_PHONE#"};
	
	/*Lista de palabras reservadas para el dato aportado TELEFONO MOVIL del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_2_RESERVED_WORDS = {"#DOC_INPUT_MVL#"};
	
	/*Lista de palabras reservadas para el dato aportado IMSI del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_3_RESERVED_WORDS = {"#DOC_INPUT_IMSI#"};

	/*Lista de palabras reservadas para el dato aportado IMEI del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_4_RESERVED_WORDS = {"#DOC_INPUT_IMEI#"};

	/*Lista de palabras reservadas para el dato aportado ICC del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_5_RESERVED_WORDS = {"#DOC_INPUT_ICC#"};

	/*Lista de palabras reservadas para el dato aportado DNI del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_6_RESERVED_WORDS = {"#DOC_INPUT_DNI#","#DOC_INPUT_DNI_TYPE#"};

	/*Lista de palabras reservadas para el dato aportado CIF del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_7_RESERVED_WORDS = {"#DOC_INPUT_CIF#","#DOC_INPUT_CIF_TYPE#"};

	/*Lista de palabras reservadas para el dato aportado PASAPORTE del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_8_RESERVED_WORDS = {"#DOC_INPUT_PASSPORT#","#DOC_INPUT_PASSPORT_TYPE#"};

	/*Lista de palabras reservadas para el dato aportado NIE del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_9_RESERVED_WORDS = {"#DOC_INPUT_NIE#","#DOC_INPUT_NIE_TYPE#"};

	/*Lista de palabras reservadas para el dato aportado NOMBRE del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_10_RESERVED_WORDS = {"#DOC_INPUT_SALUTATION#", "#DOC_INPUT_FIRSTNAME#", "#DOC_INPUT_MIDDLE_NAMES#","#DOC_INPUT_SURNAME_PREFIX#", 
		"#DOC_INPUT_SURNAME#","#DOC_INPUT_SURNAME_SUFIX#","#DOC_INPUT_SECOND_SURNAME_PREFIX#","#DOC_INPUT_SECOND_SURNAME#","#DOC_INPUT_SECOND_SURNAME_SUFFIX#" };

	/*Lista de palabras reservadas para el dato aportado DOMICILIO DE INSTALACIÓN del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_11_RESERVED_WORDS = {"#DOC_INPUT_STREET_NAME#","#DOC_INPUT_BUILDING_NUMBER#","#DOC_INPUT_BUILDING_NAME#","#DOC_INPUT_FLAT_NUMBER#",
		"#DOC_INPUT_TOWN_CODE#","#DOC_INPUT_PROVINCE_CODE#","#DOC_INPUT_POSTAL_CODE#","#DOC_INPUT_COUNTRY_CODE#","#DOC_INPUT_PO_BOX#"};

	/*Lista de palabras reservadas para el dato aportado SOPORTE CABINA del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_12_RESERVED_WORDS = {"#DOC_INPUT_CABINA#"};

	/*Lista de palabras reservadas para el dato aportado DOMICILIO DE FACTURACIÓN del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_13_RESERVED_WORDS = {"#DOC_INPUT_STREET_NAME#","#DOC_INPUT_BUILDING_NUMBER#","#DOC_INPUT_BUILDING_NAME#","#DOC_INPUT_FLAT_NUMBER#",
		"#DOC_INPUT_TOWN_CODE#","#DOC_INPUT_PROVINCE_CODE#","#DOC_INPUT_POSTAL_CODE#","#DOC_INPUT_COUNTRY_CODE#","#DOC_INPUT_PO_BOX#"};

	/*Lista de palabras reservadas para el dato aportado IDENTIFICADOR DE CELDA del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_14_RESERVED_WORDS = {"#DOC_INPUT_CELL#"};

	/*Lista de palabras reservadas para el dato aportado COORDENADAS del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_15_RESERVED_WORDS = {"#DOC_INPUT_LATITUDE#","#DOC_INPUT_LONGITUDE#","#DOC_INPUT_AZIMUTH#","#DOC_INPUT_MPADATUM#"};

	/*Lista de palabras reservadas para el dato aportado NÚMERO DE SERIE del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_16_RESERVED_WORDS = {"#DOC_INPUT_DEVICE_TYPE#","#DOC_INPUT_DEVICE_DATA#","#DOC_INPUT_SUBSCRIBER#","#DOC_INPUT_NATIONAL_DEVICE_DATA#"};

	/*Lista de palabras reservadas para el dato aportado IP del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_17_RESERVED_WORDS = {"#DOC_INPUT_IP#"};

	/*Lista de palabras reservadas para el dato aportado IP+PUERTO del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_18_RESERVED_WORDS = {"#DOC_INPUT_IP#","#DOC_INPUT_PORT#"};

	/*Lista de palabras reservadas para el dato aportado MAC del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_19_RESERVED_WORDS = {"#DOC_INPUT_MAC#"};

	/*Lista de palabras reservadas para el dato aportado EMAIL del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_20_RESERVED_WORDS = {"#DOC_INPUT_EMAIL#"};

	/*Lista de palabras reservadas para el dato aportado TARJETA DE CRÉDITO del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_21_RESERVED_WORDS = {"#DOC_INPUT_CREDITCARD#", "#DOC_INPUT_DATE#","#DOC_INPUT_AMOUNT#"};

	/*Lista de palabras reservadas para el dato aportado CUENTA BANCARIA del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_22_RESERVED_WORDS = {"#DOC_INPUT_BANKACCOUNT#", "#DOC_INPUT_DATE#","#DOC_INPUT_AMOUNT#"};

	/*Lista de palabras reservadas para el dato aportado NO ESTRUCTURADO del documento de pre-Altas*/
	public static final String[] INPUT_TYPE_99_RESERVED_WORDS = {"#DOC_INPUT_NOTXT#"};
	
	/***************************************************/
	public static final String[] DOC_DATE_LIST_GENERIC = {"#DOC_START_HOUR#","#DOC_START_DATE#","#DOC_END_HOUR#","#DOC_END_DATE#"};
	public static final String[] DOC_DATE_LIST_PAYMENT = {"#DOC_START_HOUR#","#DOC_START_DATE#","#DOC_INPUT_AMOUNT#"};
	
	/*CONSTANTE PARA EL TIPO DE DESCRIPCION 999 (caso especial de los no estructurados)*/
	public static final int ID_TEXT_ADDITIONAL_INFO = 999;
}
