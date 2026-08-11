/**
 * TextTypeProperties.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TextTypeProperties  implements java.io.Serializable {
    private java.lang.String color;  // attribute

    private org.apache.axis.types.PositiveInteger fontSize;  // attribute

    private java.lang.String fontName;  // attribute

    private com.safelayer.www.TWS.TextTypePropertiesEmbedFont embedFont;  // attribute

    private com.safelayer.www.TWS.TextTypePropertiesLatin1Encoding latin1Encoding;  // attribute

    public TextTypeProperties() {
    }

    public TextTypeProperties(
           java.lang.String color,
           org.apache.axis.types.PositiveInteger fontSize,
           java.lang.String fontName,
           com.safelayer.www.TWS.TextTypePropertiesEmbedFont embedFont,
           com.safelayer.www.TWS.TextTypePropertiesLatin1Encoding latin1Encoding) {
           this.color = color;
           this.fontSize = fontSize;
           this.fontName = fontName;
           this.embedFont = embedFont;
           this.latin1Encoding = latin1Encoding;
    }


    /**
     * Gets the color value for this TextTypeProperties.
     * 
     * @return color
     */
    public java.lang.String getColor() {
        return color;
    }


    /**
     * Sets the color value for this TextTypeProperties.
     * 
     * @param color
     */
    public void setColor(java.lang.String color) {
        this.color = color;
    }


    /**
     * Gets the fontSize value for this TextTypeProperties.
     * 
     * @return fontSize
     */
    public org.apache.axis.types.PositiveInteger getFontSize() {
        return fontSize;
    }


    /**
     * Sets the fontSize value for this TextTypeProperties.
     * 
     * @param fontSize
     */
    public void setFontSize(org.apache.axis.types.PositiveInteger fontSize) {
        this.fontSize = fontSize;
    }


    /**
     * Gets the fontName value for this TextTypeProperties.
     * 
     * @return fontName
     */
    public java.lang.String getFontName() {
        return fontName;
    }


    /**
     * Sets the fontName value for this TextTypeProperties.
     * 
     * @param fontName
     */
    public void setFontName(java.lang.String fontName) {
        this.fontName = fontName;
    }


    /**
     * Gets the embedFont value for this TextTypeProperties.
     * 
     * @return embedFont
     */
    public com.safelayer.www.TWS.TextTypePropertiesEmbedFont getEmbedFont() {
        return embedFont;
    }


    /**
     * Sets the embedFont value for this TextTypeProperties.
     * 
     * @param embedFont
     */
    public void setEmbedFont(com.safelayer.www.TWS.TextTypePropertiesEmbedFont embedFont) {
        this.embedFont = embedFont;
    }


    /**
     * Gets the latin1Encoding value for this TextTypeProperties.
     * 
     * @return latin1Encoding
     */
    public com.safelayer.www.TWS.TextTypePropertiesLatin1Encoding getLatin1Encoding() {
        return latin1Encoding;
    }


    /**
     * Sets the latin1Encoding value for this TextTypeProperties.
     * 
     * @param latin1Encoding
     */
    public void setLatin1Encoding(com.safelayer.www.TWS.TextTypePropertiesLatin1Encoding latin1Encoding) {
        this.latin1Encoding = latin1Encoding;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TextTypeProperties)) return false;
        TextTypeProperties other = (TextTypeProperties) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.color==null && other.getColor()==null) || 
             (this.color!=null &&
              this.color.equals(other.getColor()))) &&
            ((this.fontSize==null && other.getFontSize()==null) || 
             (this.fontSize!=null &&
              this.fontSize.equals(other.getFontSize()))) &&
            ((this.fontName==null && other.getFontName()==null) || 
             (this.fontName!=null &&
              this.fontName.equals(other.getFontName()))) &&
            ((this.embedFont==null && other.getEmbedFont()==null) || 
             (this.embedFont!=null &&
              this.embedFont.equals(other.getEmbedFont()))) &&
            ((this.latin1Encoding==null && other.getLatin1Encoding()==null) || 
             (this.latin1Encoding!=null &&
              this.latin1Encoding.equals(other.getLatin1Encoding())));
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
        if (getColor() != null) {
            _hashCode += getColor().hashCode();
        }
        if (getFontSize() != null) {
            _hashCode += getFontSize().hashCode();
        }
        if (getFontName() != null) {
            _hashCode += getFontName().hashCode();
        }
        if (getEmbedFont() != null) {
            _hashCode += getEmbedFont().hashCode();
        }
        if (getLatin1Encoding() != null) {
            _hashCode += getLatin1Encoding().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TextTypeProperties.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TextType>properties"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("color");
        attrField.setXmlName(new javax.xml.namespace.QName("", "color"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fontSize");
        attrField.setXmlName(new javax.xml.namespace.QName("", "fontSize"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "positiveInteger"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fontName");
        attrField.setXmlName(new javax.xml.namespace.QName("", "fontName"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("embedFont");
        attrField.setXmlName(new javax.xml.namespace.QName("", "embedFont"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>TextType>properties>embedFont"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("latin1Encoding");
        attrField.setXmlName(new javax.xml.namespace.QName("", "latin1Encoding"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>TextType>properties>latin1Encoding"));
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
