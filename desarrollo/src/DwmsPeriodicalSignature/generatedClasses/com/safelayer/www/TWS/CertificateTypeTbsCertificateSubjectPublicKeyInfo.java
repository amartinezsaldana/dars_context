/**
 * CertificateTypeTbsCertificateSubjectPublicKeyInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertificateTypeTbsCertificateSubjectPublicKeyInfo  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.KeyValueType subjectPublicKey;

    private java.lang.String type;  // attribute

    public CertificateTypeTbsCertificateSubjectPublicKeyInfo() {
    }

    public CertificateTypeTbsCertificateSubjectPublicKeyInfo(
           org.w3.www._2000._09.xmldsig.KeyValueType subjectPublicKey,
           java.lang.String type) {
           this.subjectPublicKey = subjectPublicKey;
           this.type = type;
    }


    /**
     * Gets the subjectPublicKey value for this CertificateTypeTbsCertificateSubjectPublicKeyInfo.
     * 
     * @return subjectPublicKey
     */
    public org.w3.www._2000._09.xmldsig.KeyValueType getSubjectPublicKey() {
        return subjectPublicKey;
    }


    /**
     * Sets the subjectPublicKey value for this CertificateTypeTbsCertificateSubjectPublicKeyInfo.
     * 
     * @param subjectPublicKey
     */
    public void setSubjectPublicKey(org.w3.www._2000._09.xmldsig.KeyValueType subjectPublicKey) {
        this.subjectPublicKey = subjectPublicKey;
    }


    /**
     * Gets the type value for this CertificateTypeTbsCertificateSubjectPublicKeyInfo.
     * 
     * @return type
     */
    public java.lang.String getType() {
        return type;
    }


    /**
     * Sets the type value for this CertificateTypeTbsCertificateSubjectPublicKeyInfo.
     * 
     * @param type
     */
    public void setType(java.lang.String type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertificateTypeTbsCertificateSubjectPublicKeyInfo)) return false;
        CertificateTypeTbsCertificateSubjectPublicKeyInfo other = (CertificateTypeTbsCertificateSubjectPublicKeyInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.subjectPublicKey==null && other.getSubjectPublicKey()==null) || 
             (this.subjectPublicKey!=null &&
              this.subjectPublicKey.equals(other.getSubjectPublicKey()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getSubjectPublicKey() != null) {
            _hashCode += getSubjectPublicKey().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertificateTypeTbsCertificateSubjectPublicKeyInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>certificateType>tbsCertificate>subjectPublicKeyInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectPublicKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectPublicKey"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyValueType"));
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
