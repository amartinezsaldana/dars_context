package com.safelayer.www.TWS;

public class LogoutTypeProxy implements com.safelayer.www.TWS.LogoutType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.LogoutType logoutType = null;
  
  public LogoutTypeProxy() {
    _initLogoutTypeProxy();
  }
  
  public LogoutTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initLogoutTypeProxy();
  }
  
  private void _initLogoutTypeProxy() {
    try {
      logoutType = (new com.safelayer.www.TWS.TWSAALocator()).getLogoutType();
      if (logoutType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)logoutType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)logoutType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (logoutType != null)
      ((javax.xml.rpc.Stub)logoutType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.LogoutType getLogoutType() {
    if (logoutType == null)
      _initLogoutTypeProxy();
    return logoutType;
  }
  
  public com.safelayer.www.TWS.LogoutResponseType logout(com.safelayer.www.TWS.LogoutRequestType logRequest) throws java.rmi.RemoteException{
    if (logoutType == null)
      _initLogoutTypeProxy();
    return logoutType.logout(logRequest);
  }
  
  
}