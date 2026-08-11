/**
 * AuthenticationStatementType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class AuthenticationStatementType  extends assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.SubjectLocalityType subjectLocality;

    private assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType[] authorityBinding;

    private org.apache.axis.types.URI authenticationMethod;  // attribute

    private java.util.Calendar authenticationInstant;  // attribute

    public AuthenticationStatementType() {
    }

    public AuthenticationStatementType(
           assertion._0._1.SAML.tc.names.oasis.SubjectType subject,
           org.apache.axis.types.URI authenticationMethod,
           java.util.Calendar authenticationInstant,
           assertion._0._1.SAML.tc.names.oasis.SubjectLocalityType subjectLocality,
           assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType[] authorityBinding) {
        super(
            subject);
        this.authenticationMethod = authenticationMethod;
        this.authenticationInstant = authenticationInstant;
        this.subjectLocality = subjectLocality;
        this.authorityBinding = authorityBinding;
    }


    /**
     * Gets the subjectLocality value for this AuthenticationStatementType.
     * 
     * @return subjectLocality
     */
    public assertion._0._1.SAML.tc.names.oasis.SubjectLocalityType getSubjectLocality() {
        return subjectLocality;
    }


    /**
     * Sets the subjectLocality value for this AuthenticationStatementType.
     * 
     * @param subjectLocality
     */
    public void setSubjectLocality(assertion._0._1.SAML.tc.names.oasis.SubjectLocalityType subjectLocality) {
        this.subjectLocality = subjectLocality;
    }


    /**
     * Gets the authorityBinding value for this AuthenticationStatementType.
     * 
     * @return authorityBinding
     */
    public assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType[] getAuthorityBinding() {
        return authorityBinding;
    }


    /**
     * Sets the authorityBinding value for this AuthenticationStatementType.
     * 
     * @param authorityBinding
     */
    public void setAuthorityBinding(assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType[] authorityBinding) {
        this.authorityBinding = authorityBinding;
    }

    public assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType getAuthorityBinding(int i) {
        return this.authorityBinding[i];
    }

    public void setAuthorityBinding(int i, assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType _value) {
        this.authorityBinding[i] = _value;
    }


    /**
     * Gets the authenticationMethod value for this AuthenticationStatementType.
     * 
     * @return authenticationMethod
     */
    public org.apache.axis.types.URI getAuthenticationMethod() {
        return authenticationMethod;
    }


    /**
     * Sets the authenticationMethod value for this AuthenticationStatementType.
     * 
     * @param authenticationMethod
     */
    public void setAuthenticationMethod(org.apache.axis.types.URI authenticationMethod) {
        this.authenticationMethod = authenticationMethod;
    }


    /**
     * Gets the authenticationInstant value for this AuthenticationStatementType.
     * 
     * @return authenticationInstant
     */
    public java.util.Calendar getAuthenticationInstant() {
        return authenticationInstant;
    }


    /**
     * Sets the authenticationInstant value for this AuthenticationStatementType.
     * 
     * @param authenticationInstant
     */
    public void setAuthenticationInstant(java.util.Calendar authenticationInstant) {
        this.authenticationInstant = authenticationInstant;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthenticationStatementType)) return false;
        AuthenticationStatementType other = (AuthenticationStatementType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.subjectLocality==null && other.getSubjectLocality()==null) || 
             (this.subjectLocality!=null &&
              this.subjectLocality.equals(other.getSubjectLocality()))) &&
            ((this.authorityBinding==null && other.getAuthorityBinding()==null) || 
             (this.authorityBinding!=null &&
              java.util.Arrays.equals(this.authorityBinding, other.getAuthorityBinding()))) &&
            ((this.authenticationMethod==null && other.getAuthenticationMethod()==null) || 
             (this.authenticationMethod!=null &&
              this.authenticationMethod.equals(other.getAuthenticationMethod()))) &&
            ((this.authenticationInstant==null && other.getAuthenticationInstant()==null) || 
             (this.authenticationInstant!=null &&
              this.authenticationInstant.equals(other.getAuthenticationInstant())));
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
        if (getSubjectLocality() != null) {
            _hashCode += getSubjectLocality().hashCode();
        }
        if (getAuthorityBinding() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAuthorityBinding());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAuthorityBinding(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAuthenticationMethod() != null) {
            _hashCode += getAuthenticationMethod().hashCode();
        }
        if (getAuthenticationInstant() != null) {
            _hashCode += getAuthenticationInstant().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthenticationStatementType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthenticationStatementType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("authenticationMethod");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AuthenticationMethod"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("authenticationInstant");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AuthenticationInstant"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectLocality");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectLocality"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectLocalityType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authorityBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorityBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorityBinding"));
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
