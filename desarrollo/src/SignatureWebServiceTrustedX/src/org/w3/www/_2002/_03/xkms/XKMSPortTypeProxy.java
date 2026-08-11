package org.w3.www._2002._03.xkms;

public class XKMSPortTypeProxy implements org.w3.www._2002._03.xkms.XKMSPortType {
  private String _endpoint = null;
  private org.w3.www._2002._03.xkms.XKMSPortType xKMSPortType = null;
  
  public XKMSPortTypeProxy() {
    _initXKMSPortTypeProxy();
  }
  
  public XKMSPortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initXKMSPortTypeProxy();
  }
  
  private void _initXKMSPortTypeProxy() {
    try {
      xKMSPortType = (new org.w3.www._2002._03.xkms.XKMSServiceLocator()).getXKMSPort();
      if (xKMSPortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)xKMSPortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)xKMSPortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (xKMSPortType != null)
      ((javax.xml.rpc.Stub)xKMSPortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.w3.www._2002._03.xkms.XKMSPortType getXKMSPortType() {
    if (xKMSPortType == null)
      _initXKMSPortTypeProxy();
    return xKMSPortType;
  }
  
  public org.w3.www._2002._03.xkms.CompoundResultType compound(org.w3.www._2002._03.xkms.CompoundRequestType body) throws java.rmi.RemoteException{
    if (xKMSPortType == null)
      _initXKMSPortTypeProxy();
    return xKMSPortType.compound(body);
  }
  
  public org.w3.www._2002._03.xkms.RegisterResultType register(org.w3.www._2002._03.xkms.RegisterRequestType body) throws java.rmi.RemoteException{
    if (xKMSPortType == null)
      _initXKMSPortTypeProxy();
    return xKMSPortType.register(body);
  }
  
  
}