package com.safelayer.www.TWS;

public class TwsEPTypeProxy implements com.safelayer.www.TWS.TwsEPType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.TwsEPType twsEPType = null;
  
  public TwsEPTypeProxy() {
    _initTwsEPTypeProxy();
  }
  
  public TwsEPTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initTwsEPTypeProxy();
  }
  
  private void _initTwsEPTypeProxy() {
    try {
      twsEPType = (new com.safelayer.www.TWS.TWSEPLocator()).getEntityProfiler();
      if (twsEPType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)twsEPType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)twsEPType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (twsEPType != null)
      ((javax.xml.rpc.Stub)twsEPType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.TwsEPType getTwsEPType() {
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType;
  }
  
  public com.safelayer.www.TWS.TwsEPReadRes read(com.safelayer.www.TWS.TwsEPReadArg readRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.read(readRequest);
  }
  
  public com.safelayer.www.TWS.TwsEPWriteRes insert(com.safelayer.www.TWS.TwsEPWriteArg insertRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.insert(insertRequest);
  }
  
  public com.safelayer.www.TWS.TwsEPWriteRes update(com.safelayer.www.TWS.TwsEPWriteArg updateRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.update(updateRequest);
  }
  
  public com.safelayer.www.TWS.TwsEPDeleteRes delete(com.safelayer.www.TWS.TwsEPDeleteArg deleteRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.delete(deleteRequest);
  }
  
  public com.safelayer.www.TWS.TwsEPSearchRes search(com.safelayer.www.TWS.TwsEPSearchArg searchRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.search(searchRequest);
  }
  
  public com.safelayer.www.TWS.TwsEPCountRes count(com.safelayer.www.TWS.TwsEPCountArg countRequest) throws java.rmi.RemoteException{
    if (twsEPType == null)
      _initTwsEPTypeProxy();
    return twsEPType.count(countRequest);
  }
  
  
}