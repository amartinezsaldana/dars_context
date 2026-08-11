/**
 * TimeStampValueTypeTSACertChain.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TimeStampValueTypeTSACertChain  implements java.io.Serializable {
    private com.safelayer.www.TWS.CertificateValuesType certificateValues;

    public TimeStampValueTypeTSACertChain() {
    }

    public TimeStampValueTypeTSACertChain(
           com.safelayer.www.TWS.CertificateValuesType certificateValues) {
           this.certificateValues = certificateValues;
    }


    /**
     * Gets the certificateValues value for this TimeStampValueTypeTSACertChain.
     * 
     * @return certificateValues
     */
    public com.safelayer.www.TWS.CertificateValuesType getCertificateValues() {
        return certificateValues;
    }


    /**
     * Sets the certificateValues value for this TimeStampValueTypeTSACertChain.
     * 
     * @param certificateValues
     */
    public void setCertificateValues(com.safelayer.www.TWS.CertificateValuesType certificateValues) {
        this.certificateValues = certificateValues;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TimeStampValueTypeTSACertChain)) return false;
        TimeStampValueTypeTSACertChain other = (TimeStampValueTypeTSACertChain) obj;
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
              this.certificateValues.equals(other.getCertificateValues())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TimeStampValueTypeTSACertChain.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACertChain"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType"));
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
