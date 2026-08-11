/**
 * AttributeDesignatorType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class AttributeDesignatorType  implements java.io.Serializable {
    private java.lang.String attributeName;  // attribute

    private org.apache.axis.types.URI attributeNamespace;  // attribute

    public AttributeDesignatorType() {
    }

    public AttributeDesignatorType(
           java.lang.String attributeName,
           org.apache.axis.types.URI attributeNamespace) {
           this.attributeName = attributeName;
           this.attributeNamespace = attributeNamespace;
    }


    /**
     * Gets the attributeName value for this AttributeDesignatorType.
     * 
     * @return attributeName
     */
    public java.lang.String getAttributeName() {
        return attributeName;
    }


    /**
     * Sets the attributeName value for this AttributeDesignatorType.
     * 
     * @param attributeName
     */
    public void setAttributeName(java.lang.String attributeName) {
        this.attributeName = attributeName;
    }


    /**
     * Gets the attributeNamespace value for this AttributeDesignatorType.
     * 
     * @return attributeNamespace
     */
    public org.apache.axis.types.URI getAttributeNamespace() {
        return attributeNamespace;
    }


    /**
     * Sets the attributeNamespace value for this AttributeDesignatorType.
     * 
     * @param attributeNamespace
     */
    public void setAttributeNamespace(org.apache.axis.types.URI attributeNamespace) {
        this.attributeNamespace = attributeNamespace;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AttributeDesignatorType)) return false;
        AttributeDesignatorType other = (AttributeDesignatorType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.attributeName==null && other.getAttributeName()==null) || 
             (this.attributeName!=null &&
              this.attributeName.equals(other.getAttributeName()))) &&
            ((this.attributeNamespace==null && other.getAttributeNamespace()==null) || 
             (this.attributeNamespace!=null &&
              this.attributeNamespace.equals(other.getAttributeNamespace())));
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
        if (getAttributeName() != null) {
            _hashCode += getAttributeName().hashCode();
        }
        if (getAttributeNamespace() != null) {
            _hashCode += getAttributeNamespace().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AttributeDesignatorType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeDesignatorType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("attributeName");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AttributeName"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("attributeNamespace");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AttributeNamespace"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
