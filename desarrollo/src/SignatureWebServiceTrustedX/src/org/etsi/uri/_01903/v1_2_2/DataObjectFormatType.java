/**
 * DataObjectFormatType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class DataObjectFormatType  implements java.io.Serializable {
    private java.lang.String description;

    private org.etsi.uri._01903.v1_2_2.ObjectIdentifierType objectIdentifier;

    private java.lang.String mimeType;

    private org.apache.axis.types.URI encoding;

    private org.apache.axis.types.URI objectReference;  // attribute

    public DataObjectFormatType() {
    }

    public DataObjectFormatType(
           java.lang.String description,
           org.etsi.uri._01903.v1_2_2.ObjectIdentifierType objectIdentifier,
           java.lang.String mimeType,
           org.apache.axis.types.URI encoding,
           org.apache.axis.types.URI objectReference) {
           this.description = description;
           this.objectIdentifier = objectIdentifier;
           this.mimeType = mimeType;
           this.encoding = encoding;
           this.objectReference = objectReference;
    }


    /**
     * Gets the description value for this DataObjectFormatType.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this DataObjectFormatType.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the objectIdentifier value for this DataObjectFormatType.
     * 
     * @return objectIdentifier
     */
    public org.etsi.uri._01903.v1_2_2.ObjectIdentifierType getObjectIdentifier() {
        return objectIdentifier;
    }


    /**
     * Sets the objectIdentifier value for this DataObjectFormatType.
     * 
     * @param objectIdentifier
     */
    public void setObjectIdentifier(org.etsi.uri._01903.v1_2_2.ObjectIdentifierType objectIdentifier) {
        this.objectIdentifier = objectIdentifier;
    }


    /**
     * Gets the mimeType value for this DataObjectFormatType.
     * 
     * @return mimeType
     */
    public java.lang.String getMimeType() {
        return mimeType;
    }


    /**
     * Sets the mimeType value for this DataObjectFormatType.
     * 
     * @param mimeType
     */
    public void setMimeType(java.lang.String mimeType) {
        this.mimeType = mimeType;
    }


    /**
     * Gets the encoding value for this DataObjectFormatType.
     * 
     * @return encoding
     */
    public org.apache.axis.types.URI getEncoding() {
        return encoding;
    }


    /**
     * Sets the encoding value for this DataObjectFormatType.
     * 
     * @param encoding
     */
    public void setEncoding(org.apache.axis.types.URI encoding) {
        this.encoding = encoding;
    }


    /**
     * Gets the objectReference value for this DataObjectFormatType.
     * 
     * @return objectReference
     */
    public org.apache.axis.types.URI getObjectReference() {
        return objectReference;
    }


    /**
     * Sets the objectReference value for this DataObjectFormatType.
     * 
     * @param objectReference
     */
    public void setObjectReference(org.apache.axis.types.URI objectReference) {
        this.objectReference = objectReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DataObjectFormatType)) return false;
        DataObjectFormatType other = (DataObjectFormatType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.objectIdentifier==null && other.getObjectIdentifier()==null) || 
             (this.objectIdentifier!=null &&
              this.objectIdentifier.equals(other.getObjectIdentifier()))) &&
            ((this.mimeType==null && other.getMimeType()==null) || 
             (this.mimeType!=null &&
              this.mimeType.equals(other.getMimeType()))) &&
            ((this.encoding==null && other.getEncoding()==null) || 
             (this.encoding!=null &&
              this.encoding.equals(other.getEncoding()))) &&
            ((this.objectReference==null && other.getObjectReference()==null) || 
             (this.objectReference!=null &&
              this.objectReference.equals(other.getObjectReference())));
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
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getObjectIdentifier() != null) {
            _hashCode += getObjectIdentifier().hashCode();
        }
        if (getMimeType() != null) {
            _hashCode += getMimeType().hashCode();
        }
        if (getEncoding() != null) {
            _hashCode += getEncoding().hashCode();
        }
        if (getObjectReference() != null) {
            _hashCode += getObjectReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DataObjectFormatType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DataObjectFormatType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("objectReference");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ObjectReference"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("objectIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mimeType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "MimeType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encoding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Encoding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
