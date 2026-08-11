/**
 * RequestAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public abstract class RequestAbstractType  extends org.w3.www._2002._03.xkms.MessageAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum[] responseMechanism;

    private org.w3.www._2002._03.xkms.RespondWithOpenEnum[] respondWith;

    private org.w3.www._2002._03.xkms.PendingNotificationType pendingNotification;

    private org.apache.axis.types.NCName originalRequestId;  // attribute

    private java.math.BigInteger responseLimit;  // attribute

    public RequestAbstractType() {
    }

    public RequestAbstractType(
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
           org.w3.www._2002._03.xkms.PendingNotificationType pendingNotification) {
        super(
    		signature,
            messageExtension,
            opaqueClientData,
            id,
            service,
            nonce
            );
        this.originalRequestId = originalRequestId;
        this.responseLimit = responseLimit;
        this.responseMechanism = responseMechanism;
        this.respondWith = respondWith;
        this.pendingNotification = pendingNotification;
    }


    /**
     * Gets the responseMechanism value for this RequestAbstractType.
     * 
     * @return responseMechanism
     */
    public org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum[] getResponseMechanism() {
        return responseMechanism;
    }


    /**
     * Sets the responseMechanism value for this RequestAbstractType.
     * 
     * @param responseMechanism
     */
    public void setResponseMechanism(org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum[] responseMechanism) {
        this.responseMechanism = responseMechanism;
    }

    public org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum getResponseMechanism(int i) {
        return this.responseMechanism[i];
    }

    public void setResponseMechanism(int i, org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum _value) {
        this.responseMechanism[i] = _value;
    }


    /**
     * Gets the respondWith value for this RequestAbstractType.
     * 
     * @return respondWith
     */
    public org.w3.www._2002._03.xkms.RespondWithOpenEnum[] getRespondWith() {
        return respondWith;
    }


    /**
     * Sets the respondWith value for this RequestAbstractType.
     * 
     * @param respondWith
     */
    public void setRespondWith(org.w3.www._2002._03.xkms.RespondWithOpenEnum[] respondWith) {
        this.respondWith = respondWith;
    }

    public org.w3.www._2002._03.xkms.RespondWithOpenEnum getRespondWith(int i) {
        return this.respondWith[i];
    }

    public void setRespondWith(int i, org.w3.www._2002._03.xkms.RespondWithOpenEnum _value) {
        this.respondWith[i] = _value;
    }


    /**
     * Gets the pendingNotification value for this RequestAbstractType.
     * 
     * @return pendingNotification
     */
    public org.w3.www._2002._03.xkms.PendingNotificationType getPendingNotification() {
        return pendingNotification;
    }


    /**
     * Sets the pendingNotification value for this RequestAbstractType.
     * 
     * @param pendingNotification
     */
    public void setPendingNotification(org.w3.www._2002._03.xkms.PendingNotificationType pendingNotification) {
        this.pendingNotification = pendingNotification;
    }


    /**
     * Gets the originalRequestId value for this RequestAbstractType.
     * 
     * @return originalRequestId
     */
    public org.apache.axis.types.NCName getOriginalRequestId() {
        return originalRequestId;
    }


    /**
     * Sets the originalRequestId value for this RequestAbstractType.
     * 
     * @param originalRequestId
     */
    public void setOriginalRequestId(org.apache.axis.types.NCName originalRequestId) {
        this.originalRequestId = originalRequestId;
    }


    /**
     * Gets the responseLimit value for this RequestAbstractType.
     * 
     * @return responseLimit
     */
    public java.math.BigInteger getResponseLimit() {
        return responseLimit;
    }


    /**
     * Sets the responseLimit value for this RequestAbstractType.
     * 
     * @param responseLimit
     */
    public void setResponseLimit(java.math.BigInteger responseLimit) {
        this.responseLimit = responseLimit;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RequestAbstractType)) return false;
        RequestAbstractType other = (RequestAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.responseMechanism==null && other.getResponseMechanism()==null) || 
             (this.responseMechanism!=null &&
              java.util.Arrays.equals(this.responseMechanism, other.getResponseMechanism()))) &&
            ((this.respondWith==null && other.getRespondWith()==null) || 
             (this.respondWith!=null &&
              java.util.Arrays.equals(this.respondWith, other.getRespondWith()))) &&
            ((this.pendingNotification==null && other.getPendingNotification()==null) || 
             (this.pendingNotification!=null &&
              this.pendingNotification.equals(other.getPendingNotification()))) &&
            ((this.originalRequestId==null && other.getOriginalRequestId()==null) || 
             (this.originalRequestId!=null &&
              this.originalRequestId.equals(other.getOriginalRequestId()))) &&
            ((this.responseLimit==null && other.getResponseLimit()==null) || 
             (this.responseLimit!=null &&
              this.responseLimit.equals(other.getResponseLimit())));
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
        if (getResponseMechanism() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getResponseMechanism());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getResponseMechanism(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRespondWith() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRespondWith());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRespondWith(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPendingNotification() != null) {
            _hashCode += getPendingNotification().hashCode();
        }
        if (getOriginalRequestId() != null) {
            _hashCode += getOriginalRequestId().hashCode();
        }
        if (getResponseLimit() != null) {
            _hashCode += getResponseLimit().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RequestAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RequestAbstractType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originalRequestId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginalRequestId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "NCName"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("responseLimit");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ResponseLimit"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseMechanism");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResponseMechanism"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResponseMechanism"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("respondWith");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RespondWith"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RespondWith"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pendingNotification");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PendingNotification"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PendingNotificationType"));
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
