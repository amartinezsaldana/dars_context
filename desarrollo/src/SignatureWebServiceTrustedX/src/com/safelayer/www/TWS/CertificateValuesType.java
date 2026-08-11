/**
 * CertificateValuesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertificateValuesType  implements java.io.Serializable {
    private com.safelayer.www.TWS.Base64Binary[] encodedValues;

    private com.safelayer.www.TWS.CertificateType[] certificateList;

    public CertificateValuesType() {
    }

    public CertificateValuesType(
           com.safelayer.www.TWS.Base64Binary[] encodedValues,
           com.safelayer.www.TWS.CertificateType[] certificateList) {
           this.encodedValues = encodedValues;
           this.certificateList = certificateList;
    }


    /**
     * Gets the encodedValues value for this CertificateValuesType.
     * 
     * @return encodedValues
     */
    public com.safelayer.www.TWS.Base64Binary[] getEncodedValues() {
        return encodedValues;
    }


    /**
     * Sets the encodedValues value for this CertificateValuesType.
     * 
     * @param encodedValues
     */
    public void setEncodedValues(com.safelayer.www.TWS.Base64Binary[] encodedValues) {
        this.encodedValues = encodedValues;
    }


    /**
     * Gets the certificateList value for this CertificateValuesType.
     * 
     * @return certificateList
     */
    public com.safelayer.www.TWS.CertificateType[] getCertificateList() {
        return certificateList;
    }


    /**
     * Sets the certificateList value for this CertificateValuesType.
     * 
     * @param certificateList
     */
    public void setCertificateList(com.safelayer.www.TWS.CertificateType[] certificateList) {
        this.certificateList = certificateList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertificateValuesType)) return false;
        CertificateValuesType other = (CertificateValuesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.encodedValues==null && other.getEncodedValues()==null) || 
             (this.encodedValues!=null &&
              java.util.Arrays.equals(this.encodedValues, other.getEncodedValues()))) &&
            ((this.certificateList==null && other.getCertificateList()==null) || 
             (this.certificateList!=null &&
              java.util.Arrays.equals(this.certificateList, other.getCertificateList())));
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
        if (getEncodedValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEncodedValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEncodedValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCertificateList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCertificateList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCertificateList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertificateValuesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encodedValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncodedValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncapsulatedX509Certificate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificate"));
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
