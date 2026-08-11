/**
 * TWSDR.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DSV_wsdl;

public interface TWSDR extends javax.xml.rpc.Service {
    public java.lang.String getSignatureUpdateAddress();

    public com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType getSignatureUpdate() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType getSignatureUpdate(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
