/**
 * BasicOCSPResponseType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class BasicOCSPResponseType  implements java.io.Serializable {
    private com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseData tbsResponseData;

    private com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm;

    private byte[] signature;

    private com.safelayer.www.TWS.CertificateType[] certs;

    public BasicOCSPResponseType() {
    }

    public BasicOCSPResponseType(
           com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseData tbsResponseData,
           com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm,
           byte[] signature,
           com.safelayer.www.TWS.CertificateType[] certs) {
           this.tbsResponseData = tbsResponseData;
           this.signatureAlgorithm = signatureAlgorithm;
           this.signature = signature;
           this.certs = certs;
    }


    /**
     * Gets the tbsResponseData value for this BasicOCSPResponseType.
     * 
     * @return tbsResponseData
     */
    public com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseData getTbsResponseData() {
        return tbsResponseData;
    }


    /**
     * Sets the tbsResponseData value for this BasicOCSPResponseType.
     * 
     * @param tbsResponseData
     */
    public void setTbsResponseData(com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseData tbsResponseData) {
        this.tbsResponseData = tbsResponseData;
    }


    /**
     * Gets the signatureAlgorithm value for this BasicOCSPResponseType.
     * 
     * @return signatureAlgorithm
     */
    public com.safelayer.www.TWS.SignatureAlgorithmType getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this BasicOCSPResponseType.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the signature value for this BasicOCSPResponseType.
     * 
     * @return signature
     */
    public byte[] getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this BasicOCSPResponseType.
     * 
     * @param signature
     */
    public void setSignature(byte[] signature) {
        this.signature = signature;
    }


    /**
     * Gets the certs value for this BasicOCSPResponseType.
     * 
     * @return certs
     */
    public com.safelayer.www.TWS.CertificateType[] getCerts() {
        return certs;
    }


    /**
     * Sets the certs value for this BasicOCSPResponseType.
     * 
     * @param certs
     */
    public void setCerts(com.safelayer.www.TWS.CertificateType[] certs) {
        this.certs = certs;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BasicOCSPResponseType)) return false;
        BasicOCSPResponseType other = (BasicOCSPResponseType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.tbsResponseData==null && other.getTbsResponseData()==null) || 
             (this.tbsResponseData!=null &&
              this.tbsResponseData.equals(other.getTbsResponseData()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm()))) &&
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              java.util.Arrays.equals(this.signature, other.getSignature()))) &&
            ((this.certs==null && other.getCerts()==null) || 
             (this.certs!=null &&
              java.util.Arrays.equals(this.certs, other.getCerts())));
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
        if (getTbsResponseData() != null) {
            _hashCode += getTbsResponseData().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
        }
        if (getSignature() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignature());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignature(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCerts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCerts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCerts(), i);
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
        new org.apache.axis.description.TypeDesc(BasicOCSPResponseType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "BasicOCSPResponseType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tbsResponseData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "tbsResponseData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">BasicOCSPResponseType>tbsResponseData"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithmType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "hexBinary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificate"));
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
