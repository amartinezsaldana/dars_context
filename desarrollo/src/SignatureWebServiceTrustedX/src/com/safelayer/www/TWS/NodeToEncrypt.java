/**
 * NodeToEncrypt.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class NodeToEncrypt  implements java.io.Serializable {
    private java.lang.String XPath;  // attribute

    private com.safelayer.www.TWS.NodeToEncryptFormat format;  // attribute

    public NodeToEncrypt() {
    }

    public NodeToEncrypt(
           java.lang.String XPath,
           com.safelayer.www.TWS.NodeToEncryptFormat format) {
           this.XPath = XPath;
           this.format = format;
    }


    /**
     * Gets the XPath value for this NodeToEncrypt.
     * 
     * @return XPath
     */
    public java.lang.String getXPath() {
        return XPath;
    }


    /**
     * Sets the XPath value for this NodeToEncrypt.
     * 
     * @param XPath
     */
    public void setXPath(java.lang.String XPath) {
        this.XPath = XPath;
    }


    /**
     * Gets the format value for this NodeToEncrypt.
     * 
     * @return format
     */
    public com.safelayer.www.TWS.NodeToEncryptFormat getFormat() {
        return format;
    }


    /**
     * Sets the format value for this NodeToEncrypt.
     * 
     * @param format
     */
    public void setFormat(com.safelayer.www.TWS.NodeToEncryptFormat format) {
        this.format = format;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof NodeToEncrypt)) return false;
        NodeToEncrypt other = (NodeToEncrypt) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.XPath==null && other.getXPath()==null) || 
             (this.XPath!=null &&
              this.XPath.equals(other.getXPath()))) &&
            ((this.format==null && other.getFormat()==null) || 
             (this.format!=null &&
              this.format.equals(other.getFormat())));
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
        if (getXPath() != null) {
            _hashCode += getXPath().hashCode();
        }
        if (getFormat() != null) {
            _hashCode += getFormat().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(NodeToEncrypt.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToEncrypt"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("XPath");
        attrField.setXmlName(new javax.xml.namespace.QName("", "XPath"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("format");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Format"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>NodeToEncrypt>Format"));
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
