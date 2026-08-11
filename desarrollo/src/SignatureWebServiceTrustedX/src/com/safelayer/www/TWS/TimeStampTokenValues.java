/**
 * TimeStampTokenValues.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TimeStampTokenValues  implements java.io.Serializable {
    private com.safelayer.www.TWS.Base64Binary[] RFC3161TimeStampTokenValues;

    public TimeStampTokenValues() {
    }

    public TimeStampTokenValues(
           com.safelayer.www.TWS.Base64Binary[] RFC3161TimeStampTokenValues) {
           this.RFC3161TimeStampTokenValues = RFC3161TimeStampTokenValues;
    }


    /**
     * Gets the RFC3161TimeStampTokenValues value for this TimeStampTokenValues.
     * 
     * @return RFC3161TimeStampTokenValues
     */
    public com.safelayer.www.TWS.Base64Binary[] getRFC3161TimeStampTokenValues() {
        return RFC3161TimeStampTokenValues;
    }


    /**
     * Sets the RFC3161TimeStampTokenValues value for this TimeStampTokenValues.
     * 
     * @param RFC3161TimeStampTokenValues
     */
    public void setRFC3161TimeStampTokenValues(com.safelayer.www.TWS.Base64Binary[] RFC3161TimeStampTokenValues) {
        this.RFC3161TimeStampTokenValues = RFC3161TimeStampTokenValues;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TimeStampTokenValues)) return false;
        TimeStampTokenValues other = (TimeStampTokenValues) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.RFC3161TimeStampTokenValues==null && other.getRFC3161TimeStampTokenValues()==null) || 
             (this.RFC3161TimeStampTokenValues!=null &&
              java.util.Arrays.equals(this.RFC3161TimeStampTokenValues, other.getRFC3161TimeStampTokenValues())));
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
        if (getRFC3161TimeStampTokenValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRFC3161TimeStampTokenValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRFC3161TimeStampTokenValues(), i);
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
        new org.apache.axis.description.TypeDesc(TimeStampTokenValues.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampTokenValues"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("RFC3161TimeStampTokenValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RFC3161TimeStampTokenValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RFC3161TimeStampTokenValue"));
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
