/**
 * ReissueRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class ReissueRequestType  extends org.w3.www._2002._03.xkms.RequestAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.KeyBindingType reissueKeyBinding;

    private org.w3.www._2002._03.xkms.AuthenticationType authentication;

    private org.w3.www._2002._03.xkms.ProofOfPossessionType proofOfPossession;

    public ReissueRequestType() {
    }

    public ReissueRequestType(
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
           org.w3.www._2002._03.xkms.KeyBindingType reissueKeyBinding,
           org.w3.www._2002._03.xkms.AuthenticationType authentication,
           org.w3.www._2002._03.xkms.ProofOfPossessionType proofOfPossession) {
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
        this.reissueKeyBinding = reissueKeyBinding;
        this.authentication = authentication;
        this.proofOfPossession = proofOfPossession;
    }


    /**
     * Gets the reissueKeyBinding value for this ReissueRequestType.
     * 
     * @return reissueKeyBinding
     */
    public org.w3.www._2002._03.xkms.KeyBindingType getReissueKeyBinding() {
        return reissueKeyBinding;
    }


    /**
     * Sets the reissueKeyBinding value for this ReissueRequestType.
     * 
     * @param reissueKeyBinding
     */
    public void setReissueKeyBinding(org.w3.www._2002._03.xkms.KeyBindingType reissueKeyBinding) {
        this.reissueKeyBinding = reissueKeyBinding;
    }


    /**
     * Gets the authentication value for this ReissueRequestType.
     * 
     * @return authentication
     */
    public org.w3.www._2002._03.xkms.AuthenticationType getAuthentication() {
        return authentication;
    }


    /**
     * Sets the authentication value for this ReissueRequestType.
     * 
     * @param authentication
     */
    public void setAuthentication(org.w3.www._2002._03.xkms.AuthenticationType authentication) {
        this.authentication = authentication;
    }


    /**
     * Gets the proofOfPossession value for this ReissueRequestType.
     * 
     * @return proofOfPossession
     */
    public org.w3.www._2002._03.xkms.ProofOfPossessionType getProofOfPossession() {
        return proofOfPossession;
    }


    /**
     * Sets the proofOfPossession value for this ReissueRequestType.
     * 
     * @param proofOfPossession
     */
    public void setProofOfPossession(org.w3.www._2002._03.xkms.ProofOfPossessionType proofOfPossession) {
        this.proofOfPossession = proofOfPossession;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ReissueRequestType)) return false;
        ReissueRequestType other = (ReissueRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.reissueKeyBinding==null && other.getReissueKeyBinding()==null) || 
             (this.reissueKeyBinding!=null &&
              this.reissueKeyBinding.equals(other.getReissueKeyBinding()))) &&
            ((this.authentication==null && other.getAuthentication()==null) || 
             (this.authentication!=null &&
              this.authentication.equals(other.getAuthentication()))) &&
            ((this.proofOfPossession==null && other.getProofOfPossession()==null) || 
             (this.proofOfPossession!=null &&
              this.proofOfPossession.equals(other.getProofOfPossession())));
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
        if (getReissueKeyBinding() != null) {
            _hashCode += getReissueKeyBinding().hashCode();
        }
        if (getAuthentication() != null) {
            _hashCode += getAuthentication().hashCode();
        }
        if (getProofOfPossession() != null) {
            _hashCode += getProofOfPossession().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ReissueRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reissueKeyBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueKeyBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authentication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Authentication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "AuthenticationType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("proofOfPossession");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ProofOfPossession"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ProofOfPossessionType"));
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
