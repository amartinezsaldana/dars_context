/**
 * TWSDSV.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DSV_wsdl;

public interface TWSDSV extends javax.xml.rpc.Service {
    public java.lang.String getSignatureVerifyAddress();

    public com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType getSignatureVerify() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType getSignatureVerify(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
