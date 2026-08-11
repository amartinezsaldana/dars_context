package signatures;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.axis.message.MessageElement;
import org.apache.axis.message.PrefixedQName;
import org.apache.axis.message.SOAPHeaderElement;
import org.apache.axis.types.Language;
import org.apache.axis.types.URI;
import org.apache.axis.types.URI.MalformedURIException;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.InputDocuments;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignRequest;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignatureObject;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse;
import utilities.Utiles;
import utils.Constants;
import com.safelayer.www.TWS.KeyInfoType;
import com.safelayer.www.TWS.KeyUsageType;
import com.safelayer.www.TWS.SignatureDigestAlgorithmType;
import com.safelayer.www.TWS.SignatureFormType;
import com.safelayer.www.TWS.DSV_wsdl.DRBindingStub;
import com.safelayer.www.TWS.DSV_wsdl.DSVBindingStub;
import com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType;
import com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType;
import com.safelayer.www.TWS.DSV_wsdl.TWSDRLocator;
import com.safelayer.www.TWS.DSV_wsdl.TWSDSVLocator;
import com.safelayer.www.TWS.DS_wsdl.DSBindingStub;
import com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType;
import com.safelayer.www.TWS.DS_wsdl.TWSDSLocator;

import exceptions.RdhiNoPropertyFoundException;

public class XadesSignature implements Signature{

	/**
	 * Metodo para firmar XAdES-T
	 */
	@Override
	public Object sign(byte[] digestValue) throws Exception {
		SignRequest signRequest = new SignRequest();
		signRequest.setProfile(new URI(Constants.PROFILE_XADES_T_SIGN));
		signRequest.setRequestID(Utiles.readConfigWithException(Constants.TRUSTEDX_SIGN_XAdEST_REQUESTID));

		OptionalInputs optionalInputs = new OptionalInputs();
		optionalInputs.setLanguage(new Language(Utiles.readConfigWithException(Constants.TRUSTEDX_SIGN_LANGUAGE)));

		//Key selector.
		KeySelector keySelector = new KeySelector();
		com.safelayer.www.TWS.KeySelector keySelectorInside = new com.safelayer.www.TWS.KeySelector();
		keySelectorInside.setKeyUsage(KeyUsageType._nonRepudiation);
		keySelector.setKeySelector(keySelectorInside);
		optionalInputs.setKeySelector(keySelector);

		//Rellenamos el nodo OptionalInputs
		optionalInputs.setSignatureType(new URI("urn:etsi:ts:101733"));
		optionalInputs.setSignatureForm(SignatureFormType.value2);
		
		//Tipo de SHA, teniendo en cuenta el parametro de Configuration.properties
		if(Constants.SHA_512.equals(Utiles.readConfigWithException(Constants.SIGNATURE_DIGEST_ALGORITHM))){
			optionalInputs.setSignatureDigestAlgorithm(SignatureDigestAlgorithmType.id_sha512);
		}else if(Constants.SHA_256.equals(Utiles.readConfigWithException(Constants.SIGNATURE_DIGEST_ALGORITHM))) {
			optionalInputs.setSignatureDigestAlgorithm(SignatureDigestAlgorithmType.id_sha256);
		}
		optionalInputs.setReturnBase64XML(true);
		
		KeyInfoType keyInfoTypes = new KeyInfoType("X509Certificate");
		KeyInfoType[] keyInfoType = new KeyInfoType[] {keyInfoTypes};
		optionalInputs.setAddSignatureKeyInfo(keyInfoType);
		
		SignaturePlacement signaturePlacement = new SignaturePlacement();
		signaturePlacement.setXPathAfter("/*[local-name()=\"retainedDataMessage\" and namespace-uri()=\"http://uri.etsi.org/02657/v1.3.1#/RetainedData\"]/*[local-name()=\"retainedDataPayload\" and namespace-uri()=\"http://uri.etsi.org/02657/v1.3.1#/RetainedData\"]");
		optionalInputs.setSignaturePlacement(signaturePlacement);
		InputDocuments inputDocuments = new InputDocuments();
		Document document = new Document();
		document.setBase64XML(digestValue);
		//Evita que se anada el atributo Id al retainedDataMessage
		/*Si queremos hacer que el fichero firmado sea no valido, tendremos comentar la linea
		 * serRefURI, ya que en el xsd no se contempla dicho campo.
		 * Para más informacion ver la cadena de mails -> RE: Generación firma XAdES XL*/
		document.setRefURI("");
		//document.setRefURI("");
		inputDocuments.setDocument(document);
		signRequest.setOptionalInputs(optionalInputs);
		signRequest.setInputDocuments(inputDocuments);
		
		TWSDSLocator locatorDS = new TWSDSLocator();
		locatorDS.setDigitalSignatureEndpointAddress(Utiles.readConfigWithException(Constants.TRUSTEDX_URL));
		DigitalSignatureType dst = locatorDS.getDigitalSignature();
		DSBindingStub dsBindingStub = (DSBindingStub) dst;
		
		//Autenticacion
		SOAPHeaderElement wsseSecurityElement = new SOAPHeaderElement(new PrefixedQName(Constants.WSSE_URI,"Security","wsse"));
		wsseSecurityElement.setMustUnderstand(true);
		
		MessageElement userNameToken = new MessageElement(Constants.WSSE_URI,"UsernameToken");
		
		MessageElement userName = new MessageElement(Constants.WSSE_URI,"Username");
		userName.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
		
		MessageElement password = new MessageElement(Constants.WSSE_URI,"Password");
		password.addAttribute("", "Type", Constants.URI_PWD);
		password.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
		
		//Anadimos los elementos al UsernameToken y este al WSSE
		userNameToken.addChild(userName);
		userNameToken.addChild(password);
		wsseSecurityElement.addChild(userNameToken);
		dsBindingStub.setHeader(wsseSecurityElement);
		dsBindingStub.setPassword(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
		dsBindingStub.setUsername(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
		SignResponse verifyResponse = dsBindingStub.sign(signRequest);
		
		return verifyResponse;
	}

	/**
	 * Metodo para validar una firma XAdES-XL
	 */
	@Override
	public VerifyResponse verify(byte[] digestValue, byte[] xadesXLSignature)	throws Exception {
		try {
			VerifyRequest verifyRequest = new VerifyRequest();
			OptionalInputs optionalInputs = new OptionalInputs();
			InputDocuments inputDocuments = new InputDocuments();
			SignatureObject signatureObject = new SignatureObject();
			optionalInputs.setAddAdditionalInfoValues(true);
			optionalInputs.setAddSignatureForm(new Boolean(true));

			//Document
			Document document = new Document();
			document.setBase64XML(xadesXLSignature);
			inputDocuments.setDocument(document);
			
			verifyRequest.setProfile(new URI(Constants.PROFILE_XADES_XL_VERIFY));
			verifyRequest.setRequestID(Utiles.readConfigWithException(Constants.TRUSTEDX_VERIFY_REQUESTID));
			verifyRequest.setSignatureObject(signatureObject);
			verifyRequest.setInputDocuments(inputDocuments);
			verifyRequest.setOptionalInputs(optionalInputs);
			
			TWSDSVLocator locatorDR = new TWSDSVLocator();
			locatorDR.setSignatureVerifyEndpointAddress(Utiles.readConfigWithException(Constants.TRUSTEDX_URL));
			locatorDR.setSignatureVerifyWSDDServiceName("Verify");
			SignatureVerificationType dst = locatorDR.getSignatureVerify();
			DSVBindingStub dsvBindingStub = (DSVBindingStub) dst;
			
			//Autenticacion
			SOAPHeaderElement wsseSecurityElement = new SOAPHeaderElement(new PrefixedQName(Constants.WSSE_URI,"Security","wsse"));
			wsseSecurityElement.setMustUnderstand(true);
			
			MessageElement userNameToken = new MessageElement(Constants.WSSE_URI,"UsernameToken");
			
			MessageElement userName = new MessageElement(Constants.WSSE_URI,"Username");
			userName.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
			
			MessageElement password = new MessageElement(Constants.WSSE_URI,"Password");
			password.addAttribute("", "Type", Constants.URI_PWD);
			password.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
			
			//Anadimos los elementos al UsernameToken y este al WSSE
			userNameToken.addChild(userName);
			userNameToken.addChild(password);
			wsseSecurityElement.addChild(userNameToken);
			dsvBindingStub.setHeader(wsseSecurityElement);
			dsvBindingStub.setPassword(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
			dsvBindingStub.setUsername(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
			VerifyResponse verifyResponse = dsvBindingStub.verify(verifyRequest);
			return verifyResponse;
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {;
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (MalformedURIException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} 
	}

	/**
	 * Metodo para actualizar una firma XAdES-T a XL
	 */
	@Override
	public Object update(byte[] digestValue, byte[] XadesTSignature)
			throws Exception {
		try {
			VerifyRequest verifyRequest = new VerifyRequest();
			OptionalInputs optionalInputs = new OptionalInputs();
			InputDocuments inputDocuments = new InputDocuments();
			
			optionalInputs.setReturnUpdatedSignature(new ReturnUpdatedSignature(new URI(Constants.RETURN_UPDATED_SIGNATURE_CADES_T_TO_XL)));
			optionalInputs.setExcludeSigningDocument(true);
			optionalInputs.setReturnBase64XML(true);
			
			//Documento, es la respuesta que nos da el servicio de TrustedX, sin ser modificado.
			Document document = new Document();
			//Evita que se anada el atributo Id al retainedDataMessage
			document.setRefURI("");
			document.setBase64XML(XadesTSignature);
			inputDocuments.setDocument(document);
	
			verifyRequest.setOptionalInputs(optionalInputs);
			verifyRequest.setInputDocuments(inputDocuments);
			verifyRequest.setRequestID(Utiles.readConfigWithException(Constants.TRUSTEDX_SIGN_XADES_XL_REQUESTID));
			verifyRequest.setProfile(new URI(Constants.PROFILE_UPDATE_CADES_T_TO_XL));
			
			TWSDRLocator locatorDR = new TWSDRLocator();
			locatorDR.setSignatureUpdateEndpointAddress(Utiles.readConfigWithException(Constants.TRUSTEDX_URL));
			locatorDR.setSignatureUpdateWSDDServiceName("Update");
			SignatureUpdateType dst = locatorDR.getSignatureUpdate();
			DRBindingStub drBindingStub = (DRBindingStub) dst;
			
			//Autenticacion
			SOAPHeaderElement wsseSecurityElement = new SOAPHeaderElement(new PrefixedQName(Constants.WSSE_URI,"Security","wsse"));
			wsseSecurityElement.setMustUnderstand(true);
			
			MessageElement userNameToken = new MessageElement(Constants.WSSE_URI,"UsernameToken");
			
			MessageElement userName = new MessageElement(Constants.WSSE_URI,"Username");
			userName.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
			
			MessageElement password = new MessageElement(Constants.WSSE_URI,"Password");
			password.addAttribute("", "Type", Constants.URI_PWD);
			password.setObjectValue(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
			
			//Anadimos los elementos al UsernameToken y este al WSSE
			userNameToken.addChild(userName);
			userNameToken.addChild(password);
			wsseSecurityElement.addChild(userNameToken);
			drBindingStub.setHeader(wsseSecurityElement);
			drBindingStub.setPassword(Utiles.readConfigWithException(Constants.TRUSTEDX_PASSWORD));
			drBindingStub.setUsername(Utiles.readConfigWithException(Constants.TRUSTEDX_USERNAME));
			
			VerifyResponse verifyResponse = drBindingStub.update(verifyRequest);
			return verifyResponse;
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {;
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (MalformedURIException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(XadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase XadesSignature : "+e.getMessage(),e);
			throw e;
		} 
	}
}