/**
 * AppearanceType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AppearanceType  implements java.io.Serializable {
    private com.safelayer.www.TWS.RectType rect;

    private com.safelayer.www.TWS.BackgroundType background;

    private com.safelayer.www.TWS.ForegroundType foreground;

    public AppearanceType() {
    }

    public AppearanceType(
           com.safelayer.www.TWS.RectType rect,
           com.safelayer.www.TWS.BackgroundType background,
           com.safelayer.www.TWS.ForegroundType foreground) {
           this.rect = rect;
           this.background = background;
           this.foreground = foreground;
    }


    /**
     * Gets the rect value for this AppearanceType.
     * 
     * @return rect
     */
    public com.safelayer.www.TWS.RectType getRect() {
        return rect;
    }


    /**
     * Sets the rect value for this AppearanceType.
     * 
     * @param rect
     */
    public void setRect(com.safelayer.www.TWS.RectType rect) {
        this.rect = rect;
    }


    /**
     * Gets the background value for this AppearanceType.
     * 
     * @return background
     */
    public com.safelayer.www.TWS.BackgroundType getBackground() {
        return background;
    }


    /**
     * Sets the background value for this AppearanceType.
     * 
     * @param background
     */
    public void setBackground(com.safelayer.www.TWS.BackgroundType background) {
        this.background = background;
    }


    /**
     * Gets the foreground value for this AppearanceType.
     * 
     * @return foreground
     */
    public com.safelayer.www.TWS.ForegroundType getForeground() {
        return foreground;
    }


    /**
     * Sets the foreground value for this AppearanceType.
     * 
     * @param foreground
     */
    public void setForeground(com.safelayer.www.TWS.ForegroundType foreground) {
        this.foreground = foreground;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AppearanceType)) return false;
        AppearanceType other = (AppearanceType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rect==null && other.getRect()==null) || 
             (this.rect!=null &&
              this.rect.equals(other.getRect()))) &&
            ((this.background==null && other.getBackground()==null) || 
             (this.background!=null &&
              this.background.equals(other.getBackground()))) &&
            ((this.foreground==null && other.getForeground()==null) || 
             (this.foreground!=null &&
              this.foreground.equals(other.getForeground())));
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
        if (getRect() != null) {
            _hashCode += getRect().hashCode();
        }
        if (getBackground() != null) {
            _hashCode += getBackground().hashCode();
        }
        if (getForeground() != null) {
            _hashCode += getForeground().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AppearanceType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AppearanceType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rect");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Rect"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RectType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("background");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Background"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "BackgroundType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("foreground");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Foreground"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ForegroundType"));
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
