/**
 * TwsEPType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public interface TwsEPType extends java.rmi.Remote {
    public com.safelayer.www.TWS.TwsEPReadRes read(com.safelayer.www.TWS.TwsEPReadArg readRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.TwsEPWriteRes insert(com.safelayer.www.TWS.TwsEPWriteArg insertRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.TwsEPWriteRes update(com.safelayer.www.TWS.TwsEPWriteArg updateRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.TwsEPDeleteRes delete(com.safelayer.www.TWS.TwsEPDeleteArg deleteRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.TwsEPSearchRes search(com.safelayer.www.TWS.TwsEPSearchArg searchRequest) throws java.rmi.RemoteException;
    public com.safelayer.www.TWS.TwsEPCountRes count(com.safelayer.www.TWS.TwsEPCountArg countRequest) throws java.rmi.RemoteException;
}
