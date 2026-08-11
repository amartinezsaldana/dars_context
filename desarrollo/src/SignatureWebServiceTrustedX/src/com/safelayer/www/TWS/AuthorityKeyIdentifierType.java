/**
 * AuthorityKeyIdentifierType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AuthorityKeyIdentifierType  implements java.io.Serializable {
    private java.lang.String issuer;

    private byte[] serialNumber;

    private byte[] keyIdentifier;

    private boolean binary;  // attribute

    public AuthorityKeyIdentifierType() {
    }

    public AuthorityKeyIdentifierType(
           java.lang.String issuer,
           byte[] serialNumber,
           byte[] keyIdentifier,
           boolean binary) {
           this.issuer = issuer;
           this.serialNumber = serialNumber;
           this.keyIdentifier = keyIdentifier;
           this.binary = binary;
    }


    /**
     * Gets the issuer value for this AuthorityKeyIdentifierType.
     * 
     * @return issuer
     */
    public java.lang.String getIssuer() {
        return issuer;
    }


    /**
     * Sets the issuer value for this AuthorityKeyIdentifierType.
     * 
     * @param issuer
     */
    public void setIssuer(java.lang.String issuer) {
        this.issuer = issuer;
    }


    /**
     * Gets the serialNumber value for this AuthorityKeyIdentifierType.
     * 
     * @return serialNumber
     */
    public byte[] getSerialNumber() {
        return serialNumber;
    }


    /**
     * Sets the serialNumber value for this AuthorityKeyIdentifierType.
     * 
     * @param serialNumber
     */
    public void setSerialNumber(byte[] serialNumber) {
        this.serialNumber = serialNumber;
    }


    /**
     * Gets the keyIdentifier value for this AuthorityKeyIdentifierType.
     * 
     * @return keyIdentifier
     */
    public byte[] getKeyIdentifier() {
        return keyIdentifier;
    }


    /**
     * Sets the keyIdentifier value for this AuthorityKeyIdentifierType.
     * 
     * @param keyIdentifier
     */
    public void setKeyIdentifier(byte[] keyIdentifier) {
        this.keyIdentifier = keyIdentifier;
    }


    /**
     * Gets the binary value for this AuthorityKeyIdentifierType.
     * 
     * @return binary
     */
    public boolean isBinary() {
        return binary;
    }


    /**
     * Sets the binary value for this AuthorityKeyIdentifierType.
     * 
     * @param binary
     */
    public void setBinary(boolean binary) {
        this.binary = binary;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthorityKeyIdentifierType)) return false;
        AuthorityKeyIdentifierType other = (AuthorityKeyIdentifierType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.issuer==null && other.getIssuer()==null) || 
             (this.issuer!=null &&
              this.issuer.equals(other.getIssuer()))) &&
            ((this.serialNumber==null && other.getSerialNumber()==null) || 
             (this.serialNumber!=null &&
              java.util.Arrays.equals(this.serialNumber, other.getSerialNumber()))) &&
            ((this.keyIdentifier==null && other.getKeyIdentifier()==null) || 
             (this.keyIdentifier!=null &&
              java.util.Arrays.equals(this.keyIdentifier, other.getKeyIdentifier()))) &&
            this.binary == other.isBinary();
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
        if (getIssuer() != null) {
            _hashCode += getIssuer().hashCode();
        }
        if (getSerialNumber() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSerialNumber());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSerialNumber(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getKeyIdentifier() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyIdentifier());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyIdentifier(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isBinary() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthorityKeyIdentifierType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authorityKeyIdentifierType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("binary");
        attrField.setXmlName(new javax.xml.namespace.QName("", "binary"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serialNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "serialNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "keyIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "hexBinary"));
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
