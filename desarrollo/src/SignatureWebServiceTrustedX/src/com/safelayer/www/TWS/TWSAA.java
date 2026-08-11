/**
 * TWSAA.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public interface TWSAA extends javax.xml.rpc.Service {
    public java.lang.String getAttributeQueryTypeAddress();

    public com.safelayer.www.TWS.AttributeQueryType getAttributeQueryType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.AttributeQueryType getAttributeQueryType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getAuthNTypeAddress();

    public com.safelayer.www.TWS.AuthNType getAuthNType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.AuthNType getAuthNType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getSamlProtocolTypeAddress();

    public com.safelayer.www.TWS.SamlProtocolType getSamlProtocolType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.SamlProtocolType getSamlProtocolType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getSamlQueryTypeAddress();

    public com.safelayer.www.TWS.SamlQueryType getSamlQueryType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.SamlQueryType getSamlQueryType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getAuthZTypeAddress();

    public com.safelayer.www.TWS.AuthZType getAuthZType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.AuthZType getAuthZType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getLogoutTypeAddress();

    public com.safelayer.www.TWS.LogoutType getLogoutType() throws javax.xml.rpc.ServiceException;

    public com.safelayer.www.TWS.LogoutType getLogoutType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
