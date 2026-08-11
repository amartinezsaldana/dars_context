/**
 * QualifyingPropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class QualifyingPropertiesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.SignedPropertiesType signedProperties;

    private org.etsi.uri._01903.v1_2_2.UnsignedPropertiesType unsignedProperties;

    private org.apache.axis.types.URI target;  // attribute

    private org.apache.axis.types.Id id;  // attribute

    public QualifyingPropertiesType() {
    }

    public QualifyingPropertiesType(
           org.etsi.uri._01903.v1_2_2.SignedPropertiesType signedProperties,
           org.etsi.uri._01903.v1_2_2.UnsignedPropertiesType unsignedProperties,
           org.apache.axis.types.URI target,
           org.apache.axis.types.Id id) {
           this.signedProperties = signedProperties;
           this.unsignedProperties = unsignedProperties;
           this.target = target;
           this.id = id;
    }


    /**
     * Gets the signedProperties value for this QualifyingPropertiesType.
     * 
     * @return signedProperties
     */
    public org.etsi.uri._01903.v1_2_2.SignedPropertiesType getSignedProperties() {
        return signedProperties;
    }


    /**
     * Sets the signedProperties value for this QualifyingPropertiesType.
     * 
     * @param signedProperties
     */
    public void setSignedProperties(org.etsi.uri._01903.v1_2_2.SignedPropertiesType signedProperties) {
        this.signedProperties = signedProperties;
    }


    /**
     * Gets the unsignedProperties value for this QualifyingPropertiesType.
     * 
     * @return unsignedProperties
     */
    public org.etsi.uri._01903.v1_2_2.UnsignedPropertiesType getUnsignedProperties() {
        return unsignedProperties;
    }


    /**
     * Sets the unsignedProperties value for this QualifyingPropertiesType.
     * 
     * @param unsignedProperties
     */
    public void setUnsignedProperties(org.etsi.uri._01903.v1_2_2.UnsignedPropertiesType unsignedProperties) {
        this.unsignedProperties = unsignedProperties;
    }


    /**
     * Gets the target value for this QualifyingPropertiesType.
     * 
     * @return target
     */
    public org.apache.axis.types.URI getTarget() {
        return target;
    }


    /**
     * Sets the target value for this QualifyingPropertiesType.
     * 
     * @param target
     */
    public void setTarget(org.apache.axis.types.URI target) {
        this.target = target;
    }


    /**
     * Gets the id value for this QualifyingPropertiesType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this QualifyingPropertiesType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QualifyingPropertiesType)) return false;
        QualifyingPropertiesType other = (QualifyingPropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signedProperties==null && other.getSignedProperties()==null) || 
             (this.signedProperties!=null &&
              this.signedProperties.equals(other.getSignedProperties()))) &&
            ((this.unsignedProperties==null && other.getUnsignedProperties()==null) || 
             (this.unsignedProperties!=null &&
              this.unsignedProperties.equals(other.getUnsignedProperties()))) &&
            ((this.target==null && other.getTarget()==null) || 
             (this.target!=null &&
              this.target.equals(other.getTarget()))) &&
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
        if (getSignedProperties() != null) {
            _hashCode += getSignedProperties().hashCode();
        }
        if (getUnsignedProperties() != null) {
            _hashCode += getUnsignedProperties().hashCode();
        }
        if (getTarget() != null) {
            _hashCode += getTarget().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QualifyingPropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "QualifyingPropertiesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("target");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Target"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedPropertiesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unsignedProperties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedProperties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedPropertiesType"));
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
