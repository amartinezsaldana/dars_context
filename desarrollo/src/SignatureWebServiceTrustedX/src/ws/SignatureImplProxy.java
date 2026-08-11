package ws;

public class SignatureImplProxy implements ws.SignatureImpl {
  private String _endpoint = null;
  private ws.SignatureImpl signatureImpl = null;
  
  public SignatureImplProxy() {
    _initSignatureWebServiceTrustedXImplProxy();
  }
  
  public SignatureImplProxy(String endpoint) {
    _endpoint = endpoint;
    _initSignatureWebServiceTrustedXImplProxy();
  }
  
  private void _initSignatureWebServiceTrustedXImplProxy() {
    try {
      signatureImpl = (new ws.SignatureWebServiceTrustedXImplServiceLocator()).getSignatureWebServiceTrustedXImpl();
      if (signatureImpl != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)signatureImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)signatureImpl)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (signatureImpl != null)
      ((javax.xml.rpc.Stub)signatureImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public ws.SignatureImpl getSignatureWebServiceTrustedXImpl() {
    if (signatureImpl == null)
      _initSignatureWebServiceTrustedXImplProxy();
    return signatureImpl;
  }
  
  public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (signatureImpl == null)
      _initSignatureWebServiceTrustedXImplProxy();
    return signatureImpl.verify(inputFile, type);
  }
  
  public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (signatureImpl == null)
      _initSignatureWebServiceTrustedXImplProxy();
    return signatureImpl.sign(inputFile, type);
  }
  
  
}