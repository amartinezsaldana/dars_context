/**
 * ObjectIdentifierType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class ObjectIdentifierType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.IdentifierType identifier;

    private java.lang.String description;

    private org.etsi.uri._01903.v1_2_2.DocumentationReferencesType documentationReferences;

    public ObjectIdentifierType() {
    }

    public ObjectIdentifierType(
           org.etsi.uri._01903.v1_2_2.IdentifierType identifier,
           java.lang.String description,
           org.etsi.uri._01903.v1_2_2.DocumentationReferencesType documentationReferences) {
           this.identifier = identifier;
           this.description = description;
           this.documentationReferences = documentationReferences;
    }


    /**
     * Gets the identifier value for this ObjectIdentifierType.
     * 
     * @return identifier
     */
    public org.etsi.uri._01903.v1_2_2.IdentifierType getIdentifier() {
        return identifier;
    }


    /**
     * Sets the identifier value for this ObjectIdentifierType.
     * 
     * @param identifier
     */
    public void setIdentifier(org.etsi.uri._01903.v1_2_2.IdentifierType identifier) {
        this.identifier = identifier;
    }


    /**
     * Gets the description value for this ObjectIdentifierType.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this ObjectIdentifierType.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the documentationReferences value for this ObjectIdentifierType.
     * 
     * @return documentationReferences
     */
    public org.etsi.uri._01903.v1_2_2.DocumentationReferencesType getDocumentationReferences() {
        return documentationReferences;
    }


    /**
     * Sets the documentationReferences value for this ObjectIdentifierType.
     * 
     * @param documentationReferences
     */
    public void setDocumentationReferences(org.etsi.uri._01903.v1_2_2.DocumentationReferencesType documentationReferences) {
        this.documentationReferences = documentationReferences;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ObjectIdentifierType)) return false;
        ObjectIdentifierType other = (ObjectIdentifierType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.identifier==null && other.getIdentifier()==null) || 
             (this.identifier!=null &&
              this.identifier.equals(other.getIdentifier()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.documentationReferences==null && other.getDocumentationReferences()==null) || 
             (this.documentationReferences!=null &&
              this.documentationReferences.equals(other.getDocumentationReferences())));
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
        if (getIdentifier() != null) {
            _hashCode += getIdentifier().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getDocumentationReferences() != null) {
            _hashCode += getDocumentationReferences().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ObjectIdentifierType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifierType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("identifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Identifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IdentifierType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentationReferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DocumentationReferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DocumentationReferencesType"));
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
