/**
 * TWSDS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DS_wsdl;

public interface TWSDS extends javax.xml.rpc.Service {
    public java.lang.String getDigitalSignatureAddress();

    public com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType getDigitalSignature() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType getDigitalSignature(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
