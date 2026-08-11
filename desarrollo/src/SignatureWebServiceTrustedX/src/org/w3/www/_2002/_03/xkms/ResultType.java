/**
 * ResultType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class ResultType  extends org.w3.www._2002._03.xkms.MessageAbstractType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.SignatureValueType requestSignatureValue;

    private org.w3.www._2002._03.xkms.ResultMajorOpenEnum resultMajor;  // attribute

    private org.w3.www._2002._03.xkms.ResultMinorOpenEnum resultMinor;  // attribute

    private org.apache.axis.types.NCName requestId;  // attribute

    public ResultType() {
    }

    public ResultType(
           org.apache.axis.types.Id id,
           org.apache.axis.types.URI service,
           byte[] nonce,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension,
           org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData,
           org.w3.www._2002._03.xkms.ResultMajorOpenEnum resultMajor,
           org.w3.www._2002._03.xkms.ResultMinorOpenEnum resultMinor,
           org.apache.axis.types.NCName requestId,
           org.w3.www._2000._09.xmldsig.SignatureValueType requestSignatureValue) {
        super(
    		signature,
            messageExtension,
            opaqueClientData,
            id,
            service,
            nonce
            );
        this.resultMajor = resultMajor;
        this.resultMinor = resultMinor;
        this.requestId = requestId;
        this.requestSignatureValue = requestSignatureValue;
    }


    /**
     * Gets the requestSignatureValue value for this ResultType.
     * 
     * @return requestSignatureValue
     */
    public org.w3.www._2000._09.xmldsig.SignatureValueType getRequestSignatureValue() {
        return requestSignatureValue;
    }


    /**
     * Sets the requestSignatureValue value for this ResultType.
     * 
     * @param requestSignatureValue
     */
    public void setRequestSignatureValue(org.w3.www._2000._09.xmldsig.SignatureValueType requestSignatureValue) {
        this.requestSignatureValue = requestSignatureValue;
    }


    /**
     * Gets the resultMajor value for this ResultType.
     * 
     * @return resultMajor
     */
    public org.w3.www._2002._03.xkms.ResultMajorOpenEnum getResultMajor() {
        return resultMajor;
    }


    /**
     * Sets the resultMajor value for this ResultType.
     * 
     * @param resultMajor
     */
    public void setResultMajor(org.w3.www._2002._03.xkms.ResultMajorOpenEnum resultMajor) {
        this.resultMajor = resultMajor;
    }


    /**
     * Gets the resultMinor value for this ResultType.
     * 
     * @return resultMinor
     */
    public org.w3.www._2002._03.xkms.ResultMinorOpenEnum getResultMinor() {
        return resultMinor;
    }


    /**
     * Sets the resultMinor value for this ResultType.
     * 
     * @param resultMinor
     */
    public void setResultMinor(org.w3.www._2002._03.xkms.ResultMinorOpenEnum resultMinor) {
        this.resultMinor = resultMinor;
    }


    /**
     * Gets the requestId value for this ResultType.
     * 
     * @return requestId
     */
    public org.apache.axis.types.NCName getRequestId() {
        return requestId;
    }


    /**
     * Sets the requestId value for this ResultType.
     * 
     * @param requestId
     */
    public void setRequestId(org.apache.axis.types.NCName requestId) {
        this.requestId = requestId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResultType)) return false;
        ResultType other = (ResultType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.requestSignatureValue==null && other.getRequestSignatureValue()==null) || 
             (this.requestSignatureValue!=null &&
              this.requestSignatureValue.equals(other.getRequestSignatureValue()))) &&
            ((this.resultMajor==null && other.getResultMajor()==null) || 
             (this.resultMajor!=null &&
              this.resultMajor.equals(other.getResultMajor()))) &&
            ((this.resultMinor==null && other.getResultMinor()==null) || 
             (this.resultMinor!=null &&
              this.resultMinor.equals(other.getResultMinor()))) &&
            ((this.requestId==null && other.getRequestId()==null) || 
             (this.requestId!=null &&
              this.requestId.equals(other.getRequestId())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getRequestSignatureValue() != null) {
            _hashCode += getRequestSignatureValue().hashCode();
        }
        if (getResultMajor() != null) {
            _hashCode += getResultMajor().hashCode();
        }
        if (getResultMinor() != null) {
            _hashCode += getResultMinor().hashCode();
        }
        if (getRequestId() != null) {
            _hashCode += getRequestId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ResultType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("resultMajor");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ResultMajor"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMajorOpenEnum"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("resultMinor");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ResultMinor"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMinorOpenEnum"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "NCName"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("requestSignatureValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RequestSignatureValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureValueType"));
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
