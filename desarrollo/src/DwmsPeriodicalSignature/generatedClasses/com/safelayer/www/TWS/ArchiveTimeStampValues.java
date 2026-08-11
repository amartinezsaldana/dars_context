/**
 * ArchiveTimeStampValues.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class ArchiveTimeStampValues  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result;

    private com.safelayer.www.TWS.TimeStampValueType[] archiveTimeStampValue;

    public ArchiveTimeStampValues() {
    }

    public ArchiveTimeStampValues(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result,
           com.safelayer.www.TWS.TimeStampValueType[] archiveTimeStampValue) {
           this.result = result;
           this.archiveTimeStampValue = archiveTimeStampValue;
    }


    /**
     * Gets the result value for this ArchiveTimeStampValues.
     * 
     * @return result
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this ArchiveTimeStampValues.
     * 
     * @param result
     */
    public void setResult(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result) {
        this.result = result;
    }


    /**
     * Gets the archiveTimeStampValue value for this ArchiveTimeStampValues.
     * 
     * @return archiveTimeStampValue
     */
    public com.safelayer.www.TWS.TimeStampValueType[] getArchiveTimeStampValue() {
        return archiveTimeStampValue;
    }


    /**
     * Sets the archiveTimeStampValue value for this ArchiveTimeStampValues.
     * 
     * @param archiveTimeStampValue
     */
    public void setArchiveTimeStampValue(com.safelayer.www.TWS.TimeStampValueType[] archiveTimeStampValue) {
        this.archiveTimeStampValue = archiveTimeStampValue;
    }

    public com.safelayer.www.TWS.TimeStampValueType getArchiveTimeStampValue(int i) {
        return this.archiveTimeStampValue[i];
    }

    public void setArchiveTimeStampValue(int i, com.safelayer.www.TWS.TimeStampValueType _value) {
        this.archiveTimeStampValue[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ArchiveTimeStampValues)) return false;
        ArchiveTimeStampValues other = (ArchiveTimeStampValues) obj;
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
            ((this.archiveTimeStampValue==null && other.getArchiveTimeStampValue()==null) || 
             (this.archiveTimeStampValue!=null &&
              java.util.Arrays.equals(this.archiveTimeStampValue, other.getArchiveTimeStampValue())));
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
        if (getArchiveTimeStampValue() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getArchiveTimeStampValue());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getArchiveTimeStampValue(), i);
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
        new org.apache.axis.description.TypeDesc(ArchiveTimeStampValues.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ArchiveTimeStampValues"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveTimeStampValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveTimeStampValue"));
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
