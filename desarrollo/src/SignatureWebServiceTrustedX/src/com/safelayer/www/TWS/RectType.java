/**
 * RectType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RectType  implements java.io.Serializable {
    private org.apache.axis.types.NonNegativeInteger x0;  // attribute

    private org.apache.axis.types.NonNegativeInteger y0;  // attribute

    private org.apache.axis.types.NonNegativeInteger x1;  // attribute

    private org.apache.axis.types.NonNegativeInteger y1;  // attribute

    private com.safelayer.www.TWS.RectTypeRotateContents rotateContents;  // attribute

    public RectType() {
    }

    public RectType(
           org.apache.axis.types.NonNegativeInteger x0,
           org.apache.axis.types.NonNegativeInteger y0,
           org.apache.axis.types.NonNegativeInteger x1,
           org.apache.axis.types.NonNegativeInteger y1,
           com.safelayer.www.TWS.RectTypeRotateContents rotateContents) {
           this.x0 = x0;
           this.y0 = y0;
           this.x1 = x1;
           this.y1 = y1;
           this.rotateContents = rotateContents;
    }


    /**
     * Gets the x0 value for this RectType.
     * 
     * @return x0
     */
    public org.apache.axis.types.NonNegativeInteger getX0() {
        return x0;
    }


    /**
     * Sets the x0 value for this RectType.
     * 
     * @param x0
     */
    public void setX0(org.apache.axis.types.NonNegativeInteger x0) {
        this.x0 = x0;
    }


    /**
     * Gets the y0 value for this RectType.
     * 
     * @return y0
     */
    public org.apache.axis.types.NonNegativeInteger getY0() {
        return y0;
    }


    /**
     * Sets the y0 value for this RectType.
     * 
     * @param y0
     */
    public void setY0(org.apache.axis.types.NonNegativeInteger y0) {
        this.y0 = y0;
    }


    /**
     * Gets the x1 value for this RectType.
     * 
     * @return x1
     */
    public org.apache.axis.types.NonNegativeInteger getX1() {
        return x1;
    }


    /**
     * Sets the x1 value for this RectType.
     * 
     * @param x1
     */
    public void setX1(org.apache.axis.types.NonNegativeInteger x1) {
        this.x1 = x1;
    }


    /**
     * Gets the y1 value for this RectType.
     * 
     * @return y1
     */
    public org.apache.axis.types.NonNegativeInteger getY1() {
        return y1;
    }


    /**
     * Sets the y1 value for this RectType.
     * 
     * @param y1
     */
    public void setY1(org.apache.axis.types.NonNegativeInteger y1) {
        this.y1 = y1;
    }


    /**
     * Gets the rotateContents value for this RectType.
     * 
     * @return rotateContents
     */
    public com.safelayer.www.TWS.RectTypeRotateContents getRotateContents() {
        return rotateContents;
    }


    /**
     * Sets the rotateContents value for this RectType.
     * 
     * @param rotateContents
     */
    public void setRotateContents(com.safelayer.www.TWS.RectTypeRotateContents rotateContents) {
        this.rotateContents = rotateContents;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RectType)) return false;
        RectType other = (RectType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.x0==null && other.getX0()==null) || 
             (this.x0!=null &&
              this.x0.equals(other.getX0()))) &&
            ((this.y0==null && other.getY0()==null) || 
             (this.y0!=null &&
              this.y0.equals(other.getY0()))) &&
            ((this.x1==null && other.getX1()==null) || 
             (this.x1!=null &&
              this.x1.equals(other.getX1()))) &&
            ((this.y1==null && other.getY1()==null) || 
             (this.y1!=null &&
              this.y1.equals(other.getY1()))) &&
            ((this.rotateContents==null && other.getRotateContents()==null) || 
             (this.rotateContents!=null &&
              this.rotateContents.equals(other.getRotateContents())));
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
        if (getX0() != null) {
            _hashCode += getX0().hashCode();
        }
        if (getY0() != null) {
            _hashCode += getY0().hashCode();
        }
        if (getX1() != null) {
            _hashCode += getX1().hashCode();
        }
        if (getY1() != null) {
            _hashCode += getY1().hashCode();
        }
        if (getRotateContents() != null) {
            _hashCode += getRotateContents().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RectType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RectType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("x0");
        attrField.setXmlName(new javax.xml.namespace.QName("", "x0"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "nonNegativeInteger"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("y0");
        attrField.setXmlName(new javax.xml.namespace.QName("", "y0"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "nonNegativeInteger"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("x1");
        attrField.setXmlName(new javax.xml.namespace.QName("", "x1"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "nonNegativeInteger"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("y1");
        attrField.setXmlName(new javax.xml.namespace.QName("", "y1"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "nonNegativeInteger"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("rotateContents");
        attrField.setXmlName(new javax.xml.namespace.QName("", "rotateContents"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">RectType>rotateContents"));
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
