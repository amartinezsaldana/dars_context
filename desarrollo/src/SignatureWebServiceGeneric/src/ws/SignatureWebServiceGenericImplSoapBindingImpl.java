/**
 * SignatureWebServiceGenericImplSoapBindingImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

public class SignatureWebServiceGenericImplSoapBindingImpl implements ws.SignatureWebServiceGenericImpl{
    public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
    	VerifyResponse verifyResponse = new VerifyResponse();
    	verifyResponse.setResult(true);
        return verifyResponse;
    }

    public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException {
    	SignatureResponse signatureResponse = new SignatureResponse();
    	signatureResponse.setResult(true);
        return signatureResponse;
    }

}
