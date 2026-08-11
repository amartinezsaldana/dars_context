package signatures.trustedX;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.axis.encoding.Base64;
import org.apache.axis.message.MessageElement;
import org.apache.axis.message.PrefixedQName;
import org.apache.axis.message.SOAPHeaderElement;
import org.apache.axis.types.Language;
import org.apache.axis.types.URI;
import org.apache.axis.types.URI.MalformedURIException;
import org.apache.commons.io.FileUtils;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.InputDocuments;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignRequest;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignatureObject;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse;
import org.w3.www._2000._09.xmldsig.DigestMethodType;
import org.w3.www._2000._09.xmldsig.DigestValueType;

import utilities.Utiles;
import utils.Constants;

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

public class CadesSignature {
	
	/**
	 * Firma CAdES-T
	 */
	public SignResponse sign(byte[] fileToSign) throws Exception {
		try {
			SignRequest signRequest = new SignRequest();
			signRequest.setProfile(new URI(Constants.PROFILE_CADES_T_SIGN));
			signRequest.setRequestID(Utiles.readConfigWithException(Constants.TRUSTEDX_SIGN_REQUESTID));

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
			optionalInputs.setSignatureDigestAlgorithm(SignatureDigestAlgorithmType.id_sha512);

			InputDocuments inputDocuments = new InputDocuments();
			
			DocumentHash documentHash = new DocumentHash();
			
			DigestMethodType digestMethod = new DigestMethodType();
			digestMethod.setAlgorithm(new URI("urn:nist-gov:sha512"));
			
			//AUNQUE SE LLAME DOCUMENTHASH, NO SE ENVIA EL HASH, SI NO LOS BYTES DEL FICHERO A FIRMAR, SIN HASH NI BASE64
			DigestValueType digestValue = new DigestValueType(fileToSign);
			
			
			documentHash.setDigestMethod(digestMethod);
			documentHash.setDigestValue(digestValue);
			
			inputDocuments.setDocumentHash(documentHash);
			
			//Rellenamos el SignRequest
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

			SignResponse signResponse = dsBindingStub.sign(signRequest);

			return signResponse;
			
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {;
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (MalformedURIException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch(Throwable e ) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),new Exception(e.getMessage()));
			throw e;
		}
	}

	/**
	 * Cades T a Cades XL.
	 */
	public VerifyResponse update(byte[] digestValue, byte[] cadesTSignature) throws Exception {
		try {
			VerifyRequest verifyRequest = new VerifyRequest();
			OptionalInputs optionalInputs = new OptionalInputs();
			InputDocuments inputDocuments = new InputDocuments();
			SignatureObject signatureObject = new SignatureObject();
			
			//optionalInputs.setAddSignatureType(new AddSignatureType());
			//optionalInputs.setAddSignatureForm(new Object());
			//optionalInputs.setReturnSigningDocument(new VerifyResponse());
			optionalInputs.setReturnUpdatedSignature(new ReturnUpdatedSignature(new URI(Constants.RETURN_UPDATED_SIGNATURE_CADES_T_TO_XL)));
			
			//Documento Hash
			DocumentHash documentHash = new DocumentHash();
			//Digest Method
			DigestMethodType digestMethod = new DigestMethodType();
			digestMethod.setAlgorithm(new URI("urn:nist-gov:sha512"));
			documentHash.setDigestMethod(digestMethod);
	
			//Digest Value
			DigestValueType digestValueType = new DigestValueType(digestValue);
			documentHash.setDigestValue(digestValueType);
	
			inputDocuments.setDocumentHash(documentHash);
	
			Base64Signature base64Signature = new Base64Signature();
			base64Signature.setType(new URI("urn:etsi:ts:101733"));
			base64Signature.set_value(cadesTSignature);
			signatureObject.setBase64Signature(base64Signature);
			
			verifyRequest.setOptionalInputs(optionalInputs);
			verifyRequest.setInputDocuments(inputDocuments);
			verifyRequest.setSignatureObject(signatureObject);
			verifyRequest.setRequestID(Utiles.readConfigWithException(Constants.TRUSTEDX_UPDATE_REQUESTID));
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
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {;
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (MalformedURIException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} 
	}
	/**
	 * Verificacion de la firma CAdES-XL-Detached
	 */
	public VerifyResponse verify(byte[] digestValue, byte[] cadesTSignature) throws Exception{
		try {
			VerifyRequest verifyRequest = new VerifyRequest();
			OptionalInputs optionalInputs = new OptionalInputs();
			InputDocuments inputDocuments = new InputDocuments();
			SignatureObject signatureObject = new SignatureObject();
			optionalInputs.setAddAdditionalInfoValues(true);
			
			//Documento Hash
			DocumentHash documentHash = new DocumentHash();
			//Digest Method
			DigestMethodType digestMethod = new DigestMethodType();
			digestMethod.setAlgorithm(new URI("urn:nist-gov:sha512"));
			documentHash.setDigestMethod(digestMethod);
	
			//Digest Value
			DigestValueType digestValueType = new DigestValueType(digestValue);
			documentHash.setDigestValue(digestValueType);
	
			inputDocuments.setDocumentHash(documentHash);
			
			//SignatureObject.
			Base64Signature base64Signature = new Base64Signature();
			base64Signature.setType(new URI("urn:etsi:ts:101733"));
			base64Signature.set_value(cadesTSignature);
			signatureObject.setBase64Signature(base64Signature);
			
			verifyRequest.setProfile(new URI(Constants.PROFILE_CADES_XL_VERIFY));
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
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {;
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (MalformedURIException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (IOException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} 
	}
	/**
	 * Todos los ficheros de firma se depositarán en la ruta definida en la property outputPath.
	 * 
	 * @param fileName
	 * @param signedResponse
	 * @throws Exception
	 */
	public void sendSignedFile(File createdFile, String signedResponse,String signatureExtension) throws Exception {
		try {
			String outputPath = Utiles.readConfig("outputPath");
			Utiles.log.infoLog("Moviendo los ficheros " + createdFile.getName() + " al directorio: " + outputPath);
			//Creamos el directorio de salida si fuera necesario
			File outputPathFile = new File(outputPath);
			if(!outputPathFile.exists()) {
				outputPathFile.mkdirs();
			}
			
			//Guardamos el fichero de firma
			FileOutputStream fosSignature = new FileOutputStream(outputPath + createdFile.getName() + signatureExtension);
			fosSignature.write(Base64.decode(signedResponse));
			fosSignature.flush();
			fosSignature.close();
			
			Utiles.log.debugLog("Fichero de firma movido: " + createdFile.getName() + signatureExtension);
			
			//Movemos el fichero original del que hemos generado la firma
			FileUtils.moveFile(createdFile, new File(outputPath + createdFile.getName()));
			Utiles.log.debugLog("Fichero a firmar movido: " + createdFile.getName());
			createdFile.delete();

		} catch (IOException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (RdhiNoPropertyFoundException e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(CadesSignature.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignature : "+e.getMessage(),e);
			throw e;
		}
	}
}