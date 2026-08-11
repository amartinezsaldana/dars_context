/**
 * TWSDSC.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DSC;

public interface TWSDSC extends javax.xml.rpc.Service {
    public java.lang.String getDigitalSignatureCustodyAddress();

    public com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType getDigitalSignatureCustody() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType getDigitalSignatureCustody(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
