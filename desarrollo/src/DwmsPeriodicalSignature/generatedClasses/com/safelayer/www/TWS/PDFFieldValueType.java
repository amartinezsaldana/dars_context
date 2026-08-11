/**
 * PDFFieldValueType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class PDFFieldValueType  implements java.io.Serializable {
    private java.lang.String name;  // attribute

    private boolean signed;  // attribute

    private java.math.BigInteger certifiedlevel;  // attribute

    public PDFFieldValueType() {
    }

    public PDFFieldValueType(
           java.lang.String name,
           boolean signed,
           java.math.BigInteger certifiedlevel) {
           this.name = name;
           this.signed = signed;
           this.certifiedlevel = certifiedlevel;
    }


    /**
     * Gets the name value for this PDFFieldValueType.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this PDFFieldValueType.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the signed value for this PDFFieldValueType.
     * 
     * @return signed
     */
    public boolean isSigned() {
        return signed;
    }


    /**
     * Sets the signed value for this PDFFieldValueType.
     * 
     * @param signed
     */
    public void setSigned(boolean signed) {
        this.signed = signed;
    }


    /**
     * Gets the certifiedlevel value for this PDFFieldValueType.
     * 
     * @return certifiedlevel
     */
    public java.math.BigInteger getCertifiedlevel() {
        return certifiedlevel;
    }


    /**
     * Sets the certifiedlevel value for this PDFFieldValueType.
     * 
     * @param certifiedlevel
     */
    public void setCertifiedlevel(java.math.BigInteger certifiedlevel) {
        this.certifiedlevel = certifiedlevel;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PDFFieldValueType)) return false;
        PDFFieldValueType other = (PDFFieldValueType) obj;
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
            this.signed == other.isSigned() &&
            ((this.certifiedlevel==null && other.getCertifiedlevel()==null) || 
             (this.certifiedlevel!=null &&
              this.certifiedlevel.equals(other.getCertifiedlevel())));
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
        _hashCode += (isSigned() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getCertifiedlevel() != null) {
            _hashCode += getCertifiedlevel().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PDFFieldValueType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PDFFieldValueType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("signed");
        attrField.setXmlName(new javax.xml.namespace.QName("", "signed"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("certifiedlevel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "certifiedlevel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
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
