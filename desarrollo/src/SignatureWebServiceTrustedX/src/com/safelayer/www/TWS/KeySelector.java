/**
 * KeySelector.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class KeySelector  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType name;

    private java.lang.String keyUsage;

    private java.lang.String extKeyUsage;

    public KeySelector() {
    }

    public KeySelector(
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType name,
           java.lang.String keyUsage,
           java.lang.String extKeyUsage) {
           this.name = name;
           this.keyUsage = keyUsage;
           this.extKeyUsage = extKeyUsage;
    }


    /**
     * Gets the name value for this KeySelector.
     * 
     * @return name
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getName() {
        return name;
    }


    /**
     * Sets the name value for this KeySelector.
     * 
     * @param name
     */
    public void setName(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType name) {
        this.name = name;
    }


    /**
     * Gets the keyUsage value for this KeySelector.
     * 
     * @return keyUsage
     */
    public java.lang.String getKeyUsage() {
        return keyUsage;
    }


    /**
     * Sets the keyUsage value for this KeySelector.
     * 
     * @param keyUsage
     */
    public void setKeyUsage(java.lang.String keyUsage) {
        this.keyUsage = keyUsage;
    }


    /**
     * Gets the extKeyUsage value for this KeySelector.
     * 
     * @return extKeyUsage
     */
    public java.lang.String getExtKeyUsage() {
        return extKeyUsage;
    }


    /**
     * Sets the extKeyUsage value for this KeySelector.
     * 
     * @param extKeyUsage
     */
    public void setExtKeyUsage(java.lang.String extKeyUsage) {
        this.extKeyUsage = extKeyUsage;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof KeySelector)) return false;
        KeySelector other = (KeySelector) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.keyUsage==null && other.getKeyUsage()==null) || 
             (this.keyUsage!=null &&
              this.keyUsage.equals(other.getKeyUsage()))) &&
            ((this.extKeyUsage==null && other.getExtKeyUsage()==null) || 
             (this.extKeyUsage!=null &&
              this.extKeyUsage.equals(other.getExtKeyUsage())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getKeyUsage() != null) {
            _hashCode += getKeyUsage().hashCode();
        }
        if (getExtKeyUsage() != null) {
            _hashCode += getExtKeyUsage().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(KeySelector.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeySelector"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extKeyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExtKeyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
