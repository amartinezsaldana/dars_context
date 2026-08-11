/**
 * AuthorityBindingType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class AuthorityBindingType  implements java.io.Serializable {
    private javax.xml.namespace.QName authorityKind;  // attribute

    private org.apache.axis.types.URI location;  // attribute

    private org.apache.axis.types.URI binding;  // attribute

    public AuthorityBindingType() {
    }

    public AuthorityBindingType(
           javax.xml.namespace.QName authorityKind,
           org.apache.axis.types.URI location,
           org.apache.axis.types.URI binding) {
           this.authorityKind = authorityKind;
           this.location = location;
           this.binding = binding;
    }


    /**
     * Gets the authorityKind value for this AuthorityBindingType.
     * 
     * @return authorityKind
     */
    public javax.xml.namespace.QName getAuthorityKind() {
        return authorityKind;
    }


    /**
     * Sets the authorityKind value for this AuthorityBindingType.
     * 
     * @param authorityKind
     */
    public void setAuthorityKind(javax.xml.namespace.QName authorityKind) {
        this.authorityKind = authorityKind;
    }


    /**
     * Gets the location value for this AuthorityBindingType.
     * 
     * @return location
     */
    public org.apache.axis.types.URI getLocation() {
        return location;
    }


    /**
     * Sets the location value for this AuthorityBindingType.
     * 
     * @param location
     */
    public void setLocation(org.apache.axis.types.URI location) {
        this.location = location;
    }


    /**
     * Gets the binding value for this AuthorityBindingType.
     * 
     * @return binding
     */
    public org.apache.axis.types.URI getBinding() {
        return binding;
    }


    /**
     * Sets the binding value for this AuthorityBindingType.
     * 
     * @param binding
     */
    public void setBinding(org.apache.axis.types.URI binding) {
        this.binding = binding;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthorityBindingType)) return false;
        AuthorityBindingType other = (AuthorityBindingType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.authorityKind==null && other.getAuthorityKind()==null) || 
             (this.authorityKind!=null &&
              this.authorityKind.equals(other.getAuthorityKind()))) &&
            ((this.location==null && other.getLocation()==null) || 
             (this.location!=null &&
              this.location.equals(other.getLocation()))) &&
            ((this.binding==null && other.getBinding()==null) || 
             (this.binding!=null &&
              this.binding.equals(other.getBinding())));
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
        if (getAuthorityKind() != null) {
            _hashCode += getAuthorityKind().hashCode();
        }
        if (getLocation() != null) {
            _hashCode += getLocation().hashCode();
        }
        if (getBinding() != null) {
            _hashCode += getBinding().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthorityBindingType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorityBindingType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("authorityKind");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AuthorityKind"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "QName"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("location");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Location"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("binding");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Binding"));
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
