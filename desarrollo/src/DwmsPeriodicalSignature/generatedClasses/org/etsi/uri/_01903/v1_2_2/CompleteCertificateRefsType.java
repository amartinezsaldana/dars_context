/**
 * CompleteCertificateRefsType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class CompleteCertificateRefsType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.CertIDType[] certRefs;

    private org.apache.axis.types.Id id;  // attribute

    public CompleteCertificateRefsType() {
    }

    public CompleteCertificateRefsType(
           org.etsi.uri._01903.v1_2_2.CertIDType[] certRefs,
           org.apache.axis.types.Id id) {
           this.certRefs = certRefs;
           this.id = id;
    }


    /**
     * Gets the certRefs value for this CompleteCertificateRefsType.
     * 
     * @return certRefs
     */
    public org.etsi.uri._01903.v1_2_2.CertIDType[] getCertRefs() {
        return certRefs;
    }


    /**
     * Sets the certRefs value for this CompleteCertificateRefsType.
     * 
     * @param certRefs
     */
    public void setCertRefs(org.etsi.uri._01903.v1_2_2.CertIDType[] certRefs) {
        this.certRefs = certRefs;
    }


    /**
     * Gets the id value for this CompleteCertificateRefsType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this CompleteCertificateRefsType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CompleteCertificateRefsType)) return false;
        CompleteCertificateRefsType other = (CompleteCertificateRefsType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certRefs==null && other.getCertRefs()==null) || 
             (this.certRefs!=null &&
              java.util.Arrays.equals(this.certRefs, other.getCertRefs()))) &&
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
        if (getCertRefs() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCertRefs());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCertRefs(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CompleteCertificateRefsType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteCertificateRefsType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certRefs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertRefs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertIDType"));
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Cert"));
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
