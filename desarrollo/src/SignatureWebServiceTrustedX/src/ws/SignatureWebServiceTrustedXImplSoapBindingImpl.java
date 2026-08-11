/**
 * SignatureWebServiceTrustedXImplSoapBindingImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

import managers.CadesSignatureMgr;
import managers.XadesSignatureMgr;
import utilities.Utiles;
import utils.Constants;

public class SignatureWebServiceTrustedXImplSoapBindingImpl implements ws.SignatureImpl{
	/**
	 * Metodo invocado para validar ficheros con la plataforma de firma TrustedX
	 */
    public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
    	VerifyResponse verifyResponse = new VerifyResponse();
    	try {
	    	if(Constants.SIGNATURE_TRUSTED_X_XAdES_XL.equals(type)) {
	    		Utiles.log.infoLog("Procedemos a la validaciÛn de la firma XADES_XL");
	    		XadesSignatureMgr xadesSignatureMgr = new XadesSignatureMgr();
	    		String result = xadesSignatureMgr.verifyXadesXL(inputFile);
	    		//TODO Verificar con una XAdES-XL correcta que el resultado para una validaci√≥n correcta sea este.
	    		if(result.equals("oasis:names:tc:dss:1.0:resultmajor:Success - oasis:names:tc:dss:1.0:resultminor:ValidSignature_OnAllDocuments")){
	    			Utiles.log.infoLog("La firma se ha validado correctamente y el resultado es OK");
		    		verifyResponse.setResult(true);
	    		}else{
	    			Utiles.log.infoLog("Se ha producido un error al validar la firma: "+result);
	    		}
//	    	SI SE QUIERE VALIDAR UNA FIRMA CADES SERA NECESARIO MODIFICAR EL WSDL PARA PASARLE DOS ARGUMENTOS AL WS
//	    	1∫ LOS BYTES DEL FICHERO , 2∫ LOS BYTES DE LA FIRMA DEL FICHERO
//	    	}else if(Constants.SIGNATURE_TRUSTED_X_CAdES_XL.equals(type)) {
//	    		CadesSignatureMgr cadesSignatureMgr = new CadesSignatureMgr();
//	    		String result = cadesSignatureMgr.verify(inputFile, cadesTSignature);
//	    		//TODO Verificar con una XAdES-XL correcta que el resultado para una validaci√≥n correcta sea este.
//	    		if(result.equals("oasis:names:tc:dss:1.0:resultmajor:Success - oasis:names:tc:dss:1.0:resultminor:ValidSignature_OnAllDocuments")){
//		    		verifyResponse.setResult(true);
//	    		}
	    	}else {
	    		Utiles.log.infoLog("Firma no validada, tipo de firma no soportado: "+ type);
	    		verifyResponse.setErrorMessage(Constants.NOT_SUPPORTED_SIGNATURE_TYPE);
	    	}
	    	
    	}catch(Exception e) {
    		Utiles.logError.errorLog(SignatureWebServiceTrustedXImplSoapBindingImpl.class, e.getMessage(), e);
    		verifyResponse.setErrorMessage(e.getMessage());
    	}
        return verifyResponse;
    }
    /**
     * Metodo invocado para firmar ficheros con la plataforma de firma TrustedX
     */
    public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
    	SignatureResponse signatureResponse = new SignatureResponse();
    	try {
    		byte[] respuesta;
	    	if(Constants.SIGNATURE_TRUSTED_X_CAdES_T.equals(type)) {
	    		Utiles.log.infoLog("Procedemos a la firma de ficheros con CADES_T");
	    		CadesSignatureMgr cadesSignatureMgr = new CadesSignatureMgr();
	    		respuesta = cadesSignatureMgr.signCadesT(inputFile);
	    		signatureResponse.setBase64Signature(respuesta);
	    		signatureResponse.setResult(true);
	    	}else if(Constants.SIGNATURE_TRUSTED_X_CAdES_XL.equals(type)) {
	    		Utiles.log.infoLog("Procedemos a la firma de ficheros con CADES_XL");
	    		CadesSignatureMgr cadesSignatureMgr = new CadesSignatureMgr();
	    		respuesta = cadesSignatureMgr.signCadesXL(inputFile);
	    		signatureResponse.setBase64Signature(respuesta);
	    		signatureResponse.setResult(true);
	    	}else if(Constants.SIGNATURE_TRUSTED_X_XAdES_T.equals(type)) {
	    		Utiles.log.infoLog("Procedemos a la firma de ficheros con XADES_T");
	    		XadesSignatureMgr xadesSignatureMgr = new XadesSignatureMgr();
	    		respuesta = xadesSignatureMgr.signXadesT(inputFile);
	    		signatureResponse.setBase64Signature(respuesta);
	    		signatureResponse.setResult(true);
	    	}else if(Constants.SIGNATURE_TRUSTED_X_XAdES_XL.equals(type)) {
	    		Utiles.log.infoLog("Procedemos a la firma de ficheros con XADES_XL");
	    		XadesSignatureMgr xadesSignatureMgr = new XadesSignatureMgr();
	    		respuesta = xadesSignatureMgr.signXadesXL(inputFile);
	    		signatureResponse.setBase64Signature(respuesta);
	    		signatureResponse.setResult(true);
	    	}else {
	    		Utiles.log.infoLog("Firma no validada, tipo de firma no soportado: "+ type);
	    		//Si no se ha especificado un tipo de firma correcto fallara
	    		signatureResponse.setErrorMessage(Constants.NOT_SUPPORTED_SIGNATURE_TYPE);
	    	}
    	}catch(Exception e) {
    		Utiles.logError.errorLog(SignatureWebServiceTrustedXImplSoapBindingImpl.class, e.getMessage(), e);
    		signatureResponse.setErrorMessage(e.getMessage());
    	}
        return signatureResponse;
    }
}
