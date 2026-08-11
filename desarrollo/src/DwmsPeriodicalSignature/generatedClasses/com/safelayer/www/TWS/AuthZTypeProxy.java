package com.safelayer.www.TWS;

public class AuthZTypeProxy implements com.safelayer.www.TWS.AuthZType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.AuthZType authZType = null;
  
  public AuthZTypeProxy() {
    _initAuthZTypeProxy();
  }
  
  public AuthZTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initAuthZTypeProxy();
  }
  
  private void _initAuthZTypeProxy() {
    try {
      authZType = (new com.safelayer.www.TWS.TWSAALocator()).getAuthZType();
      if (authZType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)authZType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)authZType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (authZType != null)
      ((javax.xml.rpc.Stub)authZType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.AuthZType getAuthZType() {
    if (authZType == null)
      _initAuthZTypeProxy();
    return authZType;
  }
  
  public protocol._0._1.SAML.tc.names.oasis.ResponseType authZ(protocol._0._1.SAML.tc.names.oasis.RequestType authZRequest) throws java.rmi.RemoteException{
    if (authZType == null)
      _initAuthZTypeProxy();
    return authZType.authZ(authZRequest);
  }
  
  
}