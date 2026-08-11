/**
 * DigitalSignatureCustodyType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DSC;

public interface DigitalSignatureCustodyType extends java.rmi.Remote {
    public com.safelayer.www.TWS.DscArchiveResponseType archive(com.safelayer.www.TWS.DscArchiveRequestType archiveRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DscUpdateResponseType update(com.safelayer.www.TWS.DscUpdateRequestType updateRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DscStatusResponseType status(com.safelayer.www.TWS.DscStatusRequestType statusRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DscVerifyResponseType verify(com.safelayer.www.TWS.DscVerifyRequestType verifyRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DscExportResponseType export(com.safelayer.www.TWS.DscExportRequestType exportRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.DscDeleteResponseType delete(com.safelayer.www.TWS.DscDeleteRequestType deleteRequest) throws java.rmi.RemoteException;
}
