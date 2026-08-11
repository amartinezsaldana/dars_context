/**
 * StatusResultType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class StatusResultType  extends org.w3.www._2002._03.xkms.ResultType  implements java.io.Serializable {
    private java.math.BigInteger success;  // attribute

    private java.math.BigInteger failure;  // attribute

    private java.math.BigInteger pending;  // attribute

    public StatusResultType() {
    }

    public StatusResultType(
           org.apache.axis.types.Id id,
           org.apache.axis.types.URI service,
           byte[] nonce,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension,
           org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData,
           org.w3.www._2002._03.xkms.ResultMajorOpenEnum resultMajor,
           org.w3.www._2002._03.xkms.ResultMinorOpenEnum resultMinor,
           org.apache.axis.types.NCName requestId,
           org.w3.www._2000._09.xmldsig.SignatureValueType requestSignatureValue,
           java.math.BigInteger success,
           java.math.BigInteger failure,
           java.math.BigInteger pending) {
        super(
            id,
            service,
            nonce,
            signature,
            messageExtension,
            opaqueClientData,
            resultMajor,
            resultMinor,
            requestId,
            requestSignatureValue);
        this.success = success;
        this.failure = failure;
        this.pending = pending;
    }


    /**
     * Gets the success value for this StatusResultType.
     * 
     * @return success
     */
    public java.math.BigInteger getSuccess() {
        return success;
    }


    /**
     * Sets the success value for this StatusResultType.
     * 
     * @param success
     */
    public void setSuccess(java.math.BigInteger success) {
        this.success = success;
    }


    /**
     * Gets the failure value for this StatusResultType.
     * 
     * @return failure
     */
    public java.math.BigInteger getFailure() {
        return failure;
    }


    /**
     * Sets the failure value for this StatusResultType.
     * 
     * @param failure
     */
    public void setFailure(java.math.BigInteger failure) {
        this.failure = failure;
    }


    /**
     * Gets the pending value for this StatusResultType.
     * 
     * @return pending
     */
    public java.math.BigInteger getPending() {
        return pending;
    }


    /**
     * Sets the pending value for this StatusResultType.
     * 
     * @param pending
     */
    public void setPending(java.math.BigInteger pending) {
        this.pending = pending;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof StatusResultType)) return false;
        StatusResultType other = (StatusResultType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.success==null && other.getSuccess()==null) || 
             (this.success!=null &&
              this.success.equals(other.getSuccess()))) &&
            ((this.failure==null && other.getFailure()==null) || 
             (this.failure!=null &&
              this.failure.equals(other.getFailure()))) &&
            ((this.pending==null && other.getPending()==null) || 
             (this.pending!=null &&
              this.pending.equals(other.getPending())));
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
        if (getSuccess() != null) {
            _hashCode += getSuccess().hashCode();
        }
        if (getFailure() != null) {
            _hashCode += getFailure().hashCode();
        }
        if (getPending() != null) {
            _hashCode += getPending().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(StatusResultType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusResultType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("success");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Success"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("failure");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Failure"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pending");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Pending"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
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
