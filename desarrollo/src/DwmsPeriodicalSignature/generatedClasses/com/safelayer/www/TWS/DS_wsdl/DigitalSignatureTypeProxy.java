package com.safelayer.www.TWS.DS_wsdl;

public class DigitalSignatureTypeProxy implements com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType {
  private String _endpoint = null;
  private com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType digitalSignatureType = null;
  
  public DigitalSignatureTypeProxy() {
    _initDigitalSignatureTypeProxy();
  }
  
  public DigitalSignatureTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initDigitalSignatureTypeProxy();
  }
  
  private void _initDigitalSignatureTypeProxy() {
    try {
      digitalSignatureType = (new com.safelayer.www.TWS.DS_wsdl.TWSDSLocator()).getDigitalSignature();
      if (digitalSignatureType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)digitalSignatureType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)digitalSignatureType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (digitalSignatureType != null)
      ((javax.xml.rpc.Stub)digitalSignatureType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.safelayer.www.TWS.DS_wsdl.DigitalSignatureType getDigitalSignatureType() {
    if (digitalSignatureType == null)
      _initDigitalSignatureTypeProxy();
    return digitalSignatureType;
  }
  
  public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse sign(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignRequest signRequest) throws java.rmi.RemoteException{
    if (digitalSignatureType == null)
      _initDigitalSignatureTypeProxy();
    return digitalSignatureType.sign(signRequest);
  }
  
  
}