package utilities.constants;

public class XmlFileConstants {

	/* CONSTANTES PARA LOS PREFIJOS DE LOS NAMESPACES EN EL XML */
	public static final String RDHI_PREFFIX_NAMESPACE_ETSI = "etsi";
	public static final String RDHI_PREFFIX_NAMESPACE_DSIGNATURE = "ds";
	public static final String RDHI_PREFFIX_NAMESPACE_MAIN = "";
	public static final String RDHI_PREFFIX_NAMESPACE_XSD = "xsd";
	
	/* CONSTANTES PARA LAS URLS DE LOS NAMESPACES DEL XSD */
	public static final String RDHI_URL_NAMESPACE_ETSI = "http://uri.etsi.org/01903/v1.3.2#";
	public static final String RDHI_URL_NAMESPACE_DSIGNATURE = "http://www.w3.org/2000/09/xmldsig#";
	public static final String RDHI_URL_NAMESPACE_MAIN = "http://uri.etsi.org/02657/v1.3.1#/RetainedData";
	public static final String RDHI_URL_NAMESPACE_XSD = "http://www.w3.org/2001/XMLSchema" ;
	
	/* CONSTANTES PARA LOS SUFIJOS DE LOS NOMBRES DE LOS XMLS */
	public static final String RDHI_SUFFIX_REQUEST_MESSAGE_FILE = "_rqmsg.xml";
	public static final String RDHI_SUFFIX_CANCEL_MESSAGE_FILE = "_cclmsg.xml";
	public static final String RDHI_SUFFIX_GETSTATUS_MESSAGE_FILE = "_gstmsg.xml";
	public static final String RDHI_SUFFIX_REQUEST_ACKNOWLEDGEMENT_FILE = "_rqack.xml";
	public static final String RDHI_SUFFIX_RESPONSE_ACKNOWLEDGEMENT_FILE = "_rpack.xml";
	public static final String RDHI_SUFFIX_ERROR_MESSAGE_FILE = "_errmsg.xml";
	public static final String RDHI_SUFFIX_ERROR_MESSAGE_FILE_WITHOUT_EXTENSION = "errmsg";
	public static final String RDHI_SUFFIX_CANCEL_ACKNOWLEDGEMENT_FILE = "_cclack.xml";
	public static final String RDHI_SUFFIX_STATUS_MESSAGE_FILE = "_stsmsg.xml";
	public static final String RDHI_SUFFIX_RESPONSE_MESSAGE_FILE = "_rpmsg.xml";
	
	/*Longitud de el nombre de un fichero*/
	public static final int RDHI_RESPONSE_LENGTH = 50;
	public static final int RDHI_REQUEST_MESSAGE_LENGTH = 25;
}
