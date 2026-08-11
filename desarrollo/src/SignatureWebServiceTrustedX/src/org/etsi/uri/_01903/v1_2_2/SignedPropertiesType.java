/**
 * SignedPropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SignedPropertiesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.SignedSignaturePropertiesType signedSignatureProperties;

    private org.etsi.uri._01903.v1_2_2.SignedDataObjectPropertiesType signedDataObjectProperties;

    private org.apache.axis.types.Id id;  // attribute

    public SignedPropertiesType() {
    }

    public SignedPropertiesType(
           org.etsi.uri._01903.v1_2_2.SignedSignaturePropertiesType signedSignatureProperties,
           org.etsi.uri._01903.v1_2_2.SignedDataObjectPropertiesType signedDataObjectProperties,
           org.apache.axis.types.Id id) {
           this.signedSignatureProperties = signedSignatureProperties;
           this.signedDataObjectProperties = signedDataObjectProperties;
           this.id = id;
    }


    /**
     * Gets the signedSignatureProperties value for this SignedPropertiesType.
     * 
     * @return signedSignatureProperties
     */
    public org.etsi.uri._01903.v1_2_2.SignedSignaturePropertiesType getSignedSignatureProperties() {
        return signedSignatureProperties;
    }


    /**
     * Sets the signedSignatureProperties value for this SignedPropertiesType.
     * 
     * @param signedSignatureProperties
     */
    public void setSignedSignatureProperties(org.etsi.uri._01903.v1_2_2.SignedSignaturePropertiesType signedSignatureProperties) {
        this.signedSignatureProperties = signedSignatureProperties;
    }


    /**
     * Gets the signedDataObjectProperties value for this SignedPropertiesType.
     * 
     * @return signedDataObjectProperties
     */
    public org.etsi.uri._01903.v1_2_2.SignedDataObjectPropertiesType getSignedDataObjectProperties() {
        return signedDataObjectProperties;
    }


    /**
     * Sets the signedDataObjectProperties value for this SignedPropertiesType.
     * 
     * @param signedDataObjectProperties
     */
    public void setSignedDataObjectProperties(org.etsi.uri._01903.v1_2_2.SignedDataObjectPropertiesType signedDataObjectProperties) {
        this.signedDataObjectProperties = signedDataObjectProperties;
    }


    /**
     * Gets the id value for this SignedPropertiesType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this SignedPropertiesType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignedPropertiesType)) return false;
        SignedPropertiesType other = (SignedPropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signedSignatureProperties==null && other.getSignedSignatureProperties()==null) || 
             (this.signedSignatureProperties!=null &&
              this.signedSignatureProperties.equals(other.getSignedSignatureProperties()))) &&
            ((this.signedDataObjectProperties==null && other.getSignedDataObjectProperties()==null) || 
             (this.signedDataObjectProperties!=null &&
              this.signedDataObjectProperties.equals(other.getSignedDataObjectProperties()))) &&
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
        if (getSignedSignatureProperties() != null) {
            _hashCode += getSignedSignatureProperties().hashCode();
        }
        if (getSignedDataObjectProperties() != null) {
            _hashCode += getSignedDataObjectProperties().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignedPropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedPropertiesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedSignatureProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedSignatureProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedSignaturePropertiesType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedDataObjectProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedDataObjectProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedDataObjectPropertiesType"));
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
