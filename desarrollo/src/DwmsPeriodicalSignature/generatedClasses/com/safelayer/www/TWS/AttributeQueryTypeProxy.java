package com.safelayer.www.TWS;

public class AttributeQueryTypeProxy implements com.safelayer.www.TWS.AttributeQueryType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.AttributeQueryType attributeQueryType = null;
  
  public AttributeQueryTypeProxy() {
    _initAttributeQueryTypeProxy();
  }
  
  public AttributeQueryTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initAttributeQueryTypeProxy();
  }
  
  private void _initAttributeQueryTypeProxy() {
    try {
      attributeQueryType = (new com.safelayer.www.TWS.TWSAALocator()).getAttributeQueryType();
      if (attributeQueryType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)attributeQueryType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)attributeQueryType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (attributeQueryType != null)
      ((javax.xml.rpc.Stub)attributeQueryType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.AttributeQueryType getAttributeQueryType() {
    if (attributeQueryType == null)
      _initAttributeQueryTypeProxy();
    return attributeQueryType;
  }
  
  public protocol._0._1.SAML.tc.names.oasis.ResponseType attributeQuery(protocol._0._1.SAML.tc.names.oasis.RequestType attributeQueryRequest) throws java.rmi.RemoteException{
    if (attributeQueryType == null)
      _initAttributeQueryTypeProxy();
    return attributeQueryType.attributeQuery(attributeQueryRequest);
  }
  
  
}