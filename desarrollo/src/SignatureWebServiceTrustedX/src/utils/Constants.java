package utils;

public class Constants {
	//FILEFORMATS
	public final static String XML_FORMAT = "xml";

	//SHA SIGNATURES
	public final static String SIGNATURE_DIGEST_ALGORITHM = "SignatureDigestAlgorithm";
	public final static String SHA_512 = "SHA-512";
	public final static String SHA_256 = "SHA-256";
	
	//TRUSTEDX RESPONSES
	public final static String CADES_T_RESULT_MAJOR = "oasis:names:tc:dss:1.0:resultmajor:Success"; 
	public final static String RESULT_MINOR = "oasis:names:tc:dss:1.0:resultminor:ValidSignature_OnAllDocuments";

	//TRUSTEDX PROPERTIES.
	public final static String TRUSTEDX_USERNAME = "trustedX_username";
	public final static String TRUSTEDX_PASSWORD = "trustedX_password";
	public final static String TRUSTEDX_URL = "trustedX_URL";
	public final static String TRUSTEDX_TIMEBETWEENSIGNANDUPDATE = "trustedX_timeBetweenSignAndUpdate";
	public final static String TRUSTEDX_FORMAT = "trustedX_format";
	public final static String TRUSTEDX_SIGN_LANGUAGE = "trustedX_sign_language";
	public final static String TRUSTEDX_SIGN_REQUESTID = "trustedX_sign_requestId";
	public final static String TRUSTEDX_SIGN_XAdEST_REQUESTID = "trustedX_sign_xadesT_requestId";
	public final static String TRUSTEDX_SIGN_XADES_XL_REQUESTID = "trustedX_sign_xadesXL_requestId";

	public final static String TRUSTEDX_UPDATE_REQUESTID = "trustedX_update_requestId";
	public final static String TRUSTEDX_VERIFY_REQUESTID = "trustedX_verify_requestId";
	
	//AUTENTICACION
	public final static String WSSE_URI = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd";
	public final static String URI_PWD = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText";
	
	public final static String PROFILE_CADES_T_SIGN = "urn:safelayer:tws:dss:1.0:profiles:cmspkcs7sig:1.0:sign";
	public final static String PROFILE_CADES_XL_VERIFY = "urn:safelayer:tws:dss:1.0:profiles:cmspkcs7sig:1.0:verify";
	public final static String PROFILE_XADES_XL_VERIFY = "urn:safelayer:tws:dss:1.0:profiles:xades:1.0:verify";
	public final static String PROFILE_UPDATE_CADES_T_TO_XL = "urn:safelayer:tws:dss:1.0:profiles:nonrep:1.0";
	public final static String PROFILE_XADES_T_SIGN = "urn:safelayer:tws:dss:1.0:profiles:xades:1.0:sign";
	public final static String RETURN_UPDATED_SIGNATURE_CADES_T_TO_XL = "urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:ES-XL";

	//TIPOS DE FIRMA
	public final static String SIGNATURE_TYPE = "signatureType";
	public final static String SIGNATURE_TRUSTED_X_CAdES_T = "CAdES-T";
	public final static String SIGNATURE_TRUSTED_X_CAdES_XL = "CAdES-XL";
	public final static String SIGNATURE_TRUSTED_X_XAdES_T = "XAdES-T";
	public final static String SIGNATURE_TRUSTED_X_XAdES_XL = "XAdES-XL";
	public static final String NOT_SUPPORTED_SIGNATURE_TYPE = "Tipo de firma no soportado";

	public final static String VALIDATION_TYPE = "validationType";
}