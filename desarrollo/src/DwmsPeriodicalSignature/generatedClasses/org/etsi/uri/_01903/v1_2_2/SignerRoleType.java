/**
 * SignerRoleType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SignerRoleType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.AnyType[] claimedRoles;

    private org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] certifiedRoles;

    public SignerRoleType() {
    }

    public SignerRoleType(
           org.etsi.uri._01903.v1_2_2.AnyType[] claimedRoles,
           org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] certifiedRoles) {
           this.claimedRoles = claimedRoles;
           this.certifiedRoles = certifiedRoles;
    }


    /**
     * Gets the claimedRoles value for this SignerRoleType.
     * 
     * @return claimedRoles
     */
    public org.etsi.uri._01903.v1_2_2.AnyType[] getClaimedRoles() {
        return claimedRoles;
    }


    /**
     * Sets the claimedRoles value for this SignerRoleType.
     * 
     * @param claimedRoles
     */
    public void setClaimedRoles(org.etsi.uri._01903.v1_2_2.AnyType[] claimedRoles) {
        this.claimedRoles = claimedRoles;
    }


    /**
     * Gets the certifiedRoles value for this SignerRoleType.
     * 
     * @return certifiedRoles
     */
    public org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] getCertifiedRoles() {
        return certifiedRoles;
    }


    /**
     * Sets the certifiedRoles value for this SignerRoleType.
     * 
     * @param certifiedRoles
     */
    public void setCertifiedRoles(org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] certifiedRoles) {
        this.certifiedRoles = certifiedRoles;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignerRoleType)) return false;
        SignerRoleType other = (SignerRoleType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.claimedRoles==null && other.getClaimedRoles()==null) || 
             (this.claimedRoles!=null &&
              java.util.Arrays.equals(this.claimedRoles, other.getClaimedRoles()))) &&
            ((this.certifiedRoles==null && other.getCertifiedRoles()==null) || 
             (this.certifiedRoles!=null &&
              java.util.Arrays.equals(this.certifiedRoles, other.getCertifiedRoles())));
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
        if (getClaimedRoles() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getClaimedRoles());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getClaimedRoles(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCertifiedRoles() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCertifiedRoles());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCertifiedRoles(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignerRoleType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignerRoleType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("claimedRoles");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ClaimedRoles"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ClaimedRole"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certifiedRoles");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertifiedRoles"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertifiedRole"));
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
