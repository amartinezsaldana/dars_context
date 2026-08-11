/**
 * RevocationValuesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class RevocationValuesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] CRLValues;

    private org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] OCSPValues;

    private org.etsi.uri._01903.v1_2_2.OtherCertStatusValuesType otherValues;

    private org.apache.axis.types.Id id;  // attribute

    public RevocationValuesType() {
    }

    public RevocationValuesType(
           org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] CRLValues,
           org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] OCSPValues,
           org.etsi.uri._01903.v1_2_2.OtherCertStatusValuesType otherValues,
           org.apache.axis.types.Id id) {
           this.CRLValues = CRLValues;
           this.OCSPValues = OCSPValues;
           this.otherValues = otherValues;
           this.id = id;
    }


    /**
     * Gets the CRLValues value for this RevocationValuesType.
     * 
     * @return CRLValues
     */
    public org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] getCRLValues() {
        return CRLValues;
    }


    /**
     * Sets the CRLValues value for this RevocationValuesType.
     * 
     * @param CRLValues
     */
    public void setCRLValues(org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] CRLValues) {
        this.CRLValues = CRLValues;
    }


    /**
     * Gets the OCSPValues value for this RevocationValuesType.
     * 
     * @return OCSPValues
     */
    public org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] getOCSPValues() {
        return OCSPValues;
    }


    /**
     * Sets the OCSPValues value for this RevocationValuesType.
     * 
     * @param OCSPValues
     */
    public void setOCSPValues(org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[] OCSPValues) {
        this.OCSPValues = OCSPValues;
    }


    /**
     * Gets the otherValues value for this RevocationValuesType.
     * 
     * @return otherValues
     */
    public org.etsi.uri._01903.v1_2_2.OtherCertStatusValuesType getOtherValues() {
        return otherValues;
    }


    /**
     * Sets the otherValues value for this RevocationValuesType.
     * 
     * @param otherValues
     */
    public void setOtherValues(org.etsi.uri._01903.v1_2_2.OtherCertStatusValuesType otherValues) {
        this.otherValues = otherValues;
    }


    /**
     * Gets the id value for this RevocationValuesType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this RevocationValuesType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RevocationValuesType)) return false;
        RevocationValuesType other = (RevocationValuesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.CRLValues==null && other.getCRLValues()==null) || 
             (this.CRLValues!=null &&
              java.util.Arrays.equals(this.CRLValues, other.getCRLValues()))) &&
            ((this.OCSPValues==null && other.getOCSPValues()==null) || 
             (this.OCSPValues!=null &&
              java.util.Arrays.equals(this.OCSPValues, other.getOCSPValues()))) &&
            ((this.otherValues==null && other.getOtherValues()==null) || 
             (this.otherValues!=null &&
              this.otherValues.equals(other.getOtherValues()))) &&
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
        if (getCRLValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCRLValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCRLValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOCSPValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOCSPValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOCSPValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOtherValues() != null) {
            _hashCode += getOtherValues().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RevocationValuesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CRLValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedCRLValue"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("OCSPValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedOCSPValue"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherCertStatusValuesType"));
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
