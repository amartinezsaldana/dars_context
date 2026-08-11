/**
 * TWSDE.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DE;

public interface TWSDE extends javax.xml.rpc.Service {
    public java.lang.String getDigitalEncryptionAddress();

    public com.safelayer.www.TWS.DE.DigitalEncryptionType getDigitalEncryption() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.DE.DigitalEncryptionType getDigitalEncryption(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
