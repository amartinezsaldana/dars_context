/**
 * XKMSServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class XKMSServiceLocator extends org.apache.axis.client.Service implements org.w3.www._2002._03.xkms.XKMSService {

    public XKMSServiceLocator() {
    }


    public XKMSServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public XKMSServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for XKMSPort
    private java.lang.String XKMSPort_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getXKMSPortAddress() {
        return XKMSPort_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String XKMSPortWSDDServiceName = "XKMSPort";

    public java.lang.String getXKMSPortWSDDServiceName() {
        return XKMSPortWSDDServiceName;
    }

    public void setXKMSPortWSDDServiceName(java.lang.String name) {
        XKMSPortWSDDServiceName = name;
    }

    public org.w3.www._2002._03.xkms.XKMSPortType getXKMSPort() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(XKMSPort_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getXKMSPort(endpoint);
    }

    public org.w3.www._2002._03.xkms.XKMSPortType getXKMSPort(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            org.w3.www._2002._03.xkms.SOAPBindingStub _stub = new org.w3.www._2002._03.xkms.SOAPBindingStub(portAddress, this);
            _stub.setPortName(getXKMSPortWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setXKMSPortEndpointAddress(java.lang.String address) {
        XKMSPort_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (org.w3.www._2002._03.xkms.XKMSPortType.class.isAssignableFrom(serviceEndpointInterface)) {
                org.w3.www._2002._03.xkms.SOAPBindingStub _stub = new org.w3.www._2002._03.xkms.SOAPBindingStub(new java.net.URL(XKMSPort_address), this);
                _stub.setPortName(getXKMSPortWSDDServiceName());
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
        if ("XKMSPort".equals(inputPortName)) {
            return getXKMSPort();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#wsdl", "XKMSService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#wsdl", "XKMSPort"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("XKMSPort".equals(portName)) {
            setXKMSPortEndpointAddress(address);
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
