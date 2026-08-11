/**
 * AuthenticationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class AuthenticationType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.KeyBindingAuthenticationType keyBindingAuthentication;

    private org.w3.www._2002._03.xkms.NotBoundAuthenticationType notBoundAuthentication;

    public AuthenticationType() {
    }

    public AuthenticationType(
           org.w3.www._2002._03.xkms.KeyBindingAuthenticationType keyBindingAuthentication,
           org.w3.www._2002._03.xkms.NotBoundAuthenticationType notBoundAuthentication) {
           this.keyBindingAuthentication = keyBindingAuthentication;
           this.notBoundAuthentication = notBoundAuthentication;
    }


    /**
     * Gets the keyBindingAuthentication value for this AuthenticationType.
     * 
     * @return keyBindingAuthentication
     */
    public org.w3.www._2002._03.xkms.KeyBindingAuthenticationType getKeyBindingAuthentication() {
        return keyBindingAuthentication;
    }


    /**
     * Sets the keyBindingAuthentication value for this AuthenticationType.
     * 
     * @param keyBindingAuthentication
     */
    public void setKeyBindingAuthentication(org.w3.www._2002._03.xkms.KeyBindingAuthenticationType keyBindingAuthentication) {
        this.keyBindingAuthentication = keyBindingAuthentication;
    }


    /**
     * Gets the notBoundAuthentication value for this AuthenticationType.
     * 
     * @return notBoundAuthentication
     */
    public org.w3.www._2002._03.xkms.NotBoundAuthenticationType getNotBoundAuthentication() {
        return notBoundAuthentication;
    }


    /**
     * Sets the notBoundAuthentication value for this AuthenticationType.
     * 
     * @param notBoundAuthentication
     */
    public void setNotBoundAuthentication(org.w3.www._2002._03.xkms.NotBoundAuthenticationType notBoundAuthentication) {
        this.notBoundAuthentication = notBoundAuthentication;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AuthenticationType)) return false;
        AuthenticationType other = (AuthenticationType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.keyBindingAuthentication==null && other.getKeyBindingAuthentication()==null) || 
             (this.keyBindingAuthentication!=null &&
              this.keyBindingAuthentication.equals(other.getKeyBindingAuthentication()))) &&
            ((this.notBoundAuthentication==null && other.getNotBoundAuthentication()==null) || 
             (this.notBoundAuthentication!=null &&
              this.notBoundAuthentication.equals(other.getNotBoundAuthentication())));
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
        if (getKeyBindingAuthentication() != null) {
            _hashCode += getKeyBindingAuthentication().hashCode();
        }
        if (getNotBoundAuthentication() != null) {
            _hashCode += getNotBoundAuthentication().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AuthenticationType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "AuthenticationType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyBindingAuthentication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingAuthentication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingAuthenticationType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notBoundAuthentication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "NotBoundAuthentication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "NotBoundAuthenticationType"));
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
