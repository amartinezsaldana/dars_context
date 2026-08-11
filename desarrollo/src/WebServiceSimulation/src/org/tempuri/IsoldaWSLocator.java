/**
 * IsoldaWSLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class IsoldaWSLocator extends org.apache.axis.client.Service implements org.tempuri.IsoldaWS {

    public IsoldaWSLocator() {
    }


    public IsoldaWSLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public IsoldaWSLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for BasicHttpBinding_ResponseProcessing
    private java.lang.String BasicHttpBinding_ResponseProcessing_address = "http://localhost/Isolda.Services/IsoldaWS.svc";

    public java.lang.String getBasicHttpBinding_ResponseProcessingAddress() {
        return BasicHttpBinding_ResponseProcessing_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasicHttpBinding_ResponseProcessingWSDDServiceName = "BasicHttpBinding_ResponseProcessing";

    public java.lang.String getBasicHttpBinding_ResponseProcessingWSDDServiceName() {
        return BasicHttpBinding_ResponseProcessingWSDDServiceName;
    }

    public void setBasicHttpBinding_ResponseProcessingWSDDServiceName(java.lang.String name) {
        BasicHttpBinding_ResponseProcessingWSDDServiceName = name;
    }

    public org.tempuri.ResponseProcessing getBasicHttpBinding_ResponseProcessing() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasicHttpBinding_ResponseProcessing_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasicHttpBinding_ResponseProcessing(endpoint);
    }

    public org.tempuri.ResponseProcessing getBasicHttpBinding_ResponseProcessing(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            org.tempuri.BasicHttpBinding_ResponseProcessingStub _stub = new org.tempuri.BasicHttpBinding_ResponseProcessingStub(portAddress, this);
            _stub.setPortName(getBasicHttpBinding_ResponseProcessingWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasicHttpBinding_ResponseProcessingEndpointAddress(java.lang.String address) {
        BasicHttpBinding_ResponseProcessing_address = address;
    }


    // Use to get a proxy class for BasicHttpBinding_Operations
    private java.lang.String BasicHttpBinding_Operations_address = "http://localhost/Isolda.Services/IsoldaWS.svc";

    public java.lang.String getBasicHttpBinding_OperationsAddress() {
        return BasicHttpBinding_Operations_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasicHttpBinding_OperationsWSDDServiceName = "BasicHttpBinding_Operations";

    public java.lang.String getBasicHttpBinding_OperationsWSDDServiceName() {
        return BasicHttpBinding_OperationsWSDDServiceName;
    }

    public void setBasicHttpBinding_OperationsWSDDServiceName(java.lang.String name) {
        BasicHttpBinding_OperationsWSDDServiceName = name;
    }

    public org.tempuri.Operations getBasicHttpBinding_Operations() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasicHttpBinding_Operations_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasicHttpBinding_Operations(endpoint);
    }

    public org.tempuri.Operations getBasicHttpBinding_Operations(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            org.tempuri.BasicHttpBinding_OperationsStub _stub = new org.tempuri.BasicHttpBinding_OperationsStub(portAddress, this);
            _stub.setPortName(getBasicHttpBinding_OperationsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasicHttpBinding_OperationsEndpointAddress(java.lang.String address) {
        BasicHttpBinding_Operations_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (org.tempuri.ResponseProcessing.class.isAssignableFrom(serviceEndpointInterface)) {
                org.tempuri.BasicHttpBinding_ResponseProcessingStub _stub = new org.tempuri.BasicHttpBinding_ResponseProcessingStub(new java.net.URL(BasicHttpBinding_ResponseProcessing_address), this);
                _stub.setPortName(getBasicHttpBinding_ResponseProcessingWSDDServiceName());
                return _stub;
            }
            if (org.tempuri.Operations.class.isAssignableFrom(serviceEndpointInterface)) {
                org.tempuri.BasicHttpBinding_OperationsStub _stub = new org.tempuri.BasicHttpBinding_OperationsStub(new java.net.URL(BasicHttpBinding_Operations_address), this);
                _stub.setPortName(getBasicHttpBinding_OperationsWSDDServiceName());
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
        if ("BasicHttpBinding_ResponseProcessing".equals(inputPortName)) {
            return getBasicHttpBinding_ResponseProcessing();
        }
        else if ("BasicHttpBinding_Operations".equals(inputPortName)) {
            return getBasicHttpBinding_Operations();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://tempuri.org/", "IsoldaWS");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "BasicHttpBinding_ResponseProcessing"));
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "BasicHttpBinding_Operations"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("BasicHttpBinding_ResponseProcessing".equals(portName)) {
            setBasicHttpBinding_ResponseProcessingEndpointAddress(address);
        }
        else 
if ("BasicHttpBinding_Operations".equals(portName)) {
            setBasicHttpBinding_OperationsEndpointAddress(address);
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
