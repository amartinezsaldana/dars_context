package ws;

public class SignatureWebServiceGenericImplProxy implements ws.SignatureWebServiceGenericImpl {
  private String _endpoint = null;
  private ws.SignatureWebServiceGenericImpl genericSignatureWebServiceImpl = null;
  
  public SignatureWebServiceGenericImplProxy() {
    _initSignatureWebServiceGenericImplProxy();
  }
  
  public SignatureWebServiceGenericImplProxy(String endpoint) {
    _endpoint = endpoint;
    _initSignatureWebServiceGenericImplProxy();
  }
  
  private void _initSignatureWebServiceGenericImplProxy() {
    try {
      genericSignatureWebServiceImpl = (new ws.SignatureWebServiceGenericImplServiceLocator()).getSignatureWebServiceGenericImpl();
      if (genericSignatureWebServiceImpl != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)genericSignatureWebServiceImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)genericSignatureWebServiceImpl)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (genericSignatureWebServiceImpl != null)
      ((javax.xml.rpc.Stub)genericSignatureWebServiceImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public ws.SignatureWebServiceGenericImpl getSignatureWebServiceGenericImpl() {
    if (genericSignatureWebServiceImpl == null)
      _initSignatureWebServiceGenericImplProxy();
    return genericSignatureWebServiceImpl;
  }
  
  public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (genericSignatureWebServiceImpl == null)
      _initSignatureWebServiceGenericImplProxy();
    return genericSignatureWebServiceImpl.verify(inputFile, type);
  }
  
  public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (genericSignatureWebServiceImpl == null)
      _initSignatureWebServiceGenericImplProxy();
    return genericSignatureWebServiceImpl.sign(inputFile, type);
  }
  
  
}