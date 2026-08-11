package com.safelayer.www.TWS.DSV_wsdl;

public class SignatureVerificationTypeProxy implements com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType signatureVerificationType = null;
  
  public SignatureVerificationTypeProxy() {
    _initSignatureVerificationTypeProxy();
  }
  
  public SignatureVerificationTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initSignatureVerificationTypeProxy();
  }
  
  private void _initSignatureVerificationTypeProxy() {
    try {
      signatureVerificationType = (new com.safelayer.www.TWS.DSV_wsdl.TWSDSVLocator()).getSignatureVerify();
      if (signatureVerificationType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)signatureVerificationType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)signatureVerificationType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (signatureVerificationType != null)
      ((javax.xml.rpc.Stub)signatureVerificationType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.DSV_wsdl.SignatureVerificationType getSignatureVerificationType() {
    if (signatureVerificationType == null)
      _initSignatureVerificationTypeProxy();
    return signatureVerificationType;
  }
  
  public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse verify(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest verifyRequest) throws java.rmi.RemoteException{
    if (signatureVerificationType == null)
      _initSignatureVerificationTypeProxy();
    return signatureVerificationType.verify(verifyRequest);
  }
  
  
}