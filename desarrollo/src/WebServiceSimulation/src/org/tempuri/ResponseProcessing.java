/**
 * ResponseProcessing.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface ResponseProcessing extends java.rmi.Remote {
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader getDataHeader(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.PetitionBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName addFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName removeFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName existFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean existCatalogueId(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.CatalogueIdBean request) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response signedDoc(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusSignBean request) throws java.rmi.RemoteException;
}
