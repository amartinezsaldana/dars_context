/**
 * PdfSignatureInfoType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class PdfSignatureInfoType  implements java.io.Serializable {
    private com.safelayer.www.TWS.PdfAttributesType pdfAttributes;

    private com.safelayer.www.TWS.AppearanceType appearance;

    private java.lang.String name;  // attribute

    private java.math.BigInteger order;  // attribute

    public PdfSignatureInfoType() {
    }

    public PdfSignatureInfoType(
           com.safelayer.www.TWS.PdfAttributesType pdfAttributes,
           com.safelayer.www.TWS.AppearanceType appearance,
           java.lang.String name,
           java.math.BigInteger order) {
           this.pdfAttributes = pdfAttributes;
           this.appearance = appearance;
           this.name = name;
           this.order = order;
    }


    /**
     * Gets the pdfAttributes value for this PdfSignatureInfoType.
     * 
     * @return pdfAttributes
     */
    public com.safelayer.www.TWS.PdfAttributesType getPdfAttributes() {
        return pdfAttributes;
    }


    /**
     * Sets the pdfAttributes value for this PdfSignatureInfoType.
     * 
     * @param pdfAttributes
     */
    public void setPdfAttributes(com.safelayer.www.TWS.PdfAttributesType pdfAttributes) {
        this.pdfAttributes = pdfAttributes;
    }


    /**
     * Gets the appearance value for this PdfSignatureInfoType.
     * 
     * @return appearance
     */
    public com.safelayer.www.TWS.AppearanceType getAppearance() {
        return appearance;
    }


    /**
     * Sets the appearance value for this PdfSignatureInfoType.
     * 
     * @param appearance
     */
    public void setAppearance(com.safelayer.www.TWS.AppearanceType appearance) {
        this.appearance = appearance;
    }


    /**
     * Gets the name value for this PdfSignatureInfoType.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this PdfSignatureInfoType.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the order value for this PdfSignatureInfoType.
     * 
     * @return order
     */
    public java.math.BigInteger getOrder() {
        return order;
    }


    /**
     * Sets the order value for this PdfSignatureInfoType.
     * 
     * @param order
     */
    public void setOrder(java.math.BigInteger order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PdfSignatureInfoType)) return false;
        PdfSignatureInfoType other = (PdfSignatureInfoType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.pdfAttributes==null && other.getPdfAttributes()==null) || 
             (this.pdfAttributes!=null &&
              this.pdfAttributes.equals(other.getPdfAttributes()))) &&
            ((this.appearance==null && other.getAppearance()==null) || 
             (this.appearance!=null &&
              this.appearance.equals(other.getAppearance()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.order==null && other.getOrder()==null) || 
             (this.order!=null &&
              this.order.equals(other.getOrder())));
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
        if (getPdfAttributes() != null) {
            _hashCode += getPdfAttributes().hashCode();
        }
        if (getAppearance() != null) {
            _hashCode += getAppearance().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getOrder() != null) {
            _hashCode += getOrder().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PdfSignatureInfoType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfSignatureInfoType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pdfAttributes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfAttributes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfAttributesType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("appearance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Appearance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AppearanceType"));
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
