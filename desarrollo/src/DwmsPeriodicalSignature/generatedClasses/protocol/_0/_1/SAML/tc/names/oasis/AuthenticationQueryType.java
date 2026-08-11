/**
 * AuthenticationQueryType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

public class AuthenticationQueryType  extends protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType  implements java.io.Serializable {
    private org.apache.axis.types.URI authenticationMethod;  // attribute

    public AuthenticationQueryType() {
    }

    public AuthenticationQueryType(
           assertion._0._1.SAML.tc.names.oasis.SubjectType subject,
           org.apache.axis.types.URI authenticationMethod) {
        super(
            subject);
        this.authenticationMethod = authenticationMethod;
    }


    /**
     * Gets the authenticationMethod value for this AuthenticationQueryType.
     * 
     * @return authenticationMethod
     */
    public org.apache.axis.types.URI getAuthenticationMethod() {
        return authenticationMethod;
    }


    /**
     * Sets the authenticationMethod value for this AuthenticationQueryType.
     * 
     * @param authenticationMethod
     */
    public void setAuthenticationMethod(org.apache.axis.types.URI authenticationMethod) {
        this.authenticationMethod = authenticationMethod;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthenticationQueryType)) return false;
        AuthenticationQueryType other = (AuthenticationQueryType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.authenticationMethod==null && other.getAuthenticationMethod()==null) || 
             (this.authenticationMethod!=null &&
              this.authenticationMethod.equals(other.getAuthenticationMethod())));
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
        if (getAuthenticationMethod() != null) {
            _hashCode += getAuthenticationMethod().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthenticationQueryType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AuthenticationQueryType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("authenticationMethod");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AuthenticationMethod"));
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
