/**
 * DocumentationReferencesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class DocumentationReferencesType  implements java.io.Serializable {
    private org.apache.axis.types.URI documentationReference;

    public DocumentationReferencesType() {
    }

    public DocumentationReferencesType(
           org.apache.axis.types.URI documentationReference) {
           this.documentationReference = documentationReference;
    }


    /**
     * Gets the documentationReference value for this DocumentationReferencesType.
     * 
     * @return documentationReference
     */
    public org.apache.axis.types.URI getDocumentationReference() {
        return documentationReference;
    }


    /**
     * Sets the documentationReference value for this DocumentationReferencesType.
     * 
     * @param documentationReference
     */
    public void setDocumentationReference(org.apache.axis.types.URI documentationReference) {
        this.documentationReference = documentationReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DocumentationReferencesType)) return false;
        DocumentationReferencesType other = (DocumentationReferencesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.documentationReference==null && other.getDocumentationReference()==null) || 
             (this.documentationReference!=null &&
              this.documentationReference.equals(other.getDocumentationReference())));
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
        if (getDocumentationReference() != null) {
            _hashCode += getDocumentationReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DocumentationReferencesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DocumentationReferencesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentationReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DocumentationReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
