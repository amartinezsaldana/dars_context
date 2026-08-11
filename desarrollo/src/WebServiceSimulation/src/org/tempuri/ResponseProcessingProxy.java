package org.tempuri;

public class ResponseProcessingProxy implements org.tempuri.ResponseProcessing {
  private String _endpoint = null;
  private org.tempuri.ResponseProcessing responseProcessing = null;
  
  public ResponseProcessingProxy() {
    _initResponseProcessingProxy();
  }
  
  public ResponseProcessingProxy(String endpoint) {
    _endpoint = endpoint;
    _initResponseProcessingProxy();
  }
  
  private void _initResponseProcessingProxy() {
    try {
      responseProcessing = (new org.tempuri.IsoldaWSLocator()).getBasicHttpBinding_ResponseProcessing();
      if (responseProcessing != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)responseProcessing)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)responseProcessing)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (responseProcessing != null)
      ((javax.xml.rpc.Stub)responseProcessing)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.ResponseProcessing getResponseProcessing() {
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing;
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader getDataHeader(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.PetitionBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.getDataHeader(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName addFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.addFileName(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName removeFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.removeFileName(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName existFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.existFileName(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean existCatalogueId(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.CatalogueIdBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.existCatalogueId(request);
  }
  
  public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response signedDoc(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusSignBean request) throws java.rmi.RemoteException{
    if (responseProcessing == null)
      _initResponseProcessingProxy();
    return responseProcessing.signedDoc(request);
  }
  
  
}