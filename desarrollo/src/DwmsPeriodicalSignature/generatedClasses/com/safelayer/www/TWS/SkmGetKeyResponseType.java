/**
 * SkmGetKeyResponseType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SkmGetKeyResponseType  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result;

    private java.lang.String keyId;

    private com.safelayer.www.TWS.Base64Binary key;

    private com.safelayer.www.TWS.Base64Binary encryptedKey;

    private java.lang.String resource;

    private com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm;

    private java.lang.String requestID;  // attribute

    private java.lang.String service;  // attribute

    public SkmGetKeyResponseType() {
    }

    public SkmGetKeyResponseType(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result,
           java.lang.String keyId,
           com.safelayer.www.TWS.Base64Binary key,
           com.safelayer.www.TWS.Base64Binary encryptedKey,
           java.lang.String resource,
           com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm,
           java.lang.String requestID,
           java.lang.String service) {
           this.result = result;
           this.keyId = keyId;
           this.key = key;
           this.encryptedKey = encryptedKey;
           this.resource = resource;
           this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
           this.requestID = requestID;
           this.service = service;
    }


    /**
     * Gets the result value for this SkmGetKeyResponseType.
     * 
     * @return result
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this SkmGetKeyResponseType.
     * 
     * @param result
     */
    public void setResult(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result) {
        this.result = result;
    }


    /**
     * Gets the keyId value for this SkmGetKeyResponseType.
     * 
     * @return keyId
     */
    public java.lang.String getKeyId() {
        return keyId;
    }


    /**
     * Sets the keyId value for this SkmGetKeyResponseType.
     * 
     * @param keyId
     */
    public void setKeyId(java.lang.String keyId) {
        this.keyId = keyId;
    }


    /**
     * Gets the key value for this SkmGetKeyResponseType.
     * 
     * @return key
     */
    public com.safelayer.www.TWS.Base64Binary getKey() {
        return key;
    }


    /**
     * Sets the key value for this SkmGetKeyResponseType.
     * 
     * @param key
     */
    public void setKey(com.safelayer.www.TWS.Base64Binary key) {
        this.key = key;
    }


    /**
     * Gets the encryptedKey value for this SkmGetKeyResponseType.
     * 
     * @return encryptedKey
     */
    public com.safelayer.www.TWS.Base64Binary getEncryptedKey() {
        return encryptedKey;
    }


    /**
     * Sets the encryptedKey value for this SkmGetKeyResponseType.
     * 
     * @param encryptedKey
     */
    public void setEncryptedKey(com.safelayer.www.TWS.Base64Binary encryptedKey) {
        this.encryptedKey = encryptedKey;
    }


    /**
     * Gets the resource value for this SkmGetKeyResponseType.
     * 
     * @return resource
     */
    public java.lang.String getResource() {
        return resource;
    }


    /**
     * Sets the resource value for this SkmGetKeyResponseType.
     * 
     * @param resource
     */
    public void setResource(java.lang.String resource) {
        this.resource = resource;
    }


    /**
     * Gets the symmetricKeyAlgorithm value for this SkmGetKeyResponseType.
     * 
     * @return symmetricKeyAlgorithm
     */
    public com.safelayer.www.TWS.SymmetricKeyAlgorithmType getSymmetricKeyAlgorithm() {
        return symmetricKeyAlgorithm;
    }


    /**
     * Sets the symmetricKeyAlgorithm value for this SkmGetKeyResponseType.
     * 
     * @param symmetricKeyAlgorithm
     */
    public void setSymmetricKeyAlgorithm(com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm) {
        this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
    }


    /**
     * Gets the requestID value for this SkmGetKeyResponseType.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this SkmGetKeyResponseType.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }


    /**
     * Gets the service value for this SkmGetKeyResponseType.
     * 
     * @return service
     */
    public java.lang.String getService() {
        return service;
    }


    /**
     * Sets the service value for this SkmGetKeyResponseType.
     * 
     * @param service
     */
    public void setService(java.lang.String service) {
        this.service = service;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SkmGetKeyResponseType)) return false;
        SkmGetKeyResponseType other = (SkmGetKeyResponseType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult()))) &&
            ((this.keyId==null && other.getKeyId()==null) || 
             (this.keyId!=null &&
              this.keyId.equals(other.getKeyId()))) &&
            ((this.key==null && other.getKey()==null) || 
             (this.key!=null &&
              this.key.equals(other.getKey()))) &&
            ((this.encryptedKey==null && other.getEncryptedKey()==null) || 
             (this.encryptedKey!=null &&
              this.encryptedKey.equals(other.getEncryptedKey()))) &&
            ((this.resource==null && other.getResource()==null) || 
             (this.resource!=null &&
              this.resource.equals(other.getResource()))) &&
            ((this.symmetricKeyAlgorithm==null && other.getSymmetricKeyAlgorithm()==null) || 
             (this.symmetricKeyAlgorithm!=null &&
              this.symmetricKeyAlgorithm.equals(other.getSymmetricKeyAlgorithm()))) &&
            ((this.requestID==null && other.getRequestID()==null) || 
             (this.requestID!=null &&
              this.requestID.equals(other.getRequestID()))) &&
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService())));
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
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        if (getKeyId() != null) {
            _hashCode += getKeyId().hashCode();
        }
        if (getKey() != null) {
            _hashCode += getKey().hashCode();
        }
        if (getEncryptedKey() != null) {
            _hashCode += getEncryptedKey().hashCode();
        }
        if (getResource() != null) {
            _hashCode += getResource().hashCode();
        }
        if (getSymmetricKeyAlgorithm() != null) {
            _hashCode += getSymmetricKeyAlgorithm().hashCode();
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SkmGetKeyResponseType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGetKeyResponseType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("service");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Service"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result"));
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
