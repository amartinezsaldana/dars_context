/**
 * CertificateTypeTbsCertificate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertificateTypeTbsCertificate  implements java.io.Serializable {
    private java.lang.String subject;

    private java.math.BigInteger version;

    private java.lang.String issuer;

    private byte[] serialNumber;

    private com.safelayer.www.TWS.ValidityType validity;

    private com.safelayer.www.TWS.CertExtensionType[] extensions;

    private com.safelayer.www.TWS.CertificateTypeTbsCertificateSubjectPublicKeyInfo subjectPublicKeyInfo;

    private java.lang.String issuerUniqueIdentifier;

    private java.lang.String subjectUniqueIdentifier;

    private com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm;

    public CertificateTypeTbsCertificate() {
    }

    public CertificateTypeTbsCertificate(
           java.lang.String subject,
           java.math.BigInteger version,
           java.lang.String issuer,
           byte[] serialNumber,
           com.safelayer.www.TWS.ValidityType validity,
           com.safelayer.www.TWS.CertExtensionType[] extensions,
           com.safelayer.www.TWS.CertificateTypeTbsCertificateSubjectPublicKeyInfo subjectPublicKeyInfo,
           java.lang.String issuerUniqueIdentifier,
           java.lang.String subjectUniqueIdentifier,
           com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm) {
           this.subject = subject;
           this.version = version;
           this.issuer = issuer;
           this.serialNumber = serialNumber;
           this.validity = validity;
           this.extensions = extensions;
           this.subjectPublicKeyInfo = subjectPublicKeyInfo;
           this.issuerUniqueIdentifier = issuerUniqueIdentifier;
           this.subjectUniqueIdentifier = subjectUniqueIdentifier;
           this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the subject value for this CertificateTypeTbsCertificate.
     * 
     * @return subject
     */
    public java.lang.String getSubject() {
        return subject;
    }


    /**
     * Sets the subject value for this CertificateTypeTbsCertificate.
     * 
     * @param subject
     */
    public void setSubject(java.lang.String subject) {
        this.subject = subject;
    }


    /**
     * Gets the version value for this CertificateTypeTbsCertificate.
     * 
     * @return version
     */
    public java.math.BigInteger getVersion() {
        return version;
    }


    /**
     * Sets the version value for this CertificateTypeTbsCertificate.
     * 
     * @param version
     */
    public void setVersion(java.math.BigInteger version) {
        this.version = version;
    }


    /**
     * Gets the issuer value for this CertificateTypeTbsCertificate.
     * 
     * @return issuer
     */
    public java.lang.String getIssuer() {
        return issuer;
    }


    /**
     * Sets the issuer value for this CertificateTypeTbsCertificate.
     * 
     * @param issuer
     */
    public void setIssuer(java.lang.String issuer) {
        this.issuer = issuer;
    }


    /**
     * Gets the serialNumber value for this CertificateTypeTbsCertificate.
     * 
     * @return serialNumber
     */
    public byte[] getSerialNumber() {
        return serialNumber;
    }


    /**
     * Sets the serialNumber value for this CertificateTypeTbsCertificate.
     * 
     * @param serialNumber
     */
    public void setSerialNumber(byte[] serialNumber) {
        this.serialNumber = serialNumber;
    }


    /**
     * Gets the validity value for this CertificateTypeTbsCertificate.
     * 
     * @return validity
     */
    public com.safelayer.www.TWS.ValidityType getValidity() {
        return validity;
    }


    /**
     * Sets the validity value for this CertificateTypeTbsCertificate.
     * 
     * @param validity
     */
    public void setValidity(com.safelayer.www.TWS.ValidityType validity) {
        this.validity = validity;
    }


    /**
     * Gets the extensions value for this CertificateTypeTbsCertificate.
     * 
     * @return extensions
     */
    public com.safelayer.www.TWS.CertExtensionType[] getExtensions() {
        return extensions;
    }


    /**
     * Sets the extensions value for this CertificateTypeTbsCertificate.
     * 
     * @param extensions
     */
    public void setExtensions(com.safelayer.www.TWS.CertExtensionType[] extensions) {
        this.extensions = extensions;
    }


    /**
     * Gets the subjectPublicKeyInfo value for this CertificateTypeTbsCertificate.
     * 
     * @return subjectPublicKeyInfo
     */
    public com.safelayer.www.TWS.CertificateTypeTbsCertificateSubjectPublicKeyInfo getSubjectPublicKeyInfo() {
        return subjectPublicKeyInfo;
    }


    /**
     * Sets the subjectPublicKeyInfo value for this CertificateTypeTbsCertificate.
     * 
     * @param subjectPublicKeyInfo
     */
    public void setSubjectPublicKeyInfo(com.safelayer.www.TWS.CertificateTypeTbsCertificateSubjectPublicKeyInfo subjectPublicKeyInfo) {
        this.subjectPublicKeyInfo = subjectPublicKeyInfo;
    }


    /**
     * Gets the issuerUniqueIdentifier value for this CertificateTypeTbsCertificate.
     * 
     * @return issuerUniqueIdentifier
     */
    public java.lang.String getIssuerUniqueIdentifier() {
        return issuerUniqueIdentifier;
    }


    /**
     * Sets the issuerUniqueIdentifier value for this CertificateTypeTbsCertificate.
     * 
     * @param issuerUniqueIdentifier
     */
    public void setIssuerUniqueIdentifier(java.lang.String issuerUniqueIdentifier) {
        this.issuerUniqueIdentifier = issuerUniqueIdentifier;
    }


    /**
     * Gets the subjectUniqueIdentifier value for this CertificateTypeTbsCertificate.
     * 
     * @return subjectUniqueIdentifier
     */
    public java.lang.String getSubjectUniqueIdentifier() {
        return subjectUniqueIdentifier;
    }


    /**
     * Sets the subjectUniqueIdentifier value for this CertificateTypeTbsCertificate.
     * 
     * @param subjectUniqueIdentifier
     */
    public void setSubjectUniqueIdentifier(java.lang.String subjectUniqueIdentifier) {
        this.subjectUniqueIdentifier = subjectUniqueIdentifier;
    }


    /**
     * Gets the signatureAlgorithm value for this CertificateTypeTbsCertificate.
     * 
     * @return signatureAlgorithm
     */
    public com.safelayer.www.TWS.SignatureAlgorithmType getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this CertificateTypeTbsCertificate.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertificateTypeTbsCertificate)) return false;
        CertificateTypeTbsCertificate other = (CertificateTypeTbsCertificate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.subject==null && other.getSubject()==null) || 
             (this.subject!=null &&
              this.subject.equals(other.getSubject()))) &&
            ((this.version==null && other.getVersion()==null) || 
             (this.version!=null &&
              this.version.equals(other.getVersion()))) &&
            ((this.issuer==null && other.getIssuer()==null) || 
             (this.issuer!=null &&
              this.issuer.equals(other.getIssuer()))) &&
            ((this.serialNumber==null && other.getSerialNumber()==null) || 
             (this.serialNumber!=null &&
              java.util.Arrays.equals(this.serialNumber, other.getSerialNumber()))) &&
            ((this.validity==null && other.getValidity()==null) || 
             (this.validity!=null &&
              this.validity.equals(other.getValidity()))) &&
            ((this.extensions==null && other.getExtensions()==null) || 
             (this.extensions!=null &&
              java.util.Arrays.equals(this.extensions, other.getExtensions()))) &&
            ((this.subjectPublicKeyInfo==null && other.getSubjectPublicKeyInfo()==null) || 
             (this.subjectPublicKeyInfo!=null &&
              this.subjectPublicKeyInfo.equals(other.getSubjectPublicKeyInfo()))) &&
            ((this.issuerUniqueIdentifier==null && other.getIssuerUniqueIdentifier()==null) || 
             (this.issuerUniqueIdentifier!=null &&
              this.issuerUniqueIdentifier.equals(other.getIssuerUniqueIdentifier()))) &&
            ((this.subjectUniqueIdentifier==null && other.getSubjectUniqueIdentifier()==null) || 
             (this.subjectUniqueIdentifier!=null &&
              this.subjectUniqueIdentifier.equals(other.getSubjectUniqueIdentifier()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm())));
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
        if (getSubject() != null) {
            _hashCode += getSubject().hashCode();
        }
        if (getVersion() != null) {
            _hashCode += getVersion().hashCode();
        }
        if (getIssuer() != null) {
            _hashCode += getIssuer().hashCode();
        }
        if (getSerialNumber() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSerialNumber());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSerialNumber(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getValidity() != null) {
            _hashCode += getValidity().hashCode();
        }
        if (getExtensions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExtensions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExtensions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSubjectPublicKeyInfo() != null) {
            _hashCode += getSubjectPublicKeyInfo().hashCode();
        }
        if (getIssuerUniqueIdentifier() != null) {
            _hashCode += getIssuerUniqueIdentifier().hashCode();
        }
        if (getSubjectUniqueIdentifier() != null) {
            _hashCode += getSubjectUniqueIdentifier().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertificateTypeTbsCertificate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">certificateType>tbsCertificate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subject");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subject"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("version");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "version"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serialNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "serialNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "validity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "validityType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certExtensionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extension"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectPublicKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectPublicKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>certificateType>tbsCertificate>subjectPublicKeyInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuerUniqueIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuerUniqueIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectUniqueIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectUniqueIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithmType"));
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
