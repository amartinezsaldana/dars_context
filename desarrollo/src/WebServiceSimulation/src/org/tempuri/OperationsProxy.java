package org.tempuri;

public class OperationsProxy implements org.tempuri.Operations {
  private String _endpoint = null;
  private org.tempuri.Operations operations = null;
  
  public OperationsProxy() {
    _initOperationsProxy();
  }
  
  public OperationsProxy(String endpoint) {
    _endpoint = endpoint;
    _initOperationsProxy();
  }
  
  private void _initOperationsProxy() {
    try {
      operations = (new org.tempuri.IsoldaWSLocator()).getBasicHttpBinding_Operations();
      if (operations != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)operations)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)operations)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (operations != null)
      ((javax.xml.rpc.Stub)operations)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.Operations getOperations() {
    if (operations == null)
      _initOperationsProxy();
    return operations;
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendRequestAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.sendRequestAck(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendCancelAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.sendCancelAck(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendResponse(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.sendResponse(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.sendErrorMsg(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendStatus(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseStatusBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.sendStatus(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response receptionErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException{
    if (operations == null)
      _initOperationsProxy();
    return operations.receptionErrorMsg(request);
  }
  
  
}