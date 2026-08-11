/**
 * AttributeQueryType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

public class AttributeQueryType  extends protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType[] attributeDesignator;

    private org.apache.axis.types.URI resource;  // attribute

    public AttributeQueryType() {
    }

    public AttributeQueryType(
           assertion._0._1.SAML.tc.names.oasis.SubjectType subject,
           org.apache.axis.types.URI resource,
           assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType[] attributeDesignator) {
        super(
            subject);
        this.resource = resource;
        this.attributeDesignator = attributeDesignator;
    }


    /**
     * Gets the attributeDesignator value for this AttributeQueryType.
     * 
     * @return attributeDesignator
     */
    public assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType[] getAttributeDesignator() {
        return attributeDesignator;
    }


    /**
     * Sets the attributeDesignator value for this AttributeQueryType.
     * 
     * @param attributeDesignator
     */
    public void setAttributeDesignator(assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType[] attributeDesignator) {
        this.attributeDesignator = attributeDesignator;
    }

    public assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType getAttributeDesignator(int i) {
        return this.attributeDesignator[i];
    }

    public void setAttributeDesignator(int i, assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType _value) {
        this.attributeDesignator[i] = _value;
    }


    /**
     * Gets the resource value for this AttributeQueryType.
     * 
     * @return resource
     */
    public org.apache.axis.types.URI getResource() {
        return resource;
    }


    /**
     * Sets the resource value for this AttributeQueryType.
     * 
     * @param resource
     */
    public void setResource(org.apache.axis.types.URI resource) {
        this.resource = resource;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AttributeQueryType)) return false;
        AttributeQueryType other = (AttributeQueryType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.attributeDesignator==null && other.getAttributeDesignator()==null) || 
             (this.attributeDesignator!=null &&
              java.util.Arrays.equals(this.attributeDesignator, other.getAttributeDesignator()))) &&
            ((this.resource==null && other.getResource()==null) || 
             (this.resource!=null &&
              this.resource.equals(other.getResource())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getAttributeDesignator() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAttributeDesignator());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAttributeDesignator(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getResource() != null) {
            _hashCode += getResource().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AttributeQueryType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AttributeQueryType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("resource");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Resource"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeDesignator");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeDesignator"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeDesignator"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
