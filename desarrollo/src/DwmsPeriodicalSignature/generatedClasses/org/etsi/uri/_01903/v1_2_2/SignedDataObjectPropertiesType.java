/**
 * SignedDataObjectPropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SignedDataObjectPropertiesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.DataObjectFormatType[] dataObjectFormat;

    private org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType[] commitmentTypeIndication;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] allDataObjectsTimeStamp;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] individualDataObjectsTimeStamp;

    public SignedDataObjectPropertiesType() {
    }

    public SignedDataObjectPropertiesType(
           org.etsi.uri._01903.v1_2_2.DataObjectFormatType[] dataObjectFormat,
           org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType[] commitmentTypeIndication,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] allDataObjectsTimeStamp,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] individualDataObjectsTimeStamp) {
           this.dataObjectFormat = dataObjectFormat;
           this.commitmentTypeIndication = commitmentTypeIndication;
           this.allDataObjectsTimeStamp = allDataObjectsTimeStamp;
           this.individualDataObjectsTimeStamp = individualDataObjectsTimeStamp;
    }


    /**
     * Gets the dataObjectFormat value for this SignedDataObjectPropertiesType.
     * 
     * @return dataObjectFormat
     */
    public org.etsi.uri._01903.v1_2_2.DataObjectFormatType[] getDataObjectFormat() {
        return dataObjectFormat;
    }


    /**
     * Sets the dataObjectFormat value for this SignedDataObjectPropertiesType.
     * 
     * @param dataObjectFormat
     */
    public void setDataObjectFormat(org.etsi.uri._01903.v1_2_2.DataObjectFormatType[] dataObjectFormat) {
        this.dataObjectFormat = dataObjectFormat;
    }

    public org.etsi.uri._01903.v1_2_2.DataObjectFormatType getDataObjectFormat(int i) {
        return this.dataObjectFormat[i];
    }

    public void setDataObjectFormat(int i, org.etsi.uri._01903.v1_2_2.DataObjectFormatType _value) {
        this.dataObjectFormat[i] = _value;
    }


    /**
     * Gets the commitmentTypeIndication value for this SignedDataObjectPropertiesType.
     * 
     * @return commitmentTypeIndication
     */
    public org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType[] getCommitmentTypeIndication() {
        return commitmentTypeIndication;
    }


    /**
     * Sets the commitmentTypeIndication value for this SignedDataObjectPropertiesType.
     * 
     * @param commitmentTypeIndication
     */
    public void setCommitmentTypeIndication(org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType[] commitmentTypeIndication) {
        this.commitmentTypeIndication = commitmentTypeIndication;
    }

    public org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType getCommitmentTypeIndication(int i) {
        return this.commitmentTypeIndication[i];
    }

    public void setCommitmentTypeIndication(int i, org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType _value) {
        this.commitmentTypeIndication[i] = _value;
    }


    /**
     * Gets the allDataObjectsTimeStamp value for this SignedDataObjectPropertiesType.
     * 
     * @return allDataObjectsTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getAllDataObjectsTimeStamp() {
        return allDataObjectsTimeStamp;
    }


    /**
     * Sets the allDataObjectsTimeStamp value for this SignedDataObjectPropertiesType.
     * 
     * @param allDataObjectsTimeStamp
     */
    public void setAllDataObjectsTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] allDataObjectsTimeStamp) {
        this.allDataObjectsTimeStamp = allDataObjectsTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getAllDataObjectsTimeStamp(int i) {
        return this.allDataObjectsTimeStamp[i];
    }

    public void setAllDataObjectsTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.allDataObjectsTimeStamp[i] = _value;
    }


    /**
     * Gets the individualDataObjectsTimeStamp value for this SignedDataObjectPropertiesType.
     * 
     * @return individualDataObjectsTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getIndividualDataObjectsTimeStamp() {
        return individualDataObjectsTimeStamp;
    }


    /**
     * Sets the individualDataObjectsTimeStamp value for this SignedDataObjectPropertiesType.
     * 
     * @param individualDataObjectsTimeStamp
     */
    public void setIndividualDataObjectsTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] individualDataObjectsTimeStamp) {
        this.individualDataObjectsTimeStamp = individualDataObjectsTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getIndividualDataObjectsTimeStamp(int i) {
        return this.individualDataObjectsTimeStamp[i];
    }

    public void setIndividualDataObjectsTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.individualDataObjectsTimeStamp[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignedDataObjectPropertiesType)) return false;
        SignedDataObjectPropertiesType other = (SignedDataObjectPropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.dataObjectFormat==null && other.getDataObjectFormat()==null) || 
             (this.dataObjectFormat!=null &&
              java.util.Arrays.equals(this.dataObjectFormat, other.getDataObjectFormat()))) &&
            ((this.commitmentTypeIndication==null && other.getCommitmentTypeIndication()==null) || 
             (this.commitmentTypeIndication!=null &&
              java.util.Arrays.equals(this.commitmentTypeIndication, other.getCommitmentTypeIndication()))) &&
            ((this.allDataObjectsTimeStamp==null && other.getAllDataObjectsTimeStamp()==null) || 
             (this.allDataObjectsTimeStamp!=null &&
              java.util.Arrays.equals(this.allDataObjectsTimeStamp, other.getAllDataObjectsTimeStamp()))) &&
            ((this.individualDataObjectsTimeStamp==null && other.getIndividualDataObjectsTimeStamp()==null) || 
             (this.individualDataObjectsTimeStamp!=null &&
              java.util.Arrays.equals(this.individualDataObjectsTimeStamp, other.getIndividualDataObjectsTimeStamp())));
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
        if (getDataObjectFormat() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDataObjectFormat());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDataObjectFormat(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCommitmentTypeIndication() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCommitmentTypeIndication());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCommitmentTypeIndication(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAllDataObjectsTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAllDataObjectsTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAllDataObjectsTimeStamp(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIndividualDataObjectsTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIndividualDataObjectsTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIndividualDataObjectsTimeStamp(), i);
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
        new org.apache.axis.description.TypeDesc(SignedDataObjectPropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedDataObjectPropertiesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataObjectFormat");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DataObjectFormat"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DataObjectFormatType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commitmentTypeIndication");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeIndication"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeIndicationType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allDataObjectsTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AllDataObjectsTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("individualDataObjectsTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IndividualDataObjectsTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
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
