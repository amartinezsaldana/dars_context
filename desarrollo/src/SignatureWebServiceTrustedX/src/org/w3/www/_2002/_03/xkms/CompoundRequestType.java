/**
 * CompoundRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class CompoundRequestType  extends org.w3.www._2002._03.xkms.RequestAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.LocateRequestType[] locateRequest;

    private org.w3.www._2002._03.xkms.ValidateRequestType[] validateRequest;

    private org.w3.www._2002._03.xkms.RegisterRequestType[] registerRequest;

    private org.w3.www._2002._03.xkms.ReissueRequestType[] reissueRequest;

    private org.w3.www._2002._03.xkms.RecoverRequestType[] recoverRequest;

    private org.w3.www._2002._03.xkms.RevokeRequestType[] revokeRequest;

    public CompoundRequestType() {
    }

    public CompoundRequestType(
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
           org.w3.www._2002._03.xkms.LocateRequestType[] locateRequest,
           org.w3.www._2002._03.xkms.ValidateRequestType[] validateRequest,
           org.w3.www._2002._03.xkms.RegisterRequestType[] registerRequest,
           org.w3.www._2002._03.xkms.ReissueRequestType[] reissueRequest,
           org.w3.www._2002._03.xkms.RecoverRequestType[] recoverRequest,
           org.w3.www._2002._03.xkms.RevokeRequestType[] revokeRequest) {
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
        this.locateRequest = locateRequest;
        this.validateRequest = validateRequest;
        this.registerRequest = registerRequest;
        this.reissueRequest = reissueRequest;
        this.recoverRequest = recoverRequest;
        this.revokeRequest = revokeRequest;
    }


    /**
     * Gets the locateRequest value for this CompoundRequestType.
     * 
     * @return locateRequest
     */
    public org.w3.www._2002._03.xkms.LocateRequestType[] getLocateRequest() {
        return locateRequest;
    }


    /**
     * Sets the locateRequest value for this CompoundRequestType.
     * 
     * @param locateRequest
     */
    public void setLocateRequest(org.w3.www._2002._03.xkms.LocateRequestType[] locateRequest) {
        this.locateRequest = locateRequest;
    }

    public org.w3.www._2002._03.xkms.LocateRequestType getLocateRequest(int i) {
        return this.locateRequest[i];
    }

    public void setLocateRequest(int i, org.w3.www._2002._03.xkms.LocateRequestType _value) {
        this.locateRequest[i] = _value;
    }


    /**
     * Gets the validateRequest value for this CompoundRequestType.
     * 
     * @return validateRequest
     */
    public org.w3.www._2002._03.xkms.ValidateRequestType[] getValidateRequest() {
        return validateRequest;
    }


    /**
     * Sets the validateRequest value for this CompoundRequestType.
     * 
     * @param validateRequest
     */
    public void setValidateRequest(org.w3.www._2002._03.xkms.ValidateRequestType[] validateRequest) {
        this.validateRequest = validateRequest;
    }

    public org.w3.www._2002._03.xkms.ValidateRequestType getValidateRequest(int i) {
        return this.validateRequest[i];
    }

    public void setValidateRequest(int i, org.w3.www._2002._03.xkms.ValidateRequestType _value) {
        this.validateRequest[i] = _value;
    }


    /**
     * Gets the registerRequest value for this CompoundRequestType.
     * 
     * @return registerRequest
     */
    public org.w3.www._2002._03.xkms.RegisterRequestType[] getRegisterRequest() {
        return registerRequest;
    }


    /**
     * Sets the registerRequest value for this CompoundRequestType.
     * 
     * @param registerRequest
     */
    public void setRegisterRequest(org.w3.www._2002._03.xkms.RegisterRequestType[] registerRequest) {
        this.registerRequest = registerRequest;
    }

    public org.w3.www._2002._03.xkms.RegisterRequestType getRegisterRequest(int i) {
        return this.registerRequest[i];
    }

    public void setRegisterRequest(int i, org.w3.www._2002._03.xkms.RegisterRequestType _value) {
        this.registerRequest[i] = _value;
    }


    /**
     * Gets the reissueRequest value for this CompoundRequestType.
     * 
     * @return reissueRequest
     */
    public org.w3.www._2002._03.xkms.ReissueRequestType[] getReissueRequest() {
        return reissueRequest;
    }


    /**
     * Sets the reissueRequest value for this CompoundRequestType.
     * 
     * @param reissueRequest
     */
    public void setReissueRequest(org.w3.www._2002._03.xkms.ReissueRequestType[] reissueRequest) {
        this.reissueRequest = reissueRequest;
    }

    public org.w3.www._2002._03.xkms.ReissueRequestType getReissueRequest(int i) {
        return this.reissueRequest[i];
    }

    public void setReissueRequest(int i, org.w3.www._2002._03.xkms.ReissueRequestType _value) {
        this.reissueRequest[i] = _value;
    }


    /**
     * Gets the recoverRequest value for this CompoundRequestType.
     * 
     * @return recoverRequest
     */
    public org.w3.www._2002._03.xkms.RecoverRequestType[] getRecoverRequest() {
        return recoverRequest;
    }


    /**
     * Sets the recoverRequest value for this CompoundRequestType.
     * 
     * @param recoverRequest
     */
    public void setRecoverRequest(org.w3.www._2002._03.xkms.RecoverRequestType[] recoverRequest) {
        this.recoverRequest = recoverRequest;
    }

    public org.w3.www._2002._03.xkms.RecoverRequestType getRecoverRequest(int i) {
        return this.recoverRequest[i];
    }

    public void setRecoverRequest(int i, org.w3.www._2002._03.xkms.RecoverRequestType _value) {
        this.recoverRequest[i] = _value;
    }


    /**
     * Gets the revokeRequest value for this CompoundRequestType.
     * 
     * @return revokeRequest
     */
    public org.w3.www._2002._03.xkms.RevokeRequestType[] getRevokeRequest() {
        return revokeRequest;
    }


    /**
     * Sets the revokeRequest value for this CompoundRequestType.
     * 
     * @param revokeRequest
     */
    public void setRevokeRequest(org.w3.www._2002._03.xkms.RevokeRequestType[] revokeRequest) {
        this.revokeRequest = revokeRequest;
    }

    public org.w3.www._2002._03.xkms.RevokeRequestType getRevokeRequest(int i) {
        return this.revokeRequest[i];
    }

    public void setRevokeRequest(int i, org.w3.www._2002._03.xkms.RevokeRequestType _value) {
        this.revokeRequest[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CompoundRequestType)) return false;
        CompoundRequestType other = (CompoundRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.locateRequest==null && other.getLocateRequest()==null) || 
             (this.locateRequest!=null &&
              java.util.Arrays.equals(this.locateRequest, other.getLocateRequest()))) &&
            ((this.validateRequest==null && other.getValidateRequest()==null) || 
             (this.validateRequest!=null &&
              java.util.Arrays.equals(this.validateRequest, other.getValidateRequest()))) &&
            ((this.registerRequest==null && other.getRegisterRequest()==null) || 
             (this.registerRequest!=null &&
              java.util.Arrays.equals(this.registerRequest, other.getRegisterRequest()))) &&
            ((this.reissueRequest==null && other.getReissueRequest()==null) || 
             (this.reissueRequest!=null &&
              java.util.Arrays.equals(this.reissueRequest, other.getReissueRequest()))) &&
            ((this.recoverRequest==null && other.getRecoverRequest()==null) || 
             (this.recoverRequest!=null &&
              java.util.Arrays.equals(this.recoverRequest, other.getRecoverRequest()))) &&
            ((this.revokeRequest==null && other.getRevokeRequest()==null) || 
             (this.revokeRequest!=null &&
              java.util.Arrays.equals(this.revokeRequest, other.getRevokeRequest())));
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
        if (getLocateRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getLocateRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getLocateRequest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getValidateRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getValidateRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getValidateRequest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRegisterRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRegisterRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRegisterRequest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReissueRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReissueRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReissueRequest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRecoverRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRecoverRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRecoverRequest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRevokeRequest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRevokeRequest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRevokeRequest(), i);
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
        new org.apache.axis.description.TypeDesc(CompoundRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundRequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("locateRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("registerRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reissueRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recoverRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revokeRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeRequest"));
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
