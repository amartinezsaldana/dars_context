/**
 * MessageAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public abstract class MessageAbstractType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.SignatureType signature;

    private org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension;

    private org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData;

    private org.apache.axis.types.Id id;  // attribute

    private org.apache.axis.types.URI service;  // attribute

    private byte[] nonce;  // attribute

    public MessageAbstractType() {
    }

    public MessageAbstractType(
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension,
           org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData,
           org.apache.axis.types.Id id,
           org.apache.axis.types.URI service,
           byte[] nonce) {
           this.signature = signature;
           this.messageExtension = messageExtension;
           this.opaqueClientData = opaqueClientData;
           this.id = id;
           this.service = service;
           this.nonce = nonce;
    }


    /**
     * Gets the signature value for this MessageAbstractType.
     * 
     * @return signature
     */
    public org.w3.www._2000._09.xmldsig.SignatureType getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this MessageAbstractType.
     * 
     * @param signature
     */
    public void setSignature(org.w3.www._2000._09.xmldsig.SignatureType signature) {
        this.signature = signature;
    }


    /**
     * Gets the messageExtension value for this MessageAbstractType.
     * 
     * @return messageExtension
     */
    public org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] getMessageExtension() {
        return messageExtension;
    }


    /**
     * Sets the messageExtension value for this MessageAbstractType.
     * 
     * @param messageExtension
     */
    public void setMessageExtension(org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension) {
        this.messageExtension = messageExtension;
    }

    public org.w3.www._2002._03.xkms.MessageExtensionAbstractType getMessageExtension(int i) {
        return this.messageExtension[i];
    }

    public void setMessageExtension(int i, org.w3.www._2002._03.xkms.MessageExtensionAbstractType _value) {
        this.messageExtension[i] = _value;
    }


    /**
     * Gets the opaqueClientData value for this MessageAbstractType.
     * 
     * @return opaqueClientData
     */
    public org.w3.www._2002._03.xkms.OpaqueClientDataType getOpaqueClientData() {
        return opaqueClientData;
    }


    /**
     * Sets the opaqueClientData value for this MessageAbstractType.
     * 
     * @param opaqueClientData
     */
    public void setOpaqueClientData(org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData) {
        this.opaqueClientData = opaqueClientData;
    }


    /**
     * Gets the id value for this MessageAbstractType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this MessageAbstractType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }


    /**
     * Gets the service value for this MessageAbstractType.
     * 
     * @return service
     */
    public org.apache.axis.types.URI getService() {
        return service;
    }


    /**
     * Sets the service value for this MessageAbstractType.
     * 
     * @param service
     */
    public void setService(org.apache.axis.types.URI service) {
        this.service = service;
    }


    /**
     * Gets the nonce value for this MessageAbstractType.
     * 
     * @return nonce
     */
    public byte[] getNonce() {
        return nonce;
    }


    /**
     * Sets the nonce value for this MessageAbstractType.
     * 
     * @param nonce
     */
    public void setNonce(byte[] nonce) {
        this.nonce = nonce;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MessageAbstractType)) return false;
        MessageAbstractType other = (MessageAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              this.signature.equals(other.getSignature()))) &&
            ((this.messageExtension==null && other.getMessageExtension()==null) || 
             (this.messageExtension!=null &&
              java.util.Arrays.equals(this.messageExtension, other.getMessageExtension()))) &&
            ((this.opaqueClientData==null && other.getOpaqueClientData()==null) || 
             (this.opaqueClientData!=null &&
              this.opaqueClientData.equals(other.getOpaqueClientData()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService()))) &&
            ((this.nonce==null && other.getNonce()==null) || 
             (this.nonce!=null &&
              java.util.Arrays.equals(this.nonce, other.getNonce())));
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
        if (getSignature() != null) {
            _hashCode += getSignature().hashCode();
        }
        if (getMessageExtension() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMessageExtension());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMessageExtension(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOpaqueClientData() != null) {
            _hashCode += getOpaqueClientData().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        if (getNonce() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNonce());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNonce(), i);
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
        new org.apache.axis.description.TypeDesc(MessageAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageAbstractType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("service");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Service"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonce");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nonce"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("messageExtension");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageExtension"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageExtension"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("opaqueClientData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "OpaqueClientData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "OpaqueClientDataType"));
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
