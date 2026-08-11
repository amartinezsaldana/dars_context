/**
 * RevokedCertificateType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RevokedCertificateType  implements java.io.Serializable {
    private byte[] certificate;

    private java.util.Calendar revocationDate;

    private com.safelayer.www.TWS.CrlEntryExtensionsType crlEntryExtensions;

    private org.apache.axis.types.Id thumbId;  // attribute

    public RevokedCertificateType() {
    }

    public RevokedCertificateType(
           byte[] certificate,
           java.util.Calendar revocationDate,
           com.safelayer.www.TWS.CrlEntryExtensionsType crlEntryExtensions,
           org.apache.axis.types.Id thumbId) {
           this.certificate = certificate;
           this.revocationDate = revocationDate;
           this.crlEntryExtensions = crlEntryExtensions;
           this.thumbId = thumbId;
    }


    /**
     * Gets the certificate value for this RevokedCertificateType.
     * 
     * @return certificate
     */
    public byte[] getCertificate() {
        return certificate;
    }


    /**
     * Sets the certificate value for this RevokedCertificateType.
     * 
     * @param certificate
     */
    public void setCertificate(byte[] certificate) {
        this.certificate = certificate;
    }


    /**
     * Gets the revocationDate value for this RevokedCertificateType.
     * 
     * @return revocationDate
     */
    public java.util.Calendar getRevocationDate() {
        return revocationDate;
    }


    /**
     * Sets the revocationDate value for this RevokedCertificateType.
     * 
     * @param revocationDate
     */
    public void setRevocationDate(java.util.Calendar revocationDate) {
        this.revocationDate = revocationDate;
    }


    /**
     * Gets the crlEntryExtensions value for this RevokedCertificateType.
     * 
     * @return crlEntryExtensions
     */
    public com.safelayer.www.TWS.CrlEntryExtensionsType getCrlEntryExtensions() {
        return crlEntryExtensions;
    }


    /**
     * Sets the crlEntryExtensions value for this RevokedCertificateType.
     * 
     * @param crlEntryExtensions
     */
    public void setCrlEntryExtensions(com.safelayer.www.TWS.CrlEntryExtensionsType crlEntryExtensions) {
        this.crlEntryExtensions = crlEntryExtensions;
    }


    /**
     * Gets the thumbId value for this RevokedCertificateType.
     * 
     * @return thumbId
     */
    public org.apache.axis.types.Id getThumbId() {
        return thumbId;
    }


    /**
     * Sets the thumbId value for this RevokedCertificateType.
     * 
     * @param thumbId
     */
    public void setThumbId(org.apache.axis.types.Id thumbId) {
        this.thumbId = thumbId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RevokedCertificateType)) return false;
        RevokedCertificateType other = (RevokedCertificateType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certificate==null && other.getCertificate()==null) || 
             (this.certificate!=null &&
              java.util.Arrays.equals(this.certificate, other.getCertificate()))) &&
            ((this.revocationDate==null && other.getRevocationDate()==null) || 
             (this.revocationDate!=null &&
              this.revocationDate.equals(other.getRevocationDate()))) &&
            ((this.crlEntryExtensions==null && other.getCrlEntryExtensions()==null) || 
             (this.crlEntryExtensions!=null &&
              this.crlEntryExtensions.equals(other.getCrlEntryExtensions()))) &&
            ((this.thumbId==null && other.getThumbId()==null) || 
             (this.thumbId!=null &&
              this.thumbId.equals(other.getThumbId())));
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
        if (getCertificate() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCertificate());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCertificate(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRevocationDate() != null) {
            _hashCode += getRevocationDate().hashCode();
        }
        if (getCrlEntryExtensions() != null) {
            _hashCode += getCrlEntryExtensions().hashCode();
        }
        if (getThumbId() != null) {
            _hashCode += getThumbId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RevokedCertificateType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificateType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("thumbId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ThumbId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revocationDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("crlEntryExtensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlEntryExtensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlEntryExtensionsType"));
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
