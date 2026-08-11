package com.safelayer.www.TWS.DE;

public class DigitalEncryptionTypeProxy implements com.safelayer.www.TWS.DE.DigitalEncryptionType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.DE.DigitalEncryptionType digitalEncryptionType = null;
  
  public DigitalEncryptionTypeProxy() {
    _initDigitalEncryptionTypeProxy();
  }
  
  public DigitalEncryptionTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initDigitalEncryptionTypeProxy();
  }
  
  private void _initDigitalEncryptionTypeProxy() {
    try {
      digitalEncryptionType = (new com.safelayer.www.TWS.DE.TWSDELocator()).getDigitalEncryption();
      if (digitalEncryptionType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)digitalEncryptionType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)digitalEncryptionType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (digitalEncryptionType != null)
      ((javax.xml.rpc.Stub)digitalEncryptionType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.DE.DigitalEncryptionType getDigitalEncryptionType() {
    if (digitalEncryptionType == null)
      _initDigitalEncryptionTypeProxy();
    return digitalEncryptionType;
  }
  
  public com.safelayer.www.TWS.EncryptResponse encrypt(com.safelayer.www.TWS.EncryptRequest encryptRequest) throws java.rmi.RemoteException{
    if (digitalEncryptionType == null)
      _initDigitalEncryptionTypeProxy();
    return digitalEncryptionType.encrypt(encryptRequest);
  }
  
  public com.safelayer.www.TWS.DecryptResponse decrypt(com.safelayer.www.TWS.DecryptRequest decryptRequest) throws java.rmi.RemoteException{
    if (digitalEncryptionType == null)
      _initDigitalEncryptionTypeProxy();
    return digitalEncryptionType.decrypt(decryptRequest);
  }
  
  
}