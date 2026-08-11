/**
 * Operations.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface Operations extends java.rmi.Remote {
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendRequestAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendCancelAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendResponse(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendStatus(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseStatusBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response receptionErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException;
}
