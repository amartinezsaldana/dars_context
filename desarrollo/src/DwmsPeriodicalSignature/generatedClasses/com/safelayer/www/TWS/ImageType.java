/**
 * ImageType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class ImageType  implements java.io.Serializable {
    private java.lang.String data;

    private com.safelayer.www.TWS.ImageTypeImageSize imageSize;

    private com.safelayer.www.TWS.PositionType position;

    private com.safelayer.www.TWS.ImageTypeEncodeType encodeType;  // attribute

    public ImageType() {
    }

    public ImageType(
           java.lang.String data,
           com.safelayer.www.TWS.ImageTypeImageSize imageSize,
           com.safelayer.www.TWS.PositionType position,
           com.safelayer.www.TWS.ImageTypeEncodeType encodeType) {
           this.data = data;
           this.imageSize = imageSize;
           this.position = position;
           this.encodeType = encodeType;
    }


    /**
     * Gets the data value for this ImageType.
     * 
     * @return data
     */
    public java.lang.String getData() {
        return data;
    }


    /**
     * Sets the data value for this ImageType.
     * 
     * @param data
     */
    public void setData(java.lang.String data) {
        this.data = data;
    }


    /**
     * Gets the imageSize value for this ImageType.
     * 
     * @return imageSize
     */
    public com.safelayer.www.TWS.ImageTypeImageSize getImageSize() {
        return imageSize;
    }


    /**
     * Sets the imageSize value for this ImageType.
     * 
     * @param imageSize
     */
    public void setImageSize(com.safelayer.www.TWS.ImageTypeImageSize imageSize) {
        this.imageSize = imageSize;
    }


    /**
     * Gets the position value for this ImageType.
     * 
     * @return position
     */
    public com.safelayer.www.TWS.PositionType getPosition() {
        return position;
    }


    /**
     * Sets the position value for this ImageType.
     * 
     * @param position
     */
    public void setPosition(com.safelayer.www.TWS.PositionType position) {
        this.position = position;
    }


    /**
     * Gets the encodeType value for this ImageType.
     * 
     * @return encodeType
     */
    public com.safelayer.www.TWS.ImageTypeEncodeType getEncodeType() {
        return encodeType;
    }


    /**
     * Sets the encodeType value for this ImageType.
     * 
     * @param encodeType
     */
    public void setEncodeType(com.safelayer.www.TWS.ImageTypeEncodeType encodeType) {
        this.encodeType = encodeType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ImageType)) return false;
        ImageType other = (ImageType) obj;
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
            ((this.imageSize==null && other.getImageSize()==null) || 
             (this.imageSize!=null &&
              this.imageSize.equals(other.getImageSize()))) &&
            ((this.position==null && other.getPosition()==null) || 
             (this.position!=null &&
              this.position.equals(other.getPosition()))) &&
            ((this.encodeType==null && other.getEncodeType()==null) || 
             (this.encodeType!=null &&
              this.encodeType.equals(other.getEncodeType())));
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
        if (getImageSize() != null) {
            _hashCode += getImageSize().hashCode();
        }
        if (getPosition() != null) {
            _hashCode += getPosition().hashCode();
        }
        if (getEncodeType() != null) {
            _hashCode += getEncodeType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ImageType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ImageType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("encodeType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "encodeType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ImageType>encodeType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("data");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "data"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("imageSize");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "imageSize"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ImageType>imageSize"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("position");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "position"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PositionType"));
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
