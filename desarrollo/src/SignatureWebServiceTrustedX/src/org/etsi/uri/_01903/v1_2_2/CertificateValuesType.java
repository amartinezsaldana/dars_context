/**
 * CertificateValuesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class CertificateValuesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedX509Certificate;

    private org.etsi.uri._01903.v1_2_2.AnyType otherCertificate;

    private org.apache.axis.types.Id id;  // attribute

    public CertificateValuesType() {
    }

    public CertificateValuesType(
           org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedX509Certificate,
           org.etsi.uri._01903.v1_2_2.AnyType otherCertificate,
           org.apache.axis.types.Id id) {
           this.encapsulatedX509Certificate = encapsulatedX509Certificate;
           this.otherCertificate = otherCertificate;
           this.id = id;
    }


    /**
     * Gets the encapsulatedX509Certificate value for this CertificateValuesType.
     * 
     * @return encapsulatedX509Certificate
     */
    public org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType getEncapsulatedX509Certificate() {
        return encapsulatedX509Certificate;
    }


    /**
     * Sets the encapsulatedX509Certificate value for this CertificateValuesType.
     * 
     * @param encapsulatedX509Certificate
     */
    public void setEncapsulatedX509Certificate(org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedX509Certificate) {
        this.encapsulatedX509Certificate = encapsulatedX509Certificate;
    }


    /**
     * Gets the otherCertificate value for this CertificateValuesType.
     * 
     * @return otherCertificate
     */
    public org.etsi.uri._01903.v1_2_2.AnyType getOtherCertificate() {
        return otherCertificate;
    }


    /**
     * Sets the otherCertificate value for this CertificateValuesType.
     * 
     * @param otherCertificate
     */
    public void setOtherCertificate(org.etsi.uri._01903.v1_2_2.AnyType otherCertificate) {
        this.otherCertificate = otherCertificate;
    }


    /**
     * Gets the id value for this CertificateValuesType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this CertificateValuesType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertificateValuesType)) return false;
        CertificateValuesType other = (CertificateValuesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.encapsulatedX509Certificate==null && other.getEncapsulatedX509Certificate()==null) || 
             (this.encapsulatedX509Certificate!=null &&
              this.encapsulatedX509Certificate.equals(other.getEncapsulatedX509Certificate()))) &&
            ((this.otherCertificate==null && other.getOtherCertificate()==null) || 
             (this.otherCertificate!=null &&
              this.otherCertificate.equals(other.getOtherCertificate()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId())));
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
        if (getEncapsulatedX509Certificate() != null) {
            _hashCode += getEncapsulatedX509Certificate().hashCode();
        }
        if (getOtherCertificate() != null) {
            _hashCode += getOtherCertificate().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertificateValuesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertificateValuesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encapsulatedX509Certificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedX509Certificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherCertificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherCertificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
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
