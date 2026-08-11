/**
 * AuthNRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AuthNRequestType  implements java.io.Serializable {
    private com.safelayer.www.TWS.AgentAuthNData agent;

    private com.safelayer.www.TWS.DirectType direct;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity;

    public AuthNRequestType() {
    }

    public AuthNRequestType(
           com.safelayer.www.TWS.AgentAuthNData agent,
           com.safelayer.www.TWS.DirectType direct,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity) {
           this.agent = agent;
           this.direct = direct;
           this.entity = entity;
    }


    /**
     * Gets the agent value for this AuthNRequestType.
     * 
     * @return agent
     */
    public com.safelayer.www.TWS.AgentAuthNData getAgent() {
        return agent;
    }


    /**
     * Sets the agent value for this AuthNRequestType.
     * 
     * @param agent
     */
    public void setAgent(com.safelayer.www.TWS.AgentAuthNData agent) {
        this.agent = agent;
    }


    /**
     * Gets the direct value for this AuthNRequestType.
     * 
     * @return direct
     */
    public com.safelayer.www.TWS.DirectType getDirect() {
        return direct;
    }


    /**
     * Sets the direct value for this AuthNRequestType.
     * 
     * @param direct
     */
    public void setDirect(com.safelayer.www.TWS.DirectType direct) {
        this.direct = direct;
    }


    /**
     * Gets the entity value for this AuthNRequestType.
     * 
     * @return entity
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getEntity() {
        return entity;
    }


    /**
     * Sets the entity value for this AuthNRequestType.
     * 
     * @param entity
     */
    public void setEntity(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity) {
        this.entity = entity;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthNRequestType)) return false;
        AuthNRequestType other = (AuthNRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.agent==null && other.getAgent()==null) || 
             (this.agent!=null &&
              this.agent.equals(other.getAgent()))) &&
            ((this.direct==null && other.getDirect()==null) || 
             (this.direct!=null &&
              this.direct.equals(other.getDirect()))) &&
            ((this.entity==null && other.getEntity()==null) || 
             (this.entity!=null &&
              this.entity.equals(other.getEntity())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getAgent() != null) {
            _hashCode += getAgent().hashCode();
        }
        if (getDirect() != null) {
            _hashCode += getDirect().hashCode();
        }
        if (getEntity() != null) {
            _hashCode += getEntity().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthNRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AuthNRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "agent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AgentAuthNData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("direct");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "direct"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DirectType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("entity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "entity"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
