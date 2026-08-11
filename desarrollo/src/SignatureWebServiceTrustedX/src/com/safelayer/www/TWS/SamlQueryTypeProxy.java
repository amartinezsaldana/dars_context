package com.safelayer.www.TWS;

public class SamlQueryTypeProxy implements com.safelayer.www.TWS.SamlQueryType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.SamlQueryType samlQueryType = null;
  
  public SamlQueryTypeProxy() {
    _initSamlQueryTypeProxy();
  }
  
  public SamlQueryTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initSamlQueryTypeProxy();
  }
  
  private void _initSamlQueryTypeProxy() {
    try {
      samlQueryType = (new com.safelayer.www.TWS.TWSAALocator()).getSamlQueryType();
      if (samlQueryType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)samlQueryType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)samlQueryType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (samlQueryType != null)
      ((javax.xml.rpc.Stub)samlQueryType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.SamlQueryType getSamlQueryType() {
    if (samlQueryType == null)
      _initSamlQueryTypeProxy();
    return samlQueryType;
  }
  
  public protocol._0._1.SAML.tc.names.oasis.ResponseType query(protocol._0._1.SAML.tc.names.oasis.RequestType samlQueryRequest) throws java.rmi.RemoteException{
    if (samlQueryType == null)
      _initSamlQueryTypeProxy();
    return samlQueryType.query(samlQueryRequest);
  }
  
  
}