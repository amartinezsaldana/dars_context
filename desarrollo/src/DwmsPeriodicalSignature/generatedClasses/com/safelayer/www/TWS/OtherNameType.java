/**
 * OtherNameType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class OtherNameType  implements java.io.Serializable {
    private java.lang.String type_id;

    private com.safelayer.www.TWS.OtherNameTypeValue value;

    public OtherNameType() {
    }

    public OtherNameType(
           java.lang.String type_id,
           com.safelayer.www.TWS.OtherNameTypeValue value) {
           this.type_id = type_id;
           this.value = value;
    }


    /**
     * Gets the type_id value for this OtherNameType.
     * 
     * @return type_id
     */
    public java.lang.String getType_id() {
        return type_id;
    }


    /**
     * Sets the type_id value for this OtherNameType.
     * 
     * @param type_id
     */
    public void setType_id(java.lang.String type_id) {
        this.type_id = type_id;
    }


    /**
     * Gets the value value for this OtherNameType.
     * 
     * @return value
     */
    public com.safelayer.www.TWS.OtherNameTypeValue getValue() {
        return value;
    }


    /**
     * Sets the value value for this OtherNameType.
     * 
     * @param value
     */
    public void setValue(com.safelayer.www.TWS.OtherNameTypeValue value) {
        this.value = value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof OtherNameType)) return false;
        OtherNameType other = (OtherNameType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.type_id==null && other.getType_id()==null) || 
             (this.type_id!=null &&
              this.type_id.equals(other.getType_id()))) &&
            ((this.value==null && other.getValue()==null) || 
             (this.value!=null &&
              this.value.equals(other.getValue())));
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
        if (getType_id() != null) {
            _hashCode += getType_id().hashCode();
        }
        if (getValue() != null) {
            _hashCode += getValue().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(OtherNameType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "otherNameType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type_id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "type_id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("value");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "value"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">otherNameType>value"));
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
