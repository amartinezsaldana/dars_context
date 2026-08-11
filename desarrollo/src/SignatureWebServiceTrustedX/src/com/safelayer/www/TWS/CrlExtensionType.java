/**
 * CrlExtensionType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CrlExtensionType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private java.lang.String issuingDistributionPoint;

    private byte[] cRLNumber;

    private com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier;

    private java.lang.String issuerAltName;

    private com.safelayer.www.TWS.CRLDistributionPointsType deltaCRLIndicator;

    private org.apache.axis.message.MessageElement [] _any;

    private boolean critical;  // attribute

    public CrlExtensionType() {
    }

    public CrlExtensionType(
           java.lang.String issuingDistributionPoint,
           byte[] cRLNumber,
           com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier,
           java.lang.String issuerAltName,
           com.safelayer.www.TWS.CRLDistributionPointsType deltaCRLIndicator,
           org.apache.axis.message.MessageElement [] _any,
           boolean critical) {
           this.issuingDistributionPoint = issuingDistributionPoint;
           this.cRLNumber = cRLNumber;
           this.authorityKeyIdentifier = authorityKeyIdentifier;
           this.issuerAltName = issuerAltName;
           this.deltaCRLIndicator = deltaCRLIndicator;
           this._any = _any;
           this.critical = critical;
    }


    /**
     * Gets the issuingDistributionPoint value for this CrlExtensionType.
     * 
     * @return issuingDistributionPoint
     */
    public java.lang.String getIssuingDistributionPoint() {
        return issuingDistributionPoint;
    }


    /**
     * Sets the issuingDistributionPoint value for this CrlExtensionType.
     * 
     * @param issuingDistributionPoint
     */
    public void setIssuingDistributionPoint(java.lang.String issuingDistributionPoint) {
        this.issuingDistributionPoint = issuingDistributionPoint;
    }


    /**
     * Gets the cRLNumber value for this CrlExtensionType.
     * 
     * @return cRLNumber
     */
    public byte[] getCRLNumber() {
        return cRLNumber;
    }


    /**
     * Sets the cRLNumber value for this CrlExtensionType.
     * 
     * @param cRLNumber
     */
    public void setCRLNumber(byte[] cRLNumber) {
        this.cRLNumber = cRLNumber;
    }


    /**
     * Gets the authorityKeyIdentifier value for this CrlExtensionType.
     * 
     * @return authorityKeyIdentifier
     */
    public com.safelayer.www.TWS.AuthorityKeyIdentifierType getAuthorityKeyIdentifier() {
        return authorityKeyIdentifier;
    }


    /**
     * Sets the authorityKeyIdentifier value for this CrlExtensionType.
     * 
     * @param authorityKeyIdentifier
     */
    public void setAuthorityKeyIdentifier(com.safelayer.www.TWS.AuthorityKeyIdentifierType authorityKeyIdentifier) {
        this.authorityKeyIdentifier = authorityKeyIdentifier;
    }


    /**
     * Gets the issuerAltName value for this CrlExtensionType.
     * 
     * @return issuerAltName
     */
    public java.lang.String getIssuerAltName() {
        return issuerAltName;
    }


    /**
     * Sets the issuerAltName value for this CrlExtensionType.
     * 
     * @param issuerAltName
     */
    public void setIssuerAltName(java.lang.String issuerAltName) {
        this.issuerAltName = issuerAltName;
    }


    /**
     * Gets the deltaCRLIndicator value for this CrlExtensionType.
     * 
     * @return deltaCRLIndicator
     */
    public com.safelayer.www.TWS.CRLDistributionPointsType getDeltaCRLIndicator() {
        return deltaCRLIndicator;
    }


    /**
     * Sets the deltaCRLIndicator value for this CrlExtensionType.
     * 
     * @param deltaCRLIndicator
     */
    public void setDeltaCRLIndicator(com.safelayer.www.TWS.CRLDistributionPointsType deltaCRLIndicator) {
        this.deltaCRLIndicator = deltaCRLIndicator;
    }


    /**
     * Gets the _any value for this CrlExtensionType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this CrlExtensionType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the critical value for this CrlExtensionType.
     * 
     * @return critical
     */
    public boolean isCritical() {
        return critical;
    }


    /**
     * Sets the critical value for this CrlExtensionType.
     * 
     * @param critical
     */
    public void setCritical(boolean critical) {
        this.critical = critical;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CrlExtensionType)) return false;
        CrlExtensionType other = (CrlExtensionType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.issuingDistributionPoint==null && other.getIssuingDistributionPoint()==null) || 
             (this.issuingDistributionPoint!=null &&
              this.issuingDistributionPoint.equals(other.getIssuingDistributionPoint()))) &&
            ((this.cRLNumber==null && other.getCRLNumber()==null) || 
             (this.cRLNumber!=null &&
              java.util.Arrays.equals(this.cRLNumber, other.getCRLNumber()))) &&
            ((this.authorityKeyIdentifier==null && other.getAuthorityKeyIdentifier()==null) || 
             (this.authorityKeyIdentifier!=null &&
              this.authorityKeyIdentifier.equals(other.getAuthorityKeyIdentifier()))) &&
            ((this.issuerAltName==null && other.getIssuerAltName()==null) || 
             (this.issuerAltName!=null &&
              this.issuerAltName.equals(other.getIssuerAltName()))) &&
            ((this.deltaCRLIndicator==null && other.getDeltaCRLIndicator()==null) || 
             (this.deltaCRLIndicator!=null &&
              this.deltaCRLIndicator.equals(other.getDeltaCRLIndicator()))) &&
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
        if (getIssuingDistributionPoint() != null) {
            _hashCode += getIssuingDistributionPoint().hashCode();
        }
        if (getCRLNumber() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCRLNumber());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCRLNumber(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAuthorityKeyIdentifier() != null) {
            _hashCode += getAuthorityKeyIdentifier().hashCode();
        }
        if (getIssuerAltName() != null) {
            _hashCode += getIssuerAltName().hashCode();
        }
        if (getDeltaCRLIndicator() != null) {
            _hashCode += getDeltaCRLIndicator().hashCode();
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
        new org.apache.axis.description.TypeDesc(CrlExtensionType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("critical");
        attrField.setXmlName(new javax.xml.namespace.QName("", "critical"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issuingDistributionPoint");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuingDistributionPoint"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CRLNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "cRLNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "hexBinary"));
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
        elemField.setFieldName("issuerAltName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "issuerAltName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("deltaCRLIndicator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "deltaCRLIndicator"));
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
