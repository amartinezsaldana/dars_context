/**
 * SymmetricKeyInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SymmetricKeyInfo  implements java.io.Serializable {
    private com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm;

    private java.math.BigInteger effectiveKeyLength;

    private byte[] encryptionKey;

    private byte[] keyEncryptionKeyId;

    private byte[] initializationVector;

    public SymmetricKeyInfo() {
    }

    public SymmetricKeyInfo(
           com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm,
           java.math.BigInteger effectiveKeyLength,
           byte[] encryptionKey,
           byte[] keyEncryptionKeyId,
           byte[] initializationVector) {
           this.CEAlgorithm = CEAlgorithm;
           this.effectiveKeyLength = effectiveKeyLength;
           this.encryptionKey = encryptionKey;
           this.keyEncryptionKeyId = keyEncryptionKeyId;
           this.initializationVector = initializationVector;
    }


    /**
     * Gets the CEAlgorithm value for this SymmetricKeyInfo.
     * 
     * @return CEAlgorithm
     */
    public com.safelayer.www.TWS.SymmetricAlgorithmType getCEAlgorithm() {
        return CEAlgorithm;
    }


    /**
     * Sets the CEAlgorithm value for this SymmetricKeyInfo.
     * 
     * @param CEAlgorithm
     */
    public void setCEAlgorithm(com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm) {
        this.CEAlgorithm = CEAlgorithm;
    }


    /**
     * Gets the effectiveKeyLength value for this SymmetricKeyInfo.
     * 
     * @return effectiveKeyLength
     */
    public java.math.BigInteger getEffectiveKeyLength() {
        return effectiveKeyLength;
    }


    /**
     * Sets the effectiveKeyLength value for this SymmetricKeyInfo.
     * 
     * @param effectiveKeyLength
     */
    public void setEffectiveKeyLength(java.math.BigInteger effectiveKeyLength) {
        this.effectiveKeyLength = effectiveKeyLength;
    }


    /**
     * Gets the encryptionKey value for this SymmetricKeyInfo.
     * 
     * @return encryptionKey
     */
    public byte[] getEncryptionKey() {
        return encryptionKey;
    }


    /**
     * Sets the encryptionKey value for this SymmetricKeyInfo.
     * 
     * @param encryptionKey
     */
    public void setEncryptionKey(byte[] encryptionKey) {
        this.encryptionKey = encryptionKey;
    }


    /**
     * Gets the keyEncryptionKeyId value for this SymmetricKeyInfo.
     * 
     * @return keyEncryptionKeyId
     */
    public byte[] getKeyEncryptionKeyId() {
        return keyEncryptionKeyId;
    }


    /**
     * Sets the keyEncryptionKeyId value for this SymmetricKeyInfo.
     * 
     * @param keyEncryptionKeyId
     */
    public void setKeyEncryptionKeyId(byte[] keyEncryptionKeyId) {
        this.keyEncryptionKeyId = keyEncryptionKeyId;
    }


    /**
     * Gets the initializationVector value for this SymmetricKeyInfo.
     * 
     * @return initializationVector
     */
    public byte[] getInitializationVector() {
        return initializationVector;
    }


    /**
     * Sets the initializationVector value for this SymmetricKeyInfo.
     * 
     * @param initializationVector
     */
    public void setInitializationVector(byte[] initializationVector) {
        this.initializationVector = initializationVector;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SymmetricKeyInfo)) return false;
        SymmetricKeyInfo other = (SymmetricKeyInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.CEAlgorithm==null && other.getCEAlgorithm()==null) || 
             (this.CEAlgorithm!=null &&
              this.CEAlgorithm.equals(other.getCEAlgorithm()))) &&
            ((this.effectiveKeyLength==null && other.getEffectiveKeyLength()==null) || 
             (this.effectiveKeyLength!=null &&
              this.effectiveKeyLength.equals(other.getEffectiveKeyLength()))) &&
            ((this.encryptionKey==null && other.getEncryptionKey()==null) || 
             (this.encryptionKey!=null &&
              java.util.Arrays.equals(this.encryptionKey, other.getEncryptionKey()))) &&
            ((this.keyEncryptionKeyId==null && other.getKeyEncryptionKeyId()==null) || 
             (this.keyEncryptionKeyId!=null &&
              java.util.Arrays.equals(this.keyEncryptionKeyId, other.getKeyEncryptionKeyId()))) &&
            ((this.initializationVector==null && other.getInitializationVector()==null) || 
             (this.initializationVector!=null &&
              java.util.Arrays.equals(this.initializationVector, other.getInitializationVector())));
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
        if (getCEAlgorithm() != null) {
            _hashCode += getCEAlgorithm().hashCode();
        }
        if (getEffectiveKeyLength() != null) {
            _hashCode += getEffectiveKeyLength().hashCode();
        }
        if (getEncryptionKey() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEncryptionKey());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEncryptionKey(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getKeyEncryptionKeyId() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyEncryptionKeyId());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyEncryptionKeyId(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInitializationVector() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInitializationVector());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInitializationVector(), i);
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
        new org.apache.axis.description.TypeDesc(SymmetricKeyInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SymmetricKeyInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CEAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CEAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricAlgorithmType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("effectiveKeyLength");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EffectiveKeyLength"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptionKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptionKey"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyEncryptionKeyId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyEncryptionKeyId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("initializationVector");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "InitializationVector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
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
