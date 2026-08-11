/**
 * TWSSKMLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.SKM;

public class TWSSKMLocator extends org.apache.axis.client.Service implements com.safelayer.www.TWS.SKM.TWSSKM {

    public TWSSKMLocator() {
    }


    public TWSSKMLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public TWSSKMLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for SymmetricKeyManagement
    private java.lang.String SymmetricKeyManagement_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getSymmetricKeyManagementAddress() {
        return SymmetricKeyManagement_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SymmetricKeyManagementWSDDServiceName = "SymmetricKeyManagement";

    public java.lang.String getSymmetricKeyManagementWSDDServiceName() {
        return SymmetricKeyManagementWSDDServiceName;
    }

    public void setSymmetricKeyManagementWSDDServiceName(java.lang.String name) {
        SymmetricKeyManagementWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.SKM.SymmetricKeyManagementType getSymmetricKeyManagement() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SymmetricKeyManagement_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getSymmetricKeyManagement(endpoint);
    }

    public com.safelayer.www.TWS.SKM.SymmetricKeyManagementType getSymmetricKeyManagement(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.SKM.SKMBindingStub _stub = new com.safelayer.www.TWS.SKM.SKMBindingStub(portAddress, this);
            _stub.setPortName(getSymmetricKeyManagementWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setSymmetricKeyManagementEndpointAddress(java.lang.String address) {
        SymmetricKeyManagement_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.safelayer.www.TWS.SKM.SymmetricKeyManagementType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.SKM.SKMBindingStub _stub = new com.safelayer.www.TWS.SKM.SKMBindingStub(new java.net.URL(SymmetricKeyManagement_address), this);
                _stub.setPortName(getSymmetricKeyManagementWSDDServiceName());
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
        if ("SymmetricKeyManagement".equals(inputPortName)) {
            return getSymmetricKeyManagement();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://www.safelayer.com/TWS/SKM", "TWS-SKM");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS/SKM", "SymmetricKeyManagement"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("SymmetricKeyManagement".equals(portName)) {
            setSymmetricKeyManagementEndpointAddress(address);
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
