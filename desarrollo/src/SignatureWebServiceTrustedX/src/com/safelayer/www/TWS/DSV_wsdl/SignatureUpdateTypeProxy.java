package com.safelayer.www.TWS.DSV_wsdl;

public class SignatureUpdateTypeProxy implements com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType signatureUpdateType = null;
  
  public SignatureUpdateTypeProxy() {
    _initSignatureUpdateTypeProxy();
  }
  
  public SignatureUpdateTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initSignatureUpdateTypeProxy();
  }
  
  private void _initSignatureUpdateTypeProxy() {
    try {
      signatureUpdateType = (new com.safelayer.www.TWS.DSV_wsdl.TWSDRLocator()).getSignatureUpdate();
      if (signatureUpdateType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)signatureUpdateType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)signatureUpdateType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (signatureUpdateType != null)
      ((javax.xml.rpc.Stub)signatureUpdateType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.DSV_wsdl.SignatureUpdateType getSignatureUpdateType() {
    if (signatureUpdateType == null)
      _initSignatureUpdateTypeProxy();
    return signatureUpdateType;
  }
  
  public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse update(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest verifyRequest) throws java.rmi.RemoteException{
    if (signatureUpdateType == null)
      _initSignatureUpdateTypeProxy();
    return signatureUpdateType.update(verifyRequest);
  }
  
  
}