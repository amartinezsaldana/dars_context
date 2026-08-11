/**
 * CertExtensionType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertExtensionType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private java.lang.String keyUsage;

    private java.lang.String extKeyUsage;

    private com.safelayer.www.TWS.SubjectAltNameType subjectAltName;

    private java.lang.String issuerAltName;

    private com.safelayer.www.TWS.BasicConstraintsType basicConstraints;

    private org.apache.axis.types.Token subjectKeyIdentifier;

    private com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier;

    private com.safelayer.www.TWS.CRLDistributionPointsType cRLDistributionPoints;

    private org.apache.axis.message.MessageElement [] _any;

    private boolean critical;  // attribute

    public CertExtensionType() {
    }

    public CertExtensionType(
           java.lang.String keyUsage,
           java.lang.String extKeyUsage,
           com.safelayer.www.TWS.SubjectAltNameType subjectAltName,
           java.lang.String issuerAltName,
           com.safelayer.www.TWS.BasicConstraintsType basicConstraints,
           org.apache.axis.types.Token subjectKeyIdentifier,
           com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier,
           com.safelayer.www.TWS.CRLDistributionPointsType cRLDistributionPoints,
           org.apache.axis.message.MessageElement [] _any,
           boolean critical) {
           this.keyUsage = keyUsage;
           this.extKeyUsage = extKeyUsage;
           this.subjectAltName = subjectAltName;
           this.issuerAltName = issuerAltName;
           this.basicConstraints = basicConstraints;
           this.subjectKeyIdentifier = subjectKeyIdentifier;
           this.authorityKeyIdentifier = authorityKeyIdentifier;
           this.cRLDistributionPoints = cRLDistributionPoints;
           this._any = _any;
           this.critical = critical;
    }


    /**
     * Gets the keyUsage value for this CertExtensionType.
     * 
     * @return keyUsage
     */
    public java.lang.String getKeyUsage() {
        return keyUsage;
    }


    /**
     * Sets the keyUsage value for this CertExtensionType.
     * 
     * @param keyUsage
     */
    public void setKeyUsage(java.lang.String keyUsage) {
        this.keyUsage = keyUsage;
    }


    /**
     * Gets the extKeyUsage value for this CertExtensionType.
     * 
     * @return extKeyUsage
     */
    public java.lang.String getExtKeyUsage() {
        return extKeyUsage;
    }


    /**
     * Sets the extKeyUsage value for this CertExtensionType.
     * 
     * @param extKeyUsage
     */
    public void setExtKeyUsage(java.lang.String extKeyUsage) {
        this.extKeyUsage = extKeyUsage;
    }


    /**
     * Gets the subjectAltName value for this CertExtensionType.
     * 
     * @return subjectAltName
     */
    public com.safelayer.www.TWS.SubjectAltNameType getSubjectAltName() {
        return subjectAltName;
    }


    /**
     * Sets the subjectAltName value for this CertExtensionType.
     * 
     * @param subjectAltName
     */
    public void setSubjectAltName(com.safelayer.www.TWS.SubjectAltNameType subjectAltName) {
        this.subjectAltName = subjectAltName;
    }


    /**
     * Gets the issuerAltName value for this CertExtensionType.
     * 
     * @return issuerAltName
     */
    public java.lang.String getIssuerAltName() {
        return issuerAltName;
    }


    /**
     * Sets the issuerAltName value for this CertExtensionType.
     * 
     * @param issuerAltName
     */
    public void setIssuerAltName(java.lang.String issuerAltName) {
        this.issuerAltName = issuerAltName;
    }


    /**
     * Gets the basicConstraints value for this CertExtensionType.
     * 
     * @return basicConstraints
     */
    public com.safelayer.www.TWS.BasicConstraintsType getBasicConstraints() {
        return basicConstraints;
    }


    /**
     * Sets the basicConstraints value for this CertExtensionType.
     * 
     * @param basicConstraints
     */
    public void setBasicConstraints(com.safelayer.www.TWS.BasicConstraintsType basicConstraints) {
        this.basicConstraints = basicConstraints;
    }


    /**
     * Gets the subjectKeyIdentifier value for this CertExtensionType.
     * 
     * @return subjectKeyIdentifier
     */
    public org.apache.axis.types.Token getSubjectKeyIdentifier() {
        return subjectKeyIdentifier;
    }


    /**
     * Sets the subjectKeyIdentifier value for this CertExtensionType.
     * 
     * @param subjectKeyIdentifier
     */
    public void setSubjectKeyIdentifier(org.apache.axis.types.Token subjectKeyIdentifier) {
        this.subjectKeyIdentifier = subjectKeyIdentifier;
    }


    /**
     * Gets the authorityKeyIdentifier value for this CertExtensionType.
     * 
     * @return authorityKeyIdentifier
     */
    public com.safelayer.www.TWS.AuthorityKeyIdentifierType getAuthorityKeyIdentifier() {
        return authorityKeyIdentifier;
    }


    /**
     * Sets the authorityKeyIdentifier value for this CertExtensionType.
     * 
     * @param authorityKeyIdentifier
     */
    public void setAuthorityKeyIdentifier(com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier) {
        this.authorityKeyIdentifier = authorityKeyIdentifier;
    }


    /**
     * Gets the cRLDistributionPoints value for this CertExtensionType.
     * 
     * @return cRLDistributionPoints
     */
    public com.safelayer.www.TWS.CRLDistributionPointsType getCRLDistributionPoints() {
        return cRLDistributionPoints;
    }


    /**
     * Sets the cRLDistributionPoints value for this CertExtensionType.
     * 
     * @param cRLDistributionPoints
     */
    public void setCRLDistributionPoints(com.safelayer.www.TWS.CRLDistributionPointsType cRLDistributionPoints) {
        this.cRLDistributionPoints = cRLDistributionPoints;
    }


    /**
     * Gets the _any value for this CertExtensionType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this CertExtensionType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the critical value for this CertExtensionType.
     * 
     * @return critical
     */
    public boolean isCritical() {
        return critical;
    }


    /**
     * Sets the critical value for this CertExtensionType.
     * 
     * @param critical
     */
    public void setCritical(boolean critical) {
        this.critical = critical;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertExtensionType)) return false;
        CertExtensionType other = (CertExtensionType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.keyUsage==null && other.getKeyUsage()==null) || 
             (this.keyUsage!=null &&
              this.keyUsage.equals(other.getKeyUsage()))) &&
            ((this.extKeyUsage==null && other.getExtKeyUsage()==null) || 
             (this.extKeyUsage!=null &&
              this.extKeyUsage.equals(other.getExtKeyUsage()))) &&
            ((this.subjectAltName==null && other.getSubjectAltName()==null) || 
             (this.subjectAltName!=null &&
              this.subjectAltName.equals(other.getSubjectAltName()))) &&
            ((this.issuerAltName==null && other.getIssuerAltName()==null) || 
             (this.issuerAltName!=null &&
              this.issuerAltName.equals(other.getIssuerAltName()))) &&
            ((this.basicConstraints==null && other.getBasicConstraints()==null) || 
             (this.basicConstraints!=null &&
              this.basicConstraints.equals(other.getBasicConstraints()))) &&
            ((this.subjectKeyIdentifier==null && other.getSubjectKeyIdentifier()==null) || 
             (this.subjectKeyIdentifier!=null &&
              this.subjectKeyIdentifier.equals(other.getSubjectKeyIdentifier()))) &&
            ((this.authorityKeyIdentifier==null && other.getAuthorityKeyIdentifier()==null) || 
             (this.authorityKeyIdentifier!=null &&
              this.authorityKeyIdentifier.equals(other.getAuthorityKeyIdentifier()))) &&
            ((this.cRLDistributionPoints==null && other.getCRLDistributionPoints()==null) || 
             (this.cRLDistributionPoints!=null &&
              this.cRLDistributionPoints.equals(other.getCRLDistributionPoints()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            this.critical == other.isCritical();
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
        if (getKeyUsage() != null) {
            _hashCode += getKeyUsage().hashCode();
        }
        if (getExtKeyUsage() != null) {
            _hashCode += getExtKeyUsage().hashCode();
        }
        if (getSubjectAltName() != null) {
            _hashCode += getSubjectAltName().hashCode();
        }
        if (getIssuerAltName() != null) {
            _hashCode += getIssuerAltName().hashCode();
        }
        if (getBasicConstraints() != null) {
            _hashCode += getBasicConstraints().hashCode();
        }
        if (getSubjectKeyIdentifier() != null) {
            _hashCode += getSubjectKeyIdentifier().hashCode();
        }
        if (getAuthorityKeyIdentifier() != null) {
            _hashCode += getAuthorityKeyIdentifier().hashCode();
        }
        if (getCRLDistributionPoints() != null) {
            _hashCode += getCRLDistributionPoints().hashCode();
        }
        if (get_any() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(get_any());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(get_any(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isCritical() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertExtensionType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certExtensionType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("critical");
        attrField.setXmlName(new javax.xml.namespace.QName("", "critical"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "keyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extKeyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extKeyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectAltName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectAltName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectAltNameType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuerAltName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuerAltName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("basicConstraints");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "basicConstraints"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "basicConstraintsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectKeyIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectKeyIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "token"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authorityKeyIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authorityKeyIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authorityKeyIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CRLDistributionPoints");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "cRLDistributionPoints"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "cRLDistributionPointsType"));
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
