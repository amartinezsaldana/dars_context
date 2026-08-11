/**
 * BasicOCSPResponseTypeTbsResponseDataResponderID.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class BasicOCSPResponseTypeTbsResponseDataResponderID  implements java.io.Serializable {
    private java.lang.String name;

    private byte[] keyHash;

    public BasicOCSPResponseTypeTbsResponseDataResponderID() {
    }

    public BasicOCSPResponseTypeTbsResponseDataResponderID(
           java.lang.String name,
           byte[] keyHash) {
           this.name = name;
           this.keyHash = keyHash;
    }


    /**
     * Gets the name value for this BasicOCSPResponseTypeTbsResponseDataResponderID.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this BasicOCSPResponseTypeTbsResponseDataResponderID.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the keyHash value for this BasicOCSPResponseTypeTbsResponseDataResponderID.
     * 
     * @return keyHash
     */
    public byte[] getKeyHash() {
        return keyHash;
    }


    /**
     * Sets the keyHash value for this BasicOCSPResponseTypeTbsResponseDataResponderID.
     * 
     * @param keyHash
     */
    public void setKeyHash(byte[] keyHash) {
        this.keyHash = keyHash;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BasicOCSPResponseTypeTbsResponseDataResponderID)) return false;
        BasicOCSPResponseTypeTbsResponseDataResponderID other = (BasicOCSPResponseTypeTbsResponseDataResponderID) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.keyHash==null && other.getKeyHash()==null) || 
             (this.keyHash!=null &&
              java.util.Arrays.equals(this.keyHash, other.getKeyHash())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getKeyHash() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyHash());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyHash(), i);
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
        new org.apache.axis.description.TypeDesc(BasicOCSPResponseTypeTbsResponseDataResponderID.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>BasicOCSPResponseType>tbsResponseData>responderID"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "keyHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "hexBinary"));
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
