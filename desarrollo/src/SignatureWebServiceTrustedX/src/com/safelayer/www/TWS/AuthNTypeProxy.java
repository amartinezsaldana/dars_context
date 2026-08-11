package com.safelayer.www.TWS;

public class AuthNTypeProxy implements com.safelayer.www.TWS.AuthNType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.AuthNType authNType = null;
  
  public AuthNTypeProxy() {
    _initAuthNTypeProxy();
  }
  
  public AuthNTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initAuthNTypeProxy();
  }
  
  private void _initAuthNTypeProxy() {
    try {
      authNType = (new com.safelayer.www.TWS.TWSAALocator()).getAuthNType();
      if (authNType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)authNType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)authNType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (authNType != null)
      ((javax.xml.rpc.Stub)authNType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.AuthNType getAuthNType() {
    if (authNType == null)
      _initAuthNTypeProxy();
    return authNType;
  }
  
  public com.safelayer.www.TWS.AuthNResponseType authN(com.safelayer.www.TWS.AuthNRequestType authNRequest) throws java.rmi.RemoteException{
    if (authNType == null)
      _initAuthNTypeProxy();
    return authNType.authN(authNRequest);
  }
  
  
}