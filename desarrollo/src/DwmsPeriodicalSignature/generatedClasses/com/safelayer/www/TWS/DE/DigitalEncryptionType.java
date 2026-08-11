/**
 * DigitalEncryptionType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DE;

public interface DigitalEncryptionType extends java.rmi.Remote {
    public com.safelayer.www.TWS.EncryptResponse encrypt(com.safelayer.www.TWS.EncryptRequest encryptRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DecryptResponse decrypt(com.safelayer.www.TWS.DecryptRequest decryptRequest) throws java.rmi.RemoteException;
}
