/**
 * LogoutRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class LogoutRequestType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity;

    private java.lang.String assertionArtifact;

    private org.apache.axis.types.NCName assertionIDReference;

    private assertion._0._1.SAML.tc.names.oasis.AssertionType assertion;

    private org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0_xsd.SecurityTokenReferenceType securityTokenReference;

    public LogoutRequestType() {
    }

    public LogoutRequestType(
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity,
           java.lang.String assertionArtifact,
           org.apache.axis.types.NCName assertionIDReference,
           assertion._0._1.SAML.tc.names.oasis.AssertionType assertion,
           org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0_xsd.SecurityTokenReferenceType securityTokenReference) {
           this.entity = entity;
           this.assertionArtifact = assertionArtifact;
           this.assertionIDReference = assertionIDReference;
           this.assertion = assertion;
           this.securityTokenReference = securityTokenReference;
    }


    /**
     * Gets the entity value for this LogoutRequestType.
     * 
     * @return entity
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getEntity() {
        return entity;
    }


    /**
     * Sets the entity value for this LogoutRequestType.
     * 
     * @param entity
     */
    public void setEntity(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType entity) {
        this.entity = entity;
    }


    /**
     * Gets the assertionArtifact value for this LogoutRequestType.
     * 
     * @return assertionArtifact
     */
    public java.lang.String getAssertionArtifact() {
        return assertionArtifact;
    }


    /**
     * Sets the assertionArtifact value for this LogoutRequestType.
     * 
     * @param assertionArtifact
     */
    public void setAssertionArtifact(java.lang.String assertionArtifact) {
        this.assertionArtifact = assertionArtifact;
    }


    /**
     * Gets the assertionIDReference value for this LogoutRequestType.
     * 
     * @return assertionIDReference
     */
    public org.apache.axis.types.NCName getAssertionIDReference() {
        return assertionIDReference;
    }


    /**
     * Sets the assertionIDReference value for this LogoutRequestType.
     * 
     * @param assertionIDReference
     */
    public void setAssertionIDReference(org.apache.axis.types.NCName assertionIDReference) {
        this.assertionIDReference = assertionIDReference;
    }


    /**
     * Gets the assertion value for this LogoutRequestType.
     * 
     * @return assertion
     */
    public assertion._0._1.SAML.tc.names.oasis.AssertionType getAssertion() {
        return assertion;
    }


    /**
     * Sets the assertion value for this LogoutRequestType.
     * 
     * @param assertion
     */
    public void setAssertion(assertion._0._1.SAML.tc.names.oasis.AssertionType assertion) {
        this.assertion = assertion;
    }


    /**
     * Gets the securityTokenReference value for this LogoutRequestType.
     * 
     * @return securityTokenReference
     */
    public org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0_xsd.SecurityTokenReferenceType getSecurityTokenReference() {
        return securityTokenReference;
    }


    /**
     * Sets the securityTokenReference value for this LogoutRequestType.
     * 
     * @param securityTokenReference
     */
    public void setSecurityTokenReference(org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0_xsd.SecurityTokenReferenceType securityTokenReference) {
        this.securityTokenReference = securityTokenReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof LogoutRequestType)) return false;
        LogoutRequestType other = (LogoutRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.entity==null && other.getEntity()==null) || 
             (this.entity!=null &&
              this.entity.equals(other.getEntity()))) &&
            ((this.assertionArtifact==null && other.getAssertionArtifact()==null) || 
             (this.assertionArtifact!=null &&
              this.assertionArtifact.equals(other.getAssertionArtifact()))) &&
            ((this.assertionIDReference==null && other.getAssertionIDReference()==null) || 
             (this.assertionIDReference!=null &&
              this.assertionIDReference.equals(other.getAssertionIDReference()))) &&
            ((this.assertion==null && other.getAssertion()==null) || 
             (this.assertion!=null &&
              this.assertion.equals(other.getAssertion()))) &&
            ((this.securityTokenReference==null && other.getSecurityTokenReference()==null) || 
             (this.securityTokenReference!=null &&
              this.securityTokenReference.equals(other.getSecurityTokenReference())));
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
        if (getEntity() != null) {
            _hashCode += getEntity().hashCode();
        }
        if (getAssertionArtifact() != null) {
            _hashCode += getAssertionArtifact().hashCode();
        }
        if (getAssertionIDReference() != null) {
            _hashCode += getAssertionIDReference().hashCode();
        }
        if (getAssertion() != null) {
            _hashCode += getAssertion().hashCode();
        }
        if (getSecurityTokenReference() != null) {
            _hashCode += getSecurityTokenReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(LogoutRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "LogoutRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("entity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "entity"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertionArtifact");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AssertionArtifact"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertionIDReference");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionIDReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "NCName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertion");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Assertion"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("securityTokenReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "SecurityTokenReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd", "SecurityTokenReferenceType"));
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
