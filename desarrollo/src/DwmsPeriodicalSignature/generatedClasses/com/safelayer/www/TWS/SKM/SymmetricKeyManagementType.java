/**
 * SymmetricKeyManagementType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.SKM;

public interface SymmetricKeyManagementType extends java.rmi.Remote {
    public com.safelayer.www.TWS.SkmGenKeyResponseType genKey(com.safelayer.www.TWS.SkmGenKeyRequestType genKeyRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.SkmPutKeyResponseType putKey(com.safelayer.www.TWS.SkmPutKeyRequestType putKeyRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.SkmGetKeyResponseType getKey(com.safelayer.www.TWS.SkmGetKeyRequestType getKeyRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.SkmListKeysResponseType listKeys(com.safelayer.www.TWS.SkmListKeysRequestType listKeysRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.SkmDeleteKeysResponseType deleteKeys(com.safelayer.www.TWS.SkmDeleteKeysRequestType deleteKeysRequest) throws java.rmi.RemoteException;
}
