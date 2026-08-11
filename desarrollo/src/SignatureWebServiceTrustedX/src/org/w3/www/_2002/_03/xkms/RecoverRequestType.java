/**
 * RecoverRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class RecoverRequestType  extends org.w3.www._2002._03.xkms.RequestAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.KeyBindingType recoverKeyBinding;

    private org.w3.www._2002._03.xkms.AuthenticationType authentication;

    public RecoverRequestType() {
    }

    public RecoverRequestType(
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
           org.w3.www._2002._03.xkms.KeyBindingType recoverKeyBinding,
           org.w3.www._2002._03.xkms.AuthenticationType authentication) {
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
        this.recoverKeyBinding = recoverKeyBinding;
        this.authentication = authentication;
    }


    /**
     * Gets the recoverKeyBinding value for this RecoverRequestType.
     * 
     * @return recoverKeyBinding
     */
    public org.w3.www._2002._03.xkms.KeyBindingType getRecoverKeyBinding() {
        return recoverKeyBinding;
    }


    /**
     * Sets the recoverKeyBinding value for this RecoverRequestType.
     * 
     * @param recoverKeyBinding
     */
    public void setRecoverKeyBinding(org.w3.www._2002._03.xkms.KeyBindingType recoverKeyBinding) {
        this.recoverKeyBinding = recoverKeyBinding;
    }


    /**
     * Gets the authentication value for this RecoverRequestType.
     * 
     * @return authentication
     */
    public org.w3.www._2002._03.xkms.AuthenticationType getAuthentication() {
        return authentication;
    }


    /**
     * Sets the authentication value for this RecoverRequestType.
     * 
     * @param authentication
     */
    public void setAuthentication(org.w3.www._2002._03.xkms.AuthenticationType authentication) {
        this.authentication = authentication;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RecoverRequestType)) return false;
        RecoverRequestType other = (RecoverRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.recoverKeyBinding==null && other.getRecoverKeyBinding()==null) || 
             (this.recoverKeyBinding!=null &&
              this.recoverKeyBinding.equals(other.getRecoverKeyBinding()))) &&
            ((this.authentication==null && other.getAuthentication()==null) || 
             (this.authentication!=null &&
              this.authentication.equals(other.getAuthentication())));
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
        if (getRecoverKeyBinding() != null) {
            _hashCode += getRecoverKeyBinding().hashCode();
        }
        if (getAuthentication() != null) {
            _hashCode += getAuthentication().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RecoverRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recoverKeyBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverKeyBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authentication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Authentication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "AuthenticationType"));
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
