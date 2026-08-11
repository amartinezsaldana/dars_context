/**
 * TwsEPReadRes.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TwsEPReadRes  implements java.io.Serializable {
    private com.safelayer.www.TWS.TwsEPResultType result;

    private java.math.BigInteger totalElements;

    private java.math.BigInteger numElements;

    private java.math.BigInteger startAt;

    private java.math.BigInteger endAt;

    private java.lang.Boolean end;

    private com.safelayer.www.TWS.TwsEPData data;

    public TwsEPReadRes() {
    }

    public TwsEPReadRes(
           com.safelayer.www.TWS.TwsEPResultType result,
           java.math.BigInteger totalElements,
           java.math.BigInteger numElements,
           java.math.BigInteger startAt,
           java.math.BigInteger endAt,
           java.lang.Boolean end,
           com.safelayer.www.TWS.TwsEPData data) {
           this.result = result;
           this.totalElements = totalElements;
           this.numElements = numElements;
           this.startAt = startAt;
           this.endAt = endAt;
           this.end = end;
           this.data = data;
    }


    /**
     * Gets the result value for this TwsEPReadRes.
     * 
     * @return result
     */
    public com.safelayer.www.TWS.TwsEPResultType getResult() {
        return result;
    }


    /**
     * Sets the result value for this TwsEPReadRes.
     * 
     * @param result
     */
    public void setResult(com.safelayer.www.TWS.TwsEPResultType result) {
        this.result = result;
    }


    /**
     * Gets the totalElements value for this TwsEPReadRes.
     * 
     * @return totalElements
     */
    public java.math.BigInteger getTotalElements() {
        return totalElements;
    }


    /**
     * Sets the totalElements value for this TwsEPReadRes.
     * 
     * @param totalElements
     */
    public void setTotalElements(java.math.BigInteger totalElements) {
        this.totalElements = totalElements;
    }


    /**
     * Gets the numElements value for this TwsEPReadRes.
     * 
     * @return numElements
     */
    public java.math.BigInteger getNumElements() {
        return numElements;
    }


    /**
     * Sets the numElements value for this TwsEPReadRes.
     * 
     * @param numElements
     */
    public void setNumElements(java.math.BigInteger numElements) {
        this.numElements = numElements;
    }


    /**
     * Gets the startAt value for this TwsEPReadRes.
     * 
     * @return startAt
     */
    public java.math.BigInteger getStartAt() {
        return startAt;
    }


    /**
     * Sets the startAt value for this TwsEPReadRes.
     * 
     * @param startAt
     */
    public void setStartAt(java.math.BigInteger startAt) {
        this.startAt = startAt;
    }


    /**
     * Gets the endAt value for this TwsEPReadRes.
     * 
     * @return endAt
     */
    public java.math.BigInteger getEndAt() {
        return endAt;
    }


    /**
     * Sets the endAt value for this TwsEPReadRes.
     * 
     * @param endAt
     */
    public void setEndAt(java.math.BigInteger endAt) {
        this.endAt = endAt;
    }


    /**
     * Gets the end value for this TwsEPReadRes.
     * 
     * @return end
     */
    public java.lang.Boolean getEnd() {
        return end;
    }


    /**
     * Sets the end value for this TwsEPReadRes.
     * 
     * @param end
     */
    public void setEnd(java.lang.Boolean end) {
        this.end = end;
    }


    /**
     * Gets the data value for this TwsEPReadRes.
     * 
     * @return data
     */
    public com.safelayer.www.TWS.TwsEPData getData() {
        return data;
    }


    /**
     * Sets the data value for this TwsEPReadRes.
     * 
     * @param data
     */
    public void setData(com.safelayer.www.TWS.TwsEPData data) {
        this.data = data;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TwsEPReadRes)) return false;
        TwsEPReadRes other = (TwsEPReadRes) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult()))) &&
            ((this.totalElements==null && other.getTotalElements()==null) || 
             (this.totalElements!=null &&
              this.totalElements.equals(other.getTotalElements()))) &&
            ((this.numElements==null && other.getNumElements()==null) || 
             (this.numElements!=null &&
              this.numElements.equals(other.getNumElements()))) &&
            ((this.startAt==null && other.getStartAt()==null) || 
             (this.startAt!=null &&
              this.startAt.equals(other.getStartAt()))) &&
            ((this.endAt==null && other.getEndAt()==null) || 
             (this.endAt!=null &&
              this.endAt.equals(other.getEndAt()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            ((this.data==null && other.getData()==null) || 
             (this.data!=null &&
              this.data.equals(other.getData())));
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
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        if (getTotalElements() != null) {
            _hashCode += getTotalElements().hashCode();
        }
        if (getNumElements() != null) {
            _hashCode += getNumElements().hashCode();
        }
        if (getStartAt() != null) {
            _hashCode += getStartAt().hashCode();
        }
        if (getEndAt() != null) {
            _hashCode += getEndAt().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        if (getData() != null) {
            _hashCode += getData().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TwsEPReadRes.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPReadRes"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPResultType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "totalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "numElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("startAt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "startAt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("endAt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "endAt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("end");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "end"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("data");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "data"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPData"));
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
