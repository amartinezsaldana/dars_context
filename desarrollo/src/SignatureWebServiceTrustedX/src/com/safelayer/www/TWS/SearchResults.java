/**
 * SearchResults.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SearchResults  implements java.io.Serializable {
    private java.math.BigInteger totalElements;

    private java.math.BigInteger numElements;

    private java.math.BigInteger startAt;

    private boolean end;

    public SearchResults() {
    }

    public SearchResults(
           java.math.BigInteger totalElements,
           java.math.BigInteger numElements,
           java.math.BigInteger startAt,
           boolean end) {
           this.totalElements = totalElements;
           this.numElements = numElements;
           this.startAt = startAt;
           this.end = end;
    }


    /**
     * Gets the totalElements value for this SearchResults.
     * 
     * @return totalElements
     */
    public java.math.BigInteger getTotalElements() {
        return totalElements;
    }


    /**
     * Sets the totalElements value for this SearchResults.
     * 
     * @param totalElements
     */
    public void setTotalElements(java.math.BigInteger totalElements) {
        this.totalElements = totalElements;
    }


    /**
     * Gets the numElements value for this SearchResults.
     * 
     * @return numElements
     */
    public java.math.BigInteger getNumElements() {
        return numElements;
    }


    /**
     * Sets the numElements value for this SearchResults.
     * 
     * @param numElements
     */
    public void setNumElements(java.math.BigInteger numElements) {
        this.numElements = numElements;
    }


    /**
     * Gets the startAt value for this SearchResults.
     * 
     * @return startAt
     */
    public java.math.BigInteger getStartAt() {
        return startAt;
    }


    /**
     * Sets the startAt value for this SearchResults.
     * 
     * @param startAt
     */
    public void setStartAt(java.math.BigInteger startAt) {
        this.startAt = startAt;
    }


    /**
     * Gets the end value for this SearchResults.
     * 
     * @return end
     */
    public boolean isEnd() {
        return end;
    }


    /**
     * Sets the end value for this SearchResults.
     * 
     * @param end
     */
    public void setEnd(boolean end) {
        this.end = end;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SearchResults)) return false;
        SearchResults other = (SearchResults) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.totalElements==null && other.getTotalElements()==null) || 
             (this.totalElements!=null &&
              this.totalElements.equals(other.getTotalElements()))) &&
            ((this.numElements==null && other.getNumElements()==null) || 
             (this.numElements!=null &&
              this.numElements.equals(other.getNumElements()))) &&
            ((this.startAt==null && other.getStartAt()==null) || 
             (this.startAt!=null &&
              this.startAt.equals(other.getStartAt()))) &&
            this.end == other.isEnd();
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
        if (getTotalElements() != null) {
            _hashCode += getTotalElements().hashCode();
        }
        if (getNumElements() != null) {
            _hashCode += getNumElements().hashCode();
        }
        if (getStartAt() != null) {
            _hashCode += getStartAt().hashCode();
        }
        _hashCode += (isEnd() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SearchResults.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchResults"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "totalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "numElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("startAt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "startAt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("end");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "end"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
