/**
 * XType1TimeStampValues.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class XType1TimeStampValues  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result;

    private com.safelayer.www.TWS.TimeStampValueType[] XType1TimeStampValue;

    public XType1TimeStampValues() {
    }

    public XType1TimeStampValues(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result,
           com.safelayer.www.TWS.TimeStampValueType[] XType1TimeStampValue) {
           this.result = result;
           this.XType1TimeStampValue = XType1TimeStampValue;
    }


    /**
     * Gets the result value for this XType1TimeStampValues.
     * 
     * @return result
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this XType1TimeStampValues.
     * 
     * @param result
     */
    public void setResult(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result) {
        this.result = result;
    }


    /**
     * Gets the XType1TimeStampValue value for this XType1TimeStampValues.
     * 
     * @return XType1TimeStampValue
     */
    public com.safelayer.www.TWS.TimeStampValueType[] getXType1TimeStampValue() {
        return XType1TimeStampValue;
    }


    /**
     * Sets the XType1TimeStampValue value for this XType1TimeStampValues.
     * 
     * @param XType1TimeStampValue
     */
    public void setXType1TimeStampValue(com.safelayer.www.TWS.TimeStampValueType[] XType1TimeStampValue) {
        this.XType1TimeStampValue = XType1TimeStampValue;
    }

    public com.safelayer.www.TWS.TimeStampValueType getXType1TimeStampValue(int i) {
        return this.XType1TimeStampValue[i];
    }

    public void setXType1TimeStampValue(int i, com.safelayer.www.TWS.TimeStampValueType _value) {
        this.XType1TimeStampValue[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof XType1TimeStampValues)) return false;
        XType1TimeStampValues other = (XType1TimeStampValues) obj;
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
            ((this.XType1TimeStampValue==null && other.getXType1TimeStampValue()==null) || 
             (this.XType1TimeStampValue!=null &&
              java.util.Arrays.equals(this.XType1TimeStampValue, other.getXType1TimeStampValue())));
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
        if (getXType1TimeStampValue() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getXType1TimeStampValue());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getXType1TimeStampValue(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(XType1TimeStampValues.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">XType1TimeStampValues"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XType1TimeStampValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XType1TimeStampValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType"));
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
