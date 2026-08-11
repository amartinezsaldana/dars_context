package com.safelayer.www.TWS;

public class SamlProtocolTypeProxy implements com.safelayer.www.TWS.SamlProtocolType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.SamlProtocolType samlProtocolType = null;
  
  public SamlProtocolTypeProxy() {
    _initSamlProtocolTypeProxy();
  }
  
  public SamlProtocolTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initSamlProtocolTypeProxy();
  }
  
  private void _initSamlProtocolTypeProxy() {
    try {
      samlProtocolType = (new com.safelayer.www.TWS.TWSAALocator()).getSamlProtocolType();
      if (samlProtocolType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)samlProtocolType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)samlProtocolType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (samlProtocolType != null)
      ((javax.xml.rpc.Stub)samlProtocolType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.SamlProtocolType getSamlProtocolType() {
    if (samlProtocolType == null)
      _initSamlProtocolTypeProxy();
    return samlProtocolType;
  }
  
  public protocol._0._1.SAML.tc.names.oasis.ResponseType samlProtocol(protocol._0._1.SAML.tc.names.oasis.RequestType samlProtocolRequest) throws java.rmi.RemoteException{
    if (samlProtocolType == null)
      _initSamlProtocolTypeProxy();
    return samlProtocolType.samlProtocol(samlProtocolRequest);
  }
  
  
}