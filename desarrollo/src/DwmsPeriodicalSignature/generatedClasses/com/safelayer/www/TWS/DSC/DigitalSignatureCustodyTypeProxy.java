package com.safelayer.www.TWS.DSC;

public class DigitalSignatureCustodyTypeProxy implements com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType digitalSignatureCustodyType = null;
  
  public DigitalSignatureCustodyTypeProxy() {
    _initDigitalSignatureCustodyTypeProxy();
  }
  
  public DigitalSignatureCustodyTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initDigitalSignatureCustodyTypeProxy();
  }
  
  private void _initDigitalSignatureCustodyTypeProxy() {
    try {
      digitalSignatureCustodyType = (new com.safelayer.www.TWS.DSC.TWSDSCLocator()).getDigitalSignatureCustody();
      if (digitalSignatureCustodyType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)digitalSignatureCustodyType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)digitalSignatureCustodyType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (digitalSignatureCustodyType != null)
      ((javax.xml.rpc.Stub)digitalSignatureCustodyType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType getDigitalSignatureCustodyType() {
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType;
  }
  
  public com.safelayer.www.TWS.DscArchiveResponseType archive(com.safelayer.www.TWS.DscArchiveRequestType archiveRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.archive(archiveRequest);
  }
  
  public com.safelayer.www.TWS.DscUpdateResponseType update(com.safelayer.www.TWS.DscUpdateRequestType updateRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.update(updateRequest);
  }
  
  public com.safelayer.www.TWS.DscStatusResponseType status(com.safelayer.www.TWS.DscStatusRequestType statusRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.status(statusRequest);
  }
  
  public com.safelayer.www.TWS.DscVerifyResponseType verify(com.safelayer.www.TWS.DscVerifyRequestType verifyRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.verify(verifyRequest);
  }
  
  public com.safelayer.www.TWS.DscExportResponseType export(com.safelayer.www.TWS.DscExportRequestType exportRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.export(exportRequest);
  }
  
  public com.safelayer.www.TWS.DscDeleteResponseType delete(com.safelayer.www.TWS.DscDeleteRequestType deleteRequest) throws java.rmi.RemoteException{
    if (digitalSignatureCustodyType == null)
      _initDigitalSignatureCustodyTypeProxy();
    return digitalSignatureCustodyType.delete(deleteRequest);
  }
  
  
}