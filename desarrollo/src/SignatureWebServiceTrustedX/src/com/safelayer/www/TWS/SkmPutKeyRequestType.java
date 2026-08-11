/**
 * SkmPutKeyRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SkmPutKeyRequestType  implements java.io.Serializable {
    private com.safelayer.www.TWS.Base64Binary key;

    private com.safelayer.www.TWS.Base64Binary encryptedKey;

    private java.lang.String resource;

    private org.apache.axis.types.URI servicePolicy;

    private java.lang.String keyId;

    private com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm;

    private java.lang.String requestID;  // attribute

    public SkmPutKeyRequestType() {
    }

    public SkmPutKeyRequestType(
           com.safelayer.www.TWS.Base64Binary key,
           com.safelayer.www.TWS.Base64Binary encryptedKey,
           java.lang.String resource,
           org.apache.axis.types.URI servicePolicy,
           java.lang.String keyId,
           com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm,
           java.lang.String requestID) {
           this.key = key;
           this.encryptedKey = encryptedKey;
           this.resource = resource;
           this.servicePolicy = servicePolicy;
           this.keyId = keyId;
           this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
           this.requestID = requestID;
    }


    /**
     * Gets the key value for this SkmPutKeyRequestType.
     * 
     * @return key
     */
    public com.safelayer.www.TWS.Base64Binary getKey() {
        return key;
    }


    /**
     * Sets the key value for this SkmPutKeyRequestType.
     * 
     * @param key
     */
    public void setKey(com.safelayer.www.TWS.Base64Binary key) {
        this.key = key;
    }


    /**
     * Gets the encryptedKey value for this SkmPutKeyRequestType.
     * 
     * @return encryptedKey
     */
    public com.safelayer.www.TWS.Base64Binary getEncryptedKey() {
        return encryptedKey;
    }


    /**
     * Sets the encryptedKey value for this SkmPutKeyRequestType.
     * 
     * @param encryptedKey
     */
    public void setEncryptedKey(com.safelayer.www.TWS.Base64Binary encryptedKey) {
        this.encryptedKey = encryptedKey;
    }


    /**
     * Gets the resource value for this SkmPutKeyRequestType.
     * 
     * @return resource
     */
    public java.lang.String getResource() {
        return resource;
    }


    /**
     * Sets the resource value for this SkmPutKeyRequestType.
     * 
     * @param resource
     */
    public void setResource(java.lang.String resource) {
        this.resource = resource;
    }


    /**
     * Gets the servicePolicy value for this SkmPutKeyRequestType.
     * 
     * @return servicePolicy
     */
    public org.apache.axis.types.URI getServicePolicy() {
        return servicePolicy;
    }


    /**
     * Sets the servicePolicy value for this SkmPutKeyRequestType.
     * 
     * @param servicePolicy
     */
    public void setServicePolicy(org.apache.axis.types.URI servicePolicy) {
        this.servicePolicy = servicePolicy;
    }


    /**
     * Gets the keyId value for this SkmPutKeyRequestType.
     * 
     * @return keyId
     */
    public java.lang.String getKeyId() {
        return keyId;
    }


    /**
     * Sets the keyId value for this SkmPutKeyRequestType.
     * 
     * @param keyId
     */
    public void setKeyId(java.lang.String keyId) {
        this.keyId = keyId;
    }


    /**
     * Gets the symmetricKeyAlgorithm value for this SkmPutKeyRequestType.
     * 
     * @return symmetricKeyAlgorithm
     */
    public com.safelayer.www.TWS.SymmetricKeyAlgorithmType getSymmetricKeyAlgorithm() {
        return symmetricKeyAlgorithm;
    }


    /**
     * Sets the symmetricKeyAlgorithm value for this SkmPutKeyRequestType.
     * 
     * @param symmetricKeyAlgorithm
     */
    public void setSymmetricKeyAlgorithm(com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm) {
        this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
    }


    /**
     * Gets the requestID value for this SkmPutKeyRequestType.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this SkmPutKeyRequestType.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SkmPutKeyRequestType)) return false;
        SkmPutKeyRequestType other = (SkmPutKeyRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.key==null && other.getKey()==null) || 
             (this.key!=null &&
              this.key.equals(other.getKey()))) &&
            ((this.encryptedKey==null && other.getEncryptedKey()==null) || 
             (this.encryptedKey!=null &&
              this.encryptedKey.equals(other.getEncryptedKey()))) &&
            ((this.resource==null && other.getResource()==null) || 
             (this.resource!=null &&
              this.resource.equals(other.getResource()))) &&
            ((this.servicePolicy==null && other.getServicePolicy()==null) || 
             (this.servicePolicy!=null &&
              this.servicePolicy.equals(other.getServicePolicy()))) &&
            ((this.keyId==null && other.getKeyId()==null) || 
             (this.keyId!=null &&
              this.keyId.equals(other.getKeyId()))) &&
            ((this.symmetricKeyAlgorithm==null && other.getSymmetricKeyAlgorithm()==null) || 
             (this.symmetricKeyAlgorithm!=null &&
              this.symmetricKeyAlgorithm.equals(other.getSymmetricKeyAlgorithm()))) &&
            ((this.requestID==null && other.getRequestID()==null) || 
             (this.requestID!=null &&
              this.requestID.equals(other.getRequestID())));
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
        if (getKey() != null) {
            _hashCode += getKey().hashCode();
        }
        if (getEncryptedKey() != null) {
            _hashCode += getEncryptedKey().hashCode();
        }
        if (getResource() != null) {
            _hashCode += getResource().hashCode();
        }
        if (getServicePolicy() != null) {
            _hashCode += getServicePolicy().hashCode();
        }
        if (getKeyId() != null) {
            _hashCode += getKeyId().hashCode();
        }
        if (getSymmetricKeyAlgorithm() != null) {
            _hashCode += getSymmetricKeyAlgorithm().hashCode();
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SkmPutKeyRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmPutKeyRequestType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("key");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Key"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptedKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptedKey"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("resource");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Resource"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ServicePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("symmetricKeyAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithmType"));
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
