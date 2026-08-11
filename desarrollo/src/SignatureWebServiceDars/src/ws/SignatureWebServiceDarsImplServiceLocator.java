/**
 * SignatureWebServiceDarsImplServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

public class SignatureWebServiceDarsImplServiceLocator extends org.apache.axis.client.Service implements ws.SignatureWebServiceDarsImplService {

    public SignatureWebServiceDarsImplServiceLocator() {
    }


    public SignatureWebServiceDarsImplServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public SignatureWebServiceDarsImplServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for SignatureWebServiceDarsImpl
    private java.lang.String SignatureWebServiceDarsImpl_address = "http://localhost:8080/SignatureWebServiceDars/services/SignatureWebServiceDarsImpl";

    public java.lang.String getSignatureWebServiceDarsImplAddress() {
        return SignatureWebServiceDarsImpl_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SignatureWebServiceDarsImplWSDDServiceName = "SignatureWebServiceDarsImpl";

    public java.lang.String getSignatureWebServiceDarsImplWSDDServiceName() {
        return SignatureWebServiceDarsImplWSDDServiceName;
    }

    public void setSignatureWebServiceDarsImplWSDDServiceName(java.lang.String name) {
        SignatureWebServiceDarsImplWSDDServiceName = name;
    }

    public ws.SignatureWebServiceDarsImpl getSignatureWebServiceDarsImpl() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SignatureWebServiceDarsImpl_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getSignatureWebServiceDarsImpl(endpoint);
    }

    public ws.SignatureWebServiceDarsImpl getSignatureWebServiceDarsImpl(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            ws.SignatureWebServiceDarsImplSoapBindingStub _stub = new ws.SignatureWebServiceDarsImplSoapBindingStub(portAddress, this);
            _stub.setPortName(getSignatureWebServiceDarsImplWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setSignatureWebServiceDarsImplEndpointAddress(java.lang.String address) {
        SignatureWebServiceDarsImpl_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (ws.SignatureWebServiceDarsImpl.class.isAssignableFrom(serviceEndpointInterface)) {
                ws.SignatureWebServiceDarsImplSoapBindingStub _stub = new ws.SignatureWebServiceDarsImplSoapBindingStub(new java.net.URL(SignatureWebServiceDarsImpl_address), this);
                _stub.setPortName(getSignatureWebServiceDarsImplWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("SignatureWebServiceDarsImpl".equals(inputPortName)) {
            return getSignatureWebServiceDarsImpl();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://ws", "SignatureWebServiceDarsImplService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://ws", "SignatureWebServiceDarsImpl"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("SignatureWebServiceDarsImpl".equals(portName)) {
            setSignatureWebServiceDarsImplEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
