/**
 * TWSDSCLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS.DSC;

public class TWSDSCLocator extends org.apache.axis.client.Service implements com.safelayer.www.TWS.DSC.TWSDSC {

    public TWSDSCLocator() {
    }


    public TWSDSCLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public TWSDSCLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for DigitalSignatureCustody
    private java.lang.String DigitalSignatureCustody_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getDigitalSignatureCustodyAddress() {
        return DigitalSignatureCustody_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String DigitalSignatureCustodyWSDDServiceName = "DigitalSignatureCustody";

    public java.lang.String getDigitalSignatureCustodyWSDDServiceName() {
        return DigitalSignatureCustodyWSDDServiceName;
    }

    public void setDigitalSignatureCustodyWSDDServiceName(java.lang.String name) {
        DigitalSignatureCustodyWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType getDigitalSignatureCustody() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(DigitalSignatureCustody_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getDigitalSignatureCustody(endpoint);
    }

    public com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType getDigitalSignatureCustody(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.DSC.DSCBindingStub _stub = new com.safelayer.www.TWS.DSC.DSCBindingStub(portAddress, this);
            _stub.setPortName(getDigitalSignatureCustodyWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setDigitalSignatureCustodyEndpointAddress(java.lang.String address) {
        DigitalSignatureCustody_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.safelayer.www.TWS.DSC.DigitalSignatureCustodyType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.DSC.DSCBindingStub _stub = new com.safelayer.www.TWS.DSC.DSCBindingStub(new java.net.URL(DigitalSignatureCustody_address), this);
                _stub.setPortName(getDigitalSignatureCustodyWSDDServiceName());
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
        if ("DigitalSignatureCustody".equals(inputPortName)) {
            return getDigitalSignatureCustody();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://www.safelayer.com/TWS/DSC", "TWS-DSC");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS/DSC", "DigitalSignatureCustody"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("DigitalSignatureCustody".equals(portName)) {
            setDigitalSignatureCustodyEndpointAddress(address);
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
