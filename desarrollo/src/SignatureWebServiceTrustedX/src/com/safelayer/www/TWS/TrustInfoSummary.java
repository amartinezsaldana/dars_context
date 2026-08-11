/**
 * TrustInfoSummary.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TrustInfoSummary  implements java.io.Serializable {
    private java.math.BigInteger trustLevel;  // attribute

    public TrustInfoSummary() {
    }

    public TrustInfoSummary(
           java.math.BigInteger trustLevel) {
           this.trustLevel = trustLevel;
    }


    /**
     * Gets the trustLevel value for this TrustInfoSummary.
     * 
     * @return trustLevel
     */
    public java.math.BigInteger getTrustLevel() {
        return trustLevel;
    }


    /**
     * Sets the trustLevel value for this TrustInfoSummary.
     * 
     * @param trustLevel
     */
    public void setTrustLevel(java.math.BigInteger trustLevel) {
        this.trustLevel = trustLevel;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TrustInfoSummary)) return false;
        TrustInfoSummary other = (TrustInfoSummary) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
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
        if (getTrustLevel() != null) {
            _hashCode += getTrustLevel().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TrustInfoSummary.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfoSummary"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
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
