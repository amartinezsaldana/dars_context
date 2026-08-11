/**
 * RevokeRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class RevokeRequestType  extends org.w3.www._2002._03.xkms.RequestAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.KeyBindingType revokeKeyBinding;

    private org.w3.www._2002._03.xkms.AuthenticationType authentication;

    private byte[] revocationCode;

    public RevokeRequestType() {
    }

    public RevokeRequestType(
           org.apache.axis.types.Id id,
           org.apache.axis.types.URI service,
           byte[] nonce,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension,
           org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData,
           org.apache.axis.types.NCName originalRequestId,
           java.math.BigInteger responseLimit,
           org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum[] responseMechanism,
           org.w3.www._2002._03.xkms.RespondWithOpenEnum[] respondWith,
           org.w3.www._2002._03.xkms.PendingNotificationType pendingNotification,
           org.w3.www._2002._03.xkms.KeyBindingType revokeKeyBinding,
           org.w3.www._2002._03.xkms.AuthenticationType authentication,
           byte[] revocationCode) {
        super(
            id,
            service,
            nonce,
            signature,
            messageExtension,
            opaqueClientData,
            originalRequestId,
            responseLimit,
            responseMechanism,
            respondWith,
            pendingNotification);
        this.revokeKeyBinding = revokeKeyBinding;
        this.authentication = authentication;
        this.revocationCode = revocationCode;
    }


    /**
     * Gets the revokeKeyBinding value for this RevokeRequestType.
     * 
     * @return revokeKeyBinding
     */
    public org.w3.www._2002._03.xkms.KeyBindingType getRevokeKeyBinding() {
        return revokeKeyBinding;
    }


    /**
     * Sets the revokeKeyBinding value for this RevokeRequestType.
     * 
     * @param revokeKeyBinding
     */
    public void setRevokeKeyBinding(org.w3.www._2002._03.xkms.KeyBindingType revokeKeyBinding) {
        this.revokeKeyBinding = revokeKeyBinding;
    }


    /**
     * Gets the authentication value for this RevokeRequestType.
     * 
     * @return authentication
     */
    public org.w3.www._2002._03.xkms.AuthenticationType getAuthentication() {
        return authentication;
    }


    /**
     * Sets the authentication value for this RevokeRequestType.
     * 
     * @param authentication
     */
    public void setAuthentication(org.w3.www._2002._03.xkms.AuthenticationType authentication) {
        this.authentication = authentication;
    }


    /**
     * Gets the revocationCode value for this RevokeRequestType.
     * 
     * @return revocationCode
     */
    public byte[] getRevocationCode() {
        return revocationCode;
    }


    /**
     * Sets the revocationCode value for this RevokeRequestType.
     * 
     * @param revocationCode
     */
    public void setRevocationCode(byte[] revocationCode) {
        this.revocationCode = revocationCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RevokeRequestType)) return false;
        RevokeRequestType other = (RevokeRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.revokeKeyBinding==null && other.getRevokeKeyBinding()==null) || 
             (this.revokeKeyBinding!=null &&
              this.revokeKeyBinding.equals(other.getRevokeKeyBinding()))) &&
            ((this.authentication==null && other.getAuthentication()==null) || 
             (this.authentication!=null &&
              this.authentication.equals(other.getAuthentication()))) &&
            ((this.revocationCode==null && other.getRevocationCode()==null) || 
             (this.revocationCode!=null &&
              java.util.Arrays.equals(this.revocationCode, other.getRevocationCode())));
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
        if (getRevokeKeyBinding() != null) {
            _hashCode += getRevokeKeyBinding().hashCode();
        }
        if (getAuthentication() != null) {
            _hashCode += getAuthentication().hashCode();
        }
        if (getRevocationCode() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRevocationCode());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRevocationCode(), i);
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
        new org.apache.axis.description.TypeDesc(RevokeRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revokeKeyBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeKeyBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authentication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Authentication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "AuthenticationType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCodeType"));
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
