/**
 * SignatureWebServiceDarsImplSoapBindingImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

import signFormats.RdhiXAdESXLSignature;
import utilities.Utiles;
import exceptions.RdhiDigitalSignException;

public class SignatureWebServiceDarsImplSoapBindingImpl implements ws.SignatureWebServiceDarsImpl{
    public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
    	Utiles.log.infoLog("Validando de forma automática como válida la firma");
    	VerifyResponse verifyResponse = new VerifyResponse();
    	verifyResponse.setResult(true);
    	return verifyResponse;
    }

    public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
		SignatureResponse signatureResponse = new SignatureResponse();
    	try {
    		//Siempre se firmara una XAdES-BES
			RdhiXAdESXLSignature xadesXLsignature = new RdhiXAdESXLSignature();
		
			byte[] ficheroFirmado = xadesXLsignature.generateDigitalSignature(inputFile);
			signatureResponse.setBase64Signature(ficheroFirmado);
			signatureResponse.setResult(true);
		} catch (RdhiDigitalSignException e) {
			Utiles.logError.errorLog(SignatureWebServiceDarsImplSoapBindingImpl.class,"Error en la generación de la Firma Digital. "+e.getMessage(), e);
			//Lanzamos una DigitalSignException en vez de una ManagerException,
			//para saber que ha habido un error en la generación de la firma
			signatureResponse.setErrorMessage("Error en la generación de la Firma Digital. "+e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(SignatureWebServiceDarsImplSoapBindingImpl.class,"Error en la generación de la Firma Digital. "+e.getMessage(), e);
			//Lanzamos una DigitalSignException en vez de una ManagerException,
			//para saber que ha habido un error en la generación de la firma
			signatureResponse.setErrorMessage("Error en la generación de la Firma Digital. "+e.getMessage());
		}
    	finally {
			return signatureResponse;
		}
	}
}