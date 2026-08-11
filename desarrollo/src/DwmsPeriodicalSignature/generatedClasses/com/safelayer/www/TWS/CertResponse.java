/**
 * CertResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CertResponse  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList;

    private com.safelayer.www.TWS.CertificateValuesType certificateValues;

    private com.safelayer.www.TWS.Result result;

    public CertResponse() {
    }

    public CertResponse(
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList,
           com.safelayer.www.TWS.CertificateValuesType certificateValues,
           com.safelayer.www.TWS.Result result) {
           this.nameList = nameList;
           this.certificateValues = certificateValues;
           this.result = result;
    }


    /**
     * Gets the nameList value for this CertResponse.
     * 
     * @return nameList
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] getNameList() {
        return nameList;
    }


    /**
     * Sets the nameList value for this CertResponse.
     * 
     * @param nameList
     */
    public void setNameList(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] nameList) {
        this.nameList = nameList;
    }


    /**
     * Gets the certificateValues value for this CertResponse.
     * 
     * @return certificateValues
     */
    public com.safelayer.www.TWS.CertificateValuesType getCertificateValues() {
        return certificateValues;
    }


    /**
     * Sets the certificateValues value for this CertResponse.
     * 
     * @param certificateValues
     */
    public void setCertificateValues(com.safelayer.www.TWS.CertificateValuesType certificateValues) {
        this.certificateValues = certificateValues;
    }


    /**
     * Gets the result value for this CertResponse.
     * 
     * @return result
     */
    public com.safelayer.www.TWS.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this CertResponse.
     * 
     * @param result
     */
    public void setResult(com.safelayer.www.TWS.Result result) {
        this.result = result;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CertResponse)) return false;
        CertResponse other = (CertResponse) obj;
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
            ((this.certificateValues==null && other.getCertificateValues()==null) || 
             (this.certificateValues!=null &&
              this.certificateValues.equals(other.getCertificateValues()))) &&
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult())));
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
        if (getCertificateValues() != null) {
            _hashCode += getCertificateValues().hashCode();
        }
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CertResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CertResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nameList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NameList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NameList"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Result"));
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
