/**
 * BasicOCSPResponseTypeTbsResponseData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class BasicOCSPResponseTypeTbsResponseData  implements java.io.Serializable {
    private java.math.BigInteger version;

    private com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseDataResponderID responderID;

    private java.util.Calendar producedAt;

    private com.safelayer.www.TWS.SingleResponsesTypeSingleResponse[] responses;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType responseExtensions;

    public BasicOCSPResponseTypeTbsResponseData() {
    }

    public BasicOCSPResponseTypeTbsResponseData(
           java.math.BigInteger version,
           com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseDataResponderID responderID,
           java.util.Calendar producedAt,
           com.safelayer.www.TWS.SingleResponsesTypeSingleResponse[] responses,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType responseExtensions) {
           this.version = version;
           this.responderID = responderID;
           this.producedAt = producedAt;
           this.responses = responses;
           this.responseExtensions = responseExtensions;
    }


    /**
     * Gets the version value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @return version
     */
    public java.math.BigInteger getVersion() {
        return version;
    }


    /**
     * Sets the version value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @param version
     */
    public void setVersion(java.math.BigInteger version) {
        this.version = version;
    }


    /**
     * Gets the responderID value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @return responderID
     */
    public com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseDataResponderID getResponderID() {
        return responderID;
    }


    /**
     * Sets the responderID value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @param responderID
     */
    public void setResponderID(com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseDataResponderID responderID) {
        this.responderID = responderID;
    }


    /**
     * Gets the producedAt value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @return producedAt
     */
    public java.util.Calendar getProducedAt() {
        return producedAt;
    }


    /**
     * Sets the producedAt value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @param producedAt
     */
    public void setProducedAt(java.util.Calendar producedAt) {
        this.producedAt = producedAt;
    }


    /**
     * Gets the responses value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @return responses
     */
    public com.safelayer.www.TWS.SingleResponsesTypeSingleResponse[] getResponses() {
        return responses;
    }


    /**
     * Sets the responses value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @param responses
     */
    public void setResponses(com.safelayer.www.TWS.SingleResponsesTypeSingleResponse[] responses) {
        this.responses = responses;
    }


    /**
     * Gets the responseExtensions value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @return responseExtensions
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType getResponseExtensions() {
        return responseExtensions;
    }


    /**
     * Sets the responseExtensions value for this BasicOCSPResponseTypeTbsResponseData.
     * 
     * @param responseExtensions
     */
    public void setResponseExtensions(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType responseExtensions) {
        this.responseExtensions = responseExtensions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BasicOCSPResponseTypeTbsResponseData)) return false;
        BasicOCSPResponseTypeTbsResponseData other = (BasicOCSPResponseTypeTbsResponseData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.version==null && other.getVersion()==null) || 
             (this.version!=null &&
              this.version.equals(other.getVersion()))) &&
            ((this.responderID==null && other.getResponderID()==null) || 
             (this.responderID!=null &&
              this.responderID.equals(other.getResponderID()))) &&
            ((this.producedAt==null && other.getProducedAt()==null) || 
             (this.producedAt!=null &&
              this.producedAt.equals(other.getProducedAt()))) &&
            ((this.responses==null && other.getResponses()==null) || 
             (this.responses!=null &&
              java.util.Arrays.equals(this.responses, other.getResponses()))) &&
            ((this.responseExtensions==null && other.getResponseExtensions()==null) || 
             (this.responseExtensions!=null &&
              this.responseExtensions.equals(other.getResponseExtensions())));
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
        if (getVersion() != null) {
            _hashCode += getVersion().hashCode();
        }
        if (getResponderID() != null) {
            _hashCode += getResponderID().hashCode();
        }
        if (getProducedAt() != null) {
            _hashCode += getProducedAt().hashCode();
        }
        if (getResponses() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getResponses());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getResponses(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getResponseExtensions() != null) {
            _hashCode += getResponseExtensions().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BasicOCSPResponseTypeTbsResponseData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">BasicOCSPResponseType>tbsResponseData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("version");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "version"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responderID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "responderID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>BasicOCSPResponseType>tbsResponseData>responderID"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("producedAt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "producedAt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responses");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "responses"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleResponsesType>SingleResponse"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SingleResponse"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseExtensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "responseExtensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType"));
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
