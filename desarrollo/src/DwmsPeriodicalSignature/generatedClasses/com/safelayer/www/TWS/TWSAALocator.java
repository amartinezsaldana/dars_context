/**
 * TWSAALocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TWSAALocator extends org.apache.axis.client.Service implements com.safelayer.www.TWS.TWSAA {

    public TWSAALocator() {
    }


    public TWSAALocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public TWSAALocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for AttributeQueryType
    private java.lang.String AttributeQueryType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getAttributeQueryTypeAddress() {
        return AttributeQueryType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String AttributeQueryTypeWSDDServiceName = "AttributeQueryType";

    public java.lang.String getAttributeQueryTypeWSDDServiceName() {
        return AttributeQueryTypeWSDDServiceName;
    }

    public void setAttributeQueryTypeWSDDServiceName(java.lang.String name) {
        AttributeQueryTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.AttributeQueryType getAttributeQueryType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(AttributeQueryType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getAttributeQueryType(endpoint);
    }

    public com.safelayer.www.TWS.AttributeQueryType getAttributeQueryType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.AttributeQueryBindingStub _stub = new com.safelayer.www.TWS.AttributeQueryBindingStub(portAddress, this);
            _stub.setPortName(getAttributeQueryTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setAttributeQueryTypeEndpointAddress(java.lang.String address) {
        AttributeQueryType_address = address;
    }


    // Use to get a proxy class for AuthNType
    private java.lang.String AuthNType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getAuthNTypeAddress() {
        return AuthNType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String AuthNTypeWSDDServiceName = "AuthNType";

    public java.lang.String getAuthNTypeWSDDServiceName() {
        return AuthNTypeWSDDServiceName;
    }

    public void setAuthNTypeWSDDServiceName(java.lang.String name) {
        AuthNTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.AuthNType getAuthNType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(AuthNType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getAuthNType(endpoint);
    }

    public com.safelayer.www.TWS.AuthNType getAuthNType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.AuthNBindingStub _stub = new com.safelayer.www.TWS.AuthNBindingStub(portAddress, this);
            _stub.setPortName(getAuthNTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setAuthNTypeEndpointAddress(java.lang.String address) {
        AuthNType_address = address;
    }


    // Use to get a proxy class for SamlProtocolType
    private java.lang.String SamlProtocolType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getSamlProtocolTypeAddress() {
        return SamlProtocolType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SamlProtocolTypeWSDDServiceName = "SamlProtocolType";

    public java.lang.String getSamlProtocolTypeWSDDServiceName() {
        return SamlProtocolTypeWSDDServiceName;
    }

    public void setSamlProtocolTypeWSDDServiceName(java.lang.String name) {
        SamlProtocolTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.SamlProtocolType getSamlProtocolType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SamlProtocolType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getSamlProtocolType(endpoint);
    }

    public com.safelayer.www.TWS.SamlProtocolType getSamlProtocolType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.SamlProtocolBindingStub _stub = new com.safelayer.www.TWS.SamlProtocolBindingStub(portAddress, this);
            _stub.setPortName(getSamlProtocolTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setSamlProtocolTypeEndpointAddress(java.lang.String address) {
        SamlProtocolType_address = address;
    }


    // Use to get a proxy class for SamlQueryType
    private java.lang.String SamlQueryType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getSamlQueryTypeAddress() {
        return SamlQueryType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SamlQueryTypeWSDDServiceName = "SamlQueryType";

    public java.lang.String getSamlQueryTypeWSDDServiceName() {
        return SamlQueryTypeWSDDServiceName;
    }

    public void setSamlQueryTypeWSDDServiceName(java.lang.String name) {
        SamlQueryTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.SamlQueryType getSamlQueryType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SamlQueryType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getSamlQueryType(endpoint);
    }

    public com.safelayer.www.TWS.SamlQueryType getSamlQueryType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.SamlQueryBindingStub _stub = new com.safelayer.www.TWS.SamlQueryBindingStub(portAddress, this);
            _stub.setPortName(getSamlQueryTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setSamlQueryTypeEndpointAddress(java.lang.String address) {
        SamlQueryType_address = address;
    }


    // Use to get a proxy class for AuthZType
    private java.lang.String AuthZType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getAuthZTypeAddress() {
        return AuthZType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String AuthZTypeWSDDServiceName = "AuthZType";

    public java.lang.String getAuthZTypeWSDDServiceName() {
        return AuthZTypeWSDDServiceName;
    }

    public void setAuthZTypeWSDDServiceName(java.lang.String name) {
        AuthZTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.AuthZType getAuthZType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(AuthZType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getAuthZType(endpoint);
    }

    public com.safelayer.www.TWS.AuthZType getAuthZType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.AuthZBindingStub _stub = new com.safelayer.www.TWS.AuthZBindingStub(portAddress, this);
            _stub.setPortName(getAuthZTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setAuthZTypeEndpointAddress(java.lang.String address) {
        AuthZType_address = address;
    }


    // Use to get a proxy class for LogoutType
    private java.lang.String LogoutType_address = "https://trustedx.safelayer.com/trustedx-gw/SoapGateway";

    public java.lang.String getLogoutTypeAddress() {
        return LogoutType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String LogoutTypeWSDDServiceName = "LogoutType";

    public java.lang.String getLogoutTypeWSDDServiceName() {
        return LogoutTypeWSDDServiceName;
    }

    public void setLogoutTypeWSDDServiceName(java.lang.String name) {
        LogoutTypeWSDDServiceName = name;
    }

    public com.safelayer.www.TWS.LogoutType getLogoutType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(LogoutType_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getLogoutType(endpoint);
    }

    public com.safelayer.www.TWS.LogoutType getLogoutType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.safelayer.www.TWS.LogoutBindingStub _stub = new com.safelayer.www.TWS.LogoutBindingStub(portAddress, this);
            _stub.setPortName(getLogoutTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setLogoutTypeEndpointAddress(java.lang.String address) {
        LogoutType_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.safelayer.www.TWS.AttributeQueryType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.AttributeQueryBindingStub _stub = new com.safelayer.www.TWS.AttributeQueryBindingStub(new java.net.URL(AttributeQueryType_address), this);
                _stub.setPortName(getAttributeQueryTypeWSDDServiceName());
                return _stub;
            }
            if (com.safelayer.www.TWS.AuthNType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.AuthNBindingStub _stub = new com.safelayer.www.TWS.AuthNBindingStub(new java.net.URL(AuthNType_address), this);
                _stub.setPortName(getAuthNTypeWSDDServiceName());
                return _stub;
            }
            if (com.safelayer.www.TWS.SamlProtocolType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.SamlProtocolBindingStub _stub = new com.safelayer.www.TWS.SamlProtocolBindingStub(new java.net.URL(SamlProtocolType_address), this);
                _stub.setPortName(getSamlProtocolTypeWSDDServiceName());
                return _stub;
            }
            if (com.safelayer.www.TWS.SamlQueryType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.SamlQueryBindingStub _stub = new com.safelayer.www.TWS.SamlQueryBindingStub(new java.net.URL(SamlQueryType_address), this);
                _stub.setPortName(getSamlQueryTypeWSDDServiceName());
                return _stub;
            }
            if (com.safelayer.www.TWS.AuthZType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.AuthZBindingStub _stub = new com.safelayer.www.TWS.AuthZBindingStub(new java.net.URL(AuthZType_address), this);
                _stub.setPortName(getAuthZTypeWSDDServiceName());
                return _stub;
            }
            if (com.safelayer.www.TWS.LogoutType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.safelayer.www.TWS.LogoutBindingStub _stub = new com.safelayer.www.TWS.LogoutBindingStub(new java.net.URL(LogoutType_address), this);
                _stub.setPortName(getLogoutTypeWSDDServiceName());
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
        if ("AttributeQueryType".equals(inputPortName)) {
            return getAttributeQueryType();
        }
        else if ("AuthNType".equals(inputPortName)) {
            return getAuthNType();
        }
        else if ("SamlProtocolType".equals(inputPortName)) {
            return getSamlProtocolType();
        }
        else if ("SamlQueryType".equals(inputPortName)) {
            return getSamlQueryType();
        }
        else if ("AuthZType".equals(inputPortName)) {
            return getAuthZType();
        }
        else if ("LogoutType".equals(inputPortName)) {
            return getLogoutType();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TWS-AA");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AttributeQueryType"));
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AuthNType"));
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SamlProtocolType"));
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SamlQueryType"));
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AuthZType"));
            ports.add(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "LogoutType"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("AttributeQueryType".equals(portName)) {
            setAttributeQueryTypeEndpointAddress(address);
        }
        else 
if ("AuthNType".equals(portName)) {
            setAuthNTypeEndpointAddress(address);
        }
        else 
if ("SamlProtocolType".equals(portName)) {
            setSamlProtocolTypeEndpointAddress(address);
        }
        else 
if ("SamlQueryType".equals(portName)) {
            setSamlQueryTypeEndpointAddress(address);
        }
        else 
if ("AuthZType".equals(portName)) {
            setAuthZTypeEndpointAddress(address);
        }
        else 
if ("LogoutType".equals(portName)) {
            setLogoutTypeEndpointAddress(address);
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
