/**
 * IsoldaWS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface IsoldaWS extends javax.xml.rpc.Service {
    public java.lang.String getBasicHttpBinding_ResponseProcessingAddress();

    public org.tempuri.ResponseProcessing getBasicHttpBinding_ResponseProcessing() throws javax.xml.rpc.ServiceException;

    public org.tempuri.ResponseProcessing getBasicHttpBinding_ResponseProcessing(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getBasicHttpBinding_OperationsAddress();

    public org.tempuri.Operations getBasicHttpBinding_Operations() throws javax.xml.rpc.ServiceException;

    public org.tempuri.Operations getBasicHttpBinding_Operations(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
