/**
 * SingleCertInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SingleCertInfo  implements java.io.Serializable {
    private com.safelayer.www.TWS.CertificateValuesType certificateValues;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues;

    public SingleCertInfo() {
    }

    public SingleCertInfo(
           com.safelayer.www.TWS.CertificateValuesType certificateValues,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues) {
           this.certificateValues = certificateValues;
           this.revocationValues = revocationValues;
    }


    /**
     * Gets the certificateValues value for this SingleCertInfo.
     * 
     * @return certificateValues
     */
    public com.safelayer.www.TWS.CertificateValuesType getCertificateValues() {
        return certificateValues;
    }


    /**
     * Sets the certificateValues value for this SingleCertInfo.
     * 
     * @param certificateValues
     */
    public void setCertificateValues(com.safelayer.www.TWS.CertificateValuesType certificateValues) {
        this.certificateValues = certificateValues;
    }


    /**
     * Gets the revocationValues value for this SingleCertInfo.
     * 
     * @return revocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getRevocationValues() {
        return revocationValues;
    }


    /**
     * Sets the revocationValues value for this SingleCertInfo.
     * 
     * @param revocationValues
     */
    public void setRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues) {
        this.revocationValues = revocationValues;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SingleCertInfo)) return false;
        SingleCertInfo other = (SingleCertInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certificateValues==null && other.getCertificateValues()==null) || 
             (this.certificateValues!=null &&
              this.certificateValues.equals(other.getCertificateValues()))) &&
            ((this.revocationValues==null && other.getRevocationValues()==null) || 
             (this.revocationValues!=null &&
              this.revocationValues.equals(other.getRevocationValues())));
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
        if (getCertificateValues() != null) {
            _hashCode += getCertificateValues().hashCode();
        }
        if (getRevocationValues() != null) {
            _hashCode += getRevocationValues().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SingleCertInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleCertInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType"));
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
