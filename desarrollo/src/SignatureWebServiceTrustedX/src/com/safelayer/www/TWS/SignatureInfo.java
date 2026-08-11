/**
 * SignatureInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureInfo  implements java.io.Serializable {
    private com.safelayer.www.TWS.SignatureAlgorithmUrnType algorithm;

    private java.math.BigInteger keyLength;

    public SignatureInfo() {
    }

    public SignatureInfo(
           com.safelayer.www.TWS.SignatureAlgorithmUrnType algorithm,
           java.math.BigInteger keyLength) {
           this.algorithm = algorithm;
           this.keyLength = keyLength;
    }


    /**
     * Gets the algorithm value for this SignatureInfo.
     * 
     * @return algorithm
     */
    public com.safelayer.www.TWS.SignatureAlgorithmUrnType getAlgorithm() {
        return algorithm;
    }


    /**
     * Sets the algorithm value for this SignatureInfo.
     * 
     * @param algorithm
     */
    public void setAlgorithm(com.safelayer.www.TWS.SignatureAlgorithmUrnType algorithm) {
        this.algorithm = algorithm;
    }


    /**
     * Gets the keyLength value for this SignatureInfo.
     * 
     * @return keyLength
     */
    public java.math.BigInteger getKeyLength() {
        return keyLength;
    }


    /**
     * Sets the keyLength value for this SignatureInfo.
     * 
     * @param keyLength
     */
    public void setKeyLength(java.math.BigInteger keyLength) {
        this.keyLength = keyLength;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignatureInfo)) return false;
        SignatureInfo other = (SignatureInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.algorithm==null && other.getAlgorithm()==null) || 
             (this.algorithm!=null &&
              this.algorithm.equals(other.getAlgorithm()))) &&
            ((this.keyLength==null && other.getKeyLength()==null) || 
             (this.keyLength!=null &&
              this.keyLength.equals(other.getKeyLength())));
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
        if (getAlgorithm() != null) {
            _hashCode += getAlgorithm().hashCode();
        }
        if (getKeyLength() != null) {
            _hashCode += getKeyLength().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignatureInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("algorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Algorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAlgorithmUrnType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyLength");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyLength"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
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
