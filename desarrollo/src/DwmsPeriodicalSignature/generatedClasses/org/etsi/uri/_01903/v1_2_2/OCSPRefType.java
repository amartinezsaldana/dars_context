/**
 * OCSPRefType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class OCSPRefType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.OCSPIdentifierType OCSPIdentifier;

    private org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue;

    public OCSPRefType() {
    }

    public OCSPRefType(
           org.etsi.uri._01903.v1_2_2.OCSPIdentifierType OCSPIdentifier,
           org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue) {
           this.OCSPIdentifier = OCSPIdentifier;
           this.digestAlgAndValue = digestAlgAndValue;
    }


    /**
     * Gets the OCSPIdentifier value for this OCSPRefType.
     * 
     * @return OCSPIdentifier
     */
    public org.etsi.uri._01903.v1_2_2.OCSPIdentifierType getOCSPIdentifier() {
        return OCSPIdentifier;
    }


    /**
     * Sets the OCSPIdentifier value for this OCSPRefType.
     * 
     * @param OCSPIdentifier
     */
    public void setOCSPIdentifier(org.etsi.uri._01903.v1_2_2.OCSPIdentifierType OCSPIdentifier) {
        this.OCSPIdentifier = OCSPIdentifier;
    }


    /**
     * Gets the digestAlgAndValue value for this OCSPRefType.
     * 
     * @return digestAlgAndValue
     */
    public org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType getDigestAlgAndValue() {
        return digestAlgAndValue;
    }


    /**
     * Sets the digestAlgAndValue value for this OCSPRefType.
     * 
     * @param digestAlgAndValue
     */
    public void setDigestAlgAndValue(org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType digestAlgAndValue) {
        this.digestAlgAndValue = digestAlgAndValue;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof OCSPRefType)) return false;
        OCSPRefType other = (OCSPRefType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.OCSPIdentifier==null && other.getOCSPIdentifier()==null) || 
             (this.OCSPIdentifier!=null &&
              this.OCSPIdentifier.equals(other.getOCSPIdentifier()))) &&
            ((this.digestAlgAndValue==null && other.getDigestAlgAndValue()==null) || 
             (this.digestAlgAndValue!=null &&
              this.digestAlgAndValue.equals(other.getDigestAlgAndValue())));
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
        if (getOCSPIdentifier() != null) {
            _hashCode += getOCSPIdentifier().hashCode();
        }
        if (getDigestAlgAndValue() != null) {
            _hashCode += getDigestAlgAndValue().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(OCSPRefType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPRefType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("OCSPIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPIdentifierType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digestAlgAndValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValueType"));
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
