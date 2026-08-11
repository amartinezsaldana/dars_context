/**
 * UnsignedPropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class UnsignedPropertiesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.UnsignedSignaturePropertiesType unsignedSignatureProperties;

    private org.etsi.uri._01903.v1_2_2.AnyType[] unsignedDataObjectProperties;

    private org.apache.axis.types.Id id;  // attribute

    public UnsignedPropertiesType() {
    }

    public UnsignedPropertiesType(
           org.etsi.uri._01903.v1_2_2.UnsignedSignaturePropertiesType unsignedSignatureProperties,
           org.etsi.uri._01903.v1_2_2.AnyType[] unsignedDataObjectProperties,
           org.apache.axis.types.Id id) {
           this.unsignedSignatureProperties = unsignedSignatureProperties;
           this.unsignedDataObjectProperties = unsignedDataObjectProperties;
           this.id = id;
    }


    /**
     * Gets the unsignedSignatureProperties value for this UnsignedPropertiesType.
     * 
     * @return unsignedSignatureProperties
     */
    public org.etsi.uri._01903.v1_2_2.UnsignedSignaturePropertiesType getUnsignedSignatureProperties() {
        return unsignedSignatureProperties;
    }


    /**
     * Sets the unsignedSignatureProperties value for this UnsignedPropertiesType.
     * 
     * @param unsignedSignatureProperties
     */
    public void setUnsignedSignatureProperties(org.etsi.uri._01903.v1_2_2.UnsignedSignaturePropertiesType unsignedSignatureProperties) {
        this.unsignedSignatureProperties = unsignedSignatureProperties;
    }


    /**
     * Gets the unsignedDataObjectProperties value for this UnsignedPropertiesType.
     * 
     * @return unsignedDataObjectProperties
     */
    public org.etsi.uri._01903.v1_2_2.AnyType[] getUnsignedDataObjectProperties() {
        return unsignedDataObjectProperties;
    }


    /**
     * Sets the unsignedDataObjectProperties value for this UnsignedPropertiesType.
     * 
     * @param unsignedDataObjectProperties
     */
    public void setUnsignedDataObjectProperties(org.etsi.uri._01903.v1_2_2.AnyType[] unsignedDataObjectProperties) {
        this.unsignedDataObjectProperties = unsignedDataObjectProperties;
    }


    /**
     * Gets the id value for this UnsignedPropertiesType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this UnsignedPropertiesType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof UnsignedPropertiesType)) return false;
        UnsignedPropertiesType other = (UnsignedPropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.unsignedSignatureProperties==null && other.getUnsignedSignatureProperties()==null) || 
             (this.unsignedSignatureProperties!=null &&
              this.unsignedSignatureProperties.equals(other.getUnsignedSignatureProperties()))) &&
            ((this.unsignedDataObjectProperties==null && other.getUnsignedDataObjectProperties()==null) || 
             (this.unsignedDataObjectProperties!=null &&
              java.util.Arrays.equals(this.unsignedDataObjectProperties, other.getUnsignedDataObjectProperties()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId())));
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
        if (getUnsignedSignatureProperties() != null) {
            _hashCode += getUnsignedSignatureProperties().hashCode();
        }
        if (getUnsignedDataObjectProperties() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getUnsignedDataObjectProperties());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getUnsignedDataObjectProperties(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(UnsignedPropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedPropertiesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unsignedSignatureProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedSignatureProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedSignaturePropertiesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unsignedDataObjectProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedDataObjectProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedDataObjectProperty"));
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
