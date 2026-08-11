/**
 * ProcessingDetails.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class ProcessingDetails  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] validDetail;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] indeterminateDetail;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] invalidDetail;

    public ProcessingDetails() {
    }

    public ProcessingDetails(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] validDetail,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] indeterminateDetail,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] invalidDetail) {
           this.validDetail = validDetail;
           this.indeterminateDetail = indeterminateDetail;
           this.invalidDetail = invalidDetail;
    }


    /**
     * Gets the validDetail value for this ProcessingDetails.
     * 
     * @return validDetail
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] getValidDetail() {
        return validDetail;
    }


    /**
     * Sets the validDetail value for this ProcessingDetails.
     * 
     * @param validDetail
     */
    public void setValidDetail(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] validDetail) {
        this.validDetail = validDetail;
    }

    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType getValidDetail(int i) {
        return this.validDetail[i];
    }

    public void setValidDetail(int i, org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType _value) {
        this.validDetail[i] = _value;
    }


    /**
     * Gets the indeterminateDetail value for this ProcessingDetails.
     * 
     * @return indeterminateDetail
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] getIndeterminateDetail() {
        return indeterminateDetail;
    }


    /**
     * Sets the indeterminateDetail value for this ProcessingDetails.
     * 
     * @param indeterminateDetail
     */
    public void setIndeterminateDetail(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] indeterminateDetail) {
        this.indeterminateDetail = indeterminateDetail;
    }

    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType getIndeterminateDetail(int i) {
        return this.indeterminateDetail[i];
    }

    public void setIndeterminateDetail(int i, org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType _value) {
        this.indeterminateDetail[i] = _value;
    }


    /**
     * Gets the invalidDetail value for this ProcessingDetails.
     * 
     * @return invalidDetail
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] getInvalidDetail() {
        return invalidDetail;
    }


    /**
     * Sets the invalidDetail value for this ProcessingDetails.
     * 
     * @param invalidDetail
     */
    public void setInvalidDetail(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType[] invalidDetail) {
        this.invalidDetail = invalidDetail;
    }

    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType getInvalidDetail(int i) {
        return this.invalidDetail[i];
    }

    public void setInvalidDetail(int i, org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType _value) {
        this.invalidDetail[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ProcessingDetails)) return false;
        ProcessingDetails other = (ProcessingDetails) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.validDetail==null && other.getValidDetail()==null) || 
             (this.validDetail!=null &&
              java.util.Arrays.equals(this.validDetail, other.getValidDetail()))) &&
            ((this.indeterminateDetail==null && other.getIndeterminateDetail()==null) || 
             (this.indeterminateDetail!=null &&
              java.util.Arrays.equals(this.indeterminateDetail, other.getIndeterminateDetail()))) &&
            ((this.invalidDetail==null && other.getInvalidDetail()==null) || 
             (this.invalidDetail!=null &&
              java.util.Arrays.equals(this.invalidDetail, other.getInvalidDetail())));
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
        if (getValidDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getValidDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getValidDetail(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIndeterminateDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIndeterminateDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIndeterminateDetail(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInvalidDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInvalidDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInvalidDetail(), i);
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
        new org.apache.axis.description.TypeDesc(ProcessingDetails.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ProcessingDetails"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ValidDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DetailType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("indeterminateDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "IndeterminateDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DetailType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("invalidDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "InvalidDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DetailType"));
        elemField.setMinOccurs(0);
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
