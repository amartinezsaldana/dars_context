/**
 * TWSEP.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public interface TWSEP extends javax.xml.rpc.Service {
    public java.lang.String getEntityProfilerAddress();

    public com.safelayer.www.TWS.TwsEPType getEntityProfiler() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.TwsEPType getEntityProfiler(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
