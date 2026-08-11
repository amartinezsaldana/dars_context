/**
 * TwsEPWriteArg.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TwsEPWriteArg  implements java.io.Serializable {
    private com.safelayer.www.TWS.TwsEPData data;

    private java.lang.String xpath;  // attribute

    public TwsEPWriteArg() {
    }

    public TwsEPWriteArg(
           com.safelayer.www.TWS.TwsEPData data,
           java.lang.String xpath) {
           this.data = data;
           this.xpath = xpath;
    }


    /**
     * Gets the data value for this TwsEPWriteArg.
     * 
     * @return data
     */
    public com.safelayer.www.TWS.TwsEPData getData() {
        return data;
    }


    /**
     * Sets the data value for this TwsEPWriteArg.
     * 
     * @param data
     */
    public void setData(com.safelayer.www.TWS.TwsEPData data) {
        this.data = data;
    }


    /**
     * Gets the xpath value for this TwsEPWriteArg.
     * 
     * @return xpath
     */
    public java.lang.String getXpath() {
        return xpath;
    }


    /**
     * Sets the xpath value for this TwsEPWriteArg.
     * 
     * @param xpath
     */
    public void setXpath(java.lang.String xpath) {
        this.xpath = xpath;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TwsEPWriteArg)) return false;
        TwsEPWriteArg other = (TwsEPWriteArg) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.data==null && other.getData()==null) || 
             (this.data!=null &&
              this.data.equals(other.getData()))) &&
            ((this.xpath==null && other.getXpath()==null) || 
             (this.xpath!=null &&
              this.xpath.equals(other.getXpath())));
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
        if (getData() != null) {
            _hashCode += getData().hashCode();
        }
        if (getXpath() != null) {
            _hashCode += getXpath().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TwsEPWriteArg.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPWriteArg"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("xpath");
        attrField.setXmlName(new javax.xml.namespace.QName("", "xpath"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("data");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "data"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPData"));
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
