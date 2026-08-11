/**
 * CrlTypeTbsCrl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CrlTypeTbsCrl  implements java.io.Serializable {
    private java.math.BigInteger version;

    private com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm;

    private java.lang.String issuer;

    private java.util.Calendar thisUpdate;

    private java.util.Calendar nextUpdate;

    private com.safelayer.www.TWS.RevokedCertificateType[] revokedCertificates;

    private com.safelayer.www.TWS.CrlExtensionType[] crlExtensions;

    private java.lang.String issuerUniqueIdentifier;

    private java.lang.String subjectUniqueIdentifier;

    private com.safelayer.www.TWS.CrlExtensionType[] extensions;

    public CrlTypeTbsCrl() {
    }

    public CrlTypeTbsCrl(
           java.math.BigInteger version,
           com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm,
           java.lang.String issuer,
           java.util.Calendar thisUpdate,
           java.util.Calendar nextUpdate,
           com.safelayer.www.TWS.RevokedCertificateType[] revokedCertificates,
           com.safelayer.www.TWS.CrlExtensionType[] crlExtensions,
           java.lang.String issuerUniqueIdentifier,
           java.lang.String subjectUniqueIdentifier,
           com.safelayer.www.TWS.CrlExtensionType[] extensions) {
           this.version = version;
           this.signatureAlgorithm = signatureAlgorithm;
           this.issuer = issuer;
           this.thisUpdate = thisUpdate;
           this.nextUpdate = nextUpdate;
           this.revokedCertificates = revokedCertificates;
           this.crlExtensions = crlExtensions;
           this.issuerUniqueIdentifier = issuerUniqueIdentifier;
           this.subjectUniqueIdentifier = subjectUniqueIdentifier;
           this.extensions = extensions;
    }


    /**
     * Gets the version value for this CrlTypeTbsCrl.
     * 
     * @return version
     */
    public java.math.BigInteger getVersion() {
        return version;
    }


    /**
     * Sets the version value for this CrlTypeTbsCrl.
     * 
     * @param version
     */
    public void setVersion(java.math.BigInteger version) {
        this.version = version;
    }


    /**
     * Gets the signatureAlgorithm value for this CrlTypeTbsCrl.
     * 
     * @return signatureAlgorithm
     */
    public com.safelayer.www.TWS.SignatureAlgorithmType getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this CrlTypeTbsCrl.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the issuer value for this CrlTypeTbsCrl.
     * 
     * @return issuer
     */
    public java.lang.String getIssuer() {
        return issuer;
    }


    /**
     * Sets the issuer value for this CrlTypeTbsCrl.
     * 
     * @param issuer
     */
    public void setIssuer(java.lang.String issuer) {
        this.issuer = issuer;
    }


    /**
     * Gets the thisUpdate value for this CrlTypeTbsCrl.
     * 
     * @return thisUpdate
     */
    public java.util.Calendar getThisUpdate() {
        return thisUpdate;
    }


    /**
     * Sets the thisUpdate value for this CrlTypeTbsCrl.
     * 
     * @param thisUpdate
     */
    public void setThisUpdate(java.util.Calendar thisUpdate) {
        this.thisUpdate = thisUpdate;
    }


    /**
     * Gets the nextUpdate value for this CrlTypeTbsCrl.
     * 
     * @return nextUpdate
     */
    public java.util.Calendar getNextUpdate() {
        return nextUpdate;
    }


    /**
     * Sets the nextUpdate value for this CrlTypeTbsCrl.
     * 
     * @param nextUpdate
     */
    public void setNextUpdate(java.util.Calendar nextUpdate) {
        this.nextUpdate = nextUpdate;
    }


    /**
     * Gets the revokedCertificates value for this CrlTypeTbsCrl.
     * 
     * @return revokedCertificates
     */
    public com.safelayer.www.TWS.RevokedCertificateType[] getRevokedCertificates() {
        return revokedCertificates;
    }


    /**
     * Sets the revokedCertificates value for this CrlTypeTbsCrl.
     * 
     * @param revokedCertificates
     */
    public void setRevokedCertificates(com.safelayer.www.TWS.RevokedCertificateType[] revokedCertificates) {
        this.revokedCertificates = revokedCertificates;
    }


    /**
     * Gets the crlExtensions value for this CrlTypeTbsCrl.
     * 
     * @return crlExtensions
     */
    public com.safelayer.www.TWS.CrlExtensionType[] getCrlExtensions() {
        return crlExtensions;
    }


    /**
     * Sets the crlExtensions value for this CrlTypeTbsCrl.
     * 
     * @param crlExtensions
     */
    public void setCrlExtensions(com.safelayer.www.TWS.CrlExtensionType[] crlExtensions) {
        this.crlExtensions = crlExtensions;
    }


    /**
     * Gets the issuerUniqueIdentifier value for this CrlTypeTbsCrl.
     * 
     * @return issuerUniqueIdentifier
     */
    public java.lang.String getIssuerUniqueIdentifier() {
        return issuerUniqueIdentifier;
    }


    /**
     * Sets the issuerUniqueIdentifier value for this CrlTypeTbsCrl.
     * 
     * @param issuerUniqueIdentifier
     */
    public void setIssuerUniqueIdentifier(java.lang.String issuerUniqueIdentifier) {
        this.issuerUniqueIdentifier = issuerUniqueIdentifier;
    }


    /**
     * Gets the subjectUniqueIdentifier value for this CrlTypeTbsCrl.
     * 
     * @return subjectUniqueIdentifier
     */
    public java.lang.String getSubjectUniqueIdentifier() {
        return subjectUniqueIdentifier;
    }


    /**
     * Sets the subjectUniqueIdentifier value for this CrlTypeTbsCrl.
     * 
     * @param subjectUniqueIdentifier
     */
    public void setSubjectUniqueIdentifier(java.lang.String subjectUniqueIdentifier) {
        this.subjectUniqueIdentifier = subjectUniqueIdentifier;
    }


    /**
     * Gets the extensions value for this CrlTypeTbsCrl.
     * 
     * @return extensions
     */
    public com.safelayer.www.TWS.CrlExtensionType[] getExtensions() {
        return extensions;
    }


    /**
     * Sets the extensions value for this CrlTypeTbsCrl.
     * 
     * @param extensions
     */
    public void setExtensions(com.safelayer.www.TWS.CrlExtensionType[] extensions) {
        this.extensions = extensions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CrlTypeTbsCrl)) return false;
        CrlTypeTbsCrl other = (CrlTypeTbsCrl) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.version==null && other.getVersion()==null) || 
             (this.version!=null &&
              this.version.equals(other.getVersion()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm()))) &&
            ((this.issuer==null && other.getIssuer()==null) || 
             (this.issuer!=null &&
              this.issuer.equals(other.getIssuer()))) &&
            ((this.thisUpdate==null && other.getThisUpdate()==null) || 
             (this.thisUpdate!=null &&
              this.thisUpdate.equals(other.getThisUpdate()))) &&
            ((this.nextUpdate==null && other.getNextUpdate()==null) || 
             (this.nextUpdate!=null &&
              this.nextUpdate.equals(other.getNextUpdate()))) &&
            ((this.revokedCertificates==null && other.getRevokedCertificates()==null) || 
             (this.revokedCertificates!=null &&
              java.util.Arrays.equals(this.revokedCertificates, other.getRevokedCertificates()))) &&
            ((this.crlExtensions==null && other.getCrlExtensions()==null) || 
             (this.crlExtensions!=null &&
              java.util.Arrays.equals(this.crlExtensions, other.getCrlExtensions()))) &&
            ((this.issuerUniqueIdentifier==null && other.getIssuerUniqueIdentifier()==null) || 
             (this.issuerUniqueIdentifier!=null &&
              this.issuerUniqueIdentifier.equals(other.getIssuerUniqueIdentifier()))) &&
            ((this.subjectUniqueIdentifier==null && other.getSubjectUniqueIdentifier()==null) || 
             (this.subjectUniqueIdentifier!=null &&
              this.subjectUniqueIdentifier.equals(other.getSubjectUniqueIdentifier()))) &&
            ((this.extensions==null && other.getExtensions()==null) || 
             (this.extensions!=null &&
              java.util.Arrays.equals(this.extensions, other.getExtensions())));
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
        if (getVersion() != null) {
            _hashCode += getVersion().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
        }
        if (getIssuer() != null) {
            _hashCode += getIssuer().hashCode();
        }
        if (getThisUpdate() != null) {
            _hashCode += getThisUpdate().hashCode();
        }
        if (getNextUpdate() != null) {
            _hashCode += getNextUpdate().hashCode();
        }
        if (getRevokedCertificates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRevokedCertificates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRevokedCertificates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCrlExtensions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCrlExtensions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCrlExtensions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIssuerUniqueIdentifier() != null) {
            _hashCode += getIssuerUniqueIdentifier().hashCode();
        }
        if (getSubjectUniqueIdentifier() != null) {
            _hashCode += getSubjectUniqueIdentifier().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CrlTypeTbsCrl.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">crlType>tbsCrl"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("version");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "version"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("thisUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "thisUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nextUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "nextUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revokedCertificates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificateType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("crlExtensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extension"));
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
        elemField.setFieldName("extensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extension"));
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
