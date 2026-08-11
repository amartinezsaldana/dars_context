/**
 * CertRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertRequest  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList;

    private com.safelayer.www.TWS.Base64Binary[] encodedValues;

    private java.lang.String keyUsage;

    private com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues;

    public CertRequest() {
    }

    public CertRequest(
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList,
           com.safelayer.www.TWS.Base64Binary[] encodedValues,
           java.lang.String keyUsage,
           com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues) {
           this.nameList = nameList;
           this.encodedValues = encodedValues;
           this.keyUsage = keyUsage;
           this.addCertificateValues = addCertificateValues;
    }


    /**
     * Gets the nameList value for this CertRequest.
     * 
     * @return nameList
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] getNameList() {
        return nameList;
    }


    /**
     * Sets the nameList value for this CertRequest.
     * 
     * @param nameList
     */
    public void setNameList(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList) {
        this.nameList = nameList;
    }


    /**
     * Gets the encodedValues value for this CertRequest.
     * 
     * @return encodedValues
     */
    public com.safelayer.www.TWS.Base64Binary[] getEncodedValues() {
        return encodedValues;
    }


    /**
     * Sets the encodedValues value for this CertRequest.
     * 
     * @param encodedValues
     */
    public void setEncodedValues(com.safelayer.www.TWS.Base64Binary[] encodedValues) {
        this.encodedValues = encodedValues;
    }


    /**
     * Gets the keyUsage value for this CertRequest.
     * 
     * @return keyUsage
     */
    public java.lang.String getKeyUsage() {
        return keyUsage;
    }


    /**
     * Sets the keyUsage value for this CertRequest.
     * 
     * @param keyUsage
     */
    public void setKeyUsage(java.lang.String keyUsage) {
        this.keyUsage = keyUsage;
    }


    /**
     * Gets the addCertificateValues value for this CertRequest.
     * 
     * @return addCertificateValues
     */
    public com.safelayer.www.TWS.AddCertificateValuesType getAddCertificateValues() {
        return addCertificateValues;
    }


    /**
     * Sets the addCertificateValues value for this CertRequest.
     * 
     * @param addCertificateValues
     */
    public void setAddCertificateValues(com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues) {
        this.addCertificateValues = addCertificateValues;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertRequest)) return false;
        CertRequest other = (CertRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.nameList==null && other.getNameList()==null) || 
             (this.nameList!=null &&
              java.util.Arrays.equals(this.nameList, other.getNameList()))) &&
            ((this.encodedValues==null && other.getEncodedValues()==null) || 
             (this.encodedValues!=null &&
              java.util.Arrays.equals(this.encodedValues, other.getEncodedValues()))) &&
            ((this.keyUsage==null && other.getKeyUsage()==null) || 
             (this.keyUsage!=null &&
              this.keyUsage.equals(other.getKeyUsage()))) &&
            ((this.addCertificateValues==null && other.getAddCertificateValues()==null) || 
             (this.addCertificateValues!=null &&
              this.addCertificateValues.equals(other.getAddCertificateValues())));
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
        if (getNameList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNameList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNameList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getEncodedValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEncodedValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEncodedValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getKeyUsage() != null) {
            _hashCode += getKeyUsage().hashCode();
        }
        if (getAddCertificateValues() != null) {
            _hashCode += getAddCertificateValues().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CertRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nameList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NameList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NameList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encodedValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncodedValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncapsulatedX509Certificate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addCertificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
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
