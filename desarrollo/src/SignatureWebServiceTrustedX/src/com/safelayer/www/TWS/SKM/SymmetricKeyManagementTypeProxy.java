package com.safelayer.www.TWS.SKM;

public class SymmetricKeyManagementTypeProxy implements com.safelayer.www.TWS.SKM.SymmetricKeyManagementType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.SKM.SymmetricKeyManagementType symmetricKeyManagementType = null;
  
  public SymmetricKeyManagementTypeProxy() {
    _initSymmetricKeyManagementTypeProxy();
  }
  
  public SymmetricKeyManagementTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initSymmetricKeyManagementTypeProxy();
  }
  
  private void _initSymmetricKeyManagementTypeProxy() {
    try {
      symmetricKeyManagementType = (new com.safelayer.www.TWS.SKM.TWSSKMLocator()).getSymmetricKeyManagement();
      if (symmetricKeyManagementType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)symmetricKeyManagementType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)symmetricKeyManagementType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (symmetricKeyManagementType != null)
      ((javax.xml.rpc.Stub)symmetricKeyManagementType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.SKM.SymmetricKeyManagementType getSymmetricKeyManagementType() {
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType;
  }
  
  public com.safelayer.www.TWS.SkmGenKeyResponseType genKey(com.safelayer.www.TWS.SkmGenKeyRequestType genKeyRequest) throws java.rmi.RemoteException{
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType.genKey(genKeyRequest);
  }
  
  public com.safelayer.www.TWS.SkmPutKeyResponseType putKey(com.safelayer.www.TWS.SkmPutKeyRequestType putKeyRequest) throws java.rmi.RemoteException{
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType.putKey(putKeyRequest);
  }
  
  public com.safelayer.www.TWS.SkmGetKeyResponseType getKey(com.safelayer.www.TWS.SkmGetKeyRequestType getKeyRequest) throws java.rmi.RemoteException{
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType.getKey(getKeyRequest);
  }
  
  public com.safelayer.www.TWS.SkmListKeysResponseType listKeys(com.safelayer.www.TWS.SkmListKeysRequestType listKeysRequest) throws java.rmi.RemoteException{
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType.listKeys(listKeysRequest);
  }
  
  public com.safelayer.www.TWS.SkmDeleteKeysResponseType deleteKeys(com.safelayer.www.TWS.SkmDeleteKeysRequestType deleteKeysRequest) throws java.rmi.RemoteException{
    if (symmetricKeyManagementType == null)
      _initSymmetricKeyManagementTypeProxy();
    return symmetricKeyManagementType.deleteKeys(deleteKeysRequest);
  }
  
  
}