package ws;

public class SignatureWebServiceDarsImplProxy implements ws.SignatureWebServiceDarsImpl {
  private String _endpoint = null;
  private ws.SignatureWebServiceDarsImpl dARSSignatureWebServiceImpl = null;
  
  public SignatureWebServiceDarsImplProxy() {
    _initSignatureWebServiceDarsImplProxy();
  }
  
  public SignatureWebServiceDarsImplProxy(String endpoint) {
    _endpoint = endpoint;
    _initSignatureWebServiceDarsImplProxy();
  }
  
  private void _initSignatureWebServiceDarsImplProxy() {
    try {
      dARSSignatureWebServiceImpl = (new ws.SignatureWebServiceDarsImplServiceLocator()).getSignatureWebServiceDarsImpl();
      if (dARSSignatureWebServiceImpl != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)dARSSignatureWebServiceImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)dARSSignatureWebServiceImpl)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (dARSSignatureWebServiceImpl != null)
      ((javax.xml.rpc.Stub)dARSSignatureWebServiceImpl)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public ws.SignatureWebServiceDarsImpl getSignatureWebServiceDarsImpl() {
    if (dARSSignatureWebServiceImpl == null)
      _initSignatureWebServiceDarsImplProxy();
    return dARSSignatureWebServiceImpl;
  }
  
  public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (dARSSignatureWebServiceImpl == null)
      _initSignatureWebServiceDarsImplProxy();
    return dARSSignatureWebServiceImpl.verify(inputFile, type);
  }
  
  public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException{
    if (dARSSignatureWebServiceImpl == null)
      _initSignatureWebServiceDarsImplProxy();
    return dARSSignatureWebServiceImpl.sign(inputFile, type);
  }
  
  
}