package managers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.concurrent.TimeUnit;

import org.apache.axis.message.MessageElement;
import org.apache.axis.message.PrefixedQName;
import org.apache.axis.message.SOAPHeaderElement;
import org.apache.axis.types.URI;
import org.apache.axis.types.URI.MalformedURIException;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.InputDocuments;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignatureObject;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest;
import org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse;
import org.w3.www._2000._09.xmldsig.DigestMethodType;
import org.w3.www._2000._09.xmldsig.DigestValueType;

import com.safelayer.www.TWS.DSV_wsdl.DSVBindingStub;
import com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType;
import com.safelayer.www.TWS.DSV_wsdl.TWSDSVLocator;

import exceptions.RdhiNoPropertyFoundException;

import signatures.CadesSignature;
import utilities.Utiles;
import utils.Constants;
import utils.Utils;

public class CadesSignatureMgr {
	private String readableHash;
	
	public byte[] signCadesT(byte[] createdFile) throws Exception {
		try {
	        //El Hash debe ser legible para que nos sirva, del mismo modo que se hace en SoapUI.
			readableHash = Utils.getReadableHash(createdFile, Constants.SHA_512);
	        Utiles.log.debugLog("Hash: " + readableHash);
	        
			Utiles.log.debugLog("Comienza el firmado de CAdES-T");
			CadesSignature cadesSignature = new CadesSignature();
			SignResponse signResponse = cadesSignature.sign(readableHash.getBytes());

			Utiles.log.infoLog("Firma CAdES-T terminada con resultado: " + signResponse.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(signResponse.getResult().getResultMajor().getPath())){
				Exception e = new Exception("El proceso de firmado de CAdES-T ha fallado para el fichero de entrada");
				throw e;
			}
			
			return signResponse.getSignatureObject().getBase64Signature().get_value();
		}catch(Exception e) {
			Utiles.logError.errorLog(CadesSignatureMgr.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignatureMgr : "+e.getMessage(),e);
			throw e;
		}
	}
	public byte[] signCadesXL(byte[] createdFile) throws Exception {
		try {
			//Firma CADES-T
			Utiles.log.debugLog("Obteniendo tiempo inicial");
			long startTime = System.currentTimeMillis();
			
			byte[] byteSignCadesT = signCadesT(createdFile);
			
			//Dormirmos el hilo dos segundos como nos aconsejaron entre la creacion de la firma y su actualizacion.
			Utiles.log.debugLog("Tiempo de espera entre el firmado y la actualizacion: "+ Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE));
			TimeUnit.SECONDS.sleep(Integer.parseInt(Utiles.readConfigWithException(Constants.TRUSTEDX_TIMEBETWEENSIGNANDUPDATE)));
			
			//Actualizamos CAdES-T a XL
			Utiles.log.debugLog("Comienza la actualizacion de CAdES-T a XL");
			CadesSignature cadesSignature = new CadesSignature();
			VerifyResponse cadesXL = cadesSignature.update(readableHash.getBytes(),byteSignCadesT);
			Utiles.log.infoLog("Update de firma terminada con resultado: " + cadesXL.getResult().getResultMajor());
			
			if(!Constants.CADES_T_RESULT_MAJOR.equals(cadesXL.getResult().getResultMajor().getPath()) || !Constants.RESULT_MINOR.equals(cadesXL.getResult().getResultMinor().getPath())){
				Exception e = new Exception("El proceso de actualizacion de CAdES-T a XL ha fallado para el fichero de entrada");
				throw e;
			}
			long endTime = System.currentTimeMillis();
			Utiles.log.debugLog("Tiempo de firmado y Actualización a CAdES-XL: " + (endTime - startTime)+ " milisegundos");
			
			return cadesXL.getOptionalOutputs().getUpdatedSignature().getSignatureObject().getBase64Signature().get_value();
		} catch (Exception e) {
			Utiles.logError.errorLog(CadesSignatureMgr.class,"Excepcion "+e.getClass().getName()+" en clase CadesSignatureMgr : "+e.getMessage(),e);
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
}