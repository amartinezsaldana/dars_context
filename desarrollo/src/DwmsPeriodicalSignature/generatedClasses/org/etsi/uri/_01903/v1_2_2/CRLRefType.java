/**
 * CRLRefType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class CRLRefType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue;

    private org.etsi.uri._01903.v1_2_2.CRLIdentifierType CRLIdentifier;

    public CRLRefType() {
    }

    public CRLRefType(
           org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue,
           org.etsi.uri._01903.v1_2_2.CRLIdentifierType CRLIdentifier) {
           this.digestAlgAndValue = digestAlgAndValue;
           this.CRLIdentifier = CRLIdentifier;
    }


    /**
     * Gets the digestAlgAndValue value for this CRLRefType.
     * 
     * @return digestAlgAndValue
     */
    public org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType getDigestAlgAndValue() {
        return digestAlgAndValue;
    }


    /**
     * Sets the digestAlgAndValue value for this CRLRefType.
     * 
     * @param digestAlgAndValue
     */
    public void setDigestAlgAndValue(org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue) {
        this.digestAlgAndValue = digestAlgAndValue;
    }


    /**
     * Gets the CRLIdentifier value for this CRLRefType.
     * 
     * @return CRLIdentifier
     */
    public org.etsi.uri._01903.v1_2_2.CRLIdentifierType getCRLIdentifier() {
        return CRLIdentifier;
    }


    /**
     * Sets the CRLIdentifier value for this CRLRefType.
     * 
     * @param CRLIdentifier
     */
    public void setCRLIdentifier(org.etsi.uri._01903.v1_2_2.CRLIdentifierType CRLIdentifier) {
        this.CRLIdentifier = CRLIdentifier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CRLRefType)) return false;
        CRLRefType other = (CRLRefType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.digestAlgAndValue==null && other.getDigestAlgAndValue()==null) || 
             (this.digestAlgAndValue!=null &&
              this.digestAlgAndValue.equals(other.getDigestAlgAndValue()))) &&
            ((this.CRLIdentifier==null && other.getCRLIdentifier()==null) || 
             (this.CRLIdentifier!=null &&
              this.CRLIdentifier.equals(other.getCRLIdentifier())));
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
        if (getDigestAlgAndValue() != null) {
            _hashCode += getDigestAlgAndValue().hashCode();
        }
        if (getCRLIdentifier() != null) {
            _hashCode += getCRLIdentifier().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CRLRefType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLRefType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digestAlgAndValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValueType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CRLIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLIdentifierType"));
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
