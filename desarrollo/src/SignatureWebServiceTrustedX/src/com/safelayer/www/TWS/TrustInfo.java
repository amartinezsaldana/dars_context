/**
 * TrustInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TrustInfo  implements java.io.Serializable {
    private java.lang.String trustLabel;  // attribute

    private java.math.BigInteger trustLevel;  // attribute

    public TrustInfo() {
    }

    public TrustInfo(
           java.lang.String trustLabel,
           java.math.BigInteger trustLevel) {
           this.trustLabel = trustLabel;
           this.trustLevel = trustLevel;
    }


    /**
     * Gets the trustLabel value for this TrustInfo.
     * 
     * @return trustLabel
     */
    public java.lang.String getTrustLabel() {
        return trustLabel;
    }


    /**
     * Sets the trustLabel value for this TrustInfo.
     * 
     * @param trustLabel
     */
    public void setTrustLabel(java.lang.String trustLabel) {
        this.trustLabel = trustLabel;
    }


    /**
     * Gets the trustLevel value for this TrustInfo.
     * 
     * @return trustLevel
     */
    public java.math.BigInteger getTrustLevel() {
        return trustLevel;
    }


    /**
     * Sets the trustLevel value for this TrustInfo.
     * 
     * @param trustLevel
     */
    public void setTrustLevel(java.math.BigInteger trustLevel) {
        this.trustLevel = trustLevel;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TrustInfo)) return false;
        TrustInfo other = (TrustInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.trustLabel==null && other.getTrustLabel()==null) || 
             (this.trustLabel!=null &&
              this.trustLabel.equals(other.getTrustLabel()))) &&
            ((this.trustLevel==null && other.getTrustLevel()==null) || 
             (this.trustLevel!=null &&
              this.trustLevel.equals(other.getTrustLevel())));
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
        if (getTrustLabel() != null) {
            _hashCode += getTrustLabel().hashCode();
        }
        if (getTrustLevel() != null) {
            _hashCode += getTrustLevel().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TrustInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("trustLabel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TrustLabel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("trustLevel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TrustLevel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "trustLevelType"));
        typeDesc.addFieldDesc(attrField);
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
