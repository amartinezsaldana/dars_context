/**
 * SignatureWebServiceGenericImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

public interface SignatureWebServiceGenericImpl extends java.rmi.Remote {
    public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException;
    public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException;
}
