/**
 * TextType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TextType  implements java.io.Serializable {
    private com.safelayer.www.TWS.TextTypeProperties properties;

    private com.safelayer.www.TWS.PositionType position;

    private com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo[] signatureInfos;

    public TextType() {
    }

    public TextType(
           com.safelayer.www.TWS.TextTypeProperties properties,
           com.safelayer.www.TWS.PositionType position,
           com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo[] signatureInfos) {
           this.properties = properties;
           this.position = position;
           this.signatureInfos = signatureInfos;
    }


    /**
     * Gets the properties value for this TextType.
     * 
     * @return properties
     */
    public com.safelayer.www.TWS.TextTypeProperties getProperties() {
        return properties;
    }


    /**
     * Sets the properties value for this TextType.
     * 
     * @param properties
     */
    public void setProperties(com.safelayer.www.TWS.TextTypeProperties properties) {
        this.properties = properties;
    }


    /**
     * Gets the position value for this TextType.
     * 
     * @return position
     */
    public com.safelayer.www.TWS.PositionType getPosition() {
        return position;
    }


    /**
     * Sets the position value for this TextType.
     * 
     * @param position
     */
    public void setPosition(com.safelayer.www.TWS.PositionType position) {
        this.position = position;
    }


    /**
     * Gets the signatureInfos value for this TextType.
     * 
     * @return signatureInfos
     */
    public com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo[] getSignatureInfos() {
        return signatureInfos;
    }


    /**
     * Sets the signatureInfos value for this TextType.
     * 
     * @param signatureInfos
     */
    public void setSignatureInfos(com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo[] signatureInfos) {
        this.signatureInfos = signatureInfos;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TextType)) return false;
        TextType other = (TextType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.properties==null && other.getProperties()==null) || 
             (this.properties!=null &&
              this.properties.equals(other.getProperties()))) &&
            ((this.position==null && other.getPosition()==null) || 
             (this.position!=null &&
              this.position.equals(other.getPosition()))) &&
            ((this.signatureInfos==null && other.getSignatureInfos()==null) || 
             (this.signatureInfos!=null &&
              java.util.Arrays.equals(this.signatureInfos, other.getSignatureInfos())));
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
        if (getProperties() != null) {
            _hashCode += getProperties().hashCode();
        }
        if (getPosition() != null) {
            _hashCode += getPosition().hashCode();
        }
        if (getSignatureInfos() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignatureInfos());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignatureInfos(), i);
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
        new org.apache.axis.description.TypeDesc(TextType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TextType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("properties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "properties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TextType>properties"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureInfos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureInfos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfosType>signatureInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureInfo"));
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
